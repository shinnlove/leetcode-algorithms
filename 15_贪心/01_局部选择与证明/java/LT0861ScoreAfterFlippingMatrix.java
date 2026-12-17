package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 861 · 翻转矩阵后的得分 / Score After Flipping Matrix · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1620
 * https://leetcode.cn/problems/score-after-flipping-matrix/
 * 贪心、Heuristic
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0861.Score%20After%20Flipping%20Matrix/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/861.%20Score%20After%20Flipping%20Matrix
 */
public class LT0861ScoreAfterFlippingMatrix {
    public int matrixScore(int[][] grid) {
        return new Method1.Solution().matrixScore(grid);
    }

    public int matrixScoreV2(int[][] grid) {
        return new Method2.Solution().matrixScore(grid);
    }

    /**
     * 解法 1 · 贪心
     * 行列翻转任意次，最大化按二进制解读的矩阵得分。 $m,n≤ 20$，穷举行翻转可行但无必要：最高位必须尽量为 $1$，否则该行贡献减半。 先翻转使每行首列为 $1$。此后每列只比较 $1$ 的个数与 $0$ 的个数，取较多的一侧乘上该列权值。列翻转互不影响。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m, n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0861.Score%20After%20Flipping%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int matrixScore(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                for (int i = 0; i < m; ++i) {
                    if (grid[i][0] == 0) {
                        for (int j = 0; j < n; ++j) {
                            grid[i][j] ^= 1;
                        }
                    }
                }
                int ans = 0;
                for (int j = 0; j < n; ++j) {
                    int cnt = 0;
                    for (int i = 0; i < m; ++i) {
                        cnt += grid[i][j];
                    }
                    ans += Math.max(cnt, m - cnt) * (1 << (n - j - 1));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Heuristic
     * 完整实现位于本题的 Java 文件。返回处 `return res` 给出了这一版最终取值的位置。
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/861.%20Score%20After%20Flipping%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public int matrixScore(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            int ans = 0;

            // Flip the rows with a leading 0.
            for (int[] row : grid)
              if (row[0] == 0)
                flip(row);

            // Flip the columns with 1s < 0s.
            for (int j = 0; j < n; ++j)
              if (onesColCount(grid, j) * 2 < m)
                flipCol(grid, j);

            // Add a binary number for each row.
            for (int[] row : grid)
              ans += binary(row);

            return ans;
          }

          private void flip(int[] row) {
            for (int i = 0; i < row.length; ++i)
              row[i] ^= 1;
          }

          private int onesColCount(int[][] grid, int j) {
            int ones = 0;
            for (int i = 0; i < grid.length; ++i)
              ones += grid[i][j];
            return ones;
          }

          private void flipCol(int[][] grid, int j) {
            for (int i = 0; i < grid.length; ++i)
              grid[i][j] ^= 1;
          }

          private int binary(int[] row) {
            int res = row[0];
            for (int j = 1; j < row.length; ++j)
              res = res * 2 + row[j];
            return res;
          }
        }
    }


    /**
     * 解法 3 · 贪心 (Overwriting the Input)
     * Each row represents a binary number, and higher-order bits contribute more to the total score. The leftmost bit has the highest value, so we want it to be 1 in every row. First, flip any row where the first bit is 0. After that, for each column, we want to maximize the number of 1s. If a column has more 0s than 1s, flip it. This greedy strategy ensures we maximize the score by prioritizing high-value bits.
     * 时间: O(m * n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-after-flipping-matrix.md
     */
    public static class Method3 {
        public static class Solution {
            public int matrixScore(int[][] grid) {
                int ROWS = grid.length, COLS = grid[0].length;

                for (int r = 0; r < ROWS; r++) {
                    if (grid[r][0] == 0) {
                        for (int c = 0; c < COLS; c++) {
                            grid[r][c] ^= 1;
                        }
                    }
                }

                for (int c = 0; c < COLS; c++) {
                    int oneCnt = 0;
                    for (int r = 0; r < ROWS; r++) {
                        oneCnt += grid[r][c];
                    }
                    if (oneCnt < ROWS - oneCnt) {
                        for (int r = 0; r < ROWS; r++) {
                            grid[r][c] ^= 1;
                        }
                    }
                }

                int res = 0;
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        res += grid[r][c] << (COLS - c - 1);
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(861, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":861,\"name\":\"matrixScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,1,1],[1,0,1,0],[1,1,0,0]]],\"expected\":39},{\"inputs\":[[[0]]],\"expected\":1}]}";
}
