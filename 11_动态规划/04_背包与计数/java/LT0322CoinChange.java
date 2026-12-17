package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 322 · 零钱兑换 / Coin Change · Medium
 * 配套笔记  ../LT_0322_动态规划_零钱兑换.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,5],11] → 3
 * 自测  金额 0 需要 0 枚，无法凑出的金额才返回 −1。[1,3,4] 凑 6 时贪心选 4 会多用一枚。
 * 11_动态规划 / 04_背包与计数 · 全局 #38
 * https://leetcode.cn/problems/coin-change/
 * 动态规划(完全背包)、动态规划优化、在可达金额图中分层 BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change.md
 */
public class LT0322CoinChange {
    public int coinChange(int[] coins, int amount) {
        return new Method1.Solution().coinChange(coins, amount);
    }

    public int coinChangeV2(int[] coins, int amount) {
        return new Method2.Solution().coinChange(coins, amount);
    }

    public int coinChangeV3(int[] coins, int amount) {
        return new Method3.Solution().coinChange(coins, amount);
    }

    /**
     * 解法 1 · 动态规划(完全背包)
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 每种硬币可用任意多次，求凑出 $amount$ 的最少枚数。完全背包：物品为硬币、容量为金额。若 DFS 搜索组合，金额较大时重复子问题多。 定义 $f[i][j]$ 为用前 $i$ 种硬币凑 $j$ 的最少枚数。不选第 $i$ 种则继承 $f[i-1][j]$；若 $j≥ x$ 则可从 $f[i][j-x]$ 再加一枚。 $f[0][0]=0$，其余为无穷，无法凑出返回 $-1$。 我们定义 $f[i][j]$ 表示使用前 $i$ 种硬币，凑出金额 $j$ 的最少硬币数。初始时 $f[0][0] = 0$，其余位置的值均为正无穷。 我们可以枚举使用的最后一枚硬币的数量 $k$，那么有： $$ f[i][j] = min(f[i - 1][j], f[i - 1][j - x] + 1, …, f[i - 1][j - k × x] + k) $$ 其中 $x$ 表示第 $i$ 种硬币的面值。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为硬币的种类数和总金额。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int coinChange(int[] coins, int amount) {
                // 每种硬币可用任意多次，求凑出 amount 的最少枚数。完全背包：物品为硬币、容量为金额。若 DFS 搜索组合，金额较大时重复子问题多。 定义 f[i][j] 为用前 i 种硬币凑 j 的最少枚数。不选第 i 种则继承 f[i-1][j]；若 j\ge x 则可从 f[i][j-x] 再加一枚。 f[0][0]=0，其余为无穷，无法凑出返回 -1。
                final int inf = 1 << 30;
                int m = coins.length;
                int n = amount;
                int[][] f = new int[m + 1][n + 1];
                for (int[] g : f) {
                    Arrays.fill(g, inf);
                }
                f[0][0] = 0;
                for (int i = 1; i <= m; ++i) {
                    for (int j = 0; j <= n; ++j) {
                        f[i][j] = f[i - 1][j];
                        if (j >= coins[i - 1]) {
                            // 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i][j], f[i][j - coins[i - 1]] + 1);
                        }
                    }
                }
                return f[m][n] >= inf ? -1 : f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 动态规划优化
     * 推演 f[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一中 $f[i][j]$ 只读 $f[i-1][j]$ 与 $f[i][j-x]$。压成一维后内层对金额递增，使 $f[j-x]$ 已含本枚硬币。空间降为 $O(amount)$，转移不变。 相似题目： - 279. 完全平方数
     * 我们注意到 f[i][j] 只与 f[i - 1][j] 和 f[i][j - x] 有关，因此我们可以将二维数组优化为一维数组，空间复杂度降为 O(n)。时间复杂度仍为 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int coinChange(int[] coins, int amount) {
                // 方法一中 f[i][j] 只读 f[i-1][j] 与 f[i][j-x]。压成一维后内层对金额递增，使 f[j-x] 已含本枚硬币。空间降为 O(amount)，转移不变。
                final int inf = 1 << 30;
                int n = amount;
                int[] f = new int[n + 1];
                Arrays.fill(f, inf);
                f[0] = 0;
                for (int x : coins) {
                    for (int j = x; j <= n; ++j) {
                        // 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[j] = Math.min(f[j], f[j - x] + 1);
                    }
                }
                return f[n] >= inf ? -1 : f[n];
            }
        }
    }

    /**
     * 解法 3 · 在可达金额图中分层 BFS
     * Think of each amount as a node in a graph. - From a current amount `x`, you can go to `x + coin` for every coin. - Each edge represents using one coin. - We want the minimum number of coins, which means the shortest path from `0` to `amount`. This makes the problem a shortest path in an unweighted graph, so Breadth First Search (BFS) is a natural fit. BFS explores level by level: - Level 1 → amounts reachable using 1 coin -…
     * 时间: O(n * t) 空间: O(t)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change.md
     */
    public static class Method3 {
        public static class Solution {
            public int coinChange(int[] coins, int amount) {
                if (amount == 0) return 0;

                Queue<Integer> q = new LinkedList<>();
                q.add(0);
                boolean[] seen = new boolean[amount + 1];
                seen[0] = true;
                int res = 0;

                while (!q.isEmpty()) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3。
                    res++;
                    int size = q.size();
                    for (int i = 0; i < size; i++) {
                        int cur = q.poll();
                        for (int coin : coins) {
                            if (coin > amount - cur) continue;
                            int nxt = cur + coin;
                            if (nxt == amount) return res;
                            if (seen[nxt]) continue;
                            seen[nxt] = true;
                            q.add(nxt);
                        }
                    }
                }

                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(322, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":322,\"name\":\"coinChange\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,5],11],\"expected\":3},{\"inputs\":[[2],3],\"expected\":-1},{\"inputs\":[[1],0],\"expected\":0},{\"inputs\":[[2],3],\"expected\":-1},{\"inputs\":[[1],0],\"expected\":0}]}";
}
