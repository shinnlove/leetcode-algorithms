package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;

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
 * LeetCode 3026 · 最大好子数组和 / Maximum Good Subarray Sum · Medium
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1001
 * https://leetcode.cn/problems/maximum-good-subarray-sum/
 * 前缀和 + 哈希表、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3026.Maximum%20Good%20Subarray%20Sum/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-good-subarray-sum.cpp
 */
public class LT3026MaximumGoodSubarraySum {
    public long maximumSubarraySum(int[] nums, int k) {
        return new Method1.Solution().maximumSubarraySum(nums, k);
    }

    public long maximumSubarraySumV2(int[] nums, int k) {
        return new Method2.Solution().maximumSubarraySum(nums, k);
    }

    /**
     * 解法 1 · 前缀和 + 哈希表
     * 好子数组要求两端之差的绝对值为 $k$，并求最大和。 $n ≤ 10^5$，枚举两端不可行。 子数组和等于两端前缀和之差。对固定右端 $x$，左端只需是 $x-k$ 或 $x+k$，且应取使前缀和最小的那次出现。 哈希表记录每个值对应的最小前缀和（不含自身），扫描时先用当前前缀更新答案，再把当前位置的前缀提供给下一个元素。 我们用一个哈希表 $p$ 记录 $nums[i]$ 的前缀数组 $nums[0..i-1]$ 的和 $s$，如果有多个相同的 $nums[i]$，我们只保留最小的 $s$。初始时，我们将 $p[nums[0]]$ 设为 $0$。另外，我们用一个变量 $s$ 记录当前的前缀和，初始时 $s = 0$。初始化答案 $ans$ 为 $-\infty$。 接下来，我们枚举 $nums[i]$，并且维护一个变量 $s$ 表示 $nums[0..i]$ 的和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3026.Maximum%20Good%20Subarray%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumSubarraySum(int[] nums, int k) {
                // 好子数组要求两端之差的绝对值为 k，并求最大和。 n \le 10^5，枚举两端不可行。 子数组和等于两端前缀和之差。对固定右端 x，左端只需是 x-k 或 x+k，且应取使前缀和最小的那次出现。 哈希表记录每个值对应的最小前缀和（不含自身），扫描时先用当前前缀更新答案，再把当前位置的前缀提供给下一个元素。
                Map<Integer, Long> p = new HashMap<>();
                p.put(nums[0], 0L);
                long s = 0;
                int n = nums.length;
                long ans = Long.MIN_VALUE;
                for (int i = 0; i < n; ++i) {
                    s += nums[i];
                    if (p.containsKey(nums[i] - k)) {
                        ans = Math.max(ans, s - p.get(nums[i] - k));
                    }
                    if (p.containsKey(nums[i] + k)) {
                        ans = Math.max(ans, s - p.get(nums[i] + k));
                    }
                    if (i + 1 < n && (!p.containsKey(nums[i + 1]) || p.get(nums[i + 1]) > s)) {
                        p.put(nums[i + 1], s);
                    }
                }
                return ans == Long.MIN_VALUE ? 0 : ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)；时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3026.%20Maximum%20Good%20Subarray%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public long maximumSubarraySum(int[] nums, int k) {
            long ans = Long.MIN_VALUE;
            long prefix = 0;
            Map<Integer, Long> numToMinPrefix = new HashMap<>();

            for (final int num : nums) {
              if (!numToMinPrefix.containsKey(num) || numToMinPrefix.get(num) > prefix)
                numToMinPrefix.put(num, prefix);
              prefix += num;
              if (numToMinPrefix.containsKey(num + k))
                ans = Math.max(ans, prefix - numToMinPrefix.get(num + k));
              if (numToMinPrefix.containsKey(num - k))
                ans = Math.max(ans, prefix - numToMinPrefix.get(num - k));
            }

            return ans == Long.MIN_VALUE ? 0 : ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3026, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3026,\"name\":\"maximumSubarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6],1],\"expected\":11},{\"inputs\":[[-1,3,2,4,5],3],\"expected\":11},{\"inputs\":[[-1,-2,-3,-4],2],\"expected\":-6}]}";
}
