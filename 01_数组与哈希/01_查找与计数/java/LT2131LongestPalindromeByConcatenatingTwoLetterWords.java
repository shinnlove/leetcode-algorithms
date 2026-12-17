package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 2131 · 连接两字母单词得到的最长回文串 / Longest Palindrome by Concatenating Two Letter Words · Medium
 * 配套笔记  ../LT_2131_数组与哈希_连接两字母单词得到的最长回文串.md
 * 手算样例 1（参数列表 → 参考结果）  [["lc","cl","gg"]] → 6
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1068
 * https://leetcode.cn/problems/longest-palindrome-by-concatenating-two-letter-words/
 * 贪心 + 哈希表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2131.Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2131.%20Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words
 */
public class LT2131LongestPalindromeByConcatenatingTwoLetterWords {
    public int longestPalindrome(String[] words) {
        return new Method1.Solution().longestPalindrome(words);
    }

    public int longestPalindromeV2(String[] words) {
        return new Method2.Solution().longestPalindrome(words);
    }

    /**
     * 解法 1 · 贪心 + 哈希表
     * 回文由若干单词及其反串对称拼接，中心至多放一个形如 `aa` 的单词。若搜索拼接顺序，状态过多。每种单词只关心出现次数与其反串是否可配对。 哈希表统计频次后，`ab` 与 `ba` 可配 $min$ 次，各贡献 $4$ 个字符；`aa` 类可先按对用掉偶数个，余下一个奇数留给中心。 遍历计数表累加配对长度，若存在未用的对称单词再加 $2$。为避免 `ab`/`ba` 被计两次，对异色单词每次仍按 $min$ 累加（两侧各走一次，恰好得到 $2min× 2$）。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为单词的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2131.Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestPalindrome(String[] words) {
                Map<String, Integer> cnt = new HashMap<>();
                for (var w : words) {
                    // 1. cnt 用 w 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(w, 1, Integer::sum);
                }
                int ans = 0, x = 0;
                for (var e : cnt.entrySet()) {
                    var k = e.getKey();
                    // 2. 样例 1 中，观察本行执行后 rk 的变化（节选）  "gg" → "cl" → "lc"。
                    var rk = new StringBuilder(k).reverse().toString();
                    int v = e.getValue();
                    if (k.charAt(0) == k.charAt(1)) {
                        x += v & 1;
                        ans += v / 2 * 2 * 2;
                    } else {
                        // 3. 查 cnt 时，键 rk 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        ans += Math.min(v, cnt.getOrDefault(rk, 0)) * 2;
                    }
                }
                ans += x > 0 ? 2 : 0;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(26^2) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2131.%20Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words
     */
    public static class Method2 {
        public static class Solution {
          public int longestPalindrome(String[] words) {
            int ans = 0;
            int[][] count = new int[26][26];

            for (final String word : words) {
              final int i = word.charAt(0) - 'a';
              final int j = word.charAt(1) - 'a';
              if (count[j][i] > 0) {
                // 1. 本轮对 ans 的贡献是 4。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 4;
                --count[j][i];
              } else {
                // 2. count 以 i][j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[i][j];
              }
            }

            for (int i = 0; i < 26; ++i)
              if (count[i][i] > 0)
                return ans + 2;

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2131_longest_palindrome_by_concatenating_two_letter_words/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int longestPalindrome(String[] words) {
                Map<String, Integer> counter = new HashMap<>();
                for (String word : words) {
                    // 1. 查 counter 时，键 word 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    counter.put(word, counter.getOrDefault(word, 0) + 1);
                }
                int pairPalindrome = 0;
                int selfPalindrome = 0;
                for (Map.Entry<String, Integer> word : counter.entrySet()) {
                    if (isPalindrome(word.getKey())) {
                        int count = word.getValue();
                        if (count % 2 == 1 && selfPalindrome % 2 == 0) {
                            selfPalindrome += count;
                        } else {
                            selfPalindrome += count - count % 2;
                        }
                    } else {
                        // 2. 样例 1 中，观察本行执行后 palindrome 的变化（节选）  "cl" → "lc"。
                        String palindrome = palindrome(word.getKey());
                        Integer count = counter.get(palindrome);
                        if (count != null) {
                            pairPalindrome += Math.min(count, word.getValue());
                        }
                    }
                }
                return 2 * (selfPalindrome + pairPalindrome);
            }

            private boolean isPalindrome(String word) {
                return word.charAt(1) == word.charAt(0);
            }

            private String palindrome(String word) {
                return String.valueOf(new char[] {word.charAt(1), word.charAt(0)});
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2131, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2131,\"name\":\"longestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"lc\",\"cl\",\"gg\"]],\"expected\":6},{\"inputs\":[[\"ab\",\"ty\",\"yt\",\"lc\",\"cl\",\"ab\"]],\"expected\":8},{\"inputs\":[[\"cc\",\"ll\",\"xx\"]],\"expected\":2}]}";
}
