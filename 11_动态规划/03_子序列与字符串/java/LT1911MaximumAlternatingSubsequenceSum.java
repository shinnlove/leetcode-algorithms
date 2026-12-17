package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 1911 · 最大交替子序列和 / Maximum Alternating Subsequence Sum · Medium
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1587
 * https://leetcode.cn/problems/maximum-alternating-subsequence-sum/
 * 动态规划、动态规划（空间优化）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1911.Maximum%20Alternating%20Subsequence%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-alternating-subsequence-sum.md
 */
public class LT1911MaximumAlternatingSubsequenceSum {
    public long maxAlternatingSum(int[] nums) {
        return new Method1.Solution().maxAlternatingSum(nums);
    }

    public long maxAlternatingSumV2(int[] nums) {
        return new Method2.Solution().maxAlternatingSum(nums);
    }

    public long maxAlternatingSumV3(int[] nums) {
        return new Method3.Solution().maxAlternatingSum(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 交替和按子序列中的奇偶位置加减。枚举所有子序列为指数级； $n≤ 10^5$ 必须线性递推。 记 $f[i]$ 为前 $i$ 个元素、末项处于奇数位（需减去）时的最大交替和， $g[i]$ 为末项处于偶数位（需加上）时的最大值。当前值 $x$ 要么接在另一奇偶之后，要么不选。 转移为 $f[i]=max(g[i-1]-x,f[i-1])$， $g[i]=max(f[i-1]+x,g[i-1])$，答案取二者在 $n$ 处的较大值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1911.Maximum%20Alternating%20Subsequence%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxAlternatingSum(int[] nums) {
                int n = nums.length;
                long[] f = new long[n + 1];
                long[] g = new long[n + 1];
                for (int i = 1; i <= n; ++i) {
                    f[i] = Math.max(g[i - 1] - nums[i - 1], f[i - 1]);
                    g[i] = Math.max(f[i - 1] + nums[i - 1], g[i - 1]);
                }
                return Math.max(f[n], g[n]);
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * 相邻状态只依赖上一位置的 $f$、 $g$，数组可以压成两个变量，按从左到右同时更新，空间由 $O(n)$ 降为 $O(1)$。
     * f[i] 和 g[i] 只与上一位置有关，用两个变量滚动即可，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1911.Maximum%20Alternating%20Subsequence%20Sum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long maxAlternatingSum(int[] nums) {
                long f = 0, g = 0;
                for (int x : nums) {
                    long ff = Math.max(g - x, f);
                    long gg = Math.max(f + x, g);
                    f = ff;
                    g = gg;
                }
                return Math.max(f, g);
            }
        }
    }

    /**
     * 解法 3 · 递归
     * An alternating subsequence sum adds elements at even positions and subtracts elements at odd positions. At each index, we have two choices: include the current element in our subsequence or skip it. If we include it, the sign depends on whether we are at an even or odd position in our chosen subsequence. The recursive approach explores both choices at every index and tracks whether the next element we pick would be at an ev…
     * 时间: O(2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-alternating-subsequence-sum.md
     */
    public static class Method3 {
        public static class Solution {
            public long maxAlternatingSum(int[] nums) {
                return dfs(nums, 0, true);
            }

            private long dfs(int[] nums, int i, boolean even) {
                if (i == nums.length) {
                    return 0;
                }
                long total = even ? nums[i] : -nums[i];
                return Math.max(total + dfs(nums, i + 1, !even), dfs(nums, i + 1, even));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1911, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1911,\"name\":\"maxAlternatingSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5,3]],\"expected\":7},{\"inputs\":[[5,6,7,8]],\"expected\":8},{\"inputs\":[[6,2,1,2,4,5]],\"expected\":10}]}";
}
