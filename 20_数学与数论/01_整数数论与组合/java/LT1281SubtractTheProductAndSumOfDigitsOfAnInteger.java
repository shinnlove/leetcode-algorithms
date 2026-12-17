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
 * LeetCode 1281 · 整数的各位积和之差 / Subtract the Product and Sum of Digits of an Integer · Easy
 * 配套笔记  ../LT_1281_数学与数论_整数的各位积和之差.md
 * 手算样例 1（参数列表 → 参考结果）  [234] → 15
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #969
 * https://leetcode.cn/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1281.Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md
 */
public class LT1281SubtractTheProductAndSumOfDigitsOfAnInteger {
    public int subtractProductAndSum(int n) {
        return new Method1.Solution().subtractProductAndSum(n);
    }

    /**
     * 解法 1 · 模拟
     * $n ≤ 10^5$，逐位取模即可同时累乘与累加，最后相减。不必转成字符串。循环次数为位数。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1281.Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subtractProductAndSum(int n) {
                int x = 1, y = 0;
                for (; n > 0; n /= 10) {
                    int v = n % 10;
                    x *= v;
                    y += v;
                }
                return x - y;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1281, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1281,\"name\":\"subtractProductAndSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[234],\"expected\":15},{\"inputs\":[4421],\"expected\":21}]}";
}
