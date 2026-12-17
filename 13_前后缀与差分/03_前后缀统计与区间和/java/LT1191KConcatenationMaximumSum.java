package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 1191 · K 次串联后最大子数组之和 / K-Concatenation Maximum Sum · Medium
 * 配套笔记  ../LT_1191_前后缀与差分_K_次串联后最大子数组之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2],3] → 9
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1690
 * https://leetcode.cn/problems/k-concatenation-maximum-sum/
 * 前缀和 + 分类讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1191.K-Concatenation%20Maximum%20Sum/README.md
 */
public class LT1191KConcatenationMaximumSum {
    public int kConcatenationMaxSum(int[] arr, int k) {
        return new Method1.Solution().kConcatenationMaxSum(arr, k);
    }

    /**
     * 解法 1 · 前缀和 + 分类讨论
     * 数组重复 $k$ 次后的最大子段和，子段至多跨过整段重复。先在单份上做 Kadane 得 $mxSub$，并记录最大前缀、最小前缀（从而得最大后缀）。 $k=1$ 时即为 $mxSub$；否则还可取「前缀+后缀」，若总和为正还可再加中间 $k-2$ 个整段。 $k$ 可达 $10^5$，不能真正拼接。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1191.K-Concatenation%20Maximum%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kConcatenationMaxSum(int[] arr, int k) {
                long s = 0, mxPre = 0, miPre = 0, mxSub = 0;
                for (int x : arr) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    mxPre = Math.max(mxPre, s);
                    // 2. miPre 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
                    miPre = Math.min(miPre, s);
                    mxSub = Math.max(mxSub, s - miPre);
                }
                long ans = mxSub;
                final int mod = (int) 1e9 + 7;
                if (k == 1) {
                    return (int) (ans % mod);
                }
                long mxSuf = s - miPre;
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, mxPre + mxSuf);
                if (s > 0) {
                    ans = Math.max(ans, (k - 2) * s + mxPre + mxSuf);
                }
                return (int) (ans % mod);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1191.%20K-Concatenation%20Maximum%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int kConcatenationMaxSum(int[] arr, int k) {
            final int MOD = 1_000_000_007;
            final int sz = arr.length * (k == 1 ? 1 : 2);
            final int sum = Arrays.stream(arr).sum();
            // The concatenated array will be [arr1, arr2, ..., arrk].
            // If sum(arr) > 0 and k > 2, then arr2, ..., arr(k - 1) should be included.
            // Equivalently, maxSubarraySum is from arr1 and arrk.
            if (sum > 0 && k > 2)
              return (int) ((kadane(arr, sz) + sum * (long) (k - 2)) % MOD);
            return kadane(arr, sz) % MOD;
          }

          private int kadane(int[] arr, int sz) {
            int ans = 0;
            int sum = 0;
            for (int i = 0; i < sz; ++i) {
              final int a = arr[i % arr.length];
              sum = Math.max(a, sum + a);
              // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, sum);
            }
            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1191, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1191,\"name\":\"kConcatenationMaxSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2],3],\"expected\":9},{\"inputs\":[[1,-2,1],5],\"expected\":2},{\"inputs\":[[-1,-2],7],\"expected\":0}]}";
}
