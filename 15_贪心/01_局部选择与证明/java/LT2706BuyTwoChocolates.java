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
 * LeetCode 2706 · 购买两块巧克力 / Buy Two Chocolates · Easy
 * 配套笔记  ../LT_2706_贪心_购买两块巧克力.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2],3] → 0
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1831
 * https://leetcode.cn/problems/buy-two-chocolates/
 * 排序、一次遍历、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buy-two-chocolates.md
 */
public class LT2706BuyTwoChocolates {
    public int buyChoco(int[] prices, int money) {
        return new Method1.Solution().buyChoco(prices, money);
    }

    public int buyChocoV2(int[] prices, int money) {
        return new Method2.Solution().buyChoco(prices, money);
    }

    public int buyChocoV3(int[] prices, int money) {
        return new Method3.Solution().buyChoco(prices, money);
    }

    /**
     * 解法 1 · 排序
     * 必须恰好买两块且花费不超过 $money$，并最大化剩余。枚举所有无序对在 $n≤ 50$ 下可通过，但答案只取决于最便宜的两块。 将价格排序后取前两项之和 $cost$，若 $cost>money$ 则无法购买，否则剩余为 $money-cost$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 prices 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int buyChoco(int[] prices, int money) {
                // 直接重排 prices 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(prices);
                int cost = prices[0] + prices[1];
                return money < cost ? money : money - cost;
            }
        }
    }

    /**
     * 解法 2 · 一次遍历
     * 排序付出 $O(n log n)$，而我们只需要两个最小值。一次扫描维护当前最小与次小，即可在线性时间内得到同样的 $cost$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 prices 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int buyChoco(int[] prices, int money) {
                int a = 1000, b = 1000;
                for (int x : prices) {
                    // 边界自测  令 x 恰好等于 a，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x < a) {
                        b = a;
                        a = x;
                    } else if (x < b) {
                        b = x;
                    }
                }
                int cost = a + b;
                return money < cost ? money : money - cost;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We want to buy two chocolates and maximize the leftover money, which means we should minimize the total cost of the two chocolates. The brute force approach tries every possible pair of chocolates and keeps track of the maximum leftover (or equivalently, the pair with minimum total cost that we can afford).
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buy-two-chocolates.md
     */
    public static class Method3 {
        public static class Solution {
            public int buyChoco(int[] prices, int money) {
                int res = -1;
                for (int i = 0; i < prices.length; i++) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < prices.length; j++) {
                        if (prices[i] + prices[j] <= money) {
                            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            res = Math.max(res, money - prices[i] - prices[j]);
                        }
                    }
                }
                return res == -1 ? money : res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2706, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2706,\"name\":\"buyChoco\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2],3],\"expected\":0},{\"inputs\":[[3,2,3],3],\"expected\":3}]}";
}
