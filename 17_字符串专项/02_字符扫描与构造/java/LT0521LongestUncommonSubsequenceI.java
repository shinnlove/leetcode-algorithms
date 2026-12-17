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
 * LeetCode 521 · 最长特殊序列 Ⅰ / Longest Uncommon Subsequence I · Easy
 * 配套笔记  ../LT_0521_字符串专项_最长特殊序列_Ⅰ.md
 * 手算样例 1（参数列表 → 参考结果）  ["aba","cdc"] → 3
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1428
 * https://leetcode.cn/problems/longest-uncommon-subsequence-i/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0521.Longest%20Uncommon%20Subsequence%20I/README.md
 */
public class LT0521LongestUncommonSubsequenceI {
    public int findLUSlength(String a, String b) {
        return new Method1.Solution().findLUSlength(a, b);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 子序列通过删字符得到。两串若完全相同，删完后仍彼此是对方的子序列，不存在「独有」的非空子序列。 若两串不等，较长者本身不可能是较短者的子序列，其长度就是最长独有子序列。比较长度并判断相等即可，不必枚举子序列。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 a 和 b 中较长的字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0521.Longest%20Uncommon%20Subsequence%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLUSlength(String a, String b) {
                return a.equals(b) ? -1 : Math.max(a.length(), b.length());
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(521, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":521,\"name\":\"findLUSlength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aba\",\"cdc\"],\"expected\":3},{\"inputs\":[\"aaa\",\"bbb\"],\"expected\":3},{\"inputs\":[\"aaa\",\"aaa\"],\"expected\":-1}]}";
}
