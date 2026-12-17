package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.stream.Stream;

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
 * LeetCode 537 · 复数乘法 / Complex Number Multiplication · Medium
 * 配套笔记  ../LT_0537_字符串专项_复数乘法.md
 * 手算样例 1（参数列表 → 参考结果）  ["1+1i","1+1i"] → "0+2i"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1465
 * https://leetcode.cn/problems/complex-number-multiplication/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0537.Complex%20Number%20Multiplication/README.md
 */
public class LT0537ComplexNumberMultiplication {
    public String complexNumberMultiply(String num1, String num2) {
        return new Method1.Solution().complexNumberMultiply(num1, num2);
    }

    /**
     * 解法 1 · 模拟
     * 复数乘法有闭式 $(a+bi)(c+di)=(ac-bd)+(ad+bc)i$。输入已是 `a+bi` 形式，拆出四个整数即可套公式。 去掉末尾 `i` 再按 `+` 分割，得到实部虚部；按公式计算后格式化回去。无需模拟多项式展开。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0537.Complex%20Number%20Multiplication/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String complexNumberMultiply(String num1, String num2) {
                int[] x = parse(num1);
                int[] y = parse(num2);
                int a1 = x[0], b1 = x[1], a2 = y[0], b2 = y[1];
                return (a1 * a2 - b1 * b2) + "+" + (a1 * b2 + a2 * b1) + "i";
            }

            private int[] parse(String s) {
                var cs = s.substring(0, s.length() - 1).split("\\+");
                return new int[] {Integer.parseInt(cs[0]), Integer.parseInt(cs[1])};
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_537.java
     */
    public static class Method2 {
        public static class Solution {
        public String complexNumberMultiply(String a, String b) {
            String[] part1And2 = a.split("\\+");
            String[] part3And4 = b.split("\\+");
            String product1 =
                    String.valueOf(
                            Integer.parseInt(part1And2[0])
                                    * Integer.parseInt(
                                            part3And4[0])); // this is real number multiplication
            String product2 = multiply(part1And2[0], part3And4[1]);
            String product3 = multiply(part3And4[0], part1And2[1]);
            String product4 = multiplyTwoIs(part3And4[1], part1And2[1]);
            String twoISum = sumTwoI(product2, product3);
            String numberValue =
                    String.valueOf(Integer.valueOf(product1) + Integer.valueOf(product4));
            return numberValue + "+" + twoISum;
        }

        private String sumTwoI(String product2, String product3) {
            int number2 = Integer.parseInt(product2.substring(0, product2.length() - 1));
            int number3 = Integer.parseInt(product3.substring(0, product3.length() - 1));
            return String.valueOf(number2 + number3) + "i";
        }

        private String multiplyTwoIs(String p, String q) {
            int number1 = Integer.parseInt(p.substring(0, p.length() - 1));
            int number2 = Integer.parseInt(q.substring(0, q.length() - 1));
            int numberProduct = number1 * number2;
            return String.valueOf(-numberProduct);
        }

        private String multiply(String p, String withI) {
            int numberPart = Integer.parseInt(withI.substring(0, withI.length() - 1));
            return String.valueOf(numberPart * Integer.valueOf(p)) + "i";
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(537, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":537,\"name\":\"complexNumberMultiply\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1+1i\",\"1+1i\"],\"expected\":\"0+2i\"},{\"inputs\":[\"1+-1i\",\"1+-1i\"],\"expected\":\"0+-2i\"}]}";
}
