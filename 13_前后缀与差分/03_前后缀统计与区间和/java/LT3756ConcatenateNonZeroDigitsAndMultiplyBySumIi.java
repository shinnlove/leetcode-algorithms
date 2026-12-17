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
 * LeetCode 3756 · 连接非零数字并乘以其数字和 II / Concatenate Non-Zero Digits and Multiply by Sum II · Medium
 * 配套笔记  ../LT_3756_前后缀与差分_连接非零数字并乘以其数字和_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["10203004",[[0,7],[1,3],[4,6]]] → [12340,4,9]
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1388
 * https://leetcode.cn/problems/concatenate-non-zero-digits-and-multiply-by-sum-ii/
 * 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3756.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20II/README.md
 */
public class LT3756ConcatenateNonZeroDigitsAndMultiplyBySumIi {
    public int[] sumAndMultiply(String s, int[][] queries) {
        return new Method1.Solution().sumAndMultiply(s, queries);
    }

    /**
     * 解法 1 · 前缀和
     * 询问多达 $10^5$，不能对每个区间重做拼接。预计算数字和、非零个数以及把非零数字连成的前缀整数；区间 $[l,r]$ 的 $x$ 可由两端前缀与 $10^{n_0}$ 相减得到，再乘区间数字和。
     * 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 为字符串长度， q 为查询次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3756.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MX = 100001;
            private static final int MOD = 1_000_000_007;
            private static final long[] POW10 = new long[MX];

            static {
                POW10[0] = 1;
                for (int i = 1; i < MX; i++) {
                    POW10[i] = POW10[i - 1] * 10 % MOD;
                }
            }

            public int[] sumAndMultiply(String s, int[][] queries) {
                int n = s.length();
                int[] sumD = new int[n + 1];
                int[] cntN0 = new int[n + 1];
                long[] p = new long[n + 1];

                for (int i = 1; i <= n; i++) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 0 → 2 → 0。
                    int d = s.charAt(i - 1) - '0';
                    sumD[i] = sumD[i - 1] + d;
                    cntN0[i] = cntN0[i - 1] + (d > 0 ? 1 : 0);
                    p[i] = d > 0 ? (p[i - 1] * 10 + d) % MOD : p[i - 1];
                }

                int[] ans = new int[queries.length];
                for (int i = 0; i < queries.length; i++) {
                    int l = queries[i][0], r = queries[i][1];
                    int n0 = cntN0[r + 1] - cntN0[l];
                    int sd = sumD[r + 1] - sumD[l];
                    long x = (p[r + 1] - p[l] * POW10[n0] % MOD + MOD) % MOD;
                    ans[i] = (int) (x * sd % MOD);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3756, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3756,\"name\":\"sumAndMultiply\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"10203004\",[[0,7],[1,3],[4,6]]],\"expected\":[12340,4,9]},{\"inputs\":[\"1000\",[[0,3],[1,1]]],\"expected\":[1,0]},{\"inputs\":[\"9876543210\",[[0,9]]],\"expected\":[444444137]}]}";
}
