package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 1716 · 计算力扣银行的钱 / Calculate Money in Leetcode Bank · Easy
 * 配套笔记  ../LT_1716_数学与数论_计算力扣银行的钱.md
 * 手算样例 1（参数列表 → 参考结果）  [4] → 10
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1080
 * https://leetcode.cn/problems/calculate-money-in-leetcode-bank/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1716.Calculate%20Money%20in%20Leetcode%20Bank/README.md
 */
public class LT1716CalculateMoneyInLeetcodeBank {
    public int totalMoney(int n) {
        return new Method1.Solution().totalMoney(n);
    }

    /**
     * 解法 1 · 数学
     * 第 $k$ 周每天比上一周多存 $1$，完整周与零头都是等差数列。 $n≤ 1000$ 虽可逐日累加，闭式求和更直接。 $k=⌊ n/7⌋$ 个完整周的首周和为 $28$，公差 $7$；余下 $b=n\bmod 7$ 天从 $k+1$ 起连续递增。 两段分别用等差求和公式，相加即总存款。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1716.Calculate%20Money%20in%20Leetcode%20Bank/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int totalMoney(int n) {
                int k = n / 7, b = n % 7;
                int s1 = (28 + 28 + 7 * (k - 1)) * k / 2;
                int s2 = (k + 1 + k + 1 + b - 1) * b / 2;
                return s1 + s2;
            }
        }
    }


    /**
     * 解法 2 · 数学 (优化)
     * We can derive a closed-form formula using the sum of first `k` natural numbers: `SUM(k) = k*(k+1)/2`. Each week's extra contribution above the base week follows a pattern, and the remaining days also follow an arithmetic progression. This eliminates the loop needed for remaining days in the previous approach.
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/calculate-money-in-leetcode-bank.md
     */
    public static class Method2 {
        public static class Solution {
            public int totalMoney(int n) {
                int weeks = n / 7;
                int res = SUM(weeks - 1) * 7 + weeks * SUM(7);
                res += SUM(n % 7) + weeks * (n % 7);
                return res;
            }

            private int SUM(int n) {
                return (n * (n + 1)) / 2;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1716, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1716,\"name\":\"totalMoney\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":10},{\"inputs\":[10],\"expected\":37},{\"inputs\":[20],\"expected\":96}]}";
}
