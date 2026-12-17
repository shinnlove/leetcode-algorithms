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
 * LeetCode 1790 · 仅执行一次字符串交换能否使两个字符串相等 / Check if One String Swap Can Make Strings Equal · Easy
 * 配套笔记  ../LT_1790_字符串专项_仅执行一次字符串交换能否使两个字符串相等.md
 * 手算样例 1（参数列表 → 参考结果）  ["bank","kanb"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #943
 * https://leetcode.cn/problems/check-if-one-string-swap-can-make-strings-equal/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1790.Check%20if%20One%20String%20Swap%20Can%20Make%20Strings%20Equal/README.md
 */
public class LT1790CheckIfOneStringSwapCanMakeStringsEqual {
    public boolean areAlmostEqual(String s1, String s2) {
        return new Method1.Solution().areAlmostEqual(s1, s2);
    }

    /**
     * 解法 1 · 计数
     * 至多交换 $s1$ 中两个位置使其等于 $s2$。差异位置只能是 $0$ 个（已相等）或 $2$ 个（正好互换）。 扫描记下至多两处不同的字符对：超过两处，或第二处不能与第一处对调，则失败。恰好一处不同也无法靠一次交换修复。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1790.Check%20if%20One%20String%20Swap%20Can%20Make%20Strings%20Equal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean areAlmostEqual(String s1, String s2) {
                int cnt = 0;
                char c1 = 0, c2 = 0;
                for (int i = 0; i < s1.length(); ++i) {
                    char a = s1.charAt(i), b = s2.charAt(i);
                    if (a != b) {
                        if (++cnt > 2 || (cnt == 2 && (a != c2 || b != c1))) {
                            return false;
                        }
                        // 样例 1 中，观察本行执行后 c1 的变化（节选）  b → k。
                        c1 = a;
                        c2 = b;
                    }
                }
                return cnt != 1;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1790.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean areAlmostEqual(String s1, String s2) {
            if (s1.equals(s2)) {
                return true;
            }
            for (int i = 0; i < s1.length(); i++) {
                for (int j = 0; j < i; j++) {
                    // 样例 1 中，观察本行执行后 newS1 的变化（节选）  "abnk" → "nabk" → "bnak" → "kanb"。
                    String newS1 = swap(s1, i, j);
                    if (newS1.equals(s2)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private String swap(String str, int i, int j) {
            char c = str.charAt(i);
            StringBuilder sb = new StringBuilder(str);
            sb.replace(i, i + 1, str.charAt(j) + "");
            sb.replace(j, j + 1, "" + c);
            return sb.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1790, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1790,\"name\":\"areAlmostEqual\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"bank\",\"kanb\"],\"expected\":true},{\"inputs\":[\"attack\",\"defend\"],\"expected\":false},{\"inputs\":[\"kelb\",\"kelb\"],\"expected\":true},{\"inputs\":[\"abcd\",\"dcba\"],\"expected\":false}]}";
}
