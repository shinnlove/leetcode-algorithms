package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 2355 · 你能拿走的最大图书数量 / Maximum Number of Books You Can Take · Hard
 * 配套笔记  ../LT_2355_栈与队列_你能拿走的最大图书数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[8,5,2,7,9]] → 19
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1808
 * https://leetcode.cn/problems/maximum-number-of-books-you-can-take/
 * 单调栈 + 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2355.Maximum%20Number%20of%20Books%20You%20Can%20Take/README.md
 */
public class LT2355MaximumNumberOfBooksYouCanTake {
    public long maximumBooks(int[] books) {
        return new Method1.Solution().maximumBooks(books);
    }

    /**
     * 解法 1 · 单调栈 + 动态规划
     * 从连续书架取书，且往左每层至少少一本。枚举右端后若再暴力找断裂点，总复杂度过高。 令 $nums[i]=books[i]-i$，断裂发生在左侧第一个更小的 $nums[j]$。单调栈预处理 $left[i]$，再以 $dp[i]$ 表示以 $i$ 为右端的最大取书量：中间一段是等差数列，左侧接上 $dp[j]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2355.Maximum%20Number%20of%20Books%20You%20Can%20Take/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumBooks(int[] books) {
                int n = books.length;
                int[] nums = new int[n];
                for (int i = 0; i < n; ++i) {
                    nums[i] = books[i] - i;
                }
                int[] left = new int[n];
                Arrays.fill(left, -1);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1] → [2] → [3,2]。
                    stk.push(i);
                }
                long ans = 0;
                long[] dp = new long[n];
                dp[0] = books[0];
                for (int i = 0; i < n; ++i) {
                    int j = left[i];
                    int v = books[i];
                    int cnt = Math.min(v, i - j);
                    int u = v - cnt + 1;
                    long s = (long) (u + v) * cnt / 2;
                    dp[i] = s + (j == -1 ? 0 : dp[j]);
                    // 3. ans 是滚动维护的历史最大值。新候选 dp[i] 不能改进时保留原值。
                    ans = Math.max(ans, dp[i]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2355, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2355,\"name\":\"maximumBooks\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,5,2,7,9]],\"expected\":19},{\"inputs\":[[7,0,3,4,5]],\"expected\":12},{\"inputs\":[[8,2,3,7,3,4,0,1,4,3]],\"expected\":13}]}";
}
