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
 * LeetCode 1071 · 字符串的最大公因子 / Greatest Common Divisor of Strings · Easy
 * 配套笔记  ../LT_1071_字符串专项_字符串的最大公因子.md
 * 公共重复单元长度受最大公约数约束。
 * 手算样例 1（参数列表 → 参考结果）  ["ABCABC","ABC"] → "ABC"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #169
 * https://leetcode.cn/problems/greatest-common-divisor-of-strings/
 * 数学、Iteration (空间压缩)、Greatest Common Divisor (空间压缩)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1071.Greatest%20Common%20Divisor%20of%20Strings/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/greatest-common-divisor-of-strings.md
 */
public class LT1071GreatestCommonDivisorOfStrings {
    public String gcdOfStrings(String str1, String str2) {
        return new Method1.Solution().gcdOfStrings(str1, str2);
    }

    public String gcdOfStringsV2(String str1, String str2) {
        return new Method2.Solution().gcdOfStrings(str1, str2);
    }

    public String gcdOfStringsV3(String str1, String str2) {
        return new Method3.Solution().gcdOfStrings(str1, str2);
    }

    /**
     * 解法 1 · 数学
     * 枚举仍要按长度尝试多种前缀。若存在公因子，则 $s_1+s_2=s_2+s_1$，且最长因子长度恰为 $\gcd(|s_1|,|s_2|)$。 先判断拼接交换是否相等，再直接取 $s_1$ 的前 $\gcd$ 个字符，省去逐长度验证。 若存在公因子串，则 $s_1+s_2=s_2+s_1$。此时最长公因子串的长度等于 $\gcd(|s_1|,|s_2|)$。
     * 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为两个字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1071.Greatest%20Common%20Divisor%20of%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String gcdOfStrings(String str1, String str2) {
                if (!(str1 + str2).equals(str2 + str1)) {
                    return "";
                }
                int len = gcd(str1.length(), str2.length());
                return str1.substring(0, len);
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 2 · 迭代推进 (空间压缩)
     * Instead of constructing repeated strings and comparing them (which uses extra space), we can validate a candidate divisor by checking character-by-character using modular indexing. Each character at position `i` should match the character at position `i % l` in the candidate prefix.
     * 时间: O(min(m, n) * (m + n)) 空间: O(g) for the output string.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/greatest-common-divisor-of-strings.md
     */
    public static class Method2 {
        public static class Solution {
            public String gcdOfStrings(String str1, String str2) {
                int m = str1.length(), n = str2.length();
                // 边界自测  令 m 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (m < n) {
                    String temp = str1;
                    str1 = str2;
                    str2 = temp;
                    int tempLen = m;
                    m = n;
                    n = tempLen;
                }

                for (int l = n; l > 0; l--) {
                    if (m % l != 0 || n % l != 0) {
                        continue;
                    }

                    boolean valid = true;
                    for (int i = 0; i < m; i++) {
                        if (str1.charAt(i) != str2.charAt(i % l)) {
                            valid = false;
                            break;
                        }
                    }
                    if (!valid) continue;

                    for (int i = l; i < n; i++) {
                        if (str2.charAt(i) != str2.charAt(i % l)) {
                            valid = false;
                            break;
                        }
                    }
                    if (valid) {
                        return str2.substring(0, l);
                    }
                }

                return "";
            }
        }
    }

    /**
     * 解法 3 · Greatest Common Divisor (空间压缩)
     * We can avoid the concatenation check (which requires O(m+n) space) by directly validating the divisor property. Compute the GCD of the lengths, then verify that every character in both strings matches the corresponding character in the first `g` characters, using modular indexing.
     * 时间: O(m + n) 空间: O(g) for the output string.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/greatest-common-divisor-of-strings.md
     */
    public static class Method3 {
        public static class Solution {
            public String gcdOfStrings(String str1, String str2) {
                int g = gcd(str1.length(), str2.length());

                for (int i = 0; i < str1.length(); i++) {
                    if (str1.charAt(i) != str1.charAt(i % g)) {
                        return "";
                    }
                }

                for (int i = 0; i < str2.length(); i++) {
                    if (str2.charAt(i) != str1.charAt(i % g)) {
                        return "";
                    }
                }

                return str1.substring(0, g);
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1071, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1071,\"name\":\"gcdOfStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ABCABC\",\"ABC\"],\"expected\":\"ABC\"},{\"inputs\":[\"ABABAB\",\"ABAB\"],\"expected\":\"AB\"},{\"inputs\":[\"LEET\",\"CODE\"],\"expected\":\"\"},{\"inputs\":[\"AAAAAB\",\"AAA\"],\"expected\":\"\"}]}";
}
