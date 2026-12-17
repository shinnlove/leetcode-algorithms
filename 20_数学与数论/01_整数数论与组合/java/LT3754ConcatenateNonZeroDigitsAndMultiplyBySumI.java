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
 * LeetCode 3754 · 连接非零数字并乘以其数字和 I / Concatenate Non-Zero Digits and Multiply by Sum I · Easy
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #976
 * https://leetcode.cn/problems/concatenate-non-zero-digits-and-multiply-by-sum-i/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3754.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20I/README.md
 */
public class LT3754ConcatenateNonZeroDigitsAndMultiplyBySumI {
    public long sumAndMultiply(int n) {
        return new Method1.Solution().sumAndMultiply(n);
    }

    /**
     * 解法 1 · 模拟
     * $n$ 的位数很少，按定义去掉零再求和即可。从低位取数字，非零位同时累加到 $x$ 与数位和 $s$，最后返回 $x· s$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3754.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long sumAndMultiply(int n) {
                int p = 1;
                int x = 0, s = 0;
                for (; n > 0; n /= 10) {
                    int v = n % 10;
                    if (v != 0) {
                        s += v;
                        x += p * v;
                        p *= 10;
                    }
                }
                return 1L * x * s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3754, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3754,\"name\":\"sumAndMultiply\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10203004],\"expected\":12340},{\"inputs\":[1000],\"expected\":1}]}";
}
