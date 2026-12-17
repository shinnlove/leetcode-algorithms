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
 * LeetCode 2235 · 两整数相加 / Add Two Integers · Easy
 * 配套笔记  ../LT_2235_数学与数论_两整数相加.md
 * 手算样例 1（参数列表 → 参考结果）  [12,5] → 17
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #290
 * https://leetcode.cn/problems/add-two-integers/
 * 使用加法运算符、位运算（不使用加法运算符）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2235.Add%20Two%20Integers/README.md
 */
public class LT2235AddTwoIntegers {
    public int sum(int num1, int num2) {
        return new Method1.Solution().sum(num1, num2);
    }

    public int sumV2(int num1, int num2) {
        return new Method2.Solution().sum(num1, num2);
    }

    /**
     * 解法 1 · 使用加法运算符
     * 求两整数之和，取值范围只有 $[-100,100]$。直接使用语言提供的加法即可在常数时间得到结果，无需额外处理进位。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2235.Add%20Two%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sum(int num1, int num2) {
                return num1 + num2;
            }
        }
    }

    /**
     * 解法 2 · 位运算（不使用加法运算符）
     * 方法一依赖加法运算符。若不允许使用它，就要在比特上模拟竖式加法：异或给出无进位的和，与运算左移一位给出进位，反复直到进位为 $0$。 Python 整数无限长，需先与 `0xFFFFFFFF` 截成 $32$ 位再循环；若最高位为 $1$，再按补码还原成负数。时间与位数成正比。
     * 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M 为题目中数字的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2235.Add%20Two%20Integers/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int sum(int num1, int num2) {
                while (num2 != 0) {
                    // 样例 1 中，观察本行执行后 carry 的变化（节选）  8 → 16 → 0。
                    int carry = (num1 & num2) << 1;
                    num1 ^= num2;
                    num2 = carry;
                }
                return num1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2235, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2235,\"name\":\"sum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,5],\"expected\":17},{\"inputs\":[-10,4],\"expected\":-6}]}";
}
