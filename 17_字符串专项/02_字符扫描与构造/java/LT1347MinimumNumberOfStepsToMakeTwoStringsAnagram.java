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
 * LeetCode 1347 · 制造字母异位词的最小步骤数 / Minimum Number of Steps to Make Two Strings Anagram · Medium
 * 配套笔记  ../LT_1347_字符串专项_制造字母异位词的最小步骤数.md
 * 手算样例 1（参数列表 → 参考结果）  ["bab","aba"] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1759
 * https://leetcode.cn/problems/minimum-number-of-steps-to-make-two-strings-anagram/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1347.Minimum%20Number%20of%20Steps%20to%20Make%20Two%20Strings%20Anagram/README.md
 */
public class LT1347MinimumNumberOfStepsToMakeTwoStringsAnagram {
    public int minSteps(String s, String t) {
        return new Method1.Solution().minSteps(s, t);
    }

    /**
     * 解法 1 · 计数
     * 等长串 $t$ 改成 $s$ 的字母异位词，每次改一个字符。需要改的次数等于 $t$ 相对 $s$ 多出来的字符数。先统计 $s$ 的频次，再扫 $t$：每见到一个字符就减一，减成负数说明该字符在 $t$ 中超额，计入一步。
     * 时间复杂度 O(m + n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 s 和 t 的长度，而 ／\Sigma／ 是字符集的大小，本题中字符集为小写字母，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1347.Minimum%20Number%20of%20Steps%20to%20Make%20Two%20Strings%20Anagram/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSteps(String s, String t) {
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    // cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[c - 'a']++;
                }
                int ans = 0;
                for (char c : t.toCharArray()) {
                    if (--cnt[c - 'a'] < 0) {
                        ans++;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1347, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1347,\"name\":\"minSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"bab\",\"aba\"],\"expected\":1},{\"inputs\":[\"leetcode\",\"practice\"],\"expected\":5},{\"inputs\":[\"anagram\",\"mangaar\"],\"expected\":0}]}";
}
