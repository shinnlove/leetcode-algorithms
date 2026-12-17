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
 * LeetCode 3658 · 奇数和与偶数和的最大公约数 / GCD of Odd and Even Sums · Easy
 * 配套笔记  ../LT_3658_数学与数论_奇数和与偶数和的最大公约数.md
 * 手算样例 1（参数列表 → 参考结果）  [4] → 4
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1851
 * https://leetcode.cn/problems/gcd-of-odd-and-even-sums/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3658.GCD%20of%20Odd%20and%20Even%20Sums/README.md
 */
public class LT3658GcdOfOddAndEvenSums {
    public int gcdOfOddEvenSums(int n) {
        return new Method1.Solution().gcdOfOddEvenSums(n);
    }

    /**
     * 解法 1 · 数学
     * 前 $n$ 个奇数之和为 $n^2$，前 $n$ 个偶数之和为 $n(n+1)$。二者的公约数至少含因子 $n$。 $n$ 与 $n+1$ 互质，故 $\gcd(n^2,n(n+1))=n$。无需枚举或调用通用 $\gcd$。 直接返回 $n$。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3658.GCD%20of%20Odd%20and%20Even%20Sums/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int gcdOfOddEvenSums(int n) {
                return n;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3658.java
     */
    public static class Method2 {
        public static class Solution {
        public int gcdOfOddEvenSums(int n) {
            long oddSum = 0;
            int odd = 1;
            long evenSum = 0;
            int even = 2;
            for (int i = 0; i < n; i++) {
                // 样例 1 中，观察本行执行后 oddSum 的变化（节选）  1 → 4 → 9 → 16。
                oddSum += odd;
                odd += 2;

                evenSum += even;
                even += 2;
            }
            return gcd(oddSum, evenSum);
        }

        private int gcd(long oddSum, long evenSum) {
            while (evenSum != 0) {
                long tmp = evenSum;
                evenSum = oddSum % evenSum;
                oddSum = tmp;
            }
            return (int) oddSum;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3658, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3658,\"name\":\"gcdOfOddEvenSums\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":4},{\"inputs\":[5],\"expected\":5}]}";
}
