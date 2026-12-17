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
 * LeetCode 3271 · 哈希分割字符串 / Hash Divided String · Medium
 * 配套笔记  ../LT_3271_字符串专项_哈希分割字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd",2] → "bf"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1865
 * https://leetcode.cn/problems/hash-divided-string/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3271.Hash%20Divided%20String/README.md
 */
public class LT3271HashDividedString {
    public String stringHash(String s, int k) {
        return new Method1.Solution().stringHash(s, k);
    }

    /**
     * 解法 1 · 模拟
     * 把 $s$ 每 $k$ 个字符映射成一个字母： $\sum (s_j-a) \bmod 26$。 $n≤ 1000$ 且 $n$ 能被 $k$ 整除，按块模拟即可。 步长 $k$ 切开，块内累加码点再取模，转回字符。线性一遍。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3271.Hash%20Divided%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String stringHash(String s, int k) {
                StringBuilder ans = new StringBuilder();
                int n = s.length();
                for (int i = 0; i < n; i += k) {
                    int t = 0;
                    for (int j = i; j < i + k; ++j) {
                        t += s.charAt(j) - 'a';
                    }
                    // 样例 1 中，观察本行执行后 hashedChar 的变化（节选）  1 → 5。
                    int hashedChar = t % 26;
                    ans.append((char) ('a' + hashedChar));
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3271, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3271,\"name\":\"stringHash\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",2],\"expected\":\"bf\"},{\"inputs\":[\"mxz\",3],\"expected\":\"i\"}]}";
}
