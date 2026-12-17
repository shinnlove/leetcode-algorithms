package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;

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
 * LeetCode 1657 · 确定两个字符串是否接近 / Determine if Two Strings Are Close · Medium
 * 配套笔记  ../LT_1657_数组与哈希_确定两个字符串是否接近.md
 * 字符集合必须相同，频数多重集相同。
 * 手算样例 1（参数列表 → 参考结果）  ["abc","bca"] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #449
 * https://leetcode.cn/problems/determine-if-two-strings-are-close/
 * 计数 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1657.Determine%20if%20Two%20Strings%20Are%20Close/README.md
 */
public class LT1657DetermineIfTwoStringsAreClose {
    public boolean closeStrings(String word1, String word2) {
        return new Method1.Solution().closeStrings(word1, word2);
    }

    /**
     * 解法 1 · 计数 + 排序
     * 操作一交换任意两字符，操作二把某种字母整体改成另一种。前者不改变字母集合与频次数组的多重集合，后者在字母集合不变时可以重排频次。 因此两串接近当且仅当字母种类相同，且频次排序后相等。 各做一次计数，比较键集合与排序后的值列表。 根据题目描述，两个字符串接近，需要同时满足以下两个条件： 1. 字符串 `word1` 和 `word2` 包含的字母种类必须相同； 1. 将字符串 `word1` 和 `word2` 的所有字符出现次数排序，得到的两个数组必须相同。 因此，我们可以先用数组或哈希表分别统计 `word1` 和 `word2` 中每种字母出现的次数，然后比较两者是否相同，不相同则提前返回 `false`。 否则，我们将对应的次数排序，然后依次比较对应位置的两个次数是否相同，不同则返回 `false`。 遍历结束，返回 `true`。
     * 时间复杂度 O(m + n + C log C)，空间复杂度 O(C)。其中 m 和 n 分别为字符串 word1 和 word2 的长度，而 C 是字母种类。本题中 C=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1657.Determine%20if%20Two%20Strings%20Are%20Close/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean closeStrings(String word1, String word2) {
                // 操作一交换任意两字符，操作二把某种字母整体改成另一种。前者不改变字母集合与频次数组的多重集合，后者在字母集合不变时可以重排频次。 因此两串接近当且仅当字母种类相同，且频次排序后相等。 各做一次计数，比较键集合与排序后的值列表。
                int[] cnt1 = new int[26];
                int[] cnt2 = new int[26];
                for (int i = 0; i < word1.length(); ++i) {
                    // 1. cnt1 以 word1.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt1[word1.charAt(i) - 'a'];
                }
                for (int i = 0; i < word2.length(); ++i) {
                    // 2. cnt2 以 word2.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt2[word2.charAt(i) - 'a'];
                }
                for (int i = 0; i < 26; ++i) {
                    if ((cnt1[i] == 0) != (cnt2[i] == 0)) {
                        return false;
                    }
                }
                // 3. 直接重排 cnt1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(cnt1);
                Arrays.sort(cnt2);
                return Arrays.equals(cnt1, cnt2);
            }
        }
    }


    /**
     * 解法 2 · 哈希集合、排序
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1657.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean closeStrings(String word1, String word2) {
            int[] count1 = new int[26];
            int[] count2 = new int[26];
            Set<Character> set1 = new HashSet<>();
            Set<Character> set2 = new HashSet<>();
            for (char c : word1.toCharArray()) {
                // 1. count1 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                count1[c - 'a']++;
                set1.add(c);
            }
            // 2. 直接重排 count1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(count1);
            for (char c : word2.toCharArray()) {
                // 3. count2 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                count2[c - 'a']++;
                set2.add(c);
            }
            Arrays.sort(count2);
            return set1.equals(set2) && Arrays.equals(count1, count2);
        }

        }
    }


    /**
     * 解法 3 · 排序、哈希计数
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1657.%20Determine%20if%20Two%20Strings%20Are%20Close
     */
    public static class Method3 {
        public static class Solution {
          public boolean closeStrings(String word1, String word2) {
            if (word1.length() != word2.length())
              return false;

            Map<Character, Integer> count1 = new HashMap<>();
            Map<Character, Integer> count2 = new HashMap<>();

            for (final char c : word1.toCharArray())
              // 1. count1 用 c 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count1.merge(c, 1, Integer::sum);

            for (final char c : word2.toCharArray())
              // 2. count2 用 c 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count2.merge(c, 1, Integer::sum);

            if (!count1.keySet().equals(count2.keySet()))
              return false;

            List<Integer> freqs1 = new ArrayList<>(count1.values());
            List<Integer> freqs2 = new ArrayList<>(count2.values());

            Collections.sort(freqs1);
            Collections.sort(freqs2);
            return freqs1.equals(freqs2);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1657, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1657,\"name\":\"closeStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"bca\"],\"expected\":true},{\"inputs\":[\"a\",\"aa\"],\"expected\":false},{\"inputs\":[\"cabbba\",\"abbccc\"],\"expected\":true}]}";
}
