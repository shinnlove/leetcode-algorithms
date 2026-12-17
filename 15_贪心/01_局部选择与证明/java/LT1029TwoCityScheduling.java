package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1029 · 两地调度 / Two City Scheduling · Medium
 * 配套笔记  ../LT_1029_贪心_两地调度.md
 * 手算样例 1（参数列表 → 参考结果）  [[[10,20],[30,200],[400,50],[30,20]]] → 110
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #557
 * https://leetcode.cn/problems/two-city-scheduling/
 * 排序 + 贪心、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1029.Two%20City%20Scheduling/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-city-scheduling.md
 */
public class LT1029TwoCityScheduling {
    public int twoCitySchedCost(int[][] costs) {
        return new Method1.Solution().twoCitySchedCost(costs);
    }

    public int twoCitySchedCostV2(int[][] costs) {
        return new Method2.Solution().twoCitySchedCost(costs);
    }

    public int twoCitySchedCostV3(int[][] costs) {
        return new Method3.Solution().twoCitySchedCost(costs);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 从 $2n$ 人中选 $n$ 个去 $A$、其余去 $B$，子集枚举不可行。先让所有人去 $B$，再改派 $n$ 人去 $A$，总费用的变化是 $aCost-bCost$。 减少量越大（差值越小）的人越应该改去 $A$。按 $aCost-bCost$ 升序排序后，前 $n$ 人去 $A$、后 $n$ 人去 $B$，即为最优分配。 排序后对半求和即可。 我们不妨先假设所有人都去 $b$ 市，然后我们要从中选出 $n$ 个人去 $a$ 市，使得总费用最小。如果一个人去 $a$ 市的费用比去 $b$ 市的费用小，我们把这个人从 $b$ 市调到 $a$ 市，这样总费用就会减少。因此，我们可以将所有人按照去 $a$ 市的费用与去 $b$ 市的费用的差值从小到大排序，然后选出前 $n$ 个人去 $a$ 市，剩下的人去 $b$ 市，这样总费用就是最小的。 相似题目： - 2611. 老鼠和奶酪
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 costs 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1029.Two%20City%20Scheduling/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int twoCitySchedCost(int[][] costs) {
                // 从 2n 人中选 n 个去 A、其余去 B，子集枚举不可行。先让所有人去 B，再改派 n 人去 A，总费用的变化是 aCost-bCost。 减少量越大（差值越小）的人越应该改去 A。按 aCost-bCost 升序排序后，前 n 人去 A、后 n 人去 B，即为最优分配。 排序后对半求和即可。
                Arrays.sort(costs, (a, b) -> { return a[0] - a[1] - (b[0] - b[1]); });
                int ans = 0;
                int n = costs.length >> 1;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  50 → 110。
                    ans += costs[i][0] + costs[i + n][1];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We need to send exactly `n` people to city A and `n` people to city B, minimizing total cost. For each person, we have two choices: send them to A or B. We can explore all possible assignments using recursion, tracking how many slots remain for each city.
     * 时间: O(2 ^ N) 空间: O(N) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-city-scheduling.md
     */
    public static class Method2 {
        public static class Solution {
            public int twoCitySchedCost(int[][] costs) {
                int n = costs.length / 2;
                return dfs(costs, 0, n, n);
            }

            private int dfs(int[][] costs, int i, int aCount, int bCount) {
                if (i == costs.length) {
                    return 0;
                }

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                if (aCount > 0) {
                    res = costs[i][0] + dfs(costs, i + 1, aCount - 1, bCount);
                }

                if (bCount > 0) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  20 → 70 → 20 → 80。
                    res = Math.min(res, costs[i][1] + dfs(costs, i + 1, aCount, bCount - 1));
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems because the same state (remaining slots for A and B) can be reached through different paths. We can use memoization to cache results and avoid redundant computation.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-city-scheduling.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int twoCitySchedCost(int[][] costs) {
                int n = costs.length / 2;
                dp = new int[n + 1][n + 1];
                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }
                return dfs(costs, 0, n, n);
            }

            private int dfs(int[][] costs, int i, int aCount, int bCount) {
                if (i == costs.length) {
                    return 0;
                }
                if (dp[aCount][bCount] != -1) {
                    return dp[aCount][bCount];
                }

                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                if (aCount > 0) {
                    res = costs[i][0] + dfs(costs, i + 1, aCount - 1, bCount);
                }
                if (bCount > 0) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  20 → 70 → 80 → 100。
                    res = Math.min(res, costs[i][1] + dfs(costs, i + 1, aCount, bCount - 1));
                }

                dp[aCount][bCount] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1029, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1029,\"name\":\"twoCitySchedCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[10,20],[30,200],[400,50],[30,20]]],\"expected\":110},{\"inputs\":[[[259,770],[448,54],[926,667],[184,139],[840,118],[577,469]]],\"expected\":1859},{\"inputs\":[[[515,563],[451,713],[537,709],[343,819],[855,779],[457,60],[650,359],[631,42]]],\"expected\":3086}]}";
}
