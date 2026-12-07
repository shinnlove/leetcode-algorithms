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
