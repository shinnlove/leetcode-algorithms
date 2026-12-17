package com.shinnlove.springall.algorithm.leetcode.string_17.palindrome;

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
 * LeetCode 214 · 最短回文串 / Shortest Palindrome · Hard
 * 配套笔记  ../LT_0214_字符串专项_最短回文串.md
 * 手算样例 1（参数列表 → 参考结果）  ["aacecaaa"] → "aaacecaaa"
 * 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
 * 17_字符串专项 / 01_回文与中心扩展 · 全局 #590
 * https://leetcode.cn/problems/shortest-palindrome/
 * 字符串哈希、KMP 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0214.Shortest%20Palindrome/README.md
 */
public class LT0214ShortestPalindrome {
    public String shortestPalindrome(String s) {
        return new Method1.Solution().shortestPalindrome(s);
    }

    public String shortestPalindromeV2(String s) {
        return new Method2.Solution().shortestPalindrome(s);
    }

    /**
     * 解法 1 · 字符串哈希
     * 在 $s$ 前面补最少字符使其回文，等价于找出 $s$ 的最长回文前缀，再把剩余后缀反转接到前面。枚举前缀并判回文偏慢。 滚动维护前缀哈希与其反转哈希，二者相等则更新最长回文前缀长度；最后把未覆盖的后缀反转拼到 $s$ 前。 字符串哈希是把一个任意长度的字符串映射成一个非负整数，并且其冲突的概率几乎为 0。字符串哈希用于计算字符串哈希值，快速判断两个字符串是否相等。 取一固定值 BASE，把字符串看作是 BASE 进制数，并分配一个大于 0 的数值，代表每种字符。一般来说，我们分配的数值都远小于 BASE。例如，对于小写字母构成的字符串，可以令 a=1, b=2, ..., z=26。取一固定值 MOD，求出该 BASE 进制对 M 的余数，作为该字符串的 hash 值。 一般来说，取 BASE=131 或者 BASE=13331，此时 hash 值产生的冲突概率极低。只要两个字符串 hash 值相同，我们就认为两个字符串是相等的。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0214.Shortest%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String shortestPalindrome(String s) {
                // 在 s 前面补最少字符使其回文，等价于找出 s 的最长回文前缀，再把剩余后缀反转接到前面。枚举前缀并判回文偏慢。 滚动维护前缀哈希与其反转哈希，二者相等则更新最长回文前缀长度；最后把未覆盖的后缀反转拼到 s 前。
                int base = 131;
                int mul = 1;
                int mod = (int) 1e9 + 7;
                int prefix = 0, suffix = 0;
                int idx = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    int t = s.charAt(i) - 'a' + 1;
                    // 样例 1 中，观察本行执行后 prefix 的变化（节选）  1 → 132 → 17295 → 2265650。
                    prefix = (int) (((long) prefix * base + t) % mod);
                    suffix = (int) ((suffix + (long) t * mul) % mod);
                    mul = (int) (((long) mul * base) % mod);
                    if (prefix == suffix) {
                        idx = i + 1;
                    }
                }
                if (idx == n) {
                    return s;
                }
                return new StringBuilder(s.substring(idx)).reverse().toString() + s;
            }
        }
    }

    /**
     * 解法 2 · KMP 算法
     * 字符串哈希存在冲突可能。把 $s$ 与其反串拼接后求 KMP 的 $next$，末位值即为最长回文前缀长度。 从而在线性时间内得到同一构造，无需取模哈希。 根据题目描述，我们需要将字符串 $s$ 反转，得到字符串 $rev$，然后求出字符串 $rev$ 的后缀与字符串 $s$ 的前缀的最长公共部分。我们可以使用 KMP 算法，将字符串 $s$ 与字符串 $rev$ 连接起来，求出其最长前缀与最长后缀的最长公共部分。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0214.Shortest%20Palindrome/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String shortestPalindrome(String s) {
                // 字符串哈希存在冲突可能。把 s 与其反串拼接后求 KMP 的 next，末位值即为最长回文前缀长度。 从而在线性时间内得到同一构造，无需取模哈希。
                String rev = new StringBuilder(s).reverse().toString();
                char[] t = (s + "#" + rev + "$").toCharArray();
                int n = t.length;
                int[] next = new int[n];
                next[0] = -1;
                for (int i = 2, j = 0; i < n;) {
                    if (t[i - 1] == t[j]) {
                        next[i++] = ++j;
                    } else if (j > 0) {
                        j = next[j];
                    } else {
                        next[i++] = 0;
                    }
                }
                return rev.substring(0, s.length() - next[n - 1]) + s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(214, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":214,\"name\":\"shortestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aacecaaa\"],\"expected\":\"aaacecaaa\"},{\"inputs\":[\"abcd\"],\"expected\":\"dcbabcd\"}]}";
}
