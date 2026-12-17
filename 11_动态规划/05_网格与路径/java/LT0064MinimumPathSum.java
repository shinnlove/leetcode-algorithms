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
 * LeetCode 64 · 最小路径和 / Minimum Path Sum · Medium
 * 配套笔记  ../LT_0064_动态规划_最小路径和.md
 * 路径数量变为最小权重和。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3,1],[1,5,1],[4,2,1]]] → 7
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #93
 * https://leetcode.cn/problems/minimum-path-sum/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0064.Minimum%20Path%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-path-sum.md
 */
public class LT0064MinimumPathSum {
    public int minPathSum(int[][] grid) {
        return new Method1.Solution().minPathSum(grid);
    }

    public int minPathSumV2(int[][] grid) {
        return new Method2.Solution().minPathSum(grid);
    }

    public int minPathSumV3(int[][] grid) {
        return new Method3.Solution().minPathSum(grid);
    }

    /**
     * 解法 1 · 动态规划
     * 从左上走到右下、每步只能向右或向下时，若枚举全部路径再取数字和最小者， $m, n ≤ 200$，路径条数随格子增长而迅速增加，无法在时限内完成。同一格子会被多条路径反复走到，子问题大量重叠。 因此走到 $(i, j)$ 的最小路径和，必来自其上方或左方的最优值再加上当前格。用 $f[i][j]$ 记录该值，边界沿唯一方向累加，内部取两侧最小值，按行填表即可。 我们定义 $f[i][j]$ 表示从左上角走到 $(i, j)$ 位置的最小路径和。初始时 $f[0][0] = grid[0][0]$，答案为 $f[m - 1][n - 1]$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0064.Minimum%20Path%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minPathSum(int[][] grid) {
                // 从左上走到右下、每步只能向右或向下时，若枚举全部路径再取数字和最小者， m, n \le 200，路径条数随格子增长而迅速增加，无法在时限内完成。同一格子会被多条路径反复走到，子问题大量重叠。 因此走到 (i, j) 的最小路径和，必来自其上方或左方的最优值再加上当前格。用 f[i][j] 记录该值，边界沿唯一方向累加，内部取两侧最小值，按行填表即可。
                int m = grid.length, n = grid[0].length;
                int[][] f = new int[m][n];
                f[0][0] = grid[0][0];
                for (int i = 1; i < m; ++i) {
                    f[i][0] = f[i - 1][0] + grid[i][0];
                }
                for (int j = 1; j < n; ++j) {
                    f[0][j] = f[0][j - 1] + grid[0][j];
                }
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; ++j) {
                        // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = Math.min(f[i - 1][j], f[i][j - 1]) + grid[i][j];
                    }
                }
                // 2. 需要交出的状态是 f[m - 1][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m - 1][n - 1];
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(0, 0, grid) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * From any cell, we can only move right or down. To find the minimum path sum to the bottom-right corner, we consider both choices and take the minimum. At the destination cell, we simply return its value. This naturally leads to a recursive solution where we explore all possible paths by branching at each cell.
     * 时间: O(2 ^ {m + n}) 空间: O(m + n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-path-sum.md
     */
    public static class Method2 {
        public static class Solution {
            public int minPathSum(int[][] grid) {
                return dfs(0, 0, grid);
            }

            public int dfs(int r, int c, int[][] grid) {
                if (r == grid.length - 1 && c == grid[0].length - 1) {
                    // 需要交出的状态是 grid[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return grid[r][c];
                }
                if (r == grid.length || c == grid[0].length) {
                    return Integer.MAX_VALUE;
                }
                return grid[r][c] + Math.min(dfs(r + 1, c, grid), dfs(r, c + 1, grid));
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The plain recursive solution recalculates the same cells many times. For instance, both `dfs(0,1)` and `dfs(1,0)` might call `dfs(1,1)`. By caching (memoizing) results for each cell, we ensure each subproblem is solved only once. This transforms exponential time into polynomial time.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-path-sum.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int minPathSum(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                dp = new int[m][n];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        dp[i][j] = -1;
                    }
                }
                return dfs(0, 0, grid);
            }

            public int dfs(int r, int c, int[][] grid) {
                if (r == grid.length - 1 && c == grid[0].length - 1) {
                    // 1. 需要交出的状态是 grid[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return grid[r][c];
                }
                if (r == grid.length || c == grid[0].length) {
                    return Integer.MAX_VALUE;
                }
                if (dp[r][c] != -1) {
                    // 2. 需要交出的状态是 dp[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[r][c];
                }

                // 3. 写入 dp[r][c] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[r][c] = grid[r][c] + Math.min(dfs(r + 1, c, grid), dfs(r, c + 1, grid));
                return dp[r][c];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(64, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":64,\"name\":\"minPathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3,1],[1,5,1],[4,2,1]]],\"expected\":7},{\"inputs\":[[[1,2,3],[4,5,6]]],\"expected\":12}]}";
}
