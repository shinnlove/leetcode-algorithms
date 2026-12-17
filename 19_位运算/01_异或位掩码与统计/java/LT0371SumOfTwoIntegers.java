package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 371 · 两整数之和 / Sum of Two Integers · Medium
 * 配套笔记  ../LT_0371_位运算_两整数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [1,2] → 3
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #512
 * https://leetcode.cn/problems/sum-of-two-integers/
 * 位运算、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0371.Sum%20of%20Two%20Integers/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
 */
public class LT0371SumOfTwoIntegers {
    public int getSum(int a, int b) {
        return new Method1.Solution().getSum(a, b);
    }

    public int getSumV2(int a, int b) {
        return new Method2.Solution().getSum(a, b);
    }

    /**
     * 解法 1 · 位运算
     * 不用加减号求两整数之和。按位：无进位和为异或，进位为与再左移。重复直到进位为零。 Python 整数无限长，先与 `0xFFFFFFFF` 截到 $32$ 位；循环中同样掩码。结果若符号位为 $1$ 则按补码还原为负。 两数字的二进制形式 a,b ，求和 s = a + b ，a(i)、b(i) 分别表示 a、b 的第 i 个二进制位。一共有 4 种情况： | a(i) | b(i) | 不进位的和 | 进位 | | ---- | ---- | ---------- | ---- | | 0 | 0 | 0 | 0 | | 0 | 1 | 1 | 0 | | 1 | 0 | 1 | 0 | | 1 | 1 | 0 | 1 | 观察可以发现，“不进位的和”与“异或运算”有相同规律，而进位则与“与”运算规律相同，并且需要左移一位。
     * 时间复杂度 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0371.Sum%20of%20Two%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getSum(int a, int b) {
                // 不用加减号求两整数之和。按位：无进位和为异或，进位为与再左移。重复直到进位为零。 Python 整数无限长，先与 0xFFFFFFFF 截到 32 位；循环中同样掩码。结果若符号位为 1 则按补码还原为负。
                return b == 0 ? a : getSum(a ^ b, (a & b) << 1);
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The goal is to compute the sum of two integers. In the brute force approach, we rely directly on the language’s built-in arithmetic addition operator. This is the most straightforward and intuitive solution because: - Addition is a fundamental operation supported natively by all programming languages - The language runtime already handles all edge cases such as: - negative numbers - carry propagation - integer representatio…
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
     */
    public static class Method2 {
        public static class Solution {
            public int getSum(int a, int b) {
                return a + b;
            }
        }
    }


    /**
     * 解法 3 · 记忆化
     * 逐轮进位至多传播 W 位，O(W) 时间、O(1) 空间。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0371_sum_of_two_integers/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int getSum(int a, int b) {
                int ans = 0;
                int memo = 0;
                int exp = 0;
                int count = 0;
                // 1. 边界自测  令 count 恰好等于 32，不会进入循环体。若改变比较符号，最小反例是什么？
                while (count < 32) {
                    int val1 = a & 1;
                    // 2. 样例 1 中，观察本行执行后 val2 的变化（节选）  0 → 1 → 0 → 0。
                    int val2 = b & 1;
                    int val = sum(val1, val2, memo);
                    memo = val >> 1;
                    val = val & 1;
                    a = a >> 1;
                    b = b >> 1;
                    ans = ans | (val << exp);
                    exp = plusOne(exp);
                    count = plusOne(count);
                }
                return ans;
            }

            private int sum(int val1, int val2, int val3) {
                int count = 0;
                if (val1 == 1) {
                    count = plusOne(count);
                }
                if (val2 == 1) {
                    count = plusOne(count);
                }
                if (val3 == 1) {
                    count = plusOne(count);
                }
                return count;
            }

            private int plusOne(int val) {
                return (-(~val));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(371, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":371,\"name\":\"getSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,2],\"expected\":3},{\"inputs\":[2,3],\"expected\":5}]}";
}
