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
 * LeetCode 482 · 密钥格式化 / License Key Formatting · Easy
 * 配套笔记  ../LT_0482_字符串专项_密钥格式化.md
 * 手算样例 1（参数列表 → 参考结果）  ["5F3Z-2e-9-w",4] → "5F3Z-2E9W"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1883
 * https://leetcode.cn/problems/license-key-formatting/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0482.License%20Key%20Formatting/README.md
 */
public class LT0482LicenseKeyFormatting {
    public String licenseKeyFormatting(String s, int k) {
        return new Method1.Solution().licenseKeyFormatting(s, k);
    }

    /**
     * 解法 1 · 模拟
     * 去掉旧破折号后，从右每 $k$ 个字符一组，第一组可以更短，字母须大写。从右扫描再反转也可以，但要先知道第一组长度。 有效字符个数对 $k$ 取模得到第一组长度（模为 $0$ 则整组为 $k$）。从左写入大写，计数用尽就加破折号并重置为 $k$，最后去掉可能多写的尾部破折号。 第一组长度先算出来，从左输出就能保持「首组较短」而不用二次反转。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0482.License%20Key%20Formatting/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String licenseKeyFormatting(String s, int k) {
                int n = s.length();
                int cnt = (int) (n - s.chars().filter(ch -> ch == '-').count()) % k;
                if (cnt == 0) {
                    cnt = k;
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    char c = s.charAt(i);
                    if (c == '-') {
                        continue;
                    }
                    ans.append(Character.toUpperCase(c));
                    --cnt;
                    if (cnt == 0) {
                        cnt = k;
                        if (i != n - 1) {
                            ans.append('-');
                        }
                    }
                }
                if (ans.length() > 0 && ans.charAt(ans.length() - 1) == '-') {
                    ans.deleteCharAt(ans.length() - 1);
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(482, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":482,\"name\":\"licenseKeyFormatting\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"5F3Z-2e-9-w\",4],\"expected\":\"5F3Z-2E9W\"},{\"inputs\":[\"2-5g-3-J\",2],\"expected\":\"2-5G-3J\"}]}";
}
