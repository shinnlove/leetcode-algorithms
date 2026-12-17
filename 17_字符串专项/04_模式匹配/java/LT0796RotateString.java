package com.shinnlove.springall.algorithm.leetcode.string_17.matching;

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
 * LeetCode 796 · 旋转字符串 / Rotate String · Easy
 * 配套笔记  ../LT_0796_字符串专项_旋转字符串.md
 * 旋转关系可转为 s+s 中的子串匹配。
 * 手算样例 1（参数列表 → 参考结果）  ["abcde","cdeab"] → true
 * 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
 * 17_字符串专项 / 04_模式匹配 · 全局 #272
 * https://leetcode.cn/problems/rotate-string/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0796.Rotate%20String/README.md
 */
public class LT0796RotateString {
    public boolean rotateString(String s, String goal) {
        return new Method1.Solution().rotateString(s, goal);
    }

    /**
     * 解法 1 · 双倍串中的子串匹配
     * 判断 $goal$ 是否为 $s$ 的旋转。长度不同则否；否则 $goal$ 必是 $s+s$ 的子串，一次查找即可。
     * 拼接后做子串匹配。朴素匹配最坏 O(n²)，采用线性匹配可到 O(n)；拼接占 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0796.Rotate%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean rotateString(String s, String goal) {
                return s.length() == goal.length() && (s + s).contains(goal);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0796_rotate_string/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private boolean check(String s, String goal, int i) {
                int j = 0;
                int len = goal.length();
                // 边界自测  令 j 恰好等于 len，不会进入循环体。若改变比较符号，最小反例是什么？
                while (j < len) {
                    if (i == len) {
                        i = 0;
                    }
                    if (s.charAt(i) != goal.charAt(j)) {
                        return false;
                    }
                    j++;
                    i++;
                }
                return true;
            }

            public boolean rotateString(String s, String goal) {
                if (s.length() != goal.length()) {
                    return false;
                }
                int len = s.length();
                if (s.charAt(0) == goal.charAt(0) && !s.equals(goal)) {
                    return false;
                }
                for (int i = 0; i < len; i++) {
                    if (s.charAt(i) == goal.charAt(0) && check(s, goal, i)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(796, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":796,\"name\":\"rotateString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcde\",\"cdeab\"],\"expected\":true},{\"inputs\":[\"abcde\",\"abced\"],\"expected\":false}]}";
}
