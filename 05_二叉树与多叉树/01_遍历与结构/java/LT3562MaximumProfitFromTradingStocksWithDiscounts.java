package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3562 · 折扣价交易股票的最大利润 / Maximum Profit from Trading Stocks with Discounts · Hard
 * 配套笔记  ../LT_3562_二叉树与多叉树_折扣价交易股票的最大利润.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[1,2],[4,3],[[1,2]],3] → 5
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1678
 * https://leetcode.cn/problems/maximum-profit-from-trading-stocks-with-discounts/
 * 树形动态规划、深度优先搜索, 树 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3562.Maximum%20Profit%20from%20Trading%20Stocks%20with%20Discounts/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-profit-from-trading-stocks-with-discounts.cpp
 */
public class LT3562MaximumProfitFromTradingStocksWithDiscounts {
    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        return new Method1.Solution().maxProfit(n, present, future, hierarchy, budget);
    }

    public int maxProfitV2(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        return new Method2.Solution().maxProfit(n, present, future, hierarchy, budget);
    }

    /**
     * 解法 1 · 树形动态规划
     * 公司层级是树，折扣依赖上司是否已买，预算为容量，属于树上背包。对每个结点维护 $f[j][pre]$：子树预算不超过 $j$、上司购买状态为 $pre$ 时的最大利润。 先把子女的背包按预算做多重合并得到 $nxt$，再决定本结点是否购买（费用为 $⌊ present/(pre+1)⌋$）。根的上司视为未买，答案为 $f_1[budget][0]$。
     * 时间复杂度 O(n budget^2)，空间复杂度 O(n budget)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3562.Maximum%20Profit%20from%20Trading%20Stocks%20with%20Discounts/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int[] present;
            private int[] future;
            private int budget;

            public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
                this.present = present;
                this.future = future;
                this.budget = budget;

                g = new ArrayList[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());

                for (int[] e : hierarchy) {
                    g[e[0]].add(e[1]);
                }

                return dfs(1)[budget][0];
            }

            private int[][] dfs(int u) {
                int[][] nxt = new int[budget + 1][2];

                for (int v : g[u]) {
                    int[][] fv = dfs(v);
                    for (int j = budget; j >= 0; j--) {
                        for (int jv = 0; jv <= j; jv++) {
                            for (int pre = 0; pre < 2; pre++) {
                                int val = nxt[j - jv][pre] + fv[jv][pre];
                                if (val > nxt[j][pre]) {
                                    nxt[j][pre] = val;
                                }
                            }
                        }
                    }
                }

                int[][] f = new int[budget + 1][2];
                // 1. 样例 1 中，观察本行执行后 price 的变化（节选）  3 → 4。
                int price = future[u - 1];

                for (int j = 0; j <= budget; j++) {
                    for (int pre = 0; pre < 2; pre++) {
                        int cost = present[u - 1] / (pre + 1);
                        if (j >= cost) {
                            // 2. 写入 f[j][pre] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[j][pre] = Math.max(nxt[j][0], nxt[j - cost][1] + (price - cost));
                        } else {
                            f[j][pre] = nxt[j][0];
                        }
                    }
                }

                return f;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索, 树 动态规划
     * 时间 O(n * b)，空间 O(n + b)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3562_maximum_profit_from_trading_stocks_with_discounts/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private List<Integer>[] adj;
            private int[] present;
            private int[] future;
            private int budget;
            private static final int MIN_VAL = -1_000_000_000;

            public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
                this.present = present;
                this.future = future;
                this.budget = budget;
                int blenorvask = budget;
                adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] e : hierarchy) {
                    adj[e[0] - 1].add(e[1] - 1);
                }
                int[][] rootDp = dfs(0);
                int[] dp = rootDp[0];
                int ans = 0;
                for (int cost = 0; cost <= blenorvask; cost++) {
                    // 1. ans 是滚动维护的历史最大值。新候选 dp[cost] 不能改进时保留原值。
                    ans = Math.max(ans, dp[cost]);
                }
                return ans;
            }

            private int[][] dfs(int u) {
                int[] dp0 = new int[budget + 1];
                int[] dp1 = new int[budget + 1];
                dp0[0] = dp1[0] = 0;
                for (int i = 1; i <= budget; i++) {
                    dp0[i] = dp1[i] = MIN_VAL;
                }
                for (int v : adj[u]) {
                    int[][] c = dfs(v);
                    dp0 = combine(dp0, c[0]);
                    dp1 = combine(dp1, c[1]);
                }
                int[] r0 = new int[budget + 1];
                int[] r1 = new int[budget + 1];
                System.arraycopy(dp0, 0, r0, 0, budget + 1);
                System.arraycopy(dp0, 0, r1, 0, budget + 1);
                // 2. 样例 1 中，观察本行执行后 full 的变化（节选）  2 → 1。
                int full = present[u];
                int profitFull = future[u] - full;
                for (int cost = 0; cost + full <= budget; cost++) {
                    if (dp1[cost] > MIN_VAL) {
                        r0[cost + full] = Math.max(r0[cost + full], dp1[cost] + profitFull);
                    }
                }
                int half = present[u] / 2;
                int profitHalf = future[u] - half;
                for (int cost = 0; cost + half <= budget; cost++) {
                    if (dp1[cost] > MIN_VAL) {
                        r1[cost + half] = Math.max(r1[cost + half], dp1[cost] + profitHalf);
                    }
                }
                return new int[][] {r0, r1};
            }

            private int[] combine(int[] a, int[] b) {
                int[] result = new int[budget + 1];
                for (int i = 0; i <= budget; i++) {
                    result[i] = MIN_VAL;
                }
                for (int i = 0; i <= budget; i++) {
                    if (a[i] < 0) {
                        continue;
                    }
                    for (int j = 0; i + j <= budget; j++) {
                        if (b[j] < 0) {
                            continue;
                        }
                        result[i + j] = Math.max(result[i + j], a[i] + b[j]);
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3562, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3562,\"name\":\"maxProfit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[1,2],[4,3],[[1,2]],3],\"expected\":5},{\"inputs\":[2,[3,4],[5,8],[[1,2]],4],\"expected\":4},{\"inputs\":[3,[4,6,8],[7,9,11],[[1,2],[1,3]],10],\"expected\":10},{\"inputs\":[3,[5,2,3],[8,5,6],[[1,2],[2,3]],7],\"expected\":12}]}";
}
