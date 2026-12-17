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
 * LeetCode 907 · 子数组的最小值之和 / Sum of Subarray Minimums · Medium
 * 配套笔记  ../LT_0907_栈与队列_子数组的最小值之和.md
 * 每个元素贡献由左右边界决定，重复值必须一严一宽。
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,2,4]] → 17
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #250
 * https://leetcode.cn/problems/sum-of-subarray-minimums/
 * 单调栈、动态规划 + 栈、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0907.Sum%20of%20Subarray%20Minimums/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
 */
public class LT0907SumOfSubarrayMinimums {
    public int sumSubarrayMins(int[] arr) {
        return new Method1.Solution().sumSubarrayMins(arr);
    }

    public int sumSubarrayMinsV2(int[] arr) {
        return new Method2.Solution().sumSubarrayMins(arr);
    }

    public int sumSubarrayMinsV3(int[] arr) {
        return new Method3.Solution().sumSubarrayMins(arr);
    }

    /**
     * 解法 1 · 单调栈
     * 对每个子数组取最小值再求和，区间数为平方级，直接枚举不可行。改为贡献法：每个 $arr[i]$ 作为最小值出现的次数乘以自身。 用单调栈求左侧第一个更小、右侧第一个小于等于的边界，使相等元素只被一侧认领，避免重复。次数即为两侧跨度之积。 题目要求的是每个子数组的最小值之和，实际上相当于，对于每个元素 $arr[i]$，求以 $arr[i]$ 为最小值的子数组的个数，然后乘以 $arr[i]$，最后求和。 因此，题目的重点转换为：求以 $arr[i]$ 为最小值的子数组的个数。对于 $arr[i]$，我们找出其左边第一个小于 $arr[i]$ 的位置 $left[i]$，右侧第一个小于等于 $arr[i]$ 的位置 $right[i]$，则以 $arr[i]$ 为最小值的子数组的个数为 $(i - left[i]) × (right[i] - i)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0907.Sum%20of%20Subarray%20Minimums/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumSubarrayMins(int[] arr) {
                // 对每个子数组取最小值再求和，区间数为平方级，直接枚举不可行。改为贡献法：每个 arr[i] 作为最小值出现的次数乘以自身。 用单调栈求左侧第一个更小、右侧第一个小于等于的边界，使相等元素只被一侧认领，避免重复。次数即为两侧跨度之积。
                int n = arr.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, -1);
                Arrays.fill(right, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && arr[stk.peek()] >= arr[i]) {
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
                    while (!stk.isEmpty() && arr[stk.peek()] > arr[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        right[i] = stk.peek();
                    }
                    stk.push(i);
                }
                final int mod = (int) 1e9 + 7;
                long ans = 0;
                for (int i = 0; i < n; ++i) {
                    ans += (long) (i - left[i]) * (right[i] - i) % mod * arr[i] % mod;
                    ans %= mod;
                }
                return (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 + 栈
     * We can think of this problem dynamically. Let `dp[i]` represent the sum of minimums of all subarrays ending at index `i`. When we add element `arr[i]`, we need to consider: for subarrays where `arr[i]` is not the minimum, we can reuse previously computed values; for subarrays where `arr[i]` is the minimum, we count how many such subarrays exist. The stack helps us find where `arr[i]` stops being the minimum.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
     */
    public static class Method2 {
        public static class Solution {
            public int sumSubarrayMins(int[] arr) {
                int MOD = 1000000007;
                int n = arr.length;
                int[] dp = new int[n];
                Stack<Integer> stack = new Stack<>();
                long res = 0;

                for (int i = 0; i < n; i++) {
                    while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                        stack.pop();
                    }

                    int j = stack.isEmpty() ? -1 : stack.peek();
                    dp[i] = ((j != -1 ? dp[j] : 0) + arr[i] * (i - j)) % MOD;
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  3 → 5 → 9 → 17。
                    res = (res + dp[i]) % MOD;
                    stack.push(i);
                }

                return (int) res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * For each subarray, we need to find its minimum element and add it to the total sum. The straightforward approach is to enumerate all possible subarrays by their start and end positions, tracking the running minimum as we extend each subarray.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
     */
    public static class Method3 {
        public static class Solution {
            public int sumSubarrayMins(int[] arr) {
                int n = arr.length, res = 0;
                int MOD = 1000000007;

                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 minVal 的变化（节选）  3 → 1 → 2 → 4。
                    int minVal = arr[i];
                    for (int j = i; j < n; j++) {
                        // 2. minVal 是滚动维护的历史最小值。新候选 arr[j] 不能改进时保留原值。
                        minVal = Math.min(minVal, arr[j]);
                        res = (res + minVal) % MOD;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(907, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":907,\"name\":\"sumSubarrayMins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,2,4]],\"expected\":17},{\"inputs\":[[11,81,94,43,3]],\"expected\":444},{\"inputs\":[[3,8,8]],\"expected\":33},{\"inputs\":[[7,8,7]],\"expected\":43},{\"inputs\":[[6,1,5]],\"expected\":15},{\"inputs\":[[1,8,6,7]],\"expected\":43},{\"inputs\":[[7,4,3,1,3]],\"expected\":35},{\"inputs\":[[6,6,5,5,7,5]],\"expected\":110},{\"inputs\":[[5,6,3,7,2]],\"expected\":51},{\"inputs\":[[1]],\"expected\":1},{\"inputs\":[[1,6,7,5,8,2]],\"expected\":73},{\"inputs\":[[6,2,6,6,7,7,5,3,2]],\"expected\":158},{\"inputs\":[[1,7,3,5,4,1,5,8,5]],\"expected\":100},{\"inputs\":[[2,5,5,7,3,6,6]],\"expected\":100},{\"inputs\":[[5,2,2,5,2,3,5]],\"expected\":67},{\"inputs\":[[1,3,7,8,3,1,3]],\"expected\":63},{\"inputs\":[[3,8]],\"expected\":14},{\"inputs\":[[1,2,1,5,2,4]],\"expected\":33},{\"inputs\":[[2,8,1,7,2,5,5]],\"expected\":61},{\"inputs\":[[5,7,3,5]],\"expected\":40},{\"inputs\":[[6,8,5,1,4,3,6,2,6]],\"expected\":103},{\"inputs\":[[1,8,7,4,1,3]],\"expected\":51},{\"inputs\":[[4,5,6,1]],\"expected\":32},{\"inputs\":[[6,7,2,3,4,4,4,7,7]],\"expected\":148},{\"inputs\":[[2,6,2,5,4,8]],\"expected\":63},{\"inputs\":[[8,2,8,5,1,2,8]],\"expected\":65},{\"inputs\":[[7,6,8,6,2]],\"expected\":73},{\"inputs\":[[7,3,5,6,5]],\"expected\":62},{\"inputs\":[[6,5,8,4]],\"expected\":50},{\"inputs\":[[3,8]],\"expected\":14},{\"inputs\":[[4,3,1,4,8,7,8,5,6]],\"expected\":145},{\"inputs\":[[3,3,1,2,8,5]],\"expected\":45},{\"inputs\":[[5,4,4,3,8]],\"expected\":57},{\"inputs\":[[2,8,3,4,7,3,1]],\"expected\":75}]}";
}
