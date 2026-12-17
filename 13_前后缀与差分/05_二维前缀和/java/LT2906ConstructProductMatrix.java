package com.shinnlove.springall.algorithm.leetcode.prefix_13.matrix;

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
 * LeetCode 2906 · 构造乘积矩阵 / Construct Product Matrix · Medium
 * 配套笔记  ../LT_2906_前后缀与差分_构造乘积矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]]] → [[24,12],[8,6]]
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #1695
 * https://leetcode.cn/problems/construct-product-matrix/
 * 前后缀分解、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2906.Construct%20Product%20Matrix/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2906.%20Construct%20Product%20Matrix
 */
public class LT2906ConstructProductMatrix {
    public int[][] constructProductMatrix(int[][] grid) {
        return new Method1.Solution().constructProductMatrix(grid);
    }

    public int[][] constructProductMatrixV2(int[][] grid) {
        return new Method2.Solution().constructProductMatrix(grid);
    }

    /**
     * 解法 1 · 前后缀分解
     * 每个位置要填「其余元素之积」并对 $12345$ 取模。模数并非质数，不能对 $grid[i][j]$ 求逆；若某格为 $12345$ 的倍数，直接相除也会失效。 $n · m ≤ 10^5$，按行展开后与「除自身以外的乘积」相同。 先自右下向左上累计后缀乘积 $suf$（不含自身）写入 $p$，再自左上向右下用前缀乘积 $pre$ 乘入。两次扫描后 $p[i][j]$ 即为两侧之积，全程在模意义下更新。
     * 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2906.Construct%20Product%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] constructProductMatrix(int[][] grid) {
                final int mod = 12345;
                int n = grid.length, m = grid[0].length;
                int[][] p = new int[n][m];
                long suf = 1;
                for (int i = n - 1; i >= 0; --i) {
                    for (int j = m - 1; j >= 0; --j) {
                        p[i][j] = (int) suf;
                        // 样例 1 中，观察本行执行后 suf 的变化（节选）  4 → 12 → 24 → 24。
                        suf = suf * grid[i][j] % mod;
                    }
                }
                long pre = 1;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < m; ++j) {
                        p[i][j] = (int) (p[i][j] * pre % mod);
                        pre = pre * grid[i][j] % mod;
                    }
                }
                return p;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2906.%20Construct%20Product%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public int[][] constructProductMatrix(int[][] grid) {
            final int MOD = 12345;
            final int m = grid.length;
            final int n = grid[0].length;
            int[][] ans = new int[m][n];
            List<Integer> prefix = new ArrayList<>(List.of(1));
            int suffix = 1;

            for (int[] row : grid)
              for (int num : row)
                prefix.add((int) ((long) prefix.get(prefix.size() - 1) * num % MOD));

            for (int i = m - 1; i >= 0; i--)
              for (int j = n - 1; j >= 0; j--) {
                ans[i][j] = (int) ((long) prefix.get(i * n + j) * suffix % MOD);
                // 样例 1 中，观察本行执行后 suffix 的变化（节选）  4 → 12 → 24 → 24。
                suffix = (int) ((long) suffix * grid[i][j] % MOD);
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2906, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2906,\"name\":\"constructProductMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,4]]],\"expected\":[[24,12],[8,6]]},{\"inputs\":[[[12345],[2],[1]]],\"expected\":[[2],[0],[0]]}]}";
}
