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
 * LeetCode 1160 · 拼写单词 / Find Words That Can Be Formed by Characters · Easy
 * 配套笔记  ../LT_1160_字符串专项_拼写单词.md
 * 手算样例 1（参数列表 → 参考结果）  [["cat","bt","hat","tree"],"atach"] → 6
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #944
 * https://leetcode.cn/problems/find-words-that-can-be-formed-by-characters/
 * 计数、Hash Table
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1160.Find%20Words%20That%20Can%20Be%20Formed%20by%20Characters/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-words-that-can-be-formed-by-characters.md
 */
public class LT1160FindWordsThatCanBeFormedByCharacters {
    public int countCharacters(String[] words, String chars) {
        return new Method1.Solution().countCharacters(words, chars);
    }

    public int countCharactersV2(String[] words, String chars) {
        return new Method2.Solution().countCharacters(words, chars);
    }

    /**
     * 解法 1 · 计数
     * 单词能否由 $chars$ 拼出，取决于每种字母的用量不超过库存。对每个单词再扫描 $chars$ 会重复计数。先统计 $chars$ 的频次，再对每个词做频次比较：任一字母超出则不可用，否则把词长累加。字母表大小为常数，比较为线性。
     * 时间复杂度 O(L)，空间复杂度 O(C)。其中 L 为题目中所有字符串的长度之和；而 C 为字符集的大小，本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1160.Find%20Words%20That%20Can%20Be%20Formed%20by%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countCharacters(String[] words, String chars) {
                int[] cnt = new int[26];
                for (int i = 0; i < chars.length(); ++i) {
                    // 1. cnt 以 chars.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[chars.charAt(i) - 'a'];
                }
                int ans = 0;
                for (String w : words) {
                    int[] wc = new int[26];
                    boolean ok = true;
                    for (int i = 0; i < w.length(); ++i) {
                        int j = w.charAt(i) - 'a';
                        if (++wc[j] > cnt[j]) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  3 → 6。
                        ans += w.length();
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Hash Table
     * Since we only have lowercase letters, we can use a fixed-size array of 26 elements instead of a hash map. This is more cache-friendly and avoids hash function overhead. We decrement counts as we use characters and reset the array for each new word using a stored original copy.
     * 时间: O(n + (m * k)) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-words-that-can-be-formed-by-characters.md
     */
    public static class Method2 {
        public static class Solution {
            public int countCharacters(String[] words, String chars) {
                int[] count = new int[26];
                for (char c : chars.toCharArray()) {
                    // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[c - 'a']++;
                }

                int[] org = count.clone();
                int res = 0;

                for (String w : words) {
                    boolean good = true;
                    for (int i = 0; i < w.length(); i++) {
                        int j = w.charAt(i) - 'a';
                        // 2. count 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        count[j]--;
                        if (count[j] < 0) {
                            good = false;
                            break;
                        }
                    }
                    if (good) {
                        // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  3 → 6。
                        res += w.length();
                    }
                    for (int i = 0; i < 26; i++) {
                        count[i] = org[i];
                    }
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 哈希表 (两次扫描)
     * A word can be formed from `chars` if every character in the word appears in `chars` with at least the same frequency. We first count character frequencies in `chars`, then for each word, count its character frequencies and verify that `chars` has enough of each character.
     * 时间: O(n + (m * k)) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-words-that-can-be-formed-by-characters.md
     */
    public static class Method3 {
        public static class Solution {
            public int countCharacters(String[] words, String chars) {
                Map<Character, Integer> count = new HashMap<>();
                for (char c : chars.toCharArray()) {
                    // 1. 查 count 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(c, count.getOrDefault(c, 0) + 1);
                }
                int res = 0;
                for (String w : words) {
                    Map<Character, Integer> curWord = new HashMap<>();
                    for (char c : w.toCharArray()) {
                        // 2. 查 curWord 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        curWord.put(c, curWord.getOrDefault(c, 0) + 1);
                    }
                    boolean good = true;
                    for (char c : curWord.keySet()) {
                        if (curWord.get(c) > count.getOrDefault(c, 0)) {
                            good = false;
                            break;
                        }
                    }
                    if (good) {
                        // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  3 → 6。
                        res += w.length();
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1160, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1160,\"name\":\"countCharacters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"cat\",\"bt\",\"hat\",\"tree\"],\"atach\"],\"expected\":6},{\"inputs\":[[\"hello\",\"world\",\"leetcode\"],\"welldonehoneyr\"],\"expected\":10}]}";
}
