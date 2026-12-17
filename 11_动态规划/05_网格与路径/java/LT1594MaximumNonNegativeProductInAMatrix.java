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
 * LeetCode 1594 · 矩阵的最大非负积 / Maximum Non Negative Product in a Matrix · Medium
 * 配套笔记  ../LT_1594_动态规划_矩阵的最大非负积.md
 * 手算样例 1（参数列表 → 参考结果）  [[[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]] → -1
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #894
 * https://leetcode.cn/problems/maximum-non-negative-product-in-a-matrix/
 * 动态规划、DFS、记忆化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1594.Maximum%20Non%20Negative%20Product%20in%20a%20Matrix/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/207/c/1594.md
 */
public class LT1594MaximumNonNegativeProductInAMatrix {
    public int maxProductPath(int[][] grid) {
        return new Method1.Solution().maxProductPath(grid);
    }

    public int maxProductPathV2(int[][] grid) {
        return new Method2.Solution().maxProductPath(grid);
    }

    /**
     * 解法 1 · 动态规划
     * 只能向右或向下，求路径乘积的最大非负值。网格含负数，最大乘积可能来自「最小（最负）乘积再乘一个负数」。只记最大值会漏掉这条通道。 对每个格子同时记录到达该格的最小积与最大积，由上方、左方的两个极值与当前值相乘更新。终点最大积若为负则返回 $-1$，否则取模。 我们定义一个三维数组 $f$，其中 $f[i][j][0]$ 和 $f[i][j][1]$ 分别表示从左上角 $(0, 0)$ 出发到达位置 $(i, j)$ 的路径中积的最小值和最大值。对于每个位置 $(i, j)$，我们可以从上方 $(i - 1, j)$ 或左方 $(i, j - 1)$ 转移过来，因此我们需要考虑这两条路径的积的最小值和最大值与当前单元格的值相乘后的结果。 最后，我们需要返回 $f[m - 1][n - 1][1]$ 对 $10^9 + 7$ 取余的结果，如果 $f[m - 1][n - 1][1]$ 小于 $0$，则返回 $-1$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1594.Maximum%20Non%20Negative%20Product%20in%20a%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxProductPath(int[][] grid) {
                // 只能向右或向下，求路径乘积的最大非负值。网格含负数，最大乘积可能来自「最小（最负）乘积再乘一个负数」。只记最大值会漏掉这条通道。 对每个格子同时记录到达该格的最小积与最大积，由上方、左方的两个极值与当前值相乘更新。终点最大积若为负则返回 -1，否则取模。
                int m = grid.length, n = grid[0].length;
                long[][][] f = new long[m][n][2];

                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        long x = grid[i][j];

                        if (i == 0 && j == 0) {
                            f[i][j][0] = x;
                            f[i][j][1] = x;
                            continue;
                        }

                        long mn = Long.MAX_VALUE, mx = Long.MIN_VALUE;

                        if (i > 0) {
                            long a = f[i - 1][j][0], b = f[i - 1][j][1];
                            // 1. mn 是滚动维护的历史最小值。新候选 Math.min(a * x, b * x) 不能改进时保留原值。
                            mn = Math.min(mn, Math.min(a * x, b * x));
                            mx = Math.max(mx, Math.max(a * x, b * x));
                        }

                        if (j > 0) {
                            long a = f[i][j - 1][0], b = f[i][j - 1][1];
                            mn = Math.min(mn, Math.min(a * x, b * x));
                            // 2. mx 是滚动维护的历史最大值。新候选 Math.max(a * x, b * x) 不能改进时保留原值。
                            mx = Math.max(mx, Math.max(a * x, b * x));
                        }

                        f[i][j][0] = mn;
                        f[i][j][1] = mx;
                    }
                }

                long ans = f[m - 1][n - 1][1];
                int mod = (int) 1e9 + 7;
                return ans < 0 ? -1 : (int) (ans % mod);
            }
        }
    }

    /**
     * 解法 2 · DFS、记忆化
     * 1. 152. 乘积最大子数组，我的题解。 2. 64. 最小路径和，我的题解。 思路和 152 题是一样的，除了计算最大路径乘积，还要计算最小路径乘积（因为负负得正）。 定义 $dfs(i,j)$ 表示从左上角 $(0,0)$ 到 $(i,j)$ 的最小路径乘积以及最大路径乘积（$dfs$ 返回两个数）。 设 $x = grid[i][j]$。分类讨论如何到达 $(i,j)$： - 如果是从上边过来，那么必须先到达 $(i-1,j)$，我们需要知道从 $(0,0)$ 到 $(i-1,j)$ 的最小路径乘积 $mn$ 以及最大路径乘积 $mx$，这可以从 $dfs(i-1,j)$ 获取到。从左上角 $(0,0)$ 到 $(i,j)$ 的最小路径乘积为 $min(mn· x, mx· x)$，从左上角 $(0,0)$ 到 $(i,j)$ 的最大路径乘积为 $max(mn· x, mx· x)$。理由同 152 题。
     * 二维状态表各格只处理常数个转移。状态空间 n×m 时，时间与辅助空间 O(nm)，正方形状态表取 m=n。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/207/c/1594.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxProductPath(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                long[][][] memo = new long[m][n][2];
                for (long[][] row : memo) {
                    for (long[] p : row) {
                        p[0] = p[1] = Long.MIN_VALUE;
                    }
                }

                long ans = dfs(m - 1, n - 1, grid, memo)[1];
                return ans < 0 ? -1 : (int) (ans % 1_000_000_007);
            }

            private long[] dfs(int i, int j, int[][] grid, long[][][] memo) {
                long x = grid[i][j];
                if (i == 0 && j == 0) {
                    return new long[]{x, x};
                }

                long[] p = memo[i][j];
                if (p[0] != Long.MIN_VALUE) { // 之前计算过
                    return p;
                }

                long resMin = Long.MAX_VALUE;
                long resMax = Long.MIN_VALUE;
                if (i > 0) {
                    long[] res = dfs(i - 1, j, grid, memo);
                    // 1. 样例 1 中，观察本行执行后 mn 的变化（节选）  -6 → 2 → -1 → 18。
                    long mn = res[0], mx = res[1];
                    resMin = Math.min(mn * x, mx * x);
                    resMax = Math.max(mn * x, mx * x);
                }
                if (j > 0) {
                    long[] res = dfs(i, j - 1, grid, memo);
                    long mn = res[0], mx = res[1];
                    // 2. resMin 是滚动维护的历史最小值。新候选 Math.min(mn * x, mx * x) 不能改进时保留原值。
                    resMin = Math.min(resMin, Math.min(mn * x, mx * x));
                    resMax = Math.max(resMax, Math.max(mn * x, mx * x));
                }

                p[0] = resMin;
                p[1] = resMax; // 记忆化
                return p;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1594, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1594,\"name\":\"maxProductPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]],\"expected\":-1},{\"inputs\":[[[1,-2,1],[1,-2,1],[3,-4,1]]],\"expected\":8},{\"inputs\":[[[1,3],[0,-4]]],\"expected\":0}]}";
}
