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
 * LeetCode 2414 · 最长的字母序连续子字符串的长度 / Length of the Longest Alphabetical Continuous Substring · Medium
 * 配套笔记  ../LT_2414_字符串专项_最长的字母序连续子字符串的长度.md
 * 手算样例 1（参数列表 → 参考结果）  ["abacaba"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1556
 * https://leetcode.cn/problems/length-of-the-longest-alphabetical-continuous-substring/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2414.Length%20of%20the%20Longest%20Alphabetical%20Continuous%20Substring/README.md
 */
public class LT2414LengthOfTheLongestAlphabeticalContinuousSubstring {
    public int longestContinuousSubstring(String s) {
        return new Method1.Solution().longestContinuousSubstring(s);
    }

    /**
     * 解法 1 · 一次遍历
     * 连续字母序子串， $n ≤ 10^5$，枚举左右端点多余。相邻字符的 ASCII 差为 $1$ 则当前段延长，否则重置长度为 $1$，一遍扫描记录最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2414.Length%20of%20the%20Longest%20Alphabetical%20Continuous%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestContinuousSubstring(String s) {
                int ans = 1, cnt = 1;
                for (int i = 1; i < s.length(); ++i) {
                    if (s.charAt(i) - s.charAt(i - 1) == 1) {
                        // ans 是滚动维护的历史最大值。新候选 ++cnt 不能改进时保留原值。
                        ans = Math.max(ans, ++cnt);
                    } else {
                        cnt = 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2414, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2414,\"name\":\"longestContinuousSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abacaba\"],\"expected\":2},{\"inputs\":[\"abcde\"],\"expected\":5}]}";
}
