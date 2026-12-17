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
 * LeetCode 2914 · 使二进制字符串变美丽的最少修改次数 / Minimum Number of Changes to Make Binary String Beautiful · Medium
 * 配套笔记  ../LT_2914_字符串专项_使二进制字符串变美丽的最少修改次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["1001"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1438
 * https://leetcode.cn/problems/minimum-number-of-changes-to-make-binary-string-beautiful/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2914.Minimum%20Number%20of%20Changes%20to%20Make%20Binary%20String%20Beautiful/README.md
 */
public class LT2914MinimumNumberOfChangesToMakeBinaryStringBeautiful {
    public int minChanges(String s) {
        return new Method1.Solution().minChanges(s);
    }

    /**
     * 解法 1 · 计数
     * 美丽串须能分成若干长度为 $2$ 的相等片段，且划分是固定的： $(s[0],s[1])$、 $(s[2],s[3])$ 等互不影响。跨对修改不会减少某一对内部的代价。 因此只需检查每个奇数下标是否与前一字符相同，不同则改一次。 $n ≤ 10^5$，一次步长为 $2$ 的扫描即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2914.Minimum%20Number%20of%20Changes%20to%20Make%20Binary%20String%20Beautiful/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minChanges(String s) {
                int ans = 0;
                for (int i = 1; i < s.length(); i += 2) {
                    if (s.charAt(i) != s.charAt(i - 1)) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2914, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2914,\"name\":\"minChanges\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1001\"],\"expected\":2},{\"inputs\":[\"10\"],\"expected\":1},{\"inputs\":[\"0000\"],\"expected\":0}]}";
}
