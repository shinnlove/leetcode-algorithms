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
 * LeetCode 2435 · 矩阵中和能被 K 整除的路径 / Paths in Matrix Whose Sum Is Divisible by K · Hard
 * 配套笔记  ../LT_2435_动态规划_矩阵中和能被_K_整除的路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[5,2,4],[3,0,5],[0,7,2]],3] → 2
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1603
 * https://leetcode.cn/problems/paths-in-matrix-whose-sum-is-divisible-by-k/
 * 动态规划、自顶向下、自底向上
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2435.Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
 */
public class LT2435PathsInMatrixWhoseSumIsDivisibleByK {
    public int numberOfPaths(int[][] grid, int K) {
        return new Method1.Solution().numberOfPaths(grid, K);
    }

    public int numberOfPathsV2(int[][] grid, int k) {
        return new Method2.Solution().numberOfPaths(grid, k);
    }

    public int numberOfPathsV3(int[][] grid, int k) {
        return new Method3.Solution().numberOfPaths(grid, k);
    }

    /**
     * 解法 1 · 动态规划
     * 只能向右或向下，路径数与格子乘积同阶， $m n ≤ 5× 10^4$、 $k ≤ 50$。需要的是路径和模 $k$ 为 $0$ 的条数，故把余数纳入状态。 令 $f[i][j][r]$ 为走到 $(i,j)$ 且和模 $K$ 为 $r$ 的方案，由上方或左方余数 $r-grid[i][j]$ 转移。起点单独置 $1$。
     * 时间复杂度 O(mn × K)，空间复杂度 O(mn × K)。其中 m 和 n 分别是矩阵 grid 的行数和列数，而 K 是题目中的整数 k。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2435.Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfPaths(int[][] grid, int K) {
                final int mod = (int) 1e9 + 7;
                int m = grid.length, n = grid[0].length;
                int[][][] f = new int[m][n][K];
                f[0][0][grid[0][0] % K] = 1;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k = 0; k < K; ++k) {
                            // 1. 样例 1 中，观察本行执行后 k0 的变化（节选）  1 → 2 → 0 → 1。
                            int k0 = ((k - grid[i][j] % K) + K) % K;
                            if (i > 0) {
                                f[i][j][k] = (f[i][j][k] + f[i - 1][j][k0]) % mod;
                            }
                            if (j > 0) {
                                f[i][j][k] = (f[i][j][k] + f[i][j - 1][k0]) % mod;
                            }
                        }
                    }
                }
                // 2. 需要交出的状态是 f[m - 1][n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m - 1][n - 1][0];
            }
        }
    }

    /**
     * 解法 2 · 自顶向下
     * 时间 O(mnk)，空间 O(mnk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfPaths(int[][] grid, int k) {
            final int MOD = 1_000_000_007;
            final int m = grid.length;
            final int n = grid[0].length;
            // dp[i][j][sum] : = the number of paths to(i, j), where the sum / k == sum
            int[][][] dp = new int[m][n][k];
            dp[0][0][grid[0][0] % k] = 1;

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                for (int sum = 0; sum < k; ++sum) {
                  final int newSum = (sum + grid[i][j]) % k;
                  if (i > 0)
                    dp[i][j][newSum] += dp[i - 1][j][sum];
                  if (j > 0)
                    dp[i][j][newSum] += dp[i][j - 1][sum];
                  dp[i][j][newSum] %= MOD;
                }

            // 需要交出的状态是 dp[m - 1][n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[m - 1][n - 1][0];
          }
        }
    }

    /**
     * 解法 3 · 自底向上
     * 时间 O(mnk)，空间 O(mnk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
     */
    public static class Method3 {
        public static class Solution {
          public int numberOfPaths(int[][] grid, int k) {
            Integer[][][] mem = new Integer[grid.length][grid[0].length][k];
            return numberOfPaths(grid, 0, 0, 0, k, mem);
          }

          private static final int MOD = 1_000_000_007;

          // Returns the number of paths to (i, j), where the sum / k == `sum`.
          private int numberOfPaths(int[][] grid, int i, int j, int sum, int k, Integer[][][] mem) {
            if (i == grid.length || j == grid[0].length)
              return 0;
            if (i == grid.length - 1 && j == grid[0].length - 1)
              return (sum + grid[i][j]) % k == 0 ? 1 : 0;
            if (mem[i][j][sum] != null)
              // 需要交出的状态是 mem[i][j][sum]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[i][j][sum];
            final int newSum = (sum + grid[i][j]) % k;
            return mem[i][j][sum] = (numberOfPaths(grid, i + 1, j, newSum, k, mem) +
                                     numberOfPaths(grid, i, j + 1, newSum, k, mem)) %
                                    MOD;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2435, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2435,\"name\":\"numberOfPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[5,2,4],[3,0,5],[0,7,2]],3],\"expected\":2},{\"inputs\":[[[0,0]],5],\"expected\":1},{\"inputs\":[[[7,3,4,9],[2,3,6,2],[2,3,7,0]],1],\"expected\":10}]}";
}
