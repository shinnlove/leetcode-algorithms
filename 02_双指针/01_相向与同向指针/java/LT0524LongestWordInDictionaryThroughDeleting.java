package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.HashMap;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.List;
import java.util.Collections;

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
 * LeetCode 524 · 通过删除字母匹配到字典里最长单词 / Longest Word in Dictionary through Deleting · Medium
 * 配套笔记  ../LT_0524_双指针_通过删除字母匹配到字典里最长单词.md
 * 手算样例 1（参数列表 → 参考结果）  ["abpcplea",["ale","apple","monkey","plea"]] → "apple"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1999
 * https://leetcode.cn/problems/longest-word-in-dictionary-through-deleting/
 * 判断子序列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0524.Longest%20Word%20in%20Dictionary%20through%20Deleting/README.md
 */
public class LT0524LongestWordInDictionaryThroughDeleting {
    public String findLongestWord(String s, List<String> dictionary) {
        return new Method1.Solution().findLongestWord(s, dictionary);
    }

    /**
     * 解法 1 · 判断子序列
     * 要从字典里选一个可通过删除 $s$ 中字符得到的最长串，并列时取字典序最小。对 $s$ 的每个子序列查字典不现实。 反过来对字典中每个词判断它是否为 $s$ 的子序列，双指针一次扫描即可。同时用长度优先、字典序其次的规则维护当前最优。字典大小与词长均不大，总代价可接受。
     * 时间复杂度 O(d(m + n))，空间复杂度 O(1)。其中 d 是字符串列表的长度，而 m 和 n 分别是字符串 s 的长度和字符串列表中字符串的平均长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0524.Longest%20Word%20in%20Dictionary%20through%20Deleting/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String findLongestWord(String s, List<String> dictionary) {
                String ans = "";
                for (String t : dictionary) {
                    int a = ans.length(), b = t.length();
                    if (check(t, s) && (a < b || (a == b && t.compareTo(ans) < 0))) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  "ale" → "apple"。
                        ans = t;
                    }
                }
                return ans;
            }

            private boolean check(String s, String t) {
                int m = s.length(), n = t.length();
                int i = 0;
                for (int j = 0; i < m && j < n; ++j) {
                    if (s.charAt(i) == t.charAt(j)) {
                        ++i;
                    }
                }
                return i == m;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_524.java
     */
    public static class Method2 {
        public static class Solution {
        public String findLongestWord(String s, List<String> d) {
            Collections.sort(
                    d,
                    (a, b) -> a.length() == b.length() ? a.compareTo(b) : b.length() - a.length());
            for (String dictWord : d) {
                int i = 0;
                for (char c : s.toCharArray()) {
                    if (i < dictWord.length() && dictWord.charAt(i) == c) {
                        i++;
                    }
                }
                if (i == dictWord.length()) {
                    return dictWord;
                }
            }
            return "";
        }

        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0524_longest_word_in_dictionary_through_deleting/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static class Pair {
                private String word;
                private int index;

                public Pair(String word, int index) {
                    this.index = index;
                    this.word = word;
                }

                public String getWord() {
                    return word;
                }

                public void setWord(String word) {
                    this.word = word;
                }

                public int getIndex() {
                    return index;
                }

                public void setIndex(int index) {
                    this.index = index;
                }
            }

            public String findLongestWord(String s, List<String> dictionary) {
                Map<Character, Deque<Pair>> map = new HashMap<>();
                for (char c = 'a'; c <= 'z'; c++) {
                    // 样例 1 中，观察本行执行后 map 的变化（节选）  {a:[]} → {a:[],b:[]} → {a:[],b:[],c:[]} → {a:[],b:[],c:[],d:[]}。
                    map.put(c, new ArrayDeque<>());
                }

                for (String word : dictionary) {
                    map.get(word.charAt(0)).offerFirst(new Pair(word, 0));
                }
                int maxLen = 0;
                String res = "";
                for (int i = 0; i < s.length(); i++) {
                    if (!map.get(s.charAt(i)).isEmpty()) {
                        Deque<Pair> deque = map.get(s.charAt(i));
                        int size = deque.size();
                        for (int j = 0; j < size; j++) {
                            Pair pair = deque.pollLast();
                            assert pair != null;
                            if (pair.index == pair.word.length() - 1) {
                                if (maxLen < pair.word.length()) {
                                    maxLen = pair.word.length();
                                    res = pair.word;
                                } else if (maxLen == pair.word.length() && res.compareTo(pair.word) > 0) {
                                    res = pair.word;
                                }
                            } else {
                                pair.index++;
                                map.get(pair.word.charAt(pair.index)).offerFirst(pair);
                            }
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(524, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":524,\"name\":\"findLongestWord\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abpcplea\",[\"ale\",\"apple\",\"monkey\",\"plea\"]],\"expected\":\"apple\"},{\"inputs\":[\"abpcplea\",[\"a\",\"b\",\"c\"]],\"expected\":\"a\"}]}";
}
