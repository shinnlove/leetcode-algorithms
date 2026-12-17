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
 * LeetCode 931 · 下降路径最小和 / Minimum Falling Path Sum · Medium
 * 11_动态规划 / 05_网格与路径 · 全局 #412
 * https://leetcode.cn/problems/minimum-falling-path-sum/
 * 动态规划（滚动数组）、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0931.Minimum%20Falling%20Path%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum.md
 */
public class LT0931MinimumFallingPathSum {
    public int minFallingPathSum(int[][] matrix) {
        return new Method1.Solution().minFallingPathSum(matrix);
    }

    public int minFallingPathSumV2(int[][] matrix) {
        return new Method2.Solution().minFallingPathSum(matrix);
    }

    public int minFallingPathSumV3(int[][] matrix) {
        return new Method3.Solution().minFallingPathSum(matrix);
    }

    /**
     * 解法 1 · 动态规划（滚动数组）
     * 下降路径每步只能走到下一行相邻三列， $n≤ 100$。枚举全部路径不可行。到达 $(i,j)$ 的最小和只依赖上一行 $j-1,j,j+1$。逐行递推，并用一维数组滚动，空间降为 $O(n)$。 定义 $f[i][j]$ 表示从第一行下降到第 $i$ 行第 $j$ 列的最小路径和： $$ f[i][j] = matrix[i][j] + min ≤ft\{ \begin{aligned} & f[i - 1][j - 1], & j > 0 \\ & f[i - 1][j], & 0 ≤ j < n \\ & f[i - 1][j + 1], & j + 1 < n \end{aligned} \right. $$ 答案为 $min_{0 ≤ j < n} f[n - 1][j]$。 $f[i][j]$ 只依赖上一行，因此只用两个长度为 $n$ 的一维数组 $f$、 $g$ 滚动即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是矩阵的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0931.Minimum%20Falling%20Path%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minFallingPathSum(int[][] matrix) {
                // 下降路径每步只能走到下一行相邻三列， n\le 100。枚举全部路径不可行。到达 (i,j) 的最小和只依赖上一行 j-1,j,j+1。逐行递推，并用一维数组滚动，空间降为 O(n)。
                int n = matrix.length;
                int[] f = new int[n];
                for (int[] row : matrix) {
                    int[] g = f.clone();
                    for (int j = 0; j < n; ++j) {
                        if (j > 0) {
                            g[j] = Math.min(g[j], f[j - 1]);
                        }
                        if (j + 1 < n) {
                            g[j] = Math.min(g[j], f[j + 1]);
                        }
                        g[j] += row[j];
                    }
                    f = g;
                }
                // return Arrays.stream(f).min().getAsInt();
                int ans = 1 << 30;
                for (int x : f) {
                    ans = Math.min(ans, x);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * A falling path starts at any cell in the first row and moves to an adjacent cell in the next row (directly below, diagonally left, or diagonally right). We want to find the path with the minimum sum. For each starting column in the first row, we recursively explore all valid paths and track the minimum total. This brute force approach considers all possible paths, leading to exponential time complexity.
     * 时间: O(3 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum.md
     */
    public static class Method2 {
        public static class Solution {
            private int dfs(int r, int c, int[][] matrix, int N) {
                if (r == N) return 0;
                if (c < 0 || c >= N) return Integer.MAX_VALUE;
                return matrix[r][c] + Math.min(
                    Math.min(dfs(r + 1, c - 1, matrix, N), dfs(r + 1, c, matrix, N)),
                    dfs(r + 1, c + 1, matrix, N)
                );
            }

            public int minFallingPathSum(int[][] matrix) {
                int N = matrix.length;
                int res = Integer.MAX_VALUE;
                for (int c = 0; c < N; c++) {
                    res = Math.min(res, dfs(0, c, matrix, N));
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems: the same `(r, c)` state is computed multiple times. By caching results in a `memoization` table, we avoid redundant calculations. Each unique `(r, c)` pair is computed only once, reducing time complexity from exponential to polynomial.
     * 时间: O(n * n) 空间: O(n * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] cache;

            private int dfs(int r, int c, int[][] matrix, int N) {
                if (r == N) return 0;
                if (c < 0 || c >= N) return Integer.MAX_VALUE;
                if (cache[r][c] != Integer.MIN_VALUE) return cache[r][c];

                cache[r][c] = matrix[r][c] + Math.min(
                    Math.min(dfs(r + 1, c - 1, matrix, N), dfs(r + 1, c, matrix, N)),
                    dfs(r + 1, c + 1, matrix, N)
                );
                return cache[r][c];
            }

            public int minFallingPathSum(int[][] matrix) {
                int N = matrix.length;
                cache = new int[N][N];
                for (int[] row : cache) {
                    Arrays.fill(row, Integer.MIN_VALUE);
                }

                int res = Integer.MAX_VALUE;
                for (int c = 0; c < N; c++) {
                    res = Math.min(res, dfs(0, c, matrix, N));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(931, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":931,\"name\":\"minFallingPathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1,3],[6,5,4],[7,8,9]]],\"expected\":13},{\"inputs\":[[[-19,57],[-40,-5]]],\"expected\":-59}]}";
}
