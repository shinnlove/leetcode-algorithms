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
 * LeetCode 1289 · 下降路径最小和 II / Minimum Falling Path Sum II · Hard
 * 配套笔记  ../LT_1289_动态规划_下降路径最小和_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → 13
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1664
 * https://leetcode.cn/problems/minimum-falling-path-sum-ii/
 * 动态规划（滚动数组）、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1289.Minimum%20Falling%20Path%20Sum%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
 */
public class LT1289MinimumFallingPathSumIi {
    public int minFallingPathSum(int[][] grid) {
        return new Method1.Solution().minFallingPathSum(grid);
    }

    public int minFallingPathSumV2(int[][] grid) {
        return new Method2.Solution().minFallingPathSum(grid);
    }

    public int minFallingPathSumV3(int[][] grid) {
        return new Method3.Solution().minFallingPathSum(grid);
    }

    /**
     * 解法 1 · 动态规划（滚动数组）
     * 下降路径相邻行不能同列。 $n ≤ 200$，朴素 $O(n^3)$ 可过。第 $i$ 行选列 $j$ 的最优值是上一行除 $j$ 外的最小路径和加上 $grid[i][j]$。 只保留上一行的 $n$ 个值，当前行现场加上「除本列外的最小前缀」。滚动数组去掉行维。
     * 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为矩阵的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1289.Minimum%20Falling%20Path%20Sum%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minFallingPathSum(int[][] grid) {
                int n = grid.length;
                int[] f = new int[n];
                final int inf = 1 << 30;
                for (int[] row : grid) {
                    int[] g = row.clone();
                    for (int i = 0; i < n; ++i) {
                        // 1. 给 t 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                        int t = inf;
                        for (int j = 0; j < n; ++j) {
                            if (j != i) {
                                // 2. t 是滚动维护的历史最小值。新候选 f[j] 不能改进时保留原值。
                                t = Math.min(t, f[j]);
                            }
                        }
                        g[i] += (t == inf ? 0 : t);
                    }
                    // 3. 样例 1 中，观察本行执行后 f 的变化（节选）  [1,2,3] → [6,6,7] → [13,14,15]。
                    f = g;
                }
                return Arrays.stream(f).min().getAsInt();
            }
        }
    }

    /**
     * 解法 2 · 递归
     * Unlike the standard falling path problem where we can move to adjacent columns, here we must pick a different column in each row. For each cell in a row, we recursively try all columns in the next row except the current one. This constraint increases complexity since we need to consider more transitions. The brute force approach explores all valid paths.
     * 时间: O(n ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
     */
    public static class Method2 {
        public static class Solution {
            private int helper(int[][] grid, int r, int c) {
                int N = grid.length;
                if (r == N - 1) {
                    // 1. 需要交出的状态是 grid[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return grid[r][c];
                }
                // 2. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int nextCol = 0; nextCol < N; nextCol++) {
                    if (c != nextCol) {
                        // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  12 → 12 → 13 → 13。
                        res = Math.min(res, grid[r][c] + helper(grid, r + 1, nextCol));
                    }
                }
                return res;
            }

            public int minFallingPathSum(int[][] grid) {
                int N = grid.length;
                int res = Integer.MAX_VALUE;
                for (int c = 0; c < N; c++) {
                    // 4. res 是滚动维护的历史最小值。新候选 helper(grid, 0, c) 不能改进时保留原值。
                    res = Math.min(res, helper(grid, 0, c));
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution recomputes the same `(r, c)` states multiple times. By storing computed results in a memoization table, we ensure each state is solved only once. This reduces time complexity from exponential to O(n^3), since for each of the n^2 cells, we may consider up to n transitions.
     * 时间: O(n ^ 3) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] memo;

            private int helper(int[][] grid, int r, int c) {
                int N = grid.length;
                if (r == N - 1) {
                    // 1. 需要交出的状态是 grid[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return grid[r][c];
                }
                if (memo[r][c] != Integer.MIN_VALUE) {
                    // 2. 需要交出的状态是 memo[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[r][c];
                }

                // 3. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int nextCol = 0; nextCol < N; nextCol++) {
                    if (c != nextCol) {
                        // 4. 样例 1 中，观察本行执行后 res 的变化（节选）  12 → 12 → 13 → 13。
                        res = Math.min(res, grid[r][c] + helper(grid, r + 1, nextCol));
                    }
                }
                memo[r][c] = res;
                return res;
            }

            public int minFallingPathSum(int[][] grid) {
                int N = grid.length;
                memo = new int[N][N];
                for (int[] row : memo) {
                    Arrays.fill(row, Integer.MIN_VALUE);
                }
                int res = Integer.MAX_VALUE;
                for (int c = 0; c < N; c++) {
                    res = Math.min(res, helper(grid, 0, c));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1289, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1289,\"name\":\"minFallingPathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":13},{\"inputs\":[[[7]]],\"expected\":7}]}";
}
