package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 242 · 有效的字母异位词 / Valid Anagram · Easy
 * 配套笔记  ../LT_0242_数组与哈希_有效的字母异位词.md
 * 比较两个字符串的字符频数。
 * 手算样例 1（参数列表 → 参考结果）  ["anagram","nagaram"] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #123
 * https://leetcode.cn/problems/valid-anagram/
 * 计数、排序、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0242.Valid%20Anagram/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-anagram.md
 */
public class LT0242ValidAnagram {
    public boolean isAnagram(String s, String t) {
        return new Method1.Solution().isAnagram(s, t);
    }

    public boolean isAnagramV2(String s, String t) {
        return new Method2.Solution().isAnagram(s, t);
    }

    public boolean isAnagramV3(String s, String t) {
        return new Method3.Solution().isAnagram(s, t);
    }

    /**
     * 解法 1 · 计数
     * 字母异位词当且仅当字符计数相同。长度不等则可立即否决。 统计 $s$ 的频次，再扫 $t$ 递减；若某字符减到负数则不是。 我们先判断两个字符串的长度是否相等，如果不相等，说明两个字符串中的字符肯定不同，返回 `false`。 否则，我们用哈希表或者一个长度为 $26$ 的数组来记录字符串 $s$ 中每个字符出现的次数，然后遍历另一个字符串 $t$，每遍历到一个字符，就将哈希表中对应的字符次数减一，如果减一后的次数小于 $0$，说明该字符在两个字符串中出现的次数不同，返回 `false`。如果遍历完两个字符串后，哈希表中的所有字符次数都为 $0$，说明两个字符串中的字符出现次数相同，返回 `true`。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是字符串的长度；而 C 是字符集的大小，本题中 C=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0242.Valid%20Anagram/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isAnagram(String s, String t) {
                if (s.length() != t.length()) {
                    return false;
                }
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    // cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                    --cnt[t.charAt(i) - 'a'];
                }
                for (int i = 0; i < 26; ++i) {
                    if (cnt[i] != 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * If two strings are anagrams, they must contain exactly the same characters with the same frequencies. By sorting both strings, all characters will be arranged in a consistent order. If the two sorted strings are identical, then every character and its count match, which means the strings are anagrams.
     * 时间: O(n log n + m log m) 空间: O(1) or O(n + m) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-anagram.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isAnagram(String s, String t) {
                if (s.length() != t.length()) {
                    return false;
                }

                char[] sSort = s.toCharArray();
                char[] tSort = t.toCharArray();
                // 直接重排 sSort 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(sSort);
                Arrays.sort(tSort);
                return Arrays.equals(sSort, tSort);
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * If two strings are anagrams, they must use the same characters with the same frequencies. Instead of sorting, we can count how many times each character appears in both strings. By using two hash maps (or dictionaries), we track the frequency of every character in each string. If both frequency maps match exactly, then the strings contain the same characters with same frequencies, meaning they are anagrams.
     * 时间: O(n + m) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-anagram.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isAnagram(String s, String t) {
                if (s.length() != t.length()) {
                    return false;
                }

                HashMap<Character, Integer> countS = new HashMap<>();
                HashMap<Character, Integer> countT = new HashMap<>();
                for (int i = 0; i < s.length(); i++) {
                    // 查 countS 时，键 s.charAt(i) 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    countS.put(s.charAt(i), countS.getOrDefault(s.charAt(i), 0) + 1);
                    countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i), 0) + 1);
                }
                return countS.equals(countT);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(242, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":242,\"name\":\"isAnagram\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"anagram\",\"nagaram\"],\"expected\":true},{\"inputs\":[\"rat\",\"car\"],\"expected\":false}]}";
}
