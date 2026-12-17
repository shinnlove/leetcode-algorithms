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
 * LeetCode 3407 · 子字符串匹配模式 / Substring Matching Pattern · Easy
 * 配套笔记  ../LT_3407_字符串专项_子字符串匹配模式.md
 * 手算样例 1（参数列表 → 参考结果）  ["leetcode","ee*e"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1838
 * https://leetcode.cn/problems/substring-matching-pattern/
 * 字符串匹配、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3407.Substring%20Matching%20Pattern/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3407.%20Substring%20Matching%20Pattern
 */
public class LT3407SubstringMatchingPattern {
    public boolean hasMatch(String s, String p) {
        return new Method1.Solution().hasMatch(s, p);
    }

    public boolean hasMatchV2(String s, String p) {
        return new Method2.Solution().hasMatch(s, p);
    }

    /**
     * 解法 1 · 字符串匹配
     * $p$ 中恰有一个 $*$，且 $|s|,|p|≤ 50$，即使回溯也能通过。真正需要保证的是：星号两侧的字面量在 $s$ 中按顺序出现，中间允许任意（含空）间隔。 若把 $p$ 整段当成正则去匹配整串，会把「子串」误写成「全串匹配」。题目只要求 $p$ 替换后是 $s$ 的某个子串。 因此按 $*$ 拆开得到至多两段字面量，从左到右在 $s$ 中依次 $find$，指针只前进不回退。任一段找不到则失败。
     * 时间复杂度 O(nm)，空间复杂度 O(m)。其中 n 和 m 分别是字符串 s 和模式字符串 p 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3407.Substring%20Matching%20Pattern/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasMatch(String s, String p) {
                int i = 0;
                for (String t : p.split("\\*")) {
                    int j = s.indexOf(t, i);
                    if (j == -1) {
                        return false;
                    }
                    i = j + t.length();
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3407.%20Substring%20Matching%20Pattern
     */
    public static class Method2 {
        public static class Solution {
          public boolean hasMatch(String s, String p) {
            final int starPos = p.indexOf('*');
            final String prefix = p.substring(0, starPos);
            final String suffix = p.substring(starPos + 1);
            final int i = s.indexOf(prefix);
            return i != -1 && s.indexOf(suffix, i + prefix.length()) != -1;
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3407_substring_matching_pattern/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public boolean hasMatch(String s, String p) {
                int index = -1;
                for (int i = 0; i < p.length(); i++) {
                    if (p.charAt(i) == '*') {
                        index = i;
                        break;
                    }
                }
                int num1 = fun(s, p.substring(0, index));
                if (num1 == -1) {
                    return false;
                }
                int num2 = fun(s.substring(num1), p.substring(index + 1));
                return num2 != -1;
            }

            private int fun(String s, String k) {
                int n = s.length();
                int m = k.length();
                int j;
                for (int i = 0; i <= n - m; i++) {
                    for (j = 0; j < m; j++) {
                        // 样例 1 中，观察本行执行后 ch1 的变化（节选）  l → e → e → t。
                        char ch1 = s.charAt(j + i);
                        char ch2 = k.charAt(j);
                        if (ch1 != ch2) {
                            break;
                        }
                    }
                    if (j == m) {
                        return i + j;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3407, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3407,\"name\":\"hasMatch\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leetcode\",\"ee*e\"],\"expected\":true},{\"inputs\":[\"car\",\"c*v\"],\"expected\":false},{\"inputs\":[\"luck\",\"u*\"],\"expected\":true}]}";
}
