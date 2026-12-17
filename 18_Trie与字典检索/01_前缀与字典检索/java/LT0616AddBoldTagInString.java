package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;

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
 * LeetCode 616 · 给字符串添加加粗标签 / Add Bold Tag in String · Medium
 * 配套笔记  ../LT_0616_Trie与字典检索_给字符串添加加粗标签.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcxyz123",["abc","123"]] → "<b>abc</b>xyz<b>123</b>"
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #975
 * https://leetcode.cn/problems/add-bold-tag-in-string/
 * 前缀树 + 区间合并、Mark Bold Characters
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md
 */
public class LT0616AddBoldTagInString {
    public String addBoldTag(String s, String[] words) {
        return new Method1.Solution().addBoldTag(s, words);
    }

    public String addBoldTagV2(String s, String[] words) {
        return new Method2.Solution().addBoldTag(s, words);
    }

    /**
     * 解法 1 · 前缀树 + 区间合并
     * 从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签。 相似题目： - 1065. 字符串的索引对 - 758. 字符串中的加粗单词
     * 文本长n、词典总长S、最长词长L、命中区间数M：时间O(S+nL+M)，空间O(128S+M+n)，包含Trie定长孩子数组和输出；128为固定字符集。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[128];
            boolean isEnd;

            public void insert(String word) {
                // 从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签。
                Trie node = this;
                for (char c : word.toCharArray()) {
                    if (node.children[c] == null) {
                        node.children[c] = new Trie();
                    }
                    node = node.children[c];
                }
                node.isEnd = true;
            }
        }

        public static class Solution {
            public String addBoldTag(String s, String[] words) {
                Trie trie = new Trie();
                for (String w : words) {
                    trie.insert(w);
                }
                List<int[]> pairs = new ArrayList<>();
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    Trie node = trie;
                    for (int j = i; j < n; ++j) {
                        // 1. 样例 1 中，观察本行执行后 idx 的变化（节选）  97 → 98 → 99 → 120。
                        int idx = s.charAt(j);
                        if (node.children[idx] == null) {
                            break;
                        }
                        node = node.children[idx];
                        if (node.isEnd) {
                            pairs.add(new int[] {i, j});
                        }
                    }
                }
                if (pairs.isEmpty()) {
                    return s;
                }
                List<int[]> t = new ArrayList<>();
                int st = pairs.get(0)[0], ed = pairs.get(0)[1];
                for (int j = 1; j < pairs.size(); ++j) {
                    int a = pairs.get(j)[0], b = pairs.get(j)[1];
                    if (ed + 1 < a) {
                        t.add(new int[] {st, ed});
                        st = a;
                        ed = b;
                    } else {
                        // 2. ed 是滚动维护的历史最大值。新候选 b 不能改进时保留原值。
                        ed = Math.max(ed, b);
                    }
                }
                t.add(new int[] {st, ed});
                int i = 0, j = 0;
                StringBuilder ans = new StringBuilder();
                while (i < n) {
                    if (j == t.size()) {
                        ans.append(s.substring(i));
                        break;
                    }
                    st = t.get(j)[0];
                    ed = t.get(j)[1];
                    if (i < st) {
                        ans.append(s.substring(i, st));
                    }
                    ++j;
                    ans.append("<b>");
                    ans.append(s.substring(st, ed + 1));
                    ans.append("</b>");
                    i = ed + 1;
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · Mark Bold Characters
     * The key insight is that we need to track which characters should be bold, not which substrings. If we find all occurrences of each word in the string and mark every character position that falls within any match, we can then merge overlapping or adjacent bold regions naturally. We use a boolean array where each index corresponds to a character in the string. For every word, we find all its occurrences and mark the correspon…
     * 时间: O(m · (n^2 · k - n · k^2)) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md
     */
    public static class Method2 {
        public static class Solution {
            public String addBoldTag(String s, String[] words) {
                int n = s.length();
                boolean[] bold = new boolean[n];

                for (String word: words) {
                    // 样例 1 中，观察本行执行后 start 的变化（节选）  0 → 6。
                    int start = s.indexOf(word);
                    while (start != -1) {
                        for (int i = start; i < start + word.length(); i++) {
                            bold[i] = true;
                        }

                        start = s.indexOf(word, start + 1);
                    }
                }

                String openTag = "<b>";
                String closeTag = "</b>";
                StringBuilder ans = new StringBuilder();

                for (int i = 0; i < n; i++) {
                    if (bold[i] && (i == 0 || !bold[i - 1])) {
                        ans.append(openTag);
                    }

                    ans.append(s.charAt(i));

                    if (bold[i] && (i == n - 1 || !bold[i + 1])) {
                        ans.append(closeTag);
                    }
                }

                return ans.toString();
            }
        }
    }


    /**
     * 解法 3 · 散列表实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_616.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://discuss.leetcode.com/topic/92112/java-solution-boolean-array
         */
        public String addBoldTag(String s, String[] dict) {
            boolean[] shouldBold = new boolean[s.length()];
            for (int i = 0, end = 0; i < s.length(); i++) {
                for (String word : dict) {
                    if (s.startsWith(word, i)) {
                        // end 是滚动维护的历史最大值。新候选 i + word.length() 不能改进时保留原值。
                        end = Math.max(end, i + word.length());
                    }
                }
                shouldBold[i] = end > i;
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                if (!shouldBold[i]) {
                    stringBuilder.append(s.charAt(i));
                    continue;
                }
                int j = i;
                while (j < s.length() && shouldBold[j]) {
                    j++;
                }
                stringBuilder.append("<b>" + s.substring(i, j) + "</b>");
                i = j - 1;
            }
            return stringBuilder.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(616, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":616,\"name\":\"addBoldTag\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcxyz123\",[\"abc\",\"123\"]],\"expected\":\"<b>abc</b>xyz<b>123</b>\"},{\"inputs\":[\"aaabbb\",[\"aa\",\"b\"]],\"expected\":\"<b>aaabbb</b>\"}]}";
}
