package com.shinnlove.springall.algorithm.leetcode.string_17.matching;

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
 * LeetCode 1392 · 最长快乐前缀 / Longest Happy Prefix · Hard
 * 配套笔记  ../LT_1392_字符串专项_最长快乐前缀.md
 * 手算样例 1（参数列表 → 参考结果）  ["level"] → "l"
 * 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
 * 17_字符串专项 / 04_模式匹配 · 全局 #685
 * https://leetcode.cn/problems/longest-happy-prefix/
 * 字符串哈希、KMP 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1392.Longest%20Happy%20Prefix/README.md
 */
public class LT1392LongestHappyPrefix {
    public String longestPrefix(String s) {
        return new Method1.Solution().longestPrefix(s);
    }

    public String longestPrefixV2(String s) {
        return new Method2.Solution().longestPrefix(s);
    }

    /**
     * 解法 1 · 字符串哈希
     * 最长真前缀且同时为后缀。 $n ≤ 10^5$ 时从短到长逐一比较是平方级。从最长的真前缀开始，检查 $s[:-i]$ 是否等于 $s[i:]$，第一次相等即为最长快乐前缀；若都不相等则空串。 字符串哈希是把一个任意长度的字符串映射成一个非负整数，并且其冲突的概率几乎为 0。字符串哈希用于计算字符串哈希值，快速判断两个字符串是否相等。 取一固定值 BASE，把字符串看作是 BASE 进制数，并分配一个大于 0 的数值，代表每种字符。一般来说，我们分配的数值都远小于 BASE。例如，对于小写字母构成的字符串，可以令 a=1, b=2, ..., z=26。取一固定值 MOD，求出该 BASE 进制对 M 的余数，作为该字符串的 hash 值。 一般来说，取 BASE=131 或者 BASE=13331，此时 hash 值产生的冲突概率极低。只要两个字符串 hash 值相同，我们就认为两个字符串是相等的。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1392.Longest%20Happy%20Prefix/README.md
     */
    public static class Method1 {
        public static class Solution {
            private long[] p;
            private long[] h;

            public String longestPrefix(String s) {
                // 最长真前缀且同时为后缀。 n \le 10^5 时从短到长逐一比较是平方级。从最长的真前缀开始，检查 s[:-i] 是否等于 s[i:]，第一次相等即为最长快乐前缀；若都不相等则空串。
                int base = 131;
                int n = s.length();
                p = new long[n + 10];
                h = new long[n + 10];
                p[0] = 1;
                for (int i = 0; i < n; ++i) {
                    p[i + 1] = p[i] * base;
                    h[i + 1] = h[i] * base + s.charAt(i);
                }
                for (int l = n - 1; l > 0; --l) {
                    if (get(1, l) == get(n - l + 1, n)) {
                        return s.substring(0, l);
                    }
                }
                return "";
            }

            private long get(int l, int r) {
                return h[r] - h[l - 1] * p[r - l + 1];
            }
        }
    }

    /**
     * 解法 2 · KMP 算法
     * 逐长度比较最坏仍要扫完整段。KMP 的 $next$ 数组恰为「真前缀等于真后缀」的最长长度：在 $s$ 末尾加分隔符后求 $next$，末位即为所求长度，线性完成。 根据题目描述，我们需要找到一个字符串的最长快乐前缀，即找到一个字符串的最长前缀，使得这个前缀同时也是这个字符串的后缀。我们可以使用 KMP 算法来解决这个问题。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1392.Longest%20Happy%20Prefix/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String longestPrefix(String s) {
                // 逐长度比较最坏仍要扫完整段。KMP 的 next 数组恰为「真前缀等于真后缀」的最长长度：在 s 末尾加分隔符后求 next，末位即为所求长度，线性完成。
                s += "#";
                int n = s.length();
                int[] next = new int[n];
                next[0] = -1;
                for (int i = 2, j = 0; i < n;) {
                    if (s.charAt(i - 1) == s.charAt(j)) {
                        next[i++] = ++j;
                    } else if (j > 0) {
                        j = next[j];
                    } else {
                        next[i++] = 0;
                    }
                }
                return s.substring(0, next[n - 1]);
            }
        }
    }


    /**
     * 解法 3 · 前缀或后缀表、字符编码表、递归调用实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1392.%20Longest%20Happy%20Prefix
     */
    public static class Method3 {
        public static class Solution {
          public String longestPrefix(String s) {
            final int BASE = 26;
            final long HASH = 8_417_508_174_513L;
            final int n = s.length();
            int maxLength = 0;
            long pow = 1;
            long prefixHash = 0; // the hash of s[0..i]
            long suffixHash = 0; // the hash of s[j..n)

            for (int i = 0, j = n - 1; i < n - 1; ++i, --j) {
              // 样例 1 中，观察本行执行后 prefixHash 的变化（节选）  11 → 290 → 7561 → 196590。
              prefixHash = (prefixHash * BASE + val(s.charAt(i))) % HASH;
              suffixHash = (val(s.charAt(j)) * pow + suffixHash) % HASH;
              pow = pow * BASE % HASH;
              if (prefixHash == suffixHash)
                maxLength = i + 1;
            }

            return s.substring(0, maxLength);
          }

          private int val(char c) {
            return c - 'a';
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1392, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1392,\"name\":\"longestPrefix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"level\"],\"expected\":\"l\"},{\"inputs\":[\"ababab\"],\"expected\":\"abab\"}]}";
}
