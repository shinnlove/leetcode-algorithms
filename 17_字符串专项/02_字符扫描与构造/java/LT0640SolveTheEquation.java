package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 640 · 求解方程 / Solve the Equation · Medium
 * 配套笔记  ../LT_0640_字符串专项_求解方程.md
 * 手算样例 1（参数列表 → 参考结果）  ["x+5-3+x=6+x-2"] → "x=2"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1475
 * https://leetcode.cn/problems/solve-the-equation/
 * 逐项迭代
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/640.%20Solve%20the%20Equation
 */
public class LT0640SolveTheEquation {
    public String solveEquation(String equation) {
        return new Method1.Solution().solveEquation(equation);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/640.%20Solve%20the%20Equation
     */
    public static class Method1 {
        public static class Solution {
          public String solveEquation(String equation) {
            String[] equations = equation.split("=");
            int[] lhs = calculate(equations[0]);
            int[] rhs = calculate(equations[1]);
            int coefficient = lhs[0] - rhs[0];
            int constant = rhs[1] - lhs[1];

            if (coefficient == 0 && constant == 0)
              return "Infinite solutions";
            if (coefficient == 0 && constant != 0)
              return "No solution";
            return "x=" + constant / coefficient;
          }

          private int[] calculate(final String s) {
            int coefficient = 0;
            int constant = 0;
            int num = 0;
            int sign = 1;

            for (int i = 0; i < s.length(); ++i) {
              char c = s.charAt(i);
              if (Character.isDigit(c))
                // 1. num 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                num = num * 10 + (c - '0');
              else if (c == '+' || c == '-') {
                constant += sign * num;
                sign = c == '+' ? 1 : -1;
                num = 0;
              } else {
                if (i > 0 && num == 0 && s.charAt(i - 1) == '0')
                  continue;
                // 2. 样例 1 中，观察本行执行后 coefficient 的变化（节选）  1 → 2 → 1。
                coefficient += num == 0 ? sign : sign * num;
                num = 0;
              }
            }

            return new int[] {coefficient, constant + sign * num};
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(640, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":640,\"name\":\"solveEquation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"x+5-3+x=6+x-2\"],\"expected\":\"x=2\"},{\"inputs\":[\"x=x\"],\"expected\":\"Infinite solutions\"},{\"inputs\":[\"2x=x\"],\"expected\":\"x=0\"}]}";
}
