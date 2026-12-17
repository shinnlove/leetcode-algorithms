package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 3517 · 最小回文排列 I / Smallest Palindromic Rearrangement I · Medium
 * 配套笔记  ../LT_3517_排序与分治_最小回文排列_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["z"] → "z"
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #711
 * https://leetcode.cn/problems/smallest-palindromic-rearrangement-i/
 * 计数、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3517.Smallest%20Palindromic%20Rearrangement%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3517.%20Smallest%20Palindromic%20Rearrangement%20I
 */
public class LT3517SmallestPalindromicRearrangementI {
    public String smallestPalindrome(String s) {
        return new Method1.Solution().smallestPalindrome(s);
    }

    public String smallestPalindromeV2(String s) {
        return new Method2.Solution().smallestPalindrome(s);
    }

    /**
     * 解法 1 · 计数
     * $s$ 已是回文，重排后仍须回文，故只需决定前半部分的字符多重集。统计频次后，每个字符一半排在左侧，至多一个奇数次字符居中，右侧镜像。 为使字典序最小，左侧应按字母表从小到大放置。一次计数即可构造。 我们首先统计字符串中每个字符的出现次数，记录在哈希表或数组 $cnt$ 中。由于字符串是回文字符串，因此每个字符的出现次数要么是偶数次，要么有且仅有一个字符出现奇数次。 接下来，我们从字典序最小的字符开始，依次将每个字符的一半次数添加到结果字符串的前半部分 $t$ 中。如果某个字符出现了奇数次，我们将该字符记录为中间字符 $ch$。最后，我们将 $t$、 $ch$ 和 $t$ 的反转拼接起来，得到最终的按字典序排列的最小回文排列。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3517.Smallest%20Palindromic%20Rearrangement%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String smallestPalindrome(String s) {
                // s 已是回文，重排后仍须回文，故只需决定前半部分的字符多重集。统计频次后，每个字符一半排在左侧，至多一个奇数次字符居中，右侧镜像。 为使字典序最小，左侧应按字母表从小到大放置。一次计数即可构造。
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[c - 'a']++;
                }

                StringBuilder t = new StringBuilder();
                String ch = "";

                for (char c = 'a'; c <= 'z'; c++) {
                    // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → 1 → 2 → 3。
                    int idx = c - 'a';
                    int v = cnt[idx] / 2;
                    if (v > 0) {
                        t.append(String.join("", Collections.nCopies(v, String.valueOf(c))));
                    }
                    cnt[idx] -= v * 2;
                    if (cnt[idx] == 1) {
                        ch = String.valueOf(c);
                    }
                }

                String ans = t.toString();
                ans = ans + ch + new StringBuilder(ans).reverse();
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3517.%20Smallest%20Palindromic%20Rearrangement%20I
     */
    public static class Method2 {
        public static class Solution {
          public String smallestPalindrome(String s) {
            final int n = s.length();
            final String sortedHalf = getSortedHalf(s);
            return sortedHalf + (n % 2 == 1 ? String.valueOf(s.charAt(n / 2)) : "") + reversed(sortedHalf);
          }

          private String getSortedHalf(final String s) {
            final String half = s.substring(0, s.length() / 2);
            char[] chars = half.toCharArray();
            // 直接重排 chars 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(chars);
            return new String(chars);
          }

          private String reversed(final String s) {
            return new StringBuilder(s).reverse().toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3517, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3517,\"name\":\"smallestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"z\"],\"expected\":\"z\"},{\"inputs\":[\"babab\"],\"expected\":\"abbba\"},{\"inputs\":[\"daccad\"],\"expected\":\"acddca\"}]}";
}
