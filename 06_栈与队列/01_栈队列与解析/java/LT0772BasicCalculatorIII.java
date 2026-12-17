package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 772 · 基本计算器 III / Basic Calculator III · Hard
 * 配套笔记  ../LT_0772_栈与队列_基本计算器_III.md
 * 同时有括号和乘除，可递归下降或双栈。
 * 手算样例 1（参数列表 → 参考结果）  ["1+1"] → 2
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #492
 * https://leetcode.cn/problems/basic-calculator-iii/
 * 题解实现、栈、Solve Isolated Expressions With 递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0772.Basic%20Calculator%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/basic-calculator-iii.md
 */
public class LT0772BasicCalculatorIII {
    public int calculate(String s) {
        return new Method1.Solution().calculate(s);
    }

    public int calculateV2(String s) {
        return new Method2.Solution().calculate(s);
    }

    public int calculateV3(String s) {
        return new Method3.Solution().calculate(s);
    }

    /**
     * 解法 1 · 按优先级解析括号表达式
     * 表达式含加减乘除与括号，长度 $10^4$，需要按优先级求值。乘除应立即与栈顶结合，加减只把带符号的数入栈，最后求和。 括号相当于子表达式：遇到 `(` 递归算完到 `)`，返回值当作当前数字。队列顺序消费字符，避免反复切片。 $sign$ 记下上一个运算符，在运算符或结束时把 $num$ 按该运算压栈。整数除法向零取整。
     * 每个字符参与常数次词法或括号处理。时间 O(n)，操作数与调用栈最坏 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0772.Basic%20Calculator%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int calculate(String s) {
                Deque<Character> q = new ArrayDeque<>();
                for (char c : s.toCharArray()) {
                    // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,+] → [1,+,1]。
                    q.offer(c);
                }
                return dfs(q);
            }

            private int dfs(Deque<Character> q) {
                long num = 0;
                char sign = '+';
                List<Long> stk = new ArrayList<>();
                while (!q.isEmpty()) {
                    char c = q.poll();
                    if (Character.isDigit(c)) {
                        // 2. num 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        num = num * 10 + (c - '0');
                    }
                    if (c == '(') {
                        num = dfs(q);
                    }
                    if ("+-*/)".indexOf(c) >= 0 || q.isEmpty()) {
                        if (sign == '+') {
                            stk.add(num);
                        } else if (sign == '-') {
                            stk.add(-num);
                        } else if (sign == '*') {
                            stk.set(stk.size() - 1, stk.get(stk.size() - 1) * num);
                        } else {
                            stk.set(stk.size() - 1, stk.get(stk.size() - 1) / num);
                        }
                        num = 0;
                        sign = c;
                    }
                    if (c == ')') {
                        break;
                    }
                }
                long ans = 0;
                for (long x : stk) {
                    ans += x;
                }
                return (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * This problem adds parentheses to the basic calculator, which introduces nested sub-expressions. We handle this by using a stack that can hold both numbers and operators. When we see an opening parenthesis, we save the current operator and reset our state. When we see a closing parenthesis, we evaluate everything inside, then retrieve the saved operator to continue. The stack essentially lets us pause the outer expression, f…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/basic-calculator-iii.md
     */
    public static class Method2 {
        public static class Solution {
            private String evaluate(char operator, String first, String second) {
                int x = Integer.parseInt(first);
                int y = Integer.parseInt(second);
                int res = 0;

                if (operator == '+') {
                    res = x;
                } else if (operator == '-') {
                    res = -x;
                } else if (operator == '*') {
                    res = x * y;
                } else {
                    res = x / y;
                }

                return Integer.toString(res);
            }

            public int calculate(String s) {
                Stack<String> stack = new Stack<>();
                String curr = "";
                char previousOperator = '+';
                s += "@";
                Set<String> operators = new HashSet<>(Arrays.asList("+", "-", "*", "/"));

                for (char c: s.toCharArray()) {
                    if (Character.isDigit(c)) {
                        curr += c;
                    } else if (c == '(') {
                        stack.push("" + previousOperator); // convert char to string before pushing
                        previousOperator = '+';
                    } else {
                        if (previousOperator == '*' || previousOperator == '/') {
                            stack.push(evaluate(previousOperator, stack.pop(), curr));
                        } else {
                            // 样例 1 中，观察本行执行后 stack 的变化（节选）  ["1"] → ["1","1"]。
                            stack.push(evaluate(previousOperator, curr, "0"));
                        }

                        curr = "";
                        previousOperator = c;
                        if (c == ')') {
                            int currentTerm = 0;
                            while (!operators.contains(stack.peek())) {
                                currentTerm += Integer.parseInt(stack.pop());
                            }

                            curr = Integer.toString(currentTerm);
                            previousOperator = stack.pop().charAt(0); // convert string from stack back to char
                        }
                    }
                }

                int ans = 0;
                for (String num: stack) {
                    ans += Integer.parseInt(num);
                }

                return ans;
            }
        }
    }

    /**
     * 解法 3 · Solve Isolated Expressions With 递归
     * Parentheses naturally suggest recursion. When we encounter an opening parenthesis, we can recursively evaluate everything inside it and treat the result as a single number. This makes the problem cleaner since each recursive call handles one level of nesting. The base case is a simple expression without parentheses, which we evaluate using the same logic as Basic Calculator II.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/basic-calculator-iii.md
     */
    public static class Method3 {
        public static class Solution {
            private int evaluate(char operator, int x, int y) {
                if (operator == '+') {
                    return x;
                } else if (operator == '-') {
                    return -x;
                } else if (operator == '*') {
                    return x * y;
                }

                return x / y;
            }

            private int solve(String s, int[] i) {
                Stack<Integer> stack = new Stack<>();
                int curr = 0;
                char previousOperator = '+';

                while (i[0] < s.length()) {
                    char c = s.charAt(i[0]);
                    if (c == '(') {
                        i[0]++;
                        curr = solve(s, i);
                    } else if (Character.isDigit(c)) {
                        // 1. curr 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        curr = curr * 10 + Character.getNumericValue(c);
                    } else {
                        if (previousOperator == '*' || previousOperator == '/') {
                            stack.push(evaluate(previousOperator, stack.pop(), curr));
                        } else {
                            // 2. 样例 1 中，观察本行执行后 stack 的变化（节选）  [1] → [1,1]。
                            stack.push(evaluate(previousOperator, curr, 0));
                        }

                        if (c == ')') {
                            break;
                        }

                        curr = 0;
                        previousOperator = c;
                    }

                    i[0]++;
                }

                int ans = 0;
                for (int num: stack) {
                    ans += num;
                }

                return ans;
            }

            public int calculate(String s) {
                s += "@";
                int[] i = new int[1];
                return solve(s, i);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(772, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":772,\"name\":\"calculate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1+1\"],\"expected\":2},{\"inputs\":[\"6-4/2\"],\"expected\":4},{\"inputs\":[\"2*(5+5*2)/3+(6/2+8)\"],\"expected\":21}]}";
}
