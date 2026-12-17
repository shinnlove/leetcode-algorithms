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
 * LeetCode 1758 · 生成交替二进制字符串的最少操作数 / Minimum Changes To Make Alternating Binary String · Easy
 * 配套笔记  ../LT_1758_字符串专项_生成交替二进制字符串的最少操作数.md
 * 手算样例 1（参数列表 → 参考结果）  ["0100"] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1600
 * https://leetcode.cn/problems/minimum-changes-to-make-alternating-binary-string/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1758.Minimum%20Changes%20To%20Make%20Alternating%20Binary%20String/README.md
 */
public class LT1758MinimumChangesToMakeAlternatingBinaryString {
    public int minOperations(String s) {
        return new Method1.Solution().minOperations(s);
    }

    /**
     * 解法 1 · 一次遍历
     * 目标只有两种交替串： $0101\ldots$ 与 $1010\ldots$。对其中一种的修改次数为 $cnt$，另一种恰为 $n-cnt$。 一次遍历统计与 $0101\ldots$ 的差异，答案取 $cnt$ 与 $n-cnt$ 的较小者。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1758.Minimum%20Changes%20To%20Make%20Alternating%20Binary%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(String s) {
                int cnt = 0, n = s.length();
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 cnt 的变化（节选）  0 → 0 → 0 → 1。
                    cnt += (s.charAt(i) != "01".charAt(i & 1) ? 1 : 0);
                }
                return Math.min(cnt, n - cnt);
            }
        }
    }


    /**
     * 解法 2 · 字符排序键、递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1758_minimum_changes_to_make_alternating_binary_string/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(String s) {
                return Math.min(countFlips(s, '0'), countFlips(s, '1'));
            }

            private int countFlips(String s, char next) {
                int count = 0;
                for (char c : s.toCharArray()) {
                    if (next != c) {
                        count++;
                    }
                    // 样例 1 中，观察本行执行后 next 的变化（节选）  1 → 0 → 1 → 0。
                    next = (next == '0') ? '1' : '0';
                }
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1758, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1758,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"0100\"],\"expected\":1},{\"inputs\":[\"10\"],\"expected\":0},{\"inputs\":[\"1111\"],\"expected\":2}]}";
}
