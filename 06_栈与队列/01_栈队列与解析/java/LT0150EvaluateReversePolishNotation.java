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
 * LeetCode 150 · 逆波兰表达式求值 / Evaluate Reverse Polish Notation · Medium
 * 配套笔记  ../LT_0150_栈与队列_逆波兰表达式求值.md
 * 逆波兰表达式直接用数值栈，注意减除操作数顺序。
 * 手算样例 1（参数列表 → 参考结果）  [["2","1","+","3","*"]] → 9
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #158
 * https://leetcode.cn/problems/evaluate-reverse-polish-notation/
 * 题解实现、递归、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0150.Evaluate%20Reverse%20Polish%20Notation/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
 */
public class LT0150EvaluateReversePolishNotation {
    public int evalRPN(String[] tokens) {
        return new Method1.Solution().evalRPN(tokens);
    }

    public int evalRPNV2(String[] tokens) {
        return new Method2.Solution().evalRPN(tokens);
    }

    public int evalRPNV3(String[] tokens) {
        return new Method3.Solution().evalRPN(tokens);
    }

    /**
     * 解法 1 · 操作数栈求值
     * 逆波兰式把运算符写在操作数后面，求值顺序已经确定，不必处理括号与优先级。 $n≤ 10^4$。遇到数字入栈，遇到运算符弹出两个操作数计算再压回，栈中始终是尚未消费的中间结果，最后只剩答案。
     * 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0150.Evaluate%20Reverse%20Polish%20Notation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int evalRPN(String[] tokens) {
                Deque<Integer> stk = new ArrayDeque<>();
                for (String t : tokens) {
                    if (t.length() > 1 || Character.isDigit(t.charAt(0))) {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [2] → [1,2] → [3,3]。
                        stk.push(Integer.parseInt(t));
                    } else {
                        int y = stk.pop();
                        int x = stk.pop();
                        switch (t) {
                        case "+":
                            stk.push(x + y);
                            break;
                        case "-":
                            stk.push(x - y);
                            break;
                        case "*":
                            stk.push(x * y);
                            break;
                        default:
                            stk.push(x / y);
                            break;
                        }
                    }
                }
                return stk.pop();
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(tokenList) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Reverse Polish Notation works naturally with recursion because every operator applies to the two most recent values that come before it. If we process the expression from the end, every time we see: - a number → it is simply returned as a value - an operator → we recursively evaluate the two values that belong to it This creates a natural evaluation tree: - Each operator becomes a recursive call, - Each number becomes a bas…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
     */
    public static class Method2 {
        public static class Solution {
            public int evalRPN(String[] tokens) {
                List<String> tokenList = new ArrayList<>(Arrays.asList(tokens));
                return dfs(tokenList);
            }

            private int dfs(List<String> tokens) {
                // 样例 1 中，观察本行执行后 token 的变化（节选）  "*" → "3" → "+" → "1"。
                String token = tokens.remove(tokens.size() - 1);

                if (!"+-*/".contains(token)) {
                    return Integer.parseInt(token);
                }

                int right = dfs(tokens);
                int left = dfs(tokens);

                switch (token) {
                    case "+":
                        return left + right;
                    case "-":
                        return left - right;
                    case "*":
                        return left * right;
                    case "/":
                        return left / right;
                }

                return 0;
            }
        }
    }

    /**
     * 解法 3 · 栈
     * A stack fits Reverse Polish Notation perfectly because the most recent numbers are always the ones used next. As we scan the tokens: - When we see a number, we push it onto the stack. - When we see an operator, we pop the top two numbers, apply the operation, and push the result back. This way, the stack always holds the intermediate results, and the final remaining value is the answer. It is clean, efficient, and directly …
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
     */
    public static class Method3 {
        public static class Solution {
            public int evalRPN(String[] tokens) {
                Stack<Integer> stack = new Stack<>();
                for (String c : tokens) {
                    if (c.equals("+")) {
                        stack.push(stack.pop() + stack.pop());
                    } else if (c.equals("-")) {
                        int a = stack.pop();
                        int b = stack.pop();
                        stack.push(b - a);
                    } else if (c.equals("*")) {
                        stack.push(stack.pop() * stack.pop());
                    } else if (c.equals("/")) {
                        int a = stack.pop();
                        int b = stack.pop();
                        stack.push(b / a);
                    } else {
                        // 样例 1 中，观察本行执行后 stack 的变化（节选）  [2] → [2,1] → [3,3]。
                        stack.push(Integer.parseInt(c));
                    }
                }
                return stack.pop();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(150, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":150,\"name\":\"evalRPN\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"2\",\"1\",\"+\",\"3\",\"*\"]],\"expected\":9},{\"inputs\":[[\"4\",\"13\",\"5\",\"/\",\"+\"]],\"expected\":6},{\"inputs\":[[\"10\",\"6\",\"9\",\"3\",\"+\",\"-11\",\"*\",\"/\",\"*\",\"17\",\"+\",\"5\",\"+\"]],\"expected\":22}]}";
}
