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
 * LeetCode 63 · 不同路径 II / Unique Paths II · Medium
 * 配套笔记  ../LT_0063_动态规划_不同路径_II.md
 * 障碍把当前状态清零。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0,0],[0,1,0],[0,0,0]]] → 2
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #145
 * https://leetcode.cn/problems/unique-paths-ii/
 * 记忆化搜索、动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0063.Unique%20Paths%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-paths-ii.md
 */
public class LT0063UniquePathsII {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        return new Method1.Solution().uniquePathsWithObstacles(obstacleGrid);
    }

    public int uniquePathsWithObstaclesV2(int[][] obstacleGrid) {
        return new Method2.Solution().uniquePathsWithObstacles(obstacleGrid);
    }

    public int uniquePathsWithObstaclesV3(int[][] grid) {
        return new Method3.Solution().uniquePathsWithObstacles(grid);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 与「不同路径」相同，每步只能向下或向右。若直接递归搜索， $m, n ≤ 100$ 时同一格子会被反复展开，时间无法接受；网格中还有障碍，第一行、第一列也不再处处可达。 从 $(i, j)$ 出发，越界或遇到障碍则路径数为 $0$，到达终点则为 $1$，否则等于向下、向右两支之和。为 $dfs(i, j)$ 加上记忆化后，每个格子只计算一次，时间与空间均为 $O(mn)$。 我们设计一个函数 $dfs(i, j)$ 表示从网格 $(i, j)$ 到网格 $(m - 1, n - 1)$ 的路径数。其中 $m$ 和 $n$ 分别是网格的行数和列数。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0063.Unique%20Paths%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][] f;
            private int[][] obstacleGrid;
            private int m;
            private int n;

            public int uniquePathsWithObstacles(int[][] obstacleGrid) {
                // 与「不同路径」相同，每步只能向下或向右。若直接递归搜索， m, n \le 100 时同一格子会被反复展开，时间无法接受；网格中还有障碍，第一行、第一列也不再处处可达。 从 (i, j) 出发，越界或遇到障碍则路径数为 0，到达终点则为 1，否则等于向下、向右两支之和。为 dfs(i, j) 加上记忆化后，每个格子只计算一次，时间与空间均为 O(mn)。
                m = obstacleGrid.length;
                n = obstacleGrid[0].length;
                this.obstacleGrid = obstacleGrid;
                f = new Integer[m][n];
                return dfs(0, 0);
            }

            private int dfs(int i, int j) {
                if (i >= m || j >= n || obstacleGrid[i][j] == 1) {
                    return 0;
                }
                if (i == m - 1 && j == n - 1) {
                    return 1;
                }
                if (f[i][j] == null) {
                    f[i][j] = dfs(i + 1, j) + dfs(i, j + 1);
                }
                // 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i][j];
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一记忆化后渐近复杂度已是 $O(mn)$，但仍依赖递归，调用栈较深，常系数也更大。障碍会切断边界上的通路，第一行与第一列不再整段为 $1$，自底向上按依赖顺序填表即可避开递归，并自然处理障碍格。 我们可以使用动态规划的方法，定义一个二维数组 $f$，其中 $f[i][j]$ 表示从网格 $(0,0)$ 到网格 $(i,j)$ 的路径数。 我们首先初始化 $f$ 的第一列和第一行的所有值，然后遍历其它行和列，有两种情况： - 若 $obstacleGrid[i][j] = 1$，说明路径数为 $0$，那么 $f[i][j] = 0$； - 若 $obstacleGrid[i][j] = 0$，则 $f[i][j] = f[i - 1][j] + f[i][j - 1]$。 最后返回 $f[m - 1][n - 1]$ 即可。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0063.Unique%20Paths%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int uniquePathsWithObstacles(int[][] obstacleGrid) {
                // 方法一记忆化后渐近复杂度已是 O(mn)，但仍依赖递归，调用栈较深，常系数也更大。障碍会切断边界上的通路，第一行与第一列不再整段为 1，自底向上按依赖顺序填表即可避开递归，并自然处理障碍格。
                int m = obstacleGrid.length, n = obstacleGrid[0].length;
                int[][] f = new int[m][n];
                for (int i = 0; i < m && obstacleGrid[i][0] == 0; ++i) {
                    f[i][0] = 1;
                }
                for (int j = 0; j < n && obstacleGrid[0][j] == 0; ++j) {
                    f[0][j] = 1;
                }
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; ++j) {
                        if (obstacleGrid[i][j] == 0) {
                            f[i][j] = f[i - 1][j] + f[i][j - 1];
                        }
                    }
                }
                // 需要交出的状态是 f[m - 1][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m - 1][n - 1];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 推演 dp[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * We want to count all possible paths from the top-left corner to the bottom-right corner, but some cells are blocked by obstacles. At any cell, we can only move right or down. This naturally leads to a recursive approach: the number of paths from a cell equals the sum of paths from the cell below and the cell to the right. If we hit an obstacle or go out of bounds, that path contributes `0`. Since many subproblems overlap (t…
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-paths-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int uniquePathsWithObstacles(int[][] grid) {
                int M = grid.length, N = grid[0].length;
                dp = new int[M][N];
                for (int i = 0; i < M; i++) {
                    for (int j = 0; j < N; j++) {
                        dp[i][j] = -1;
                    }
                }
                return dfs(0, 0, grid, M, N);
            }

            private int dfs(int r, int c, int[][] grid, int M, int N) {
                if (r == M || c == N || grid[r][c] == 1) {
                    return 0;
                }
                if (r == M - 1 && c == N - 1) {
                    return 1;
                }
                if (dp[r][c] != -1) {
                    // 需要交出的状态是 dp[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[r][c];
                }
                dp[r][c] = dfs(r + 1, c, grid, M, N) + dfs(r, c + 1, grid, M, N);
                return dp[r][c];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(63, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":63,\"name\":\"uniquePathsWithObstacles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,0],[0,1,0],[0,0,0]]],\"expected\":2},{\"inputs\":[[[0,1],[0,0]]],\"expected\":1}]}";
}
