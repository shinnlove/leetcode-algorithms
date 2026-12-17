package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.List;
import java.util.ArrayList;
import java.util.TreeSet;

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
 * LeetCode 1796 · 字符串中第二大的数字 / Second Largest Digit in a String · Easy
 * 配套笔记  ../LT_1796_字符串专项_字符串中第二大的数字.md
 * 手算样例 1（参数列表 → 参考结果）  ["dfa12321afd"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1528
 * https://leetcode.cn/problems/second-largest-digit-in-a-string/
 * 一次遍历、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1796.Second%20Largest%20Digit%20in%20a%20String/README.md
 */
public class LT1796SecondLargestDigitInAString {
    public int secondHighest(String s) {
        return new Method1.Solution().secondHighest(s);
    }

    public int secondHighestV2(String s) {
        return new Method2.Solution().secondHighest(s);
    }

    /**
     * 解法 1 · 一次遍历
     * 只要数字中严格第二大的值，没有则 $-1$。一遍扫描维护最大 $a$ 与次大 $b$ 即可。 遇到更大数字则次大接过原最大；介于两者之间则只更新次大。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1796.Second%20Largest%20Digit%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int secondHighest(String s) {
                int a = -1, b = -1;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (Character.isDigit(c)) {
                        int v = c - '0';
                        // 边界自测  令 v 恰好等于 a，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (v > a) {
                            b = a;
                            a = v;
                        } else if (v > b && v < a) {
                            b = v;
                        }
                    }
                }
                return b;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 也可以用十位掩码记录出现过的数字，再从高位找第二个置位，不必同时维护两个变量。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1796.Second%20Largest%20Digit%20in%20a%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int secondHighest(String s) {
                int mask = 0;
                for (int i = 0; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (Character.isDigit(c)) {
                        // 样例 1 中，观察本行执行后 mask 的变化（节选）  2 → 6 → 14 → 14。
                        mask |= 1 << (c - '0');
                    }
                }
                for (int i = 9, cnt = 0; i >= 0; --i) {
                    if (((mask >> i) & 1) == 1 && ++cnt == 2) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }


    /**
     * 解法 3 · 字符排序键、有序索引实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1796.java
     */
    public static class Method3 {
        public static class Solution {
        public int secondHighest(String s) {
            TreeSet<Integer> set = new TreeSet<>();
            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) {
                    // 样例 1 中，观察本行执行后 set 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3]。
                    set.add(Character.getNumericValue(c));
                }
            }
            if (set.isEmpty() || set.size() == 1) {
                return -1;
            }
            List<Integer> list = new ArrayList<>(set);
            return list.get(list.size() - 2);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1796, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1796,\"name\":\"secondHighest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"dfa12321afd\"],\"expected\":2},{\"inputs\":[\"abc1111\"],\"expected\":-1}]}";
}
