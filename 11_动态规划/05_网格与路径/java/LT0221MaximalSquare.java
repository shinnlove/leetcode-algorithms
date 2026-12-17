package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;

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
 * LeetCode 221 · 最大正方形 / Maximal Square · Medium
 * 配套笔记  ../LT_0221_动态规划_最大正方形.md
 * 正方形边长是左上左上角三个状态最小值加一。
 * 手算样例 1（参数列表 → 参考结果）  [[["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]] → 4
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #90
 * https://leetcode.cn/problems/maximal-square/
 * 动态规划、动态规划 (自顶向下)、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0221.Maximal%20Square/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximal-square.md
 */
public class LT0221MaximalSquare {
    public int maximalSquare(char[][] matrix) {
        return new Method1.Solution().maximalSquare(matrix);
    }

    public int maximalSquareV2(char[][] matrix) {
        return new Method2.Solution().maximalSquare(matrix);
    }

    public int maximalSquareV3(char[][] matrix) {
        return new Method3.Solution().maximalSquare(matrix);
    }

    /**
     * 解法 1 · 动态规划
     * 枚举每个右下角并向上检查正方形，在网格较大时重复访问。以 $(i,j)$ 为右下角的最大边长，受限于其左、上、左上三个位置的最大边长。 为此令 $dp[i+1][j+1]$ 表示该最大边长：格子为 $0$ 则为 $0$，否则取三者最小值加一。答案是最大边长的平方。 我们定义 $dp[i + 1][j + 1]$ 表示以下标 $(i, j)$ 作为正方形右下角的最大正方形边长。答案为所有 $dp[i + 1][j + 1]$ 中的最大值。 状态转移方程为： $$ dp[i + 1][j + 1] = \begin{cases} 0 & \text{if } matrix[i][j] = '0' \\ min(dp[i][j], dp[i][j + 1], dp[i + 1][j]) + 1 & \text{if } matrix[i][j] = '1' \end{cases} $$
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0221.Maximal%20Square/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximalSquare(char[][] matrix) {
                // 枚举每个右下角并向上检查正方形，在网格较大时重复访问。以 (i,j) 为右下角的最大边长，受限于其左、上、左上三个位置的最大边长。 为此令 dp[i+1][j+1] 表示该最大边长：格子为 0 则为 0，否则取三者最小值加一。答案是最大边长的平方。
                int m = matrix.length, n = matrix[0].length;
                int[][] dp = new int[m + 1][n + 1];
                int mx = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (matrix[i][j] == '1') {
                            // 写入 dp[i + 1][j + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            dp[i + 1][j + 1] = Math.min(Math.min(dp[i][j + 1], dp[i + 1][j]), dp[i][j]) + 1;
                            mx = Math.max(mx, dp[i + 1][j + 1]);
                        }
                    }
                }
                return mx * mx;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * We can define a recursive function where `dp(r, c)` returns the side length of the largest square whose top-left corner is at `(r, c)`. For a cell with `'1'`, the answer depends on how far we can extend to the right, down, and diagonally. The limiting factor is the minimum of these three directions. We memoize results to avoid redundant computation, then scan all cells to find the maximum value.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximal-square.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] dp;

            public int maximalSquare(char[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                dp = new int[ROWS][COLS];
                for (int i = 0; i < ROWS; i++) {
                    for (int j = 0; j < COLS; j++) {
                        dp[i][j] = -1;
                    }
                }

                dfs(0, 0, matrix);
                int maxSquare = 0;
                for (int i = 0; i < ROWS; i++) {
                    for (int j = 0; j < COLS; j++) {
                        // 1. maxSquare 是滚动维护的历史最大值。新候选 dp[i][j] 不能改进时保留原值。
                        maxSquare = Math.max(maxSquare, dp[i][j]);
                    }
                }
                return maxSquare * maxSquare;
            }

            private int dfs(int r, int c, char[][] matrix) {
                if (r >= matrix.length || c >= matrix[0].length) {
                    return 0;
                }
                if (dp[r][c] != -1) {
                    // 2. 需要交出的状态是 dp[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[r][c];
                }
                // 3. 样例 1 中，观察本行执行后 down 的变化（节选）  0 → 0 → 0 → 0。
                int down = dfs(r + 1, c, matrix);
                int right = dfs(r, c + 1, matrix);
                int diag = dfs(r + 1, c + 1, matrix);
                dp[r][c] = 0;
                if (matrix[r][c] == '1') {
                    // 4. 写入 dp[r][c] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[r][c] = 1 + Math.min(down, Math.min(right, diag));
                }
                return dp[r][c];
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * For each cell containing a `'1'`, we can try to expand a square outward as far as possible. Starting with a 1x1 square, we incrementally check if we can form a 2x2, 3x3, and so on. For each size, we only need to verify the new rightmost column and bottommost row that would be added. If any cell in those edges is `'0'`, we cannot expand further. This approach checks all potential squares explicitly.
     * 时间: O((m * n) ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximal-square.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximalSquare(char[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                int res = 0;

                for (int r = 0; r < m; r++) {
                    for (int c = 0; c < n; c++) {
                        if (matrix[r][c] == '0') {
                            continue;
                        }
                        int k = 1;
                        while (true) {
                            if (r + k > m || c + k > n) {
                                break;
                            }
                            boolean flag = true;

                            for (int i = r; i < r + k; i++) {
                                if (matrix[i][c + k - 1] == '0') {
                                    flag = false;
                                    break;
                                }
                            }
                            for (int j = c; j < c + k; j++) {
                                if (matrix[r + k - 1][j] == '0') {
                                    flag = false;
                                    break;
                                }
                            }

                            if (!flag) {
                                break;
                            }
                            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            res = Math.max(res, k * k);
                            k++;
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(221, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":221,\"name\":\"maximalSquare\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"1\",\"0\",\"1\",\"0\",\"0\"],[\"1\",\"0\",\"1\",\"1\",\"1\"],[\"1\",\"1\",\"1\",\"1\",\"1\"],[\"1\",\"0\",\"0\",\"1\",\"0\"]]],\"expected\":4},{\"inputs\":[[[\"0\",\"1\"],[\"1\",\"0\"]]],\"expected\":1},{\"inputs\":[[[\"0\"]]],\"expected\":0}]}";
}
