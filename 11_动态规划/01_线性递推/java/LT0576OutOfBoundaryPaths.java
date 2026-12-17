package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 576 · 出界的路径数 / Out of Boundary Paths · Medium
 * 配套笔记  ../LT_0576_动态规划_出界的路径数.md
 * 手算样例 1（参数列表 → 参考结果）  [2,2,2,0,0] → 6
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1898
 * https://leetcode.cn/problems/out-of-boundary-paths/
 * 记忆化搜索、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0576.Out%20of%20Boundary%20Paths/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/out-of-boundary-paths.md
 */
public class LT0576OutOfBoundaryPaths {
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        return new Method1.Solution().findPaths(m, n, maxMove, startRow, startColumn);
    }

    public int findPathsV2(int m, int n, int maxMove, int startRow, int startColumn) {
        return new Method2.Solution().findPaths(m, n, maxMove, startRow, startColumn);
    }

    public int findPathsV3(int m, int n, int maxMove, int startRow, int startColumn) {
        return new Method3.Solution().findPaths(m, n, maxMove, startRow, startColumn);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 每步上下左右，最多 $k$ 步，统计走出网格的路径数。不记忆的搜索会重复同一格子与剩余步数。 $dfs(i,j,k)$ 表示在 $(i,j)$ 还剩 $k$ 步时的出界路径数。已出界且步数仍非负则计 $1$；步数用尽则计 $0$。四向转移并对 $10^9+7$ 取模。记忆化保证每个三元组只算一次。
     * 时间复杂度 O(mnk)，空间复杂度 O(mnk)。其中 m 和 n 分别是网格的行数和列数，而 k 是可以移动的步数，本题中 k = maxMove ≤ 50。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0576.Out%20of%20Boundary%20Paths/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m, n;
            private Integer[][][] f;
            private final int mod = (int) 1e9 + 7;

            public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
                this.m = m;
                this.n = n;
                f = new Integer[m][n][maxMove + 1];
                return dfs(startRow, startColumn, maxMove);
            }

            private int dfs(int i, int j, int k) {
                if (i < 0 || i >= m || j < 0 || j >= n) {
                    return k >= 0 ? 1 : 0;
                }
                if (k <= 0) {
                    return 0;
                }
                if (f[i][j][k] != null) {
                    // 1. 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                int ans = 0;
                final int[] dirs = {-1, 0, 1, 0, -1};
                for (int d = 0; d < 4; ++d) {
                    int x = i + dirs[d], y = j + dirs[d + 1];
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 1 → 2 → 2。
                    ans = (ans + dfs(x, y, k - 1)) % mod;
                }
                return f[i][j][k] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * The recursive solution has many overlapping subproblems since the same (row, col, moves) state can be reached through different paths. We can use memoization to cache results and avoid redundant computation. Each state is defined by three parameters: current position (r, c) and remaining moves. Since there are m _ n _ maxMove possible states, memoization reduces the time complexity dramatically.
     * 时间: O(m * n * N) 空间: O(m * n * N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/out-of-boundary-paths.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][][] dp;
            private static final int MOD = 1_000_000_007;

            private int dfs(int r, int c, int moves, int m, int n) {
                if (r < 0 || r >= m || c < 0 || c >= n) return 1;
                if (moves == 0) return 0;
                if (dp[r][c][moves] != -1) return dp[r][c][moves];

                dp[r][c][moves] = (
                    (dfs(r + 1, c, moves - 1, m, n) + dfs(r - 1, c, moves - 1, m, n)) % MOD +
                    (dfs(r, c + 1, moves - 1, m, n) + dfs(r, c - 1, moves - 1, m, n)) % MOD
                ) % MOD;
                // 需要交出的状态是 dp[r][c][moves]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[r][c][moves];
            }

            public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
                dp = new int[m][n][maxMove + 1];
                for (int[][] layer : dp) {
                    for (int[] row : layer) {
                        Arrays.fill(row, -1);
                    }
                }
                return dfs(startRow, startColumn, maxMove, m, n);
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * Instead of recursion, we can fill the DP table iteratively. We build up from 1 move to maxMove, computing how many ways each cell can reach the boundary with exactly that many moves remaining. For each cell, we look at its four neighbors. If a neighbor is out of bounds, that contributes 1 path. If the neighbor is valid, we add its value from the previous move count.
     * 时间: O(m * n * N) 空间: O(m * n * N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/out-of-boundary-paths.md
     */
    public static class Method3 {
        public static class Solution {
            public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
                final int MOD = 1_000_000_007;
                int[][][] dp = new int[m][n][maxMove + 1];

                for (int moves = 1; moves <= maxMove; moves++) {
                    for (int r = 0; r < m; r++) {
                        for (int c = 0; c < n; c++) {
                            // 样例 1 中，观察本行执行后 up 的变化（节选）  1 → 1 → 0 → 0。
                            long up = (r > 0) ? dp[r - 1][c][moves - 1] : 1;
                            long down = (r < m - 1) ? dp[r + 1][c][moves - 1] : 1;
                            long left = (c > 0) ? dp[r][c - 1][moves - 1] : 1;
                            long right = (c < n - 1) ? dp[r][c + 1][moves - 1] : 1;

                            dp[r][c][moves] = (int) ((up + down + left + right) % MOD);
                        }
                    }
                }

                return dp[startRow][startColumn][maxMove];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(576, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":576,\"name\":\"findPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,2,2,0,0],\"expected\":6},{\"inputs\":[1,3,3,0,1],\"expected\":12}]}";
}
