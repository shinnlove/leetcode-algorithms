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
 * LeetCode 2315 · 统计星号 / Count Asterisks · Easy
 * 配套笔记  ../LT_2315_字符串专项_统计星号.md
 * 手算样例 1（参数列表 → 参考结果）  ["l|*e*et|c**o|*de|"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1991
 * https://leetcode.cn/problems/count-asterisks/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2315.Count%20Asterisks/README.md
 */
public class LT2315CountAsterisks {
    public int countAsterisks(String s) {
        return new Method1.Solution().countAsterisks(s);
    }

    /**
     * 解法 1 · 模拟
     * 竖线成对出现，只需统计不在任何一对之间的星号。 $s$ 长度不超过 $1000$，一次扫描足够。 用开关 $ok$ 表示当前是否处于成对竖线之外。遇到 `|` 翻转开关，遇到 `*` 仅在开关打开时计数。无需真正切分字符串。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2315.Count%20Asterisks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countAsterisks(String s) {
                int ans = 0;
                for (int i = 0, ok = 1; i < s.length(); ++i) {
                    char c = s.charAt(i);
                    if (c == '*') {
                        ans += ok;
                    } else if (c == '|') {
                        // 样例 1 中，观察本行执行后 ok 的变化（节选）  0 → 1 → 0 → 1。
                        ok ^= 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2315, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2315,\"name\":\"countAsterisks\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"l|*e*et|c**o|*de|\"],\"expected\":2},{\"inputs\":[\"iamprogrammer\"],\"expected\":0},{\"inputs\":[\"yo|uar|e**|b|e***au|tifu|l\"],\"expected\":5}]}";
}
