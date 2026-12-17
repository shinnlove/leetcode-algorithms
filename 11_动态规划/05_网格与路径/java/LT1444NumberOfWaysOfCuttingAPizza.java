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
 * LeetCode 1444 · 切披萨的方案数 / Number of Ways of Cutting a Pizza · Hard
 * 配套笔记  ../LT_1444_动态规划_切披萨的方案数.md
 * 手算样例 1（参数列表 → 参考结果）  [["A..","AAA","..."],3] → 3
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1887
 * https://leetcode.cn/problems/number-of-ways-of-cutting-a-pizza/
 * 二维前缀和 + 记忆化搜索、记忆化、动态规划、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1444.Number%20of%20Ways%20of%20Cutting%20a%20Pizza/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1444.%20Number%20of%20Ways%20of%20Cutting%20a%20Pizza
 */
public class LT1444NumberOfWaysOfCuttingAPizza {
    public int ways(String[] pizza, int k) {
        return new Method1.Solution().ways(pizza, k);
    }

    public int waysV2(String[] pizza, int k) {
        return new Method2.Solution().ways(pizza, k);
    }

    /**
     * 解法 1 · 二维前缀和 + 记忆化搜索
     * 每次横切或竖切，且切下的部分必须含苹果。 $rows,cols≤ 50$， $k≤ 10$，枚举切法树会重复计算同一剩余矩形与剩余刀数。 二维前缀和在 $O(1)$ 内判断一块是否含苹果。 $dfs(i,j,k)$ 表示左上角为 $(i,j)$ 的剩余披萨再切 $k$ 刀的方案：枚举合法水平/垂直切线，递归右下块。 $k=0$ 时剩余块有苹果则计 $1$。
     * 时间复杂度 O(mnk(m + n))，空间复杂度 O(mnk)。其中 m, n 分别是矩形的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1444.Number%20of%20Ways%20of%20Cutting%20a%20Pizza/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] s;
            private Integer[][][] f;
            private final int mod = (int) 1e9 + 7;

            public int ways(String[] pizza, int k) {
                m = pizza.length;
                n = pizza[0].length();
                s = new int[m + 1][n + 1];
                f = new Integer[m][n][k];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        int x = pizza[i - 1].charAt(j - 1) == 'A' ? 1 : 0;
                        s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + x;
                    }
                }
                return dfs(0, 0, k - 1);
            }

            private int dfs(int i, int j, int k) {
                if (k == 0) {
                    return s[m][n] - s[i][n] - s[m][j] + s[i][j] > 0 ? 1 : 0;
                }
                if (f[i][j][k] != null) {
                    // 1. 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                int ans = 0;
                for (int x = i + 1; x < m; ++x) {
                    if (s[x][n] - s[i][n] - s[x][j] + s[i][j] > 0) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 2 → 0。
                        ans = (ans + dfs(x, j, k - 1)) % mod;
                    }
                }
                for (int y = j + 1; y < n; ++y) {
                    if (s[m][y] - s[i][y] - s[m][j] + s[i][j] > 0) {
                        ans = (ans + dfs(i, y, k - 1)) % mod;
                    }
                }
                return f[i][j][k] = ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、前缀和
     * 时间 O(MNk · (M + N))，空间 O(MNk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1444.%20Number%20of%20Ways%20of%20Cutting%20a%20Pizza
     */
    public static class Method2 {
        public static class Solution {
          public int ways(String[] pizza, int k) {
            final int M = pizza.length;
            final int N = pizza[0].length();
            int[][][] mem = new int[M][N][k];
            int[][] prefix = new int[M + 1][N + 1];

            Arrays.stream(mem).forEach(A -> Arrays.stream(A).forEach(B -> Arrays.fill(B, -1)));

            for (int i = 0; i < M; ++i)
              for (int j = 0; j < N; ++j)
                prefix[i + 1][j + 1] = (pizza[i].charAt(j) == 'A' ? 1 : 0) + prefix[i][j + 1] +
                                       prefix[i + 1][j] - prefix[i][j];

            return ways(0, 0, k - 1, M, N, prefix, mem);
          }

          private static final int MOD = 1_000_000_007;

          // Returns the number of ways to cut pizza[m..M)[n..N) with k cuts.
          private int ways(int m, int n, int k, int M, int N, int[][] prefix, int[][][] mem) {
            if (k == 0)
              return hasApple(prefix, m, M, n, N) ? 1 : 0;
            if (mem[m][n][k] != -1)
              // 需要交出的状态是 mem[m][n][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[m][n][k];

            mem[m][n][k] = 0;

            for (int i = m + 1; i < M; ++i) // Cut horizontally.
              if (hasApple(prefix, m, i, n, N) && hasApple(prefix, i, M, n, N)) {
                mem[m][n][k] += ways(i, n, k - 1, M, N, prefix, mem);
                mem[m][n][k] %= MOD;
              }

            for (int j = n + 1; j < N; ++j) // Cut vertically.
              if (hasApple(prefix, m, M, n, j) && hasApple(prefix, m, M, j, N)) {
                mem[m][n][k] += ways(m, j, k - 1, M, N, prefix, mem);
                mem[m][n][k] %= MOD;
              }

            return mem[m][n][k];
          }

          // Returns true if pizza[row1..row2)[col1..col2) has apple.
          private boolean hasApple(int[][] prefix, int row1, int row2, int col1, int col2) {
            return (prefix[row2][col2] - prefix[row1][col2] - //
                    prefix[row2][col1] + prefix[row1][col1]) > 0;
          }
        }
    }


    /**
     * 解法 3 · 前后缀、动态规划、递归
     * 推演 dp[i][j][s] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1444_number_of_ways_of_cutting_a_pizza/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S2234")
        public static class Solution {
            private static final int K_MOD = (int) (1e9 + 7);

            public int ways(String[] pizza, int k) {
                if (pizza == null || pizza.length == 0) {
                    return 0;
                }
                int m = pizza.length;
                int n = pizza[0].length();
                int[][] prefix = new int[m + 1][n + 1];

                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        prefix[i + 1][j + 1] =
                                prefix[i][j + 1]
                                        + prefix[i + 1][j]
                                        + (pizza[i].charAt(j) == 'A' ? 1 : 0)
                                        - prefix[i][j];
                    }
                }
                int[][][] dp = new int[m][n][k];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int s = 0; s < k; ++s) {
                            dp[i][j][s] = -1;
                        }
                    }
                }
                return dfs(0, 0, m, n, k - 1, prefix, dp);
            }

            private int dfs(int m, int n, int temp1, int temp2, int k, int[][] prefix, int[][][] dp) {
                if (k == 0) {
                    return hasApple(prefix, m, n, temp1 - 1, temp2 - 1) ? 1 : 0;
                }
                if (dp[m][n][k] != -1) {
                    // 需要交出的状态是 dp[m][n][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[m][n][k];
                }
                int local = 0;
                for (int x = m; x < temp1 - 1; ++x) {
                    local =
                            (local
                                            + (hasApple(prefix, m, n, x, temp2 - 1) ? 1 : 0)
                                                    * dfs(x + 1, n, temp1, temp2, k - 1, prefix, dp))
                                    % K_MOD;
                }
                for (int y = n; y < temp2 - 1; ++y) {
                    local =
                            (local
                                            + (hasApple(prefix, m, n, temp1 - 1, y) ? 1 : 0)
                                                    * dfs(m, y + 1, temp1, temp2, k - 1, prefix, dp))
                                    % K_MOD;
                }
                dp[m][n][k] = local;
                return dp[m][n][k];
            }

            private boolean hasApple(int[][] prefix, int x1, int y1, int x2, int y2) {
                return (prefix[x2 + 1][y2 + 1] - prefix[x1][y2 + 1] - prefix[x2 + 1][y1] + prefix[x1][y1])
                        > 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1444, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1444,\"name\":\"ways\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"A..\",\"AAA\",\"...\"],3],\"expected\":3},{\"inputs\":[[\"A..\",\"AA.\",\"...\"],3],\"expected\":1},{\"inputs\":[[\"A..\",\"A..\",\"...\"],1],\"expected\":1}]}";
}
