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
 * LeetCode 3612 · 用特殊操作处理字符串 I / Process String with Special Operations I · Medium
 * 配套笔记  ../LT_3612_字符串专项_用特殊操作处理字符串_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["a#b%*"] → "ba"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1341
 * https://leetcode.cn/problems/process-string-with-special-operations-i/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3612.Process%20String%20with%20Special%20Operations%20I/README.md
 */
public class LT3612ProcessStringWithSpecialOperationsI {
    public String processStr(String s) {
        return new Method1.Solution().processStr(s);
    }

    /**
     * 解法 1 · 模拟
     * 操作定义在当前结果串上，字母追加、`*` 删末位、`#` 复制、`%` 反转。 $n$ 不大，直接用列表模拟即可。 `#` 可能使长度倍增，最坏达指数级，但仍是题目允许的物化方式。`*` 在空串上应忽略，避免越界。 按字符顺序执行后拼接列表。同一结构同时支持尾部删除、整段复制与原地反转。
     * 时间复杂度 O(2^n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。最坏情况下，可能会因为 `#` 操作导致 result 的长度每次翻倍，因此时间复杂度是指数级的。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3612.Process%20String%20with%20Special%20Operations%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String processStr(String s) {
                StringBuilder result = new StringBuilder();
                for (char c : s.toCharArray()) {
                    if (Character.isLetter(c)) {
                        result.append(c);
                    } else if (c == '*') {
                        result.setLength(Math.max(0, result.length() - 1));
                    } else if (c == '#') {
                        result.append(result);
                    } else if (c == '%') {
                        result.reverse();
                    }
                }
                return result.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3612, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3612,\"name\":\"processStr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"a#b%*\"],\"expected\":\"ba\"},{\"inputs\":[\"z*#\"],\"expected\":\"\"}]}";
}
