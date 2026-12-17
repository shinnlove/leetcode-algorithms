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
 * LeetCode 1895 · 最大的幻方 / Largest Magic Square · Medium
 * 配套笔记  ../LT_1895_前后缀与差分_最大的幻方.md
 * 手算样例 1（参数列表 → 参考结果）  [[[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]] → 3
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #1615
 * https://leetcode.cn/problems/largest-magic-square/
 * 前缀和 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1895.Largest%20Magic%20Square/README.md
 */
public class LT1895LargestMagicSquare {
    public int largestMagicSquare(int[][] grid) {
        return new Method1.Solution().largestMagicSquare(grid);
    }

    /**
     * 解法 1 · 前缀和 + 枚举
     * 幻方要求每行、每列、两条对角线和相等。矩阵不超过 $50× 50$，可从大到小枚举边长，但每次暴力求和偏慢。 预处理行、列前缀和，检验一个子方阵时行和列和 $O(k)$ 取出，对角线再各走一遍。从 $k=min(m,n)$ 向下找，找到即返回。
     * 时间复杂度 O(mn min(m, n)^2)，空间复杂度 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1895.Largest%20Magic%20Square/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] rowsum;
            private int[][] colsum;

            public int largestMagicSquare(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                rowsum = new int[m + 1][n + 1];
                colsum = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        rowsum[i][j] = rowsum[i][j - 1] + grid[i - 1][j - 1];
                        colsum[i][j] = colsum[i - 1][j] + grid[i - 1][j - 1];
                    }
                }
                for (int k = Math.min(m, n); k > 1; --k) {
                    for (int i = 0; i + k - 1 < m; ++i) {
                        for (int j = 0; j + k - 1 < n; ++j) {
                            // 1. 样例 1 中，观察本行执行后 i2 的变化（节选）  3 → 3 → 2 → 2。
                            int i2 = i + k - 1, j2 = j + k - 1;
                            if (check(grid, i, j, i2, j2)) {
                                return k;
                            }
                        }
                    }
                }
                return 1;
            }

            private boolean check(int[][] grid, int x1, int y1, int x2, int y2) {
                int val = rowsum[x1 + 1][y2 + 1] - rowsum[x1 + 1][y1];
                for (int i = x1 + 1; i <= x2; ++i) {
                    if (rowsum[i + 1][y2 + 1] - rowsum[i + 1][y1] != val) {
                        return false;
                    }
                }
                for (int j = y1; j <= y2; ++j) {
                    if (colsum[x2 + 1][j + 1] - colsum[x1][j + 1] != val) {
                        return false;
                    }
                }
                int s = 0;
                for (int i = x1, j = y1; i <= x2; ++i, ++j) {
                    // 2. 本轮对 s 的贡献是 grid[i][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += grid[i][j];
                }
                if (s != val) {
                    return false;
                }
                s = 0;
                for (int i = x1, j = y2; i <= x2; ++i, --j) {
                    s += grid[i][j];
                }
                if (s != val) {
                    return false;
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 时间 O(mnk^2)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1895.%20Largest%20Magic%20Square
     */
    public static class Method2 {
        public static class Solution {
          public int largestMagicSquare(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            // prefixRow[i][j] := the sum of the first j numbers in the i-th row
            int[][] prefixRow = new int[m][n + 1];
            // prefixCol[i][j] := the sum of the first j numbers in the i-th column
            int[][] prefixCol = new int[n][m + 1];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j) {
                prefixRow[i][j + 1] = prefixRow[i][j] + grid[i][j];
                prefixCol[j][i + 1] = prefixCol[j][i] + grid[i][j];
              }

            for (int k = Math.min(m, n); k >= 2; --k)
              if (containsMagicSquare(grid, prefixRow, prefixCol, k))
                return k;

            return 1;
          }

          // Returns true if the grid contains any magic square of size k x k.
          private boolean containsMagicSquare(int[][] grid, int[][] prefixRow, int[][] prefixCol, int k) {
            for (int i = 0; i + k - 1 < grid.length; ++i)
              for (int j = 0; j + k - 1 < grid[0].length; ++j)
                if (isMagicSquare(grid, prefixRow, prefixCol, i, j, k))
                  return true;
            return false;
          }

          // Returns true if grid[i..i + k)[j..j + k) is a magic square.
          private boolean isMagicSquare(int[][] grid, int[][] prefixRow, int[][] prefixCol, int i, int j,
                                        int k) {
            int diag = 0;
            int antiDiag = 0;
            for (int d = 0; d < k; ++d) {
              // 样例 1 中，观察本行执行后 diag 的变化（节选）  7 → 12 → 16 → 19。
              diag += grid[i + d][j + d];
              antiDiag += grid[i + d][j + k - 1 - d];
            }
            if (diag != antiDiag)
              return false;
            for (int d = 0; d < k; ++d) {
              if (getSum(prefixRow, i + d, j, j + k - 1) != diag)
                return false;
              if (getSum(prefixCol, j + d, i, i + k - 1) != diag)
                return false;
            }
            return true;
          }

          // Returns sum(grid[i][l..r]) or sum(grid[l..r][i]).
          private int getSum(int[][] prefix, int i, int l, int r) {
            return prefix[i][r + 1] - prefix[i][l];
          }
        }
    }


    /**
     * 解法 3 · 四种前缀和
     * 从大到小枚举 $k$，判断 $grid$ 是否存在一个 $k× k$ 的子矩阵 $M$，满足如下要求： - 设 $M$ 第一行的元素和为 $s$。 - $M$ 每行的元素和都是 $s$。 - $M$ 每列的元素和都是 $s$。 - $M$ 主对角线的元素和为 $s$。 - $M$ 反对角线的元素和为 $s$。 这些参与求和的元素，在 $grid$ 中都是连续的，我们可以用四种前缀和计算： - $rowSum[i][j+1]$ 表示 $grid$ 的 $i$ 行的前缀 $[0,j]$ 的元素和，即 $(i,0),(i,1),\ldots,(i,j)$ 的元素和。 - $colSum[i+1][j]$ 表示 $grid$ 的 $j$ 列的前缀 $[0,i]$ 的元素和，即 $(0,j),(1,j),\ldots,(i,j)$ 的元素和。 - $diagSum[i+1][j+1]$ 表示从最上边或最左边出发，向右下↘到 $(i,j)$ 这条线上的元素和。
     * 时间复杂度：O(mnmin(m,n)^2)，其中 m 和 n 分别是 grid 的行数和列数。 空间复杂度：O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/54/c/1895.md
     */
    public static class Method3 {
        public static class Solution {
            public int largestMagicSquare(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                int[][] rowSum = new int[m][n + 1];      // → 前缀和
                int[][] colSum = new int[m + 1][n];      // ↓ 前缀和
                int[][] diagSum = new int[m + 1][n + 1]; // ↘ 前缀和
                int[][] antiSum = new int[m + 1][n + 1]; // ↙ 前缀和

                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        int x = grid[i][j];
                        rowSum[i][j + 1] = rowSum[i][j] + x;
                        colSum[i + 1][j] = colSum[i][j] + x;
                        diagSum[i + 1][j + 1] = diagSum[i][j] + x;
                        antiSum[i + 1][j] = antiSum[i][j + 1] + x;
                    }
                }

                // k×k 子矩阵的左上角为 (i−k, j−k)，右下角为 (i−1, j−1)
                for (int k = Math.min(m, n); ; k--) {
                    for (int i = k; i <= m; i++) {
                        next:
                        for (int j = k; j <= n; j++) {
                            // 子矩阵主对角线的和
                            int sum = diagSum[i][j] - diagSum[i - k][j - k];

                            // 子矩阵反对角线的和
                            if (antiSum[i][j - k] - antiSum[i - k][j] != sum) {
                                continue;
                            }

                            // 子矩阵每行的和
                            for (int r = i - k; r < i; r++) {
                                if (rowSum[r][j] - rowSum[r][j - k] != sum) {
                                    continue next;
                                }
                            }

                            // 子矩阵每列的和
                            for (int c = j - k; c < j; c++) {
                                if (colSum[i][c] - colSum[i - k][c] != sum) {
                                    continue next;
                                }
                            }

                            return k;
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1895, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1895,\"name\":\"largestMagicSquare\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]],\"expected\":3},{\"inputs\":[[[5,1,3,1],[9,3,3,1],[1,3,3,8]]],\"expected\":2}]}";
}
