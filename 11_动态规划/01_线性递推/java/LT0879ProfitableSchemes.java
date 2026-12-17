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
 * LeetCode 879 · 盈利计划 / Profitable Schemes · Hard
 * 配套笔记  ../LT_0879_动态规划_盈利计划.md
 * 手算样例 1（参数列表 → 参考结果）  [5,3,[2,2],[2,3]] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1503
 * https://leetcode.cn/problems/profitable-schemes/
 * 记忆化搜索、动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0879.Profitable%20Schemes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/profitable-schemes.md
 */
public class LT0879ProfitableSchemes {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        return new Method1.Solution().profitableSchemes(n, minProfit, group, profit);
    }

    public int profitableSchemesV2(int n, int minProfit, int[] group, int[] profit) {
        return new Method2.Solution().profitableSchemes(n, minProfit, group, profit);
    }

    public int profitableSchemesV3(int n, int minProfit, int[] group, int[] profit) {
        return new Method3.Solution().profitableSchemes(n, minProfit, group, profit);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 每个犯罪可选或不可选，受人数与最低利润约束，方案数取模。犯罪与人数规模有限，状态可记「考虑到第 $i$ 项、已用 $j$ 人、已获利润（封顶到 $minProfit$）」。 记忆化 $dfs(i,j,k)$：不选则前进，人数够则再加选中的一支。利润封顶是为了让达到门槛后的状态合并。边界在物品用尽时看 $k$ 是否已达门槛。
     * 时间复杂度 O(mn minProfit)，空间复杂度 O(mn minProfit)。其中 m 和 n 分别为工作的数量和员工的数量，而 minProfit 为至少产生的利润。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0879.Profitable%20Schemes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][][] f;
            private int m;
            private int n;
            private int minProfit;
            private int[] group;
            private int[] profit;
            private final int mod = (int) 1e9 + 7;

            public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
                m = group.length;
                this.n = n;
                f = new Integer[m][n + 1][minProfit + 1];
                this.minProfit = minProfit;
                this.group = group;
                this.profit = profit;
                return dfs(0, 0, 0);
            }

            private int dfs(int i, int j, int k) {
                if (i >= m) {
                    return k == minProfit ? 1 : 0;
                }
                if (f[i][j][k] != null) {
                    // 1. 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 0。
                int ans = dfs(i + 1, j, k);
                if (j + group[i] <= n) {
                    ans += dfs(i + 1, j + group[i], Math.min(k + profit[i], minProfit));
                }
                ans %= mod;
                return f[i][j][k] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 同一三维状态可按物品下标递推，避免递归。 $f[i][j][k]$ 表示前 $i$ 项、人数 $j$、利润至少 $k$ 的方案数。 不选抄上一件，选则从 $f[i-1][j-x][max(0,k-p)]$ 转移。空方案在利润 $0$ 处为 $1$。答案为 $f[m][n][minProfit]$。
     * 时间复杂度 O(mn minProfit)，空间复杂度 O(mn minProfit)。其中 m 和 n 分别为工作的数量和员工的数量，而 minProfit 为至少产生的利润。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0879.Profitable%20Schemes/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
                final int mod = (int) 1e9 + 7;
                int m = group.length;
                int[][][] f = new int[m + 1][n + 1][minProfit + 1];
                for (int j = 0; j <= n; ++j) {
                    f[0][j][0] = 1;
                }
                for (int i = 1; i <= m; ++i) {
                    for (int j = 0; j <= n; ++j) {
                        for (int k = 0; k <= minProfit; ++k) {
                            f[i][j][k] = f[i - 1][j][k];
                            if (j >= group[i - 1]) {
                                f[i][j][k]
                                    = (f[i][j][k]
                                          + f[i - 1][j - group[i - 1]][Math.max(0, k - profit[i - 1])])
                                    % mod;
                            }
                        }
                    }
                }
                // 需要交出的状态是 f[m][n][minProfit]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n][minProfit];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems because the same state (crime index, remaining members, current profit) can be reached through different paths. By memoizing results, we avoid redundant computation. We also cap profit at `minProfit` since any profit beyond the threshold is equivalent for counting purposes.
     * 时间: O(N * m * n) 空间: O(N * m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/profitable-schemes.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private int[][][] dp;

            public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
                dp = new int[group.length][n + 1][minProfit + 1];
                for (int[][] layer : dp) {
                    for (int[] row : layer) {
                        Arrays.fill(row, -1);
                    }
                }
                return dfs(0, n, 0, group, profit, minProfit);
            }

            private int dfs(int i, int n, int p, int[] group, int[] profit, int minProfit) {
                if (i == group.length) {
                    return p >= minProfit ? 1 : 0;
                }
                if (dp[i][n][p] != -1) {
                    // 1. 需要交出的状态是 dp[i][n][p]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i][n][p];
                }

                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 0。
                int res = dfs(i + 1, n, p, group, profit, minProfit);
                if (n - group[i] >= 0) {
                    int nxtP = Math.min(p + profit[i], minProfit);
                    res = (res + dfs(i + 1, n - group[i], nxtP, group, profit, minProfit)) % MOD;
                }

                dp[i][n][p] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(879, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":879,\"name\":\"profitableSchemes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,3,[2,2],[2,3]],\"expected\":2},{\"inputs\":[10,5,[2,3,5],[6,7,8]],\"expected\":7}]}";
}
