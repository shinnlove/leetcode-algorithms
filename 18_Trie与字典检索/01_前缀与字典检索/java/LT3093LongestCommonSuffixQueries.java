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
 * LeetCode 3093 · 最长公共后缀查询 / Longest Common Suffix Queries · Hard
 * 配套笔记  ../LT_3093_Trie与字典检索_最长公共后缀查询.md
 * 手算样例 1（参数列表 → 参考结果）  [["abcd","bcd","xbcd"],["cd","bcd","xyz"]] → [1,1,1]
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1604
 * https://leetcode.cn/problems/longest-common-suffix-queries/
 * 字典树、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3093.Longest%20Common%20Suffix%20Queries/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/d/README.md
 */
public class LT3093LongestCommonSuffixQueries {
    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        return new Method1.Solution().stringIndices(wordsContainer, wordsQuery);
    }

    public int[] stringIndicesV2(String[] wordsContainer, String[] wordsQuery) {
        return new Method2.Solution().stringIndices(wordsContainer, wordsQuery);
    }

    /**
     * 解法 1 · 字典树
     * 对每个询问串，在容器中找最长公共后缀，并列时取更短串，再并列取更小下标。总长约 $10^4 × 5 × 10^3$，两两比较后缀不可行。 公共后缀是反转后的公共前缀，适合字典树。每个结点维护该后缀下最优的（最短长度、最小下标）。 倒序插入容器串并沿途更新最优，询问时倒序尽量走深，无法再走则返回当前结点的下标。
     * 时间复杂度 O(L_1／\Sigma／ + L_2)，空间复杂度 O(L_1／\Sigma／)。其中 L_1 和 L_2 分别是 wordsContainer 和 wordsQuery 的字符串长度之和；而 \Sigma 是字符集大小，本题中 \Sigma = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3093.Longest%20Common%20Suffix%20Queries/README.md
     */
    public static class Method1 {
        public static class Trie {
            private final int inf = 1 << 30;
            private Trie[] children = new Trie[26];
            // 1. 给 length 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int length = inf;
            private int idx = inf;

            public void insert(String w, int i) {
                Trie node = this;
                if (node.length > w.length()) {
                    node.length = w.length();
                    node.idx = i;
                }
                for (int k = w.length() - 1; k >= 0; --k) {
                    // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  3 → 2 → 1 → 0。
                    int idx = w.charAt(k) - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                    if (node.length > w.length()) {
                        node.length = w.length();
                        node.idx = i;
                    }
                }
            }

            public int query(String w) {
                Trie node = this;
                for (int k = w.length() - 1; k >= 0; --k) {
                    int idx = w.charAt(k) - 'a';
                    if (node.children[idx] == null) {
                        break;
                    }
                    node = node.children[idx];
                }
                return node.idx;
            }
        }

        public static class Solution {
            public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
                Trie trie = new Trie();
                for (int i = 0; i < wordsContainer.length; ++i) {
                    trie.insert(wordsContainer[i], i);
                }
                int n = wordsQuery.length;
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = trie.query(wordsQuery[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 前置题目：208. 实现 Trie (前缀树)，我的题解。 把每个字符串都反转（或者从右到左遍历），本题就变成前缀问题了： - 在 $wordsContainer$ 中，找到与 $q = wordsQuery[i]$ 有最长公共前缀的所有字符串。在这些字符串中，找到长度最短的。长度相同时，下标小的更优。 最长公共前缀用字典树解决。此外，有着相同前缀的字符串，都在同一棵子树中。为了 $O(1)$ 找到子树中的最短字符串，我们可以在子树的根节点处，保存子树中的最短字符串长度 $minLen$ 及其下标。在插入字符串 $s$ 的过程中，用 $s$ 的长度，更新路径上每个节点的 $minLen$ 的最小值。
     * 时间复杂度：O(L_1／\Sigma／ + L_2)，其中 L_1 是 wordsContainer 中的所有字符串的长度之和，L_2 是 wordsQuery 中的所有字符串的长度之和，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(L_1／\Sigma／)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/d/README.md
     */
    public static class Method2 {
        public static class Node {
            Node[] son = new Node[26];
            int minLen = Integer.MAX_VALUE; // 子树中的最短字符串的长度
            int bestIndex; // 子树中的最短字符串的下标
        }

        public static class Solution {
            public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
                Node root = new Node();
                for (int i = 0; i < wordsContainer.length; i++) {
                    char[] s = wordsContainer[i].toCharArray();
                    if (s.length < root.minLen) {
                        root.minLen = s.length;
                        root.bestIndex = i;
                    }

                    // 把 reverse(s) 插入字典树
                    Node cur = root;
                    for (int j = s.length - 1; j >= 0; j--) {
                        int b = s[j] - 'a';
                        if (cur.son[b] == null) {
                            cur.son[b] = new Node();
                        }
                        cur = cur.son[b];
                        // 维护 cur 子树中的最短字符串的长度及其下标
                        // 由于我们是按照 i 从小到大的顺序遍历，字符串长度相同时不更新 bestIndex
                        if (s.length < cur.minLen) {
                            cur.minLen = s.length;
                            cur.bestIndex = i;
                        }
                    }
                }

                int[] ans = new int[wordsQuery.length];
                for (int i = 0; i < wordsQuery.length; i++) {
                    String s = wordsQuery[i]; // 由于下面会中途退出循环，不转成 char[] 更快
                    Node cur = root;
                    for (int j = s.length() - 1; j >= 0 && cur.son[s.charAt(j) - 'a'] != null; j--) {
                        cur = cur.son[s.charAt(j) - 'a'];
                    }
                    // 退出循环时，cur 即最长公共前缀（的对应节点），cur.bestIndex 是前缀为 cur 的最短字符串的下标
                    ans[i] = cur.bestIndex;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3093, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3093,\"name\":\"stringIndices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"abcd\",\"bcd\",\"xbcd\"],[\"cd\",\"bcd\",\"xyz\"]],\"expected\":[1,1,1]},{\"inputs\":[[\"abcdefgh\",\"poiuygh\",\"ghghgh\"],[\"gh\",\"acbfgh\",\"acbfegh\"]],\"expected\":[2,0,2]}]}";
}
