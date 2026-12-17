package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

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
 * LeetCode 2452 · 距离字典两次编辑以内的单词 / Words Within Two Edits of Dictionary · Medium
 * 配套笔记  ../LT_2452_字符串专项_距离字典两次编辑以内的单词.md
 * 手算样例 1（参数列表 → 参考结果）  [["word","note","ants","wood"],["wood","joke","moat"]] → ["word","note","wood"]
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #622
 * https://leetcode.cn/problems/words-within-two-edits-of-dictionary/
 * 暴力枚举、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2452.Words%20Within%20Two%20Edits%20of%20Dictionary/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2452.%20Words%20Within%20Two%20Edits%20of%20Dictionary
 */
public class LT2452WordsWithinTwoEditsOfDictionary {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        return new Method1.Solution().twoEditWords(queries, dictionary);
    }

    public List<String> twoEditWordsV2(String[] queries, String[] dictionary) {
        return new Method2.Solution().twoEditWords(queries, dictionary);
    }

    /**
     * 解法 1 · 暴力枚举
     * 两组各至多 $100$、单词长至多 $100$，对每个查询扫描词典，统计对应位置不等的个数，小于 $3$ 即合法。找到一个匹配即可收入答案并跳出。 我们直接遍历数组 $queries$ 中的每个单词 $s$，再遍历数组 $dictionary$ 中的每个单词 $t$，如果存在一个单词 $t$ 与 $s$ 的编辑距离小于 $3$，则将 $s$ 加入答案数组中，然后退出内层循环的遍历。如果不存在这样的单词 $t$，则继续遍历下一个单词 $s$。
     * 时间复杂度 O(mnl)。其中 m 和 n 分别是数组 queries 和 dictionary 的长度，而 l 是单词的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2452.Words%20Within%20Two%20Edits%20of%20Dictionary/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> twoEditWords(String[] queries, String[] dictionary) {
                // 两组各至多 100、单词长至多 100，对每个查询扫描词典，统计对应位置不等的个数，小于 3 即合法。找到一个匹配即可收入答案并跳出。
                List<String> ans = new ArrayList<>();
                int n = queries[0].length();
                for (String s : queries) {
                    for (String t : dictionary) {
                        int cnt = 0;
                        for (int i = 0; i < n; ++i) {
                            if (s.charAt(i) != t.charAt(i)) {
                                ++cnt;
                            }
                        }
                        // 边界自测  令 cnt 恰好等于 3，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (cnt < 3) {
                            ans.add(s);
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(q · ／dictionary／／dictionary[i]／)，空间 O(q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2452.%20Words%20Within%20Two%20Edits%20of%20Dictionary
     */
    public static class Method2 {
        public static class Solution {
          public List<String> twoEditWords(String[] queries, String[] dictionary) {
            List<String> ans = new ArrayList<>();

            for (final String query : queries)
              for (final String word : dictionary)
                if (getDiff(query, word) < 3) {
                  // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["word"] → ["word","note"] → ["word","note","wood"]。
                  ans.add(query);
                  break;
                }

            return ans;
          }

          private int getDiff(final String query, final String word) {
            int diff = 0;
            for (int i = 0; i < query.length(); ++i)
              if (query.charAt(i) != word.charAt(i))
                ++diff;
            return diff;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2452_words_within_two_edits_of_dictionary/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private Node root;

            static class Node {
                HashMap<Character, Node> childs = new HashMap<>();
            }

            private void insert(String s) {
                Node curr = root;
                for (char ch : s.toCharArray()) {
                    if (curr.childs.get(ch) == null) {
                        curr.childs.put(ch, new Node());
                    }
                    curr = curr.childs.get(ch);
                }
            }

            private boolean search(String word, Node curr, int i, int edits) {
                // if reached the end with less than or equal 2 edits then return truem
                if (i == word.length()) {
                    return edits <= 2;
                }
                // more than 2 mismatch don't go further
                // 1. 边界自测  令 edits 恰好等于 2，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (edits > 2) {
                    return false;
                }
                // there might be a case start is matching but others are diff and that's a edge case to
                // handle
                boolean ans = false;
                for (Character ch : curr.childs.keySet()) {
                    ans |=
                            search(
                                    word,
                                    curr.childs.get(ch),
                                    i + 1,
                                    ch == word.charAt(i) ? edits : edits + 1);
                }
                return ans;
            }

            public List<String> twoEditWords(String[] queries, String[] dictionary) {
                root = new Node();
                for (String s : dictionary) {
                    insert(s);
                }
                List<String> ans = new ArrayList<>();
                for (String s : queries) {
                    // 2. 样例 1 中，观察本行执行后 found 的变化（节选）  true → true → false → true。
                    boolean found = search(s, root, 0, 0);
                    if (found) {
                        ans.add(s);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2452, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2452,\"name\":\"twoEditWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"word\",\"note\",\"ants\",\"wood\"],[\"wood\",\"joke\",\"moat\"]],\"expected\":[\"word\",\"note\",\"wood\"]},{\"inputs\":[[\"yes\"],[\"not\"]],\"expected\":[]}]}";
}
