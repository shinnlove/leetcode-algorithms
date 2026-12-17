package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1673 · 找出最具竞争力的子序列 / Find the Most Competitive Subsequence · Medium
 * 配套笔记  ../LT_1673_贪心_找出最具竞争力的子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,2,6],2] → [2,6]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1567
 * https://leetcode.cn/problems/find-the-most-competitive-subsequence/
 * 栈、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1673.Find%20the%20Most%20Competitive%20Subsequence/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1673.%20Find%20the%20Most%20Competitive%20Subsequence
 */
public class LT1673FindTheMostCompetitiveSubsequence {
    public int[] mostCompetitive(int[] nums, int k) {
        return new Method1.Solution().mostCompetitive(nums, k);
    }

    public int[] mostCompetitiveV2(int[] nums, int k) {
        return new Method2.Solution().mostCompetitive(nums, k);
    }

    /**
     * 解法 1 · 栈
     * 长度为 $k$ 的最有竞争力子序列即字典序最小的长度为 $k$ 的子序列。 $n$ 达 $10^5$，用单调栈：栈顶更大且后面还够凑满 $k$ 个就弹出。 栈长不足 $k$ 时压入当前值，扫完栈中即答案。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1673.Find%20the%20Most%20Competitive%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] mostCompetitive(int[] nums, int k) {
                Deque<Integer> stk = new ArrayDeque<>();
                int n = nums.length;
                for (int i = 0; i < nums.length; ++i) {
                    while (!stk.isEmpty() && stk.peek() > nums[i] && stk.size() + n - i > k) {
                        // 1. 样例 1 中，观察本行执行后 stk 的变化（节选）  [3] → []。
                        stk.pop();
                    }
                    // 2. 边界自测  令 stk.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (stk.size() < k) {
                        stk.push(nums[i]);
                    }
                }
                int[] ans = new int[stk.size()];
                for (int i = ans.length - 1; i >= 0; --i) {
                    ans[i] = stk.pop();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1673.%20Find%20the%20Most%20Competitive%20Subsequence
     */
    public static class Method2 {
        public static class Solution {
          public int[] mostCompetitive(int[] nums, int k) {
            int[] ans = new int[k];
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 0; i < nums.length; ++i) {
              // If |stack| - 1 + |nums[i..n)| >= k, then it means we still have enough
              // numbers, and we can safely pop an element from stack.
              while (!stack.isEmpty() && stack.peek() > nums[i] && stack.size() - 1 + nums.length - i >= k)
                stack.pop();
              // 边界自测  令 stack.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (stack.size() < k)
                stack.push(nums[i]);
            }

            for (int i = 0; i < k; i++)
              ans[i] = stack.pollLast();

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1673, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1673,\"name\":\"mostCompetitive\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,2,6],2],\"expected\":[2,6]},{\"inputs\":[[2,4,3,3,5,4,9,6],4],\"expected\":[2,3,3,4]}]}";
}
