package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2483 · 商店的最少代价 / Minimum Penalty for a Shop · Medium
 * 配套笔记  ../LT_2483_前后缀与差分_商店的最少代价.md
 * 手算样例 1（参数列表 → 参考结果）  ["YYNY"] → 2
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #999
 * https://leetcode.cn/problems/minimum-penalty-for-a-shop/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2483.Minimum%20Penalty%20for%20a%20Shop/README.md
 */
public class LT2483MinimumPenaltyForAShop {
    public int bestClosingTime(String customers) {
        return new Method1.Solution().bestClosingTime(customers);
    }

    /**
     * 解法 1 · 枚举
     * 第 $j$ 小时关门的罚分为：此前每个 `N` 一次、此后每个 `Y` 一次。 $n ≤ 10^5$，从「零点即关」的罚分（全部 `Y`）出发，每向后推一小时：该小时是 `N` 则开门罚 $+1$，是 `Y` 则少一次关门罚。取罚分最小的最早 $j$。 如果商店在第 $0$ 小时关门，那么代价为 $customers$ 中字符 `'Y'` 的数量，我们初始化答案变量 $ans$ 为 $0$，代价变量 $cost$ 为 $customers$ 中字符 `'Y'` 的数量。 接下来，我们枚举商店在第 $j$ 小时关门（ $1 ≤ j ≤ n$）。如果 $customers[j - 1]$ 为 `'N'`，说明在开门期间没有顾客到达，代价增加 $1$；否则说明在关门期间有顾客到达，代价减少 $1$。如果当前代价 $cost$ 小于最小代价 $mn$，我们将答案变量 $ans$ 更新为 $j$，并将最小代价 $mn$ 更新为当前代价 $cost$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 customers 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2483.Minimum%20Penalty%20for%20a%20Shop/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int bestClosingTime(String customers) {
                // 第 j 小时关门的罚分为：此前每个 N 一次、此后每个 Y 一次。 n \le 10^5，从「零点即关」的罚分（全部 Y）出发，每向后推一小时：该小时是 N 则开门罚 +1，是 Y 则少一次关门罚。取罚分最小的最早 j。
                int n = customers.length();
                int ans = 0, cost = 0;
                for (int i = 0; i < n; i++) {
                    if (customers.charAt(i) == 'Y') {
                        // 1. 样例 1 中，观察本行执行后 cost 的变化（节选）  1 → 2 → 3。
                        cost++;
                    }
                }
                int mn = cost;
                for (int j = 1; j <= n; j++) {
                    cost += customers.charAt(j - 1) == 'N' ? 1 : -1;
                    // 2. 边界自测  令 cost 恰好等于 mn，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (cost < mn) {
                        ans = j;
                        mn = cost;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · Prefix & 后缀
     * Instead of recounting 'N' and 'Y' characters for each closing hour, we precompute prefix counts of 'N' and suffix counts of 'Y'. The prefix array tells us how many 'N' characters appear before each position, and the suffix array tells us how many 'Y' characters appear from each position onward. The penalty at any closing hour is simply the sum of these two precomputed values.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-penalty-for-a-shop.md
     */
    public static class Method2 {
        public static class Solution {
            public int bestClosingTime(String customers) {
                int n = customers.length();
                int cnt = 0;

                int[] prefixN = new int[n + 1];
                for (int i = 0; i < n; i++) {
                    prefixN[i] = cnt;
                    if (customers.charAt(i) == 'N') {
                        cnt++;
                    }
                }
                prefixN[n] = cnt;

                int[] suffixY = new int[n + 1];
                for (int i = n - 1; i >= 0; i--) {
                    suffixY[i] = suffixY[i + 1];
                    if (customers.charAt(i) == 'Y') {
                        // 1. suffixY 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        suffixY[i]++;
                    }
                }

                int res = n, minPenalty = n;
                for (int i = 0; i <= n; i++) {
                    // 2. 样例 1 中，观察本行执行后 penalty 的变化（节选）  3 → 2 → 1 → 2。
                    int penalty = prefixN[i] + suffixY[i];
                    if (penalty < minPenalty) {
                        minPenalty = penalty;
                        res = i;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2483, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2483,\"name\":\"bestClosingTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"YYNY\"],\"expected\":2},{\"inputs\":[\"NNNNN\"],\"expected\":0},{\"inputs\":[\"YYYY\"],\"expected\":4}]}";
}
