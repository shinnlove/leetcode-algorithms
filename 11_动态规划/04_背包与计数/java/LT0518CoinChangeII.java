package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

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
 * LeetCode 518 · 零钱兑换 II / Coin Change II · Medium
 * 配套笔记  ../LT_0518_动态规划_零钱兑换_II.md
 * 求组合数，硬币在外层避免把顺序当新方案。
 * 手算样例 1（参数列表 → 参考结果）  [5,[1,2,5]] → 4
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #267
 * https://leetcode.cn/problems/coin-change-ii/
 * 动态规划(完全背包)、动态规划优化、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0518.Coin%20Change%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change-ii.md
 */
public class LT0518CoinChangeII {
    public int change(int amount, int[] coins) {
        return new Method1.Solution().change(amount, coins);
    }

    public int changeV2(int amount, int[] coins) {
        return new Method2.Solution().change(amount, coins);
    }

    public int changeV3(int amount, int[] coins) {
        return new Method3.Solution().change(amount, coins);
    }

    /**
     * 解法 1 · 动态规划(完全背包)
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 求凑成 `amount` 的组合数，顺序不同视为同一种。若按排列计数会把同一组合算多次。 这是完全背包的方案数：外层枚举硬币、内层枚举金额，使每种硬币只按一种顺序加入。 $f[i][j]$ 表示用前 $i$ 种硬币凑 $j$ 的方案数，不选第 $i$ 种继承 $f[i-1][j]$，选则加上 $f[i][j-x]$。 $f[0][0]=1$ 作为空组合。 我们定义 $f[i][j]$ 表示使用前 $i$ 种硬币，凑出金额 $j$ 的硬币组合数。初始时 $f[0][0] = 1$，其余位置的值均为 $0$。 我们可以枚举使用的最后一枚硬币的数量 $k$，那么有式子一： $$ f[i][j] = f[i - 1][j] + f[i - 1][j - x] + f[i - 1][j - 2 × x] + … + f[i - 1][j - k × x] $$ 其中 $x$ 表示第 $i$ 种硬币的面值。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为硬币的种类数和总金额。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0518.Coin%20Change%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int change(int amount, int[] coins) {
                // 求凑成 amount 的组合数，顺序不同视为同一种。若按排列计数会把同一组合算多次。 这是完全背包的方案数：外层枚举硬币、内层枚举金额，使每种硬币只按一种顺序加入。 f[i][j] 表示用前 i 种硬币凑 j 的方案数，不选第 i 种继承 f[i-1][j]，选则加上 f[i][j-x]。 f[0][0]=1 作为空组合。
                int m = coins.length, n = amount;
                int[][] f = new int[m + 1][n + 1];
                f[0][0] = 1;
                for (int i = 1; i <= m; ++i) {
                    for (int j = 0; j <= n; ++j) {
                        f[i][j] = f[i - 1][j];
                        if (j >= coins[i - 1]) {
                            f[i][j] += f[i][j - coins[i - 1]];
                        }
                    }
                }
                // 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 动态规划优化
     * 二维表中 $f[i][j]$ 只依赖上一行的 $j$ 与本行的 $j-x$。压缩成一维后，对每枚硬币从 $x$ 扫到 $amount$，正序累加即可复用本硬币已更新的状态。 空间降为 $O(amount)$，转移次数不变。
     * 我们注意到 f[i][j] 只与 f[i - 1][j] 和 f[i][j - x] 有关，因此我们可以将二维数组优化为一维数组，空间复杂度降为 O(n)。时间复杂度仍为 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0518.Coin%20Change%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int change(int amount, int[] coins) {
                // 二维表中 f[i][j] 只依赖上一行的 j 与本行的 j-x。压缩成一维后，对每枚硬币从 x 扫到 amount，正序累加即可复用本硬币已更新的状态。 空间降为 O(amount)，转移次数不变。
                int n = amount;
                int[] f = new int[n + 1];
                f[0] = 1;
                for (int x : coins) {
                    for (int j = x; j <= n; ++j) {
                        f[j] += f[j - x];
                    }
                }
                // 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * This problem asks us to find the number of different ways to make up a given amount using unlimited coins of given denominations. At every step, we make a choice for the current coin: - skip the coin and move to the next one - use the coin and reduce the remaining amount Recursion is a natural fit here because each choice leads to a smaller subproblem. The recursive function represents: “How many ways can we form amount `a`…
     * 时间: O(2 ^ {max(n, \frac{a}{m})}) 空间: O(max(n, \frac{a}{m}))
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public int change(int amount, int[] coins) {
                // 1. 直接重排 coins 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(coins);

                return dfs(coins, 0, amount);
            }

            private int dfs(int[] coins, int i, int a) {
                if (a == 0) {
                    return 1;
                }
                if (i >= coins.length) {
                    return 0;
                }

                int res = 0;
                if (a >= coins[i]) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 0 → 1。
                    res = dfs(coins, i + 1, a);
                    res += dfs(coins, i, a - coins[i]);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(518, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":518,\"name\":\"change\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[1,2,5]],\"expected\":4},{\"inputs\":[3,[2]],\"expected\":0},{\"inputs\":[10,[10]],\"expected\":1},{\"inputs\":[0,[1,2]],\"expected\":1}]}";
}
