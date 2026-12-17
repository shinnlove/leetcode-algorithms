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
 * LeetCode 472 · 连接词 / Concatenated Words · Hard
 * 配套笔记  ../LT_0472_Trie与字典检索_连接词.md
 * 手算样例 2（参数列表 → 参考结果）  [["cat","dog","catdog"]] → ["catdog"]
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1470
 * https://leetcode.cn/problems/concatenated-words/
 * 前缀树 + DFS、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0472.Concatenated%20Words/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md
 */
public class LT0472ConcatenatedWords {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        return new Method1.Solution().findAllConcatenatedWordsInADict(words);
    }

    public List<String> findAllConcatenatedWordsInADictV2(String[] words) {
        return new Method2.Solution().findAllConcatenatedWordsInADict(words);
    }

    public List<String> findAllConcatenatedWordsInADictV3(String[] words) {
        return new Method3.Solution().findAllConcatenatedWordsInADict(words);
    }

    /**
     * 解法 1 · 前缀树 + DFS
     * 以 dfs(w) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 连接词由至少两个更短的词典单词拼成。对每个词枚举分割点并查集合， $n$ 与长度都会偏大。 按长度排序后，短词先入前缀树。当前词在树上 DFS：走到单词结尾就对后缀递归；整词能切完则是连接词，否则把自己插入树中。 连接词不再插入，因为更长的词总可以拆到更短的原子词。空串是递归成功的出口。
     * N 个词总长 L，最长 W。Trie+记忆化对每词最多 O(W²) 次字符转移，合计 O(LW)；若未缓存分割位置，最坏需枚举 O(2^W) 种切分。Trie O(L)，递归/缓存 O(W)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0472.Concatenated%20Words/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isEnd;

            void insert(String w) {
                Trie node = this;
                for (char c : w.toCharArray()) {
                    c -= 'a';
                    if (node.children[c] == null) {
                        node.children[c] = new Trie();
                    }
                    node = node.children[c];
                }
                node.isEnd = true;
            }
        }

        public static class Solution {
            private Trie trie = new Trie();

            public List<String> findAllConcatenatedWordsInADict(String[] words) {
                Arrays.sort(words, (a, b) -> a.length() - b.length());
                List<String> ans = new ArrayList<>();
                for (String w : words) {
                    if (dfs(w)) {
                        ans.add(w);
                    } else {
                        trie.insert(w);
                    }
                }
                return ans;
            }

            private boolean dfs(String w) {
                if ("".equals(w)) {
                    return true;
                }
                Trie node = trie;
                for (int i = 0; i < w.length(); ++i) {
                    // 样例 1 中，观察本行执行后 idx 的变化（节选）  2 → 3 → 17 → 2。
                    int idx = w.charAt(i) - 'a';
                    if (node.children[idx] == null) {
                        return false;
                    }
                    node = node.children[idx];
                    if (node.isEnd && dfs(w.substring(i + 1))) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(w, wordSet) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * For each word, we check if it can be split into parts where each part exists in the word set. We try every possible prefix; if a prefix is in the set, we recursively check if the remaining suffix can also be decomposed (or is itself in the set).
     * 时间: O(n * m ^ 4) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> findAllConcatenatedWordsInADict(String[] words) {
                Set<String> wordSet = new HashSet<>(Arrays.asList(words));
                List<String> res = new ArrayList<>();

                for (String w : words) {
                    if (dfs(w, wordSet)) {
                        res.add(w);
                    }
                }
                return res;
            }

            private boolean dfs(String word, Set<String> wordSet) {
                for (int i = 1; i < word.length(); i++) {
                    // 样例 1 中，观察本行执行后 prefix 的变化（节选）  "c" → "ca" → "c" → "ca"。
                    String prefix = word.substring(0, i);
                    String suffix = word.substring(i);

                    if ((wordSet.contains(prefix) && wordSet.contains(suffix)) ||
                        (wordSet.contains(prefix) && dfs(suffix, wordSet))) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 以 dfs(w, wordSet) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * The recursive approach has overlapping subproblems since the same suffix may be checked multiple times. By memoizing results for each suffix, we avoid recomputing whether a substring can be decomposed.
     * 时间: O(n * m ^ 3) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<String, Boolean> dp;

            public List<String> findAllConcatenatedWordsInADict(String[] words) {
                Set<String> wordSet = new HashSet<>(Arrays.asList(words));
                List<String> res = new ArrayList<>();
                dp = new HashMap<>();

                for (String w : words) {
                    if (dfs(w, wordSet)) {
                        res.add(w);
                    }
                }
                return res;
            }

            private boolean dfs(String word, Set<String> wordSet) {
                if (dp.containsKey(word)) {
                    return dp.get(word);
                }

                for (int i = 1; i < word.length(); i++) {
                    // 样例 1 中，观察本行执行后 prefix 的变化（节选）  "c" → "ca" → "c" → "ca"。
                    String prefix = word.substring(0, i);
                    String suffix = word.substring(i);

                    if ((wordSet.contains(prefix) && wordSet.contains(suffix)) ||
                        (wordSet.contains(prefix) && dfs(suffix, wordSet))) {
                        dp.put(word, true);
                        return true;
                    }
                }
                dp.put(word, false);
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(472, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":472,\"name\":\"findAllConcatenatedWordsInADict\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"cat\",\"cats\",\"catsdogcats\",\"dog\",\"dogcatsdog\",\"hippopotamuses\",\"rat\",\"ratcatdogcat\"]],\"expected\":[\"catsdogcats\",\"dogcatsdog\",\"ratcatdogcat\"]},{\"inputs\":[[\"cat\",\"dog\",\"catdog\"]],\"expected\":[\"catdog\"]}]}";
}
