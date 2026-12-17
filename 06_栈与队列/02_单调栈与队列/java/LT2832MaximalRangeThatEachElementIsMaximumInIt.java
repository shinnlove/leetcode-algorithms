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
 * LeetCode 2832 · 每个元素为最大值的最大范围 / Maximal Range That Each Element Is Maximum in It · Medium
 * 配套笔记  ../LT_2832_栈与队列_每个元素为最大值的最大范围.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,4,3,6]] → [1,4,2,1,5]
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1722
 * https://leetcode.cn/problems/maximal-range-that-each-element-is-maximum-in-it/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2832.Maximal%20Range%20That%20Each%20Element%20Is%20Maximum%20in%20It/README.md
 */
public class LT2832MaximalRangeThatEachElementIsMaximumInIt {
    public int[] maximumLengthOfRanges(int[] nums) {
        return new Method1.Solution().maximumLengthOfRanges(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 每个位置作为区间最大值的最长范围，由左右第一个严格更大的元素决定。单调栈一次扫描即可得到两侧边界， $right[i]-left[i]-1$ 即为所求长度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2832.Maximal%20Range%20That%20Each%20Element%20Is%20Maximum%20in%20It/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maximumLengthOfRanges(int[] nums) {
                int n = nums.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, -1);
                Arrays.fill(right, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1] → [2,1] → [3,2,1]。
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        right[i] = stk.peek();
                    }
                    stk.push(i);
                }
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = right[i] - left[i] - 1;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2832, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2832,\"name\":\"maximumLengthOfRanges\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,4,3,6]],\"expected\":[1,4,2,1,5]},{\"inputs\":[[1,2,3,4,5]],\"expected\":[1,2,3,4,5]}]}";
}
