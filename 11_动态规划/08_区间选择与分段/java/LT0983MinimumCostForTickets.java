package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 983 · 最低票价 / Minimum Cost For Tickets · Medium
 * 配套笔记  ../LT_0983_动态规划_最低票价.md
 * 按日期选择一日七日三十日票。
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,6,7,8,20],[2,7,15]] → 11
 * 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
 * 11_动态规划 / 08_区间选择与分段 · 全局 #346
 * https://leetcode.cn/problems/minimum-cost-for-tickets/
 * 记忆化搜索 + 二分查找、动态规划、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0983.Minimum%20Cost%20For%20Tickets/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-for-tickets.md
 */
public class LT0983MinimumCostForTickets {
    public int mincostTickets(int[] days, int[] costs) {
        return new Method1.Solution().mincostTickets(days, costs);
    }

    public int mincostTicketsV2(int[] days, int[] costs) {
        return new Method2.Solution().mincostTickets(days, costs);
    }

    public int mincostTicketsV3(int[] days, int[] costs) {
        return new Method3.Solution().mincostTickets(days, costs);
    }

    /**
     * 解法 1 · 记忆化搜索 + 二分查找
     * 出行日必须被 $1/7/30$ 日票覆盖，求最少花费。在第 $i$ 次出行买哪种票，下一次未覆盖的出行可用二分定位。 $dfs(i)$ 对三种票取最小，出行次数 $≤ 365$，记忆化即可。 我们定义一个函数 $dfs(i)$，表示从第 $i$ 次出行开始到最后一次出行结束所需的最小花费。那么答案为 $dfs(0)$。 函数 $dfs(i)$ 的执行过程如下： - 如果 $i ≥ n$，表示所有出行已经结束，返回 $0$； - 否则，我们需要考虑三种购买方式，分别是购买 $1$ 天通行证、购买 $7$ 天通行证和购买 $30$ 天通行证。我们分别计算这三种购买方式的花费，并且利用二分查找，找到下一次出行的下标 $j$，然后递归调用 $dfs(j)$，最后返回这三种购买方式的最小花费。 为了避免重复计算，我们使用记忆化搜索，将已经计算过的结果保存起来。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示出行的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0983.Minimum%20Cost%20For%20Tickets/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int[] valid = {1, 7, 30};
            private int[] days;
            private int[] costs;
            private Integer[] f;
            private int n;

            public int mincostTickets(int[] days, int[] costs) {
                // 出行日必须被 1/7/30 日票覆盖，求最少花费。在第 i 次出行买哪种票，下一次未覆盖的出行可用二分定位。 dfs(i) 对三种票取最小，出行次数 \le 365，记忆化即可。
                n = days.length;
                f = new Integer[n];
                this.days = days;
                this.costs = costs;
                return dfs(0);
            }

            private int dfs(int i) {
                if (i >= n) {
                    return 0;
                }
                if (f[i] != null) {
                    // 1. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i];
                }
                f[i] = Integer.MAX_VALUE;
                for (int k = 0; k < 3; ++k) {
                    int j = Arrays.binarySearch(days, days[i] + valid[k]);
                    j = j < 0 ? -j - 1 : j;
                    // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.min(f[i], dfs(j) + costs[k]);
                }
                return f[i];
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 按出行下标搜索需要二分。也可按日历日递推： $f[i]$ 为到第 $i$ 天的最少花费，非出行日等于 $f[i-1]$，出行日则在三种票的起点取 $min$。日期上界为 $365$。 我们不妨记 $days$ 数组中的最后一天为 $m$，那么我们可以定义一个长度为 $m + 1$ 的数组 $f$，其中 $f[i]$ 表示从第 $1$ 天到第 $i$ 天的最小花费。 我们可以按照 $days$ 数组中的日期递增的顺序，从第 $1$ 天开始，依次计算 $f[i]$ 的值。如果第 $i$ 天是出行的日期，那么我们可以考虑三种购买方式，分别是购买 $1$ 天通行证、购买 $7$ 天通行证和购买 $30$ 天通行证。我们分别计算这三种购买方式的花费，并且取这三种购买方式的最小花费作为 $f[i]$ 的值。如果第 $i$ 天不是出行的日期，那么 $f[i] = f[i - 1]$。 最终答案为 $f[m]$。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 表示出行的最后一天。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0983.Minimum%20Cost%20For%20Tickets/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int mincostTickets(int[] days, int[] costs) {
                // 按出行下标搜索需要二分。也可按日历日递推： f[i] 为到第 i 天的最少花费，非出行日等于 f[i-1]，出行日则在三种票的起点取 \min。日期上界为 365。
                int m = days[days.length - 1];
                int[] f = new int[m + 1];
                final int[] valid = {1, 7, 30};
                for (int i = 1, j = 0; i <= m; ++i) {
                    if (i == days[j]) {
                        f[i] = Integer.MAX_VALUE;
                        for (int k = 0; k < 3; ++k) {
                            int c = costs[k], v = valid[k];
                            // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.min(f[i], f[Math.max(0, i - v)] + c);
                        }
                        ++j;
                    } else {
                        f[i] = f[i - 1];
                    }
                }
                // 2. 需要交出的状态是 f[m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * We need to cover all travel days with the minimum cost using 1-day, 7-day, or 30-day passes. At each travel day, we have three choices: buy a 1-day pass (covers today), buy a 7-day pass (covers 7 days starting today), or buy a 30-day pass (covers 30 days starting today). We try all possibilities recursively and pick the minimum cost.
     * 时间: O(3 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-for-tickets.md
     */
    public static class Method3 {
        public static class Solution {
            public int mincostTickets(int[] days, int[] costs) {
                return dfs(0, days.length, days, costs);
            }

            private int dfs(int i, int n, int[] days, int[] costs) {
                if (i == n) return 0;

                // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  2 → 4 → 2 → 6。
                int res = costs[0] + dfs(i + 1, n, days, costs);
                int j = i;
                while (j < n && days[j] < days[i] + 7) {
                    j++;
                }
                // 2. res 是滚动维护的历史最小值。新候选 costs[1] + dfs(j, n, days, costs) 不能改进时保留原值。
                res = Math.min(res, costs[1] + dfs(j, n, days, costs));

                j = i;
                while (j < n && days[j] < days[i] + 30) {
                    j++;
                }
                // 3. res 是滚动维护的历史最小值。新候选 costs[2] + dfs(j, n, days, costs) 不能改进时保留原值。
                res = Math.min(res, costs[2] + dfs(j, n, days, costs));

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(983, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":983,\"name\":\"mincostTickets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,6,7,8,20],[2,7,15]],\"expected\":11},{\"inputs\":[[1,2,3,4,5,6,7,8,9,10,30,31],[2,7,15]],\"expected\":17}]}";
}
