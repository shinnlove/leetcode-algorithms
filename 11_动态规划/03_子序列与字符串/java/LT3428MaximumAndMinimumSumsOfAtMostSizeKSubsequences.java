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
 * LeetCode 3428 · 最多 K 个元素的子序列的最值之和 / Maximum and Minimum Sums of at Most Size K Subsequences · Medium
 * 配套笔记  ../LT_3428_动态规划_最多_K_个元素的子序列的最值之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2] → 24
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1763
 * https://leetcode.cn/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/
 * 排序
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3428.%20Maximum%20and%20Minimum%20Sums%20of%20at%20Most%20Size%20K%20Subsequences
 */
public class LT3428MaximumAndMinimumSumsOfAtMostSizeKSubsequences {
    public int minMaxSums(int[] nums, int k) {
        return new Method1.Solution().minMaxSums(nums, k);
    }

    /**
     * 解法 1 · 排序
     * 时间 O(nk)，空间 O(nk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3428.%20Maximum%20and%20Minimum%20Sums%20of%20at%20Most%20Size%20K%20Subsequences
     */
    public static class Method1 {
        public static class Solution {
          public int minMaxSums(int[] nums, int k) {
            // In a sorted array, nums[i] will be
            //   1. The maximum for subsequences formed by nums[0..i].
            //   2. The minimum for subsequences formed by nums[i..n - 1].
            //
            // The number of times nums[i] is the maximum is the same as the number of
            // times nums[n - 1 - i] is the minimum, due to the symmetry in subsequences
            // derived from the sorted order.
            //
            // To calculate the contribution of nums[i], we need to find the number of
            // ways to select at most (k - 1) elements from the range of indices where
            // nums[i] is the smallest or nums[n - 1 - i] is the largest.
            final int n = nums.length;
            final int[][] comb = getComb(n, k - 1);
            long ans = 0;

            // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(nums);

            // i: available numbers from the left of nums[i] or
            //    available numbers from the right of nums[n - 1 - i]
            for (int i = 0; i < n; ++i) {
              int count = 0;
              for (int j = 0; j <= k - 1; ++j) // selected numbers
                count = (count + comb[i][j]) % MOD;
              // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 8 → 21。
              ans += (long) nums[i] * count;
              ans += (long) nums[n - 1 - i] * count;
              ans %= MOD;
            }

            return (int) ans;
          }

          private static final int MOD = 1_000_000_007;

          // C(n, k) = C(n - 1, k) + C(n - 1, k - 1)
          private int[][] getComb(int n, int k) {
            int[][] comb = new int[n + 1][k + 1];
            for (int i = 0; i <= n; ++i)
              comb[i][0] = 1;
            for (int i = 1; i <= n; ++i)
              for (int j = 1; j <= k; ++j)
                comb[i][j] = (comb[i - 1][j] + comb[i - 1][j - 1]) % MOD;
            return comb;
          }
        }
    }


    /**
     * 解法 2 · 优化前
     * 由于我们只关心子序列中的最值，所以元素顺序不影响答案，可以先把数组排序。 排序后，假设 $nums[i]$ 是子序列的最大值，这样的子序列有多少个？ 我们可以从下标 $[0,i-1]$ 中选至多 $min(k-1,i)$ 个数，作为子序列的其他元素。这样的选法总共有 $$ \sum_{j=0}^{min(k-1,i)} \binom i j $$ 个。 由于 $k$ 很小，直接暴力计算上式。 于是 $nums[i]$ 对答案的贡献为 $$ nums[i] · \sum_{j=0}^{min(k-1,i)} \binom i j $$ 同理可以枚举 $nums[i]$ 作为子序列的最小值，从右边选数字，做法同上。 技巧：根据对称性，$nums[n-1-i]$ 作为最小值时，子序列个数和 $nums[i]$ 作为最大值的个数是一样的，所以二者可以一同计算。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/433/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private static final int MX = 100_000;

            private static final long[] F = new long[MX]; // f[i] = i!
            private static final long[] INV_F = new long[MX]; // inv_f[i] = i!^-1

            static {
                F[0] = 1;
                for (int i = 1; i < MX; i++) {
                    F[i] = F[i - 1] * i % MOD;
                }

                INV_F[MX - 1] = pow(F[MX - 1], MOD - 2);
                for (int i = MX - 1; i > 0; i--) {
                    INV_F[i - 1] = INV_F[i] * i % MOD;
                }
            }

            public int minMaxSums(int[] nums, int k) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                long ans = 0;
                for (int i = 0; i < n; i++) {
                    long s = 0;
                    for (int j = 0; j < Math.min(k, i + 1); j++) {
                        s += comb(i, j);
                    }
                    ans = (ans + s % MOD * (nums[i] + nums[n - 1 - i])) % MOD;
                }
                return (int) ans;
            }

            private long comb(int n, int m) {
                return F[n] * INV_F[m] % MOD * INV_F[n - m] % MOD;
            }

            private static long pow(long x, int n) {
                long res = 1;
                for (; n > 0; n /= 2) {
                    if (n % 2 > 0) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  867184586 → 466848951 → 199575433 → 484497039。
                        res = res * x % MOD;
                    }
                    x = x * x % MOD;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3428, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3428,\"name\":\"minMaxSums\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],2],\"expected\":24},{\"inputs\":[[5,0,6],1],\"expected\":22},{\"inputs\":[[1,1,1],2],\"expected\":12}]}";
}
