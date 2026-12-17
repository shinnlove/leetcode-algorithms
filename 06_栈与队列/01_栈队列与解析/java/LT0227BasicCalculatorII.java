package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.ArrayDeque;
import java.util.Deque;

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
 * LeetCode 227 · 基本计算器 II / Basic Calculator II · Medium
 * 配套笔记  ../LT_0227_栈与队列_基本计算器_II.md
 * 无括号但有乘除，先消化高优先级。
 * 手算样例 1（参数列表 → 参考结果）  ["3+2*2"] → 7
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #206
 * https://leetcode.cn/problems/basic-calculator-ii/
 * 栈、Similar to 772. Basic Calculator III
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0227.Basic%20Calculator%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/227.%20Basic%20Calculator%20II
 */
public class LT0227BasicCalculatorII {
    public int calculate(String s) {
        return new Method1.Solution().calculate(s);
    }

    public int calculateV2(String s) {
        return new Method2.Solution().calculate(s);
    }

    /**
     * 解法 1 · 栈
     * 乘除优先于加减，且无括号，不能把每个数直接加到答案上。把加减看成向栈中放入带符号的项，乘除则立即与栈顶合并。 用 $sign$ 记住上一运算符，读完一个数后按 $sign$ 入栈或改栈顶，最后对栈求和。 遍历字符串 $s$，并用变量 $sign$ 记录每个数字之前的运算符，对于第一个数字，其之前的运算符视为加号。每次遍历到数字末尾时，根据 $sign$ 来决定计算方式： - 加号：将数字压入栈； - 减号：将数字的相反数压入栈； - 乘除号：计算数字与栈顶元素，并将栈顶元素替换为计算结果。 遍历结束后，将栈中元素求和即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0227.Basic%20Calculator%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int calculate(String s) {
                // 乘除优先于加减，且无括号，不能把每个数直接加到答案上。把加减看成向栈中放入带符号的项，乘除则立即与栈顶合并。 用 sign 记住上一运算符，读完一个数后按 sign 入栈或改栈顶，最后对栈求和。
                Deque<Integer> stk = new ArrayDeque<>();
                char sign = '+';
                int v = 0;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (Character.isDigit(c)) {
                        // 1. v 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        v = v * 10 + (c - '0');
                    }
                    if (i == s.length() - 1 || c == '+' || c == '-' || c == '*' || c == '/') {
                        if (sign == '+') {
                            // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [3] → [2,3]。
                            stk.push(v);
                        } else if (sign == '-') {
                            stk.push(-v);
                        } else if (sign == '*') {
                            stk.push(stk.pop() * v);
                        } else {
                            stk.push(stk.pop() / v);
                        }
                        sign = c;
                        v = 0;
                    }
                }
                int ans = 0;
                while (!stk.isEmpty()) {
                    ans += stk.pop();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Similar to 772. Basic Calculator III
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/227.%20Basic%20Calculator%20II
     */
    public static class Method2 {
        public static class Solution {
          public int calculate(String s) {
            int ans = 0;
            int currNum = 0;
            int prevNum = 0;
            char op = '+';

            for (int i = 0; i < s.length(); ++i) {
              final char c = s.charAt(i);
              if (Character.isDigit(c))
                // 1. currNum 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                currNum = currNum * 10 + (c - '0');
              if (!Character.isDigit(c) && c != ' ' || i == s.length() - 1) {
                if (op == '+' || op == '-') {
                  // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 3。
                  ans += prevNum;
                  prevNum = op == '+' ? currNum : -currNum;
                } else if (op == '*') {
                  prevNum *= currNum;
                } else if (op == '/') {
                  prevNum /= currNum;
                }
                op = c;
                currNum = 0;
              }
            }

            return ans + prevNum;
          }
        }
    }


    /**
     * 解法 3 · 单调栈、队列
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_227.java
     */
    public static class Method3 {
        public static class Solution {
        public int calculate(String s) {
            if (s == null || s.length() == 0) {
                return 0;
            }
            int len = s.length();
            Deque<Integer> stack = new ArrayDeque<>();
            int num = 0;
            char sign = '+';
            for (int i = 0; i < len; i++) {
                if (Character.isDigit(s.charAt(i))) {
                    // 1. num 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    num = num * 10 + s.charAt(i) - '0';
                }
                if ((!Character.isDigit(s.charAt(i))) && ' ' != s.charAt(i) || i == len - 1) {
                    if (sign == '+') {
                        stack.addLast(num);
                    } else if (sign == '-') {
                        stack.addLast(-num);
                    } else if (sign == '/') {
                        stack.addLast(stack.pollLast() / num);
                    } else if (sign == '*') {
                        stack.addLast(stack.pollLast() * num);
                    }
                    // 2. 样例 1 中，观察本行执行后 sign 的变化（节选）  + → * → 2。
                    sign = s.charAt(i);
                    // reset num for the next integer
                    num = 0;
                }
            }
            int result = 0;
            // 3. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stack.isEmpty()) {
                result += stack.poll();
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(227, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":227,\"name\":\"calculate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"3+2*2\"],\"expected\":7},{\"inputs\":[\" 3/2 \"],\"expected\":1},{\"inputs\":[\" 3+5 / 2 \"],\"expected\":5}]}";
}
