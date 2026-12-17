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
 * LeetCode 3498 · 字符串的反转度 / Reverse Degree of a String · Easy
 * 配套笔记  ../LT_3498_字符串专项_字符串的反转度.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc"] → 148
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1221
 * https://leetcode.cn/problems/reverse-degree-of-a-string/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3498.Reverse%20Degree%20of%20a%20String/README.md
 */
public class LT3498ReverseDegreeOfAString {
    public int reverseDegree(String s) {
        return new Method1.Solution().reverseDegree(s);
    }

    /**
     * 解法 1 · 模拟
     * 反转度定义为：字母在倒序字母表中的序号乘以它的 $1$ 起始下标，再求和。 $|s|≤ 1000$，一遍扫描即可。 $a$ 对应 $26$， $z$ 对应 $1$，即 $26-(ord(c)-ord(a))$。 枚举 $(i,c)$（ $i$ 从 $1$ 计），累加 $i$ 与该序号之积。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3498.Reverse%20Degree%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int reverseDegree(String s) {
                int n = s.length();
                int ans = 0;
                for (int i = 1; i <= n; ++i) {
                    int x = 26 - (s.charAt(i - 1) - 'a');
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  26 → 76 → 148。
                    ans += i * x;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3498, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3498,\"name\":\"reverseDegree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\"],\"expected\":148},{\"inputs\":[\"zaza\"],\"expected\":160}]}";
}
