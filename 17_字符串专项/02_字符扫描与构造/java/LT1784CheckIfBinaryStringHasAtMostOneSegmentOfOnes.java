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
 * LeetCode 1784 · 检查二进制字符串字段 / Check if Binary String Has at Most One Segment of Ones · Easy
 * 配套笔记  ../LT_1784_字符串专项_检查二进制字符串字段.md
 * 手算样例 1（参数列表 → 参考结果）  ["1001"] → false
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1653
 * https://leetcode.cn/problems/check-if-binary-string-has-at-most-one-segment-of-ones/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1784.Check%20if%20Binary%20String%20Has%20at%20Most%20One%20Segment%20of%20Ones/README.md
 */
public class LT1784CheckIfBinaryStringHasAtMostOneSegmentOfOnes {
    public boolean checkOnesSegment(String s) {
        return new Method1.Solution().checkOnesSegment(s);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 串以 $1$ 开头且无前导零。多于一段 $1$ 当且仅当中间出现过 $0$ 之后又出现 $1$，即存在子串 $01$。 判断 $01$ 是否出现即可，不必分段计数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1784.Check%20if%20Binary%20String%20Has%20at%20Most%20One%20Segment%20of%20Ones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkOnesSegment(String s) {
                return !s.contains("01");
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1784, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1784,\"name\":\"checkOnesSegment\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1001\"],\"expected\":false},{\"inputs\":[\"110\"],\"expected\":true}]}";
}
