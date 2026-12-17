package com.shinnlove.springall.algorithm.leetcode.dp_11.stocks;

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
 * LeetCode 3573 · 买卖股票的最佳时机 V / Best Time to Buy and Sell Stock V · Medium
 * 配套笔记  ../LT_3573_动态规划_买卖股票的最佳时机_V.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,7,9,8,2],2] → 14
 * 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
 * 11_动态规划 / 02_状态机与股票 · 全局 #752
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-v/
 * 动态规划、DFS、记忆化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3573.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20V/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/158/b/README.md
 */
public class LT3573BestTimeToBuyAndSellStockV {
    public long maximumProfit(int[] prices, int k) {
        return new Method1.Solution().maximumProfit(prices, k);
    }

    public long maximumProfitV2(int[] prices, int k) {
        return new Method2.Solution().maximumProfit(prices, k);
    }

    /**
     * 解法 1 · 动态规划
     * 与股票系列相同，限制最多 $k$ 笔交易，但每笔可以是普通多头或空头。状态需区分未持仓、持有多头、持有空头。 令 $f[i][j][0/1/2]$ 为前 $i$ 天、至多 $j$ 笔、三种持仓下的最大利润。开仓消耗一笔 $j$，平仓回到空仓。答案为最后一天空仓的 $f[n-1][k][0]$。 我们定义 $f[i][j][k]$ 表示在前 $i$ 天内，最多进行 $j$ 笔交易，且当前状态为 $k$ 时的最大利润。这里的状态 $k$ 有三种可能： - 若 $k = 0$，表示当前没有持有股票。 - 若 $k = 1$，表示当前持有一支股票。 - 若 $k = 2$，表示当前持有一支股票的空头。 初始时，对任意 $j \in [1, k]$，都有 $f[0][j][1] = -prices[0]$ 和 $f[0][j][2] = prices[0]$。这表示在第 0 天买入一支股票或卖出一支股票的空头。
     * 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 为数组 prices 的长度，而 k 为最大交易次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3573.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20V/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumProfit(int[] prices, int k) {
                // 与股票系列相同，限制最多 k 笔交易，但每笔可以是普通多头或空头。状态需区分未持仓、持有多头、持有空头。 令 f[i][j][0/1/2] 为前 i 天、至多 j 笔、三种持仓下的最大利润。开仓消耗一笔 j，平仓回到空仓。答案为最后一天空仓的 f[n-1][k][0]。
                int n = prices.length;
                long[][][] f = new long[n][k + 1][3];
                for (int j = 1; j <= k; ++j) {
                    f[0][j][1] = -prices[0];
                    f[0][j][2] = prices[0];
                }
                for (int i = 1; i < n; ++i) {
                    for (int j = 1; j <= k; ++j) {
                        // 1. 写入 f[i][j][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][0] = Math.max(f[i - 1][j][0],
                            Math.max(f[i - 1][j][1] + prices[i], f[i - 1][j][2] - prices[i]));
                        // 2. 写入 f[i][j][1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][1] = Math.max(f[i - 1][j][1], f[i - 1][j - 1][0] - prices[i]);
                        f[i][j][2] = Math.max(f[i - 1][j][2], f[i - 1][j - 1][0] + prices[i]);
                    }
                }
                // 3. 需要交出的状态是 f[n - 1][k][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n - 1][k][0];
            }
        }
    }

    /**
     * 解法 2 · DFS、记忆化
     * 如果只有普通交易，那么本题就是 188. 买卖股票的最佳时机 IV。 回顾一下，188 题中的状态定义为： - $dfs(i,j,0)$ 表示在 $prices[0]$ 到 $prices[i]$ 中完成至多 $j$ 笔交易，第 $i$ 天结束时未持有股票的最大利润。 - $dfs(i,j,1)$ 表示在 $prices[0]$ 到 $prices[i]$ 中完成至多 $j$ 笔交易，第 $i$ 天结束时持有股票的最大利润。 本题可以做空交易，也就是可以先加再减（普通交易是先减再加）。我们需要额外增加一类状态： - $dfs(i,j,2)$ 表示在 $prices[0]$ 到 $prices[i]$ 中完成至多 $j$ 笔交易，第 $i$ 天结束时处于做空中（空头状态）的最大利润。
     * 交易天数 n，次数上限 k，持仓状态数固定。记忆化时间、空间均 O(nk)，递归栈 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/158/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] prices;
            private long[][][] memo;

            public long maximumProfit(int[] prices, int k) {
                this.prices = prices;
                int n = prices.length;
                memo = new long[n][k + 1][3];
                for (long[][] mat : memo) {
                    for (long[] row : mat) {
                        Arrays.fill(row, Long.MIN_VALUE); // MIN_VALUE 表示还没有计算过
                    }
                }
                return dfs(n - 1, k, 0);
            }

            // 在 [0,i] 中完成至多 j 笔交易，第 i 天【结束时】的状态为 endState 的情况下的最大收益
            // 0=未持有股票，1=持有股票，2=做空中
            private long dfs(int i, int j, int endState) {
                if (j < 0) {
                    return Long.MIN_VALUE / 2; // 除 2 防止溢出
                }
                if (i < 0) {
                    return endState > 0 ? Long.MIN_VALUE / 2 : 0;
                }
                if (memo[i][j][endState] != Long.MIN_VALUE) { // 之前计算过
                    // 1. 需要交出的状态是 memo[i][j][endState]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][j][endState];
                }
                // 2. 样例 1 中，观察本行执行后 p 的变化（节选）  2 → 8 → 9 → 7。
                int p = prices[i];
                if (endState == 0) {
                    // 3. 写入 memo[i][j][endState] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    return memo[i][j][endState] = Math.max(dfs(i - 1, j, 0), Math.max(dfs(i - 1, j, 1) + p, dfs(i - 1, j, 2) - p));
                }
                if (endState == 1) {
                    return memo[i][j][endState] = Math.max(dfs(i - 1, j, 1), dfs(i - 1, j - 1, 0) - p);
                }
                return memo[i][j][endState] = Math.max(dfs(i - 1, j, 2), dfs(i - 1, j - 1, 0) + p);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3573, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3573,\"name\":\"maximumProfit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,7,9,8,2],2],\"expected\":14},{\"inputs\":[[12,16,19,19,8,1,19,13,9],3],\"expected\":36}]}";
}
