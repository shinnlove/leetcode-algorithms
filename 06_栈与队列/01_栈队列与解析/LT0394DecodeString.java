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
 * LeetCode 394 · 字符串解码 / Decode String · Medium
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #8
 * https://leetcode.cn/problems/decode-string/
 * 递归、One 栈、Two Stacks
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/decode-string.md
 */
public class LT0394DecodeString {
    public String decodeString(String s) {
        return new Method1.Solution().decodeString(s);
    }

    public String decodeStringV2(String s) {
        return new Method2.Solution().decodeString(s);
    }

    public String decodeStringV3(String s) {
        return new Method3.Solution().decodeString(s);
    }

    /**
     * 解法 1 · 递归
     * The encoded string has a nested structure where patterns like `k[encoded_string]` can contain other encoded patterns inside. This naturally maps to recursion. When we encounter an opening bracket, we recursively decode the inner content, then repeat it `k` times. The recursion handles arbitrary nesting depth automatically.
     * 时间: O(nN), using the problem's fixed upper bound of 300 on repeat counts 空间: O(n + N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/decode-string.md
     */
    public static class Method1 {
        public static class Solution {
            private int i = 0;

            public String decodeString(String s) {
                return helper(s);
            }

            private String helper(String s) {
                StringBuilder res = new StringBuilder();
                int k = 0;

                while (i < s.length()) {
                    char c = s.charAt(i);

                    if (Character.isDigit(c)) {
                        k = k * 10 + (c - '0');
                    } else if (c == '[') {
                        i++;
                        String subRes = helper(s);
                        while (k-- > 0) res.append(subRes);
                        k = 0;
                    } else if (c == ']') {
                        return res.toString();
                    } else {
                        res.append(c);
                    }

                    i++;
                }

                return res.toString();
            }
        }
    }

    /**
     * 解法 2 · 单栈解析
     * We can convert the recursive approach to an iterative one using a single stack. Push every character onto the stack until we hit a closing bracket `]`. At that point, pop characters to extract the substring inside the brackets, then pop the digits to get the repeat count `k`. Multiply the substring and push the result back onto the stack. This simulates the recursive call stack.
     * 时间: O(nN) 空间: O(n + N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/decode-string.md
     */
    public static class Method2 {
        public static class Solution {
            public String decodeString(String s) {
                Stack<String> stack = new Stack<>();

                for (int i = 0; i < s.length(); i++) {
                    if (s.charAt(i) != ']') {
                        stack.push(String.valueOf(s.charAt(i)));
                    } else {
                        StringBuilder substr = new StringBuilder();
                        while (!stack.peek().equals("[")) {
                            substr.insert(0, stack.pop());
                        }
                        stack.pop();

                        StringBuilder k = new StringBuilder();
                        while (!stack.isEmpty() && Character.isDigit(stack.peek().charAt(0))) {
                            k.insert(0, stack.pop());
                        }
                        int count = Integer.parseInt(k.toString());
                        String repeatedStr = substr.toString().repeat(count);
                        stack.push(repeatedStr);
                    }
                }

                StringBuilder res = new StringBuilder();
                while (!stack.isEmpty()) {
                    res.insert(0, stack.pop());
                }
                return res.toString();
            }
        }
    }

    /**
     * 解法 3 · 双栈解析
     * Using two separate stacks provides cleaner logic: one stack for accumulated strings and another for repeat counts. When we see `[`, we save the current string and count, then start fresh. When we see `]`, we pop the previous string and count, repeat the current string, and concatenate. This approach avoids the overhead of extracting digits and substrings from a mixed stack.
     * 时间: O(nN), using the problem's fixed upper bound of 300 on repeat counts 空间: O(n + N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/decode-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String decodeString(String s) {
                Stack<String> stringStack = new Stack<>();
                Stack<Integer> countStack = new Stack<>();
                StringBuilder cur = new StringBuilder();
                int k = 0;

                for (char c : s.toCharArray()) {
                    if (Character.isDigit(c)) {
                        k = k * 10 + (c - '0');
                    } else if (c == '[') {
                        stringStack.push(cur.toString());
                        countStack.push(k);
                        cur = new StringBuilder();
                        k = 0;
                    } else if (c == ']') {
                        String temp = cur.toString();
                        cur = new StringBuilder(stringStack.pop());
                        int count = countStack.pop();
                        for (int i = 0; i < count; i++) {
                            cur.append(temp);
                        }
                    } else {
                        cur.append(c);
                    }
                }

                return cur.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(394, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":394,\"name\":\"decodeString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"3[a]2[bc]\"],\"expected\":\"aaabcbc\"},{\"inputs\":[\"3[a2[c]]\"],\"expected\":\"accaccacc\"},{\"inputs\":[\"2[abc]3[cd]ef\"],\"expected\":\"abcabccdcdcdef\"}]}";
}
