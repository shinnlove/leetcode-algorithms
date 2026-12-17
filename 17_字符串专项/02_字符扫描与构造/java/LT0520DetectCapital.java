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
 * LeetCode 520 · 检测大写字母 / Detect Capital · Easy
 * 配套笔记  ../LT_0520_字符串专项_检测大写字母.md
 * 手算样例 1（参数列表 → 参考结果）  ["USA"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1194
 * https://leetcode.cn/problems/detect-capital/
 * 统计大写字母的个数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0520.Detect%20Capital/README.md
 */
public class LT0520DetectCapital {
    public boolean detectCapitalUse(String word) {
        return new Method1.Solution().detectCapitalUse(word);
    }

    /**
     * 解法 1 · 统计大写字母的个数
     * 合法大小写只有三种：全小写、全大写、或仅首字母大写。扫描一遍统计大写个数即可区分。 大写个数为 $0$ 或等于长度，或恰好为 $1$ 且首字母大写，三者之一即合法。无需多次正则或复制字符串。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 word 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0520.Detect%20Capital/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean detectCapitalUse(String word) {
                int cnt = 0;
                for (char c : word.toCharArray()) {
                    if (Character.isUpperCase(c)) {
                        ++cnt;
                    }
                }
                return cnt == 0 || cnt == word.length()
                    || (cnt == 1 && Character.isUpperCase(word.charAt(0)));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(520, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":520,\"name\":\"detectCapitalUse\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"USA\"],\"expected\":true},{\"inputs\":[\"FlaG\"],\"expected\":false}]}";
}
