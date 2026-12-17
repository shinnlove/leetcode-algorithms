package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Stack;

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
 * LeetCode 385 · 迷你语法分析器 / Mini Parser · Medium
 * 配套笔记  ../LT_0385_栈与队列_迷你语法分析器.md
 * 手算样例 1（参数列表 → 参考结果）  ["324"] → 324
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1294
 * https://leetcode.cn/problems/mini-parser/
 * 递归、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0385.Mini%20Parser/README.md
 */
public class LT0385MiniParser {
    /**
     * 解法 1 · 递归
     * 把嵌套列表的字符串解析成 `NestedInteger`。文法是整数或 `[元素,…,元素]`，可用递归下降。 空串或 `[]` 返回空列表；不以 `[` 开头则整段是整数。否则在深度为 $0$ 的逗号（或末尾）处切开，递归解析每段并 `add`。深度随括号增减，保证切在顶层。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0385.Mini%20Parser/README.md
     */
    public static class Method1 {
        /**
         * // This is the interface that allows for creating nested lists.
         * // You should not implement it, or speculate about its implementation
         * public interface NestedInteger {
         *     // Constructor initializes an empty nested list.
         *     public NestedInteger();
         *
         *     // Constructor initializes a single integer.
         *     public NestedInteger(int value);
         *
         *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
         *     public boolean isInteger();
         *
         *     // @return the single integer that this NestedInteger holds, if it holds a single integer
         *     // Return null if this NestedInteger holds a nested list
         *     public Integer getInteger();
         *
         *     // Set this NestedInteger to hold a single integer.
         *     public void setInteger(int value);
         *
         *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
         *     public void add(NestedInteger ni);
         *
         *     // @return the nested list that this NestedInteger holds, if it holds a nested list
         *     // Return empty list if this NestedInteger holds a single integer
         *     public List<NestedInteger> getList();
         * }
         */
        public static class Solution {
            public NestedInteger deserialize(String s) {
                if ("".equals(s) || "[]".equals(s)) {
                    return new NestedInteger();
                }
                if (s.charAt(0) != '[') {
                    return new NestedInteger(Integer.parseInt(s));
                }
                NestedInteger ans = new NestedInteger();
                int depth = 0;
                for (int i = 1, j = 1; i < s.length(); ++i) {
                    if (depth == 0 && (s.charAt(i) == ',' || i == s.length() - 1)) {
                        ans.add(deserialize(s.substring(j, i)));
                        j = i + 1;
                    } else if (s.charAt(i) == '[') {
                        ++depth;
                    } else if (s.charAt(i) == ']') {
                        --depth;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 递归依赖调用栈。改为显式栈：遇 `[` 压入新列表，遇数字累积，遇 `,`/`]` 把整数或子列表挂到栈顶。右括号且栈深于 $1$ 时弹出并加入外层。避免递归深度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0385.Mini%20Parser/README.md
     */
    public static class Method2 {
        /**
         * // This is the interface that allows for creating nested lists.
         * // You should not implement it, or speculate about its implementation
         * public interface NestedInteger {
         *     // Constructor initializes an empty nested list.
         *     public NestedInteger();
         *
         *     // Constructor initializes a single integer.
         *     public NestedInteger(int value);
         *
         *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
         *     public boolean isInteger();
         *
         *     // @return the single integer that this NestedInteger holds, if it holds a single integer
         *     // Return null if this NestedInteger holds a nested list
         *     public Integer getInteger();
         *
         *     // Set this NestedInteger to hold a single integer.
         *     public void setInteger(int value);
         *
         *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
         *     public void add(NestedInteger ni);
         *
         *     // @return the nested list that this NestedInteger holds, if it holds a nested list
         *     // Return empty list if this NestedInteger holds a single integer
         *     public List<NestedInteger> getList();
         * }
         */
        public static class Solution {
            public NestedInteger deserialize(String s) {
                if (s.charAt(0) != '[') {
                    return new NestedInteger(Integer.parseInt(s));
                }
                Deque<NestedInteger> stk = new ArrayDeque<>();
                int x = 0;
                boolean neg = false;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (c == '-') {
                        neg = true;
                    } else if (Character.isDigit(c)) {
                        // x 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        x = x * 10 + c - '0';
                    } else if (c == '[') {
                        stk.push(new NestedInteger());
                    } else if (c == ',' || c == ']') {
                        if (Character.isDigit(s.charAt(i - 1))) {
                            if (neg) {
                                x = -x;
                            }
                            stk.peek().add(new NestedInteger(x));
                        }
                        x = 0;
                        neg = false;
                        if (c == ']' && stk.size() > 1) {
                            NestedInteger t = stk.pop();
                            stk.peek().add(t);
                        }
                    }
                }
                return stk.peek();
            }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_385.java
     */
    public static class Method3 {
        public static class Solution {
        // Lessons: ask the interviewer to clarify the input, for this question, the input could be
        // "324", "[324]", they are different
        // the former should return a nested integer with one single integer, the latter should
        // return a nested integer with a list

        // Idea:
        // if it's '[', we just construct a new nested integer and push it onto the stack
        // if it's a number, we parse the whole number and add to the previous nested integer object
        // if it's ',', we'll just continue;
        // if it's ']', we'll just pop one nested integer from the working stack and assign it to
        // the result

        public NestedInteger deserialize(String s) {
            if (s == null || s.isEmpty() || s.length() == 0) {
                return new NestedInteger();
            }
            Stack<NestedInteger> workStack = new Stack<>();
            NestedInteger result = null;
            StringBuilder sb = new StringBuilder();
            int i = 0;
            // if it's just a single number, then we'll just return a nested integer with one
            // integer
            if (s.charAt(i) != '[') {
                sb.setLength(0);
                // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while (i < s.length()
                        && ((Character.getNumericValue(s.charAt(i)) < 10
                                        && Character.getNumericValue(s.charAt(i)) >= 0)
                                || s.charAt(i) == '-')) {
                    sb.append(s.charAt(i));
                    i++;
                }
                int num = Integer.parseInt(sb.toString());
                return new NestedInteger(num);
            } else {
                // all other cases, we'll return a nested integer with a list
                while (i < s.length()) {
                    if (s.charAt(i) == '[') {
                        NestedInteger ni = new NestedInteger();
                        // we'll put this one into its last one if there's one on the workStack
                        if (!workStack.isEmpty()) {
                            NestedInteger lastNi = workStack.pop();
                            lastNi.add(ni);
                            workStack.push(lastNi); // then push it back
                        }
                        workStack.push(ni);
                        i++;
                    } else if (s.charAt(i) == ',') {
                        i++;
                    } else if (s.charAt(i) == ']') {
                        NestedInteger completedNi = workStack.pop();
                        result = completedNi;
                        i++;
                    } else {
                        // then it must be a number
                        sb.setLength(0);
                        while (i < s.length()
                                && ((Character.getNumericValue(s.charAt(i)) < 10
                                                && Character.getNumericValue(s.charAt(i)) >= 0)
                                        || s.charAt(i) == '-')) {
                            sb.append(s.charAt(i));
                            i++;
                        }
                        int num = Integer.parseInt(sb.toString());
                        NestedInteger ni = null;
                        if (!workStack.isEmpty()) {
                            ni = workStack.pop();
                        } else {
                            ni = new NestedInteger();
                        }
                        // case 1: if this one contains one integer
                        if (ni.isInteger()) {
                            // we'll add it to this ni
                            ni.add(new NestedInteger(num));
                        } else if (ni.getList() != null && ni.getList().size() != 0) {
                            // case 2: if this one contains a nested integer
                            // we'll get the last nested integer and add this one to it
                            ni.add(new NestedInteger(num));
                        } else {
                            // case 3: if this is an empty nested integer
                            if (i > 0) {
                                ni.add(new NestedInteger(num));
                            } else {
                                ni.setInteger(num);
                            }
                        }
                        workStack.push(ni);
                        if (i == s.length()) {
                            return ni; // this is for test cases like this: "324", there's no '[' or
                            // ']'
                        }
                    }
                }
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(385, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":385,\"name\":\"deserialize\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"324\"],\"expected\":324},{\"inputs\":[\"[123,[456,[789]]]\"],\"expected\":[123,[456,[789]]]}]}";
}
