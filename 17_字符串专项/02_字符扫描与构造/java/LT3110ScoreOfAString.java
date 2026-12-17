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
 * LeetCode 3110 · 字符串的分数 / Score of a String · Easy
 * 配套笔记  ../LT_3110_字符串专项_字符串的分数.md
 * 手算样例 1（参数列表 → 参考结果）  ["hello"] → 13
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #877
 * https://leetcode.cn/problems/score-of-a-string/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3110.Score%20of%20a%20String/README.md
 */
public class LT3110ScoreOfAString {
    public int scoreOfString(String s) {
        return new Method1.Solution().scoreOfString(s);
    }

    /**
     * 解法 1 · 模拟
     * 分数定义为相邻字符 ASCII 差的绝对值之和，定义本身已是一遍线性扫描。 $n$ 的规模下无需预处理或分段。相邻对互不依赖，直接累加即可。 因此对 $s$ 的相邻字符取 `ord` 后求绝对差并求和。时间和额外空间均为线性与常数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3110.Score%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int scoreOfString(String s) {
                int ans = 0;
                for (int i = 1; i < s.length(); ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  3 → 10 → 10 → 13。
                    ans += Math.abs(s.charAt(i - 1) - s.charAt(i));
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3110, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3110,\"name\":\"scoreOfString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"hello\"],\"expected\":13},{\"inputs\":[\"zaz\"],\"expected\":50}]}";
}
