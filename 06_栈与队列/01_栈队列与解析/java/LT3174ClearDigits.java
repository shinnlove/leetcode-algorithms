package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Deque;
import java.util.LinkedList;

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
 * LeetCode 3174 · 清除数字 / Clear Digits · Easy
 * 配套笔记  ../LT_3174_栈与队列_清除数字.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc"] → "abc"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #793
 * https://leetcode.cn/problems/clear-digits/
 * 栈 + 模拟、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3174.Clear%20Digits/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3174.%20Clear%20Digits
 */
public class LT3174ClearDigits {
    public String clearDigits(String s) {
        return new Method1.Solution().clearDigits(s);
    }

    public String clearDigitsV2(String s) {
        return new Method2.Solution().clearDigits(s);
    }

    /**
     * 解法 1 · 栈 + 模拟
     * 每遇到数字就删掉它和左侧最近的非数字。反复在字符串上 `remove` 是平方的。 从左扫描时，栈顶恰是「当前左侧最近仍保留的字符」，遇数字弹栈即模拟一次删除。 字母入栈、数字弹栈，最后把栈拼回字符串。每个字符进出一次。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3174.Clear%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String clearDigits(String s) {
                StringBuilder stk = new StringBuilder();
                for (char c : s.toCharArray()) {
                    if (Character.isDigit(c)) {
                        stk.deleteCharAt(stk.length() - 1);
                    } else {
                        stk.append(c);
                    }
                }
                return stk.toString();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3174.%20Clear%20Digits
     */
    public static class Method2 {
        public static class Solution {
          public String clearDigits(String s) {
            StringBuilder sb = new StringBuilder();

            for (final char c : s.toCharArray())
              if (Character.isDigit(c))
                // Since `sb` only contains non-digit characters, popping the last
                // character is equivalent to deleting the closest non-digit character.
                sb.setLength(sb.length() - 1);
              else
                sb.append(c);

            return sb.toString();
          }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3174.java
     */
    public static class Method3 {
        public static class Solution {
        public String clearDigits(String s) {
            Deque<Character> stack = new LinkedList<>();
            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) {
                    if (!stack.isEmpty()) {
                        Deque<Character> temp = new LinkedList<>();
                        // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                        while (!stack.isEmpty() && Character.isDigit(stack.peekLast())) {
                            temp.addLast(stack.pollLast());
                        }
                        if (!stack.isEmpty() && !Character.isDigit(stack.peekLast())) {
                            stack.pollLast();
                            while (!temp.isEmpty()) {
                                stack.addLast(temp.pollLast());
                            }
                        }
                    }
                } else {
                    stack.addLast(c);
                }
            }
            StringBuilder sb = new StringBuilder();
            while (!stack.isEmpty()) {
                sb.append(stack.pollLast());
            }
            return sb.reverse().toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3174, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3174,\"name\":\"clearDigits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\"],\"expected\":\"abc\"},{\"inputs\":[\"cb34\"],\"expected\":\"\"}]}";
}
