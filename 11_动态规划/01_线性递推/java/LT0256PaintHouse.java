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
 * LeetCode 256 · 粉刷房子 / Paint House · Medium
 * 配套笔记  ../LT_0256_动态规划_粉刷房子.md
 * 手算样例 1（参数列表 → 参考结果）  [[[17,2,17],[16,16,5],[14,3,19]]] → 10
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1694
 * https://leetcode.cn/problems/paint-house/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0256.Paint%20House/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-house.md
 */
public class LT0256PaintHouse {
    public int minCost(int[][] costs) {
        return new Method1.Solution().minCost(costs);
    }

    public int minCostV2(int[][] costs) {
        return new Method2.Solution().minCost(costs);
    }

    public int minCostV3(int[][] costs) {
        return new Method3.Solution().minCost(costs);
    }

    /**
     * 解法 1 · 动态规划
     * 相邻房屋颜色不能相同，枚举着色方案过多。第 $i$ 间选某色的最小花费，只依赖上一间另外两色的最小花费。 用三个变量滚动记录刷成三种颜色的累计最小代价，最后取最小者。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 表示房子的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0256.Paint%20House/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCost(int[][] costs) {
                int r = 0, g = 0, b = 0;
                for (int[] cost : costs) {
                    // 样例 1 中，观察本行执行后 _r 的变化（节选）  0 → 17 → 18。
                    int _r = r, _g = g, _b = b;
                    r = Math.min(_g, _b) + cost[0];
                    g = Math.min(_r, _b) + cost[1];
                    b = Math.min(_r, _g) + cost[2];
                }
                return Math.min(r, Math.min(g, b));
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We need to paint each house with one of three colors such that no two adjacent houses have the same color. The most natural way to approach this is to consider each house in order and try all valid color choices. For each house, we pick a color different from the previous house, add its cost, and recurse to the next house. By exploring all possible valid combinations, we can find the minimum total cost. This brute force app…
     * 时间: O(2 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-house.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] costs;
            private int n;

            public int minCost(int[][] costs) {
                this.costs = costs;
                this.n = costs.length;
                return dfs(0, -1);
            }

            private int dfs(int i, int prevColor) {
                if (i == n) {
                    return 0;
                }

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int c = 0; c < 3; c++) {
                    if (c == prevColor) {
                        continue;
                    }
                    // 2. res 是滚动维护的历史最小值。新候选 costs[i][c] + dfs(i + 1, c) 不能改进时保留原值。
                    res = Math.min(res, costs[i][c] + dfs(i + 1, c));
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution recomputes the same subproblems many times. For example, computing the minimum cost to paint houses 2 through n starting with color 0 might be calculated multiple times from different paths. We can use memoization to store results for each unique state `(house index, previous color)`. When we encounter the same state again, we simply return the cached result instead of recomputing it.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-house.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;
            private int[][] costs;

            public int minCost(int[][] costs) {
                int n = costs.length;
                this.costs = costs;
                this.dp = new int[n][4];

                for (int i = 0; i < n; i++) {
                    Arrays.fill(dp[i], -1);
                }

                return dfs(0, -1);
            }

            private int dfs(int i, int prevColor) {
                if (i == costs.length) {
                    return 0;
                }
                if (dp[i][prevColor + 1] != -1) {
                    // 1. 需要交出的状态是 dp[i][prevColor + 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i][prevColor + 1];
                }

                // 2. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int c = 0; c < 3; c++) {
                    if (c == prevColor) continue;
                    // 3. res 是滚动维护的历史最小值。新候选 costs[i][c] + dfs(i + 1, c) 不能改进时保留原值。
                    res = Math.min(res, costs[i][c] + dfs(i + 1, c));
                }

                return dp[i][prevColor + 1] = res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(256, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":256,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[17,2,17],[16,16,5],[14,3,19]]],\"expected\":10},{\"inputs\":[[[7,6,2]]],\"expected\":2}]}";
}
