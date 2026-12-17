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
 * LeetCode 1446 · 连续字符 / Consecutive Characters · Easy
 * 配套笔记  ../LT_1446_字符串专项_连续字符.md
 * 手算样例 1（参数列表 → 参考结果）  ["leetcode"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1468
 * https://leetcode.cn/problems/consecutive-characters/
 * 遍历计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1446.Consecutive%20Characters/README.md
 */
public class LT1446ConsecutiveCharacters {
    public int maxPower(String s) {
        return new Method1.Solution().maxPower(s);
    }

    /**
     * 解法 1 · 遍历计数
     * $n≤ 500$，一遍扫描统计当前相同字符的连续长度 $t$，遇不同字符则重置，维护最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1446.Consecutive%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxPower(String s) {
                int ans = 1, t = 1;
                for (int i = 1; i < s.length(); ++i) {
                    if (s.charAt(i) == s.charAt(i - 1)) {
                        // ans 是滚动维护的历史最大值。新候选 ++t 不能改进时保留原值。
                        ans = Math.max(ans, ++t);
                    } else {
                        t = 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1446, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1446,\"name\":\"maxPower\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leetcode\"],\"expected\":2},{\"inputs\":[\"abbcccddddeeeeedcba\"],\"expected\":5}]}";
}
