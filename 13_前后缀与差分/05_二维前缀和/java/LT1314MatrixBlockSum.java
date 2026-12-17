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
 * LeetCode 1314 · 矩阵区域和 / Matrix Block Sum · Medium
 * 配套笔记  ../LT_1314_前后缀与差分_矩阵区域和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],1] → [[12,21,16],[27,45,33],[24,39,28]]
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #889
 * https://leetcode.cn/problems/matrix-block-sum/
 * 二维前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1314.Matrix%20Block%20Sum/README.md
 */
public class LT1314MatrixBlockSum {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        return new Method1.Solution().matrixBlockSum(mat, k);
    }

    /**
     * 解法 1 · 二维前缀和
     * 每个位置要正方形邻域和。若对每个 $(i,j)$ 现场累加， $k$ 较大时为 $O(mnk^2)$。同一子矩形会被多次求和，二维前缀和把任意矩形降为四点容斥。 先建 $s[i][j]$ 表示左上 $i × j$ 的和，再对每个格子把窗口裁到矩阵边界，用 $s[x_2+1][y_2+1]-s[x_1][y_2+1]-s[x_2+1][y_1]+s[x_1][y_1]$ 取值。 本题属于二维前缀和模板题。 我们定义 $s[i][j]$ 表示矩阵 $mat$ 前 $i$ 行，前 $j$ 列的元素和。那么 $s[i][j]$ 的计算公式为： $$ s[i][j] = s[i-1][j] + s[i][j-1] - s[i-1][j-1] + mat[i-1][j-1] $$ 这样我们就可以通过 $s$ 数组快速计算出任意矩形区域的元素和。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1314.Matrix%20Block%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] matrixBlockSum(int[][] mat, int k) {
                // 每个位置要正方形邻域和。若对每个 (i,j) 现场累加， k 较大时为 O(mnk^2)。同一子矩形会被多次求和，二维前缀和把任意矩形降为四点容斥。 先建 s[i][j] 表示左上 i \times j 的和，再对每个格子把窗口裁到矩阵边界，用 s[x_2+1][y_2+1]-s[x_1][y_2+1]-s[x_2+1][y_1]+s[x_1][y_1] 取值。
                int m = mat.length;
                int n = mat[0].length;
                int[][] s = new int[m + 1][n + 1];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        s[i + 1][j + 1] = s[i][j + 1] + s[i + 1][j] - s[i][j] + mat[i][j];
                    }
                }

                int[][] ans = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 样例 1 中，观察本行执行后 x1 的变化（节选）  0 → 0 → 0 → 0。
                        int x1 = Math.max(i - k, 0);
                        int y1 = Math.max(j - k, 0);
                        int x2 = Math.min(m - 1, i + k);
                        int y2 = Math.min(n - 1, j + k);
                        ans[i][j] = s[x2 + 1][y2 + 1] - s[x1][y2 + 1] - s[x2 + 1][y1] + s[x1][y1];
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1314.%20Matrix%20Block%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int[][] matrixBlockSum(int[][] mat, int k) {
            final int m = mat.length;
            final int n = mat[0].length;
            int[][] ans = new int[m][n];
            int[][] prefix = new int[m + 1][n + 1];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                prefix[i + 1][j + 1] = mat[i][j] + prefix[i][j + 1] + prefix[i + 1][j] - prefix[i][j];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j) {
                final int r1 = Math.max(0, i - k) + 1;
                final int c1 = Math.max(0, j - k) + 1;
                final int r2 = Math.min(m - 1, i + k) + 1;
                final int c2 = Math.min(n - 1, j + k) + 1;
                ans[i][j] =
                    prefix[r2][c2] - prefix[r2][c1 - 1] - prefix[r1 - 1][c2] + prefix[r1 - 1][c1 - 1];
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1314, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1314,\"name\":\"matrixBlockSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]],1],\"expected\":[[12,21,16],[27,45,33],[24,39,28]]},{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]],2],\"expected\":[[45,45,45],[45,45,45],[45,45,45]]}]}";
}
