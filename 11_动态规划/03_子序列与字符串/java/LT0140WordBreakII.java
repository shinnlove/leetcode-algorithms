package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 140 · 单词拆分 II / Word Break II · Hard
 * 配套笔记  ../LT_0140_动态规划_单词拆分_II.md
 * 输出全部拆分，结合可达性剪枝与路径恢复。
 * 手算样例 1（参数列表 → 参考结果）  ["catsanddog",["cat","cats","and","sand","dog"]] → ["cats and dog","cat sand dog"]
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #296
 * https://leetcode.cn/problems/word-break-ii/
 * 回溯、回溯 + Trie、动态规划 (自顶向下)
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break-ii.md
 */
public class LT0140WordBreakII {
    public List<String> wordBreak(String s, List<String> wordDict) {
        return new Method1.Solution().wordBreak(s, wordDict);
    }

    public List<String> wordBreakV2(String s, List<String> wordDict) {
        return new Method2.Solution().wordBreak(s, wordDict);
    }

    public List<String> wordBreakV3(String s, List<String> wordDict) {
        return new Method3.Solution().wordBreak(s, wordDict);
    }

    /**
     * 解法 1 · 回溯
     * We need to find all possible ways to segment the string into valid dictionary words. Starting from the beginning of the string, we try every possible prefix that exists in the dictionary. When we find a valid prefix, we recursively process the remaining substring. When we reach the end of the string, we have found a valid segmentation and add it to our result.
     * 时间: O(m + n * 2 ^ n) 空间: O(m + 2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break-ii.md
     */
    public static class Method1 {
        public static class Solution {
            private Set<String> wordSet;
            private List<String> res;

            public List<String> wordBreak(String s, List<String> wordDict) {
                wordSet = new HashSet<>(wordDict);
                res = new ArrayList<>();
                List<String> cur = new ArrayList<>();
                backtrack(s, 0, cur);
                return res;
            }

            private void backtrack(String s, int i, List<String> cur) {
                if (i == s.length()) {
                    res.add(String.join(" ", cur));
                    return;
                }

                for (int j = i; j < s.length(); j++) {
                    String w = s.substring(i, j + 1);
                    if (wordSet.contains(w)) {
                        cur.add(w);
                        backtrack(s, j + 1, cur);
                        cur.remove(cur.size() - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 回溯 + Trie
     * Building a Trie from the dictionary words allows us to efficiently check prefixes while traversing the string. Instead of checking each substring against a set, we walk character by character through the Trie. This can provide early termination when no dictionary word starts with the current prefix, avoiding unnecessary substring operations.
     * 时间: O(m + n * 2 ^ n) 空间: O(m + 2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break-ii.md
     */
    public static class Method2 {
        public static class TrieNode {
            HashMap<Character, TrieNode> children = new HashMap<>();
            boolean isWord = false;
        }

        public static class Trie {
            TrieNode root;

            Trie() {
                root = new TrieNode();
            }

            void addWord(String word) {
                TrieNode curr = root;
                for (char c : word.toCharArray()) {
                    curr.children.putIfAbsent(c, new TrieNode());
                    curr = curr.children.get(c);
                }
                curr.isWord = true;
            }
        }

        public static class Solution {
            public List<String> wordBreak(String s, List<String> wordDict) {
                Trie trie = new Trie();
                for (String word : wordDict) {
                    trie.addWord(word);
                }

                List<String> res = new ArrayList<>();
                backtrack(0, s, new ArrayList<>(), trie, res);
                return res;
            }

            private void backtrack(int index, String s, List<String> path, Trie trie, List<String> res) {
                if (index == s.length()) {
                    res.add(String.join(" ", path));
                    return;
                }

                TrieNode node = trie.root;
                StringBuilder word = new StringBuilder();
                for (int i = index; i < s.length(); i++) {
                    char c = s.charAt(i);
                    if (!node.children.containsKey(c)) {
                        break;
                    }

                    word.append(c);
                    node = node.children.get(c);

                    if (node.isWord) {
                        path.add(word.toString());
                        backtrack(i + 1, s, path, trie, res);
                        path.remove(path.size() - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The pure backtracking approach may recompute results for the same suffix multiple times. By caching the list of all valid sentences that can be formed starting from each index, we avoid redundant computation. When we encounter a starting position we have already processed, we simply return the cached result.
     * 时间: O(m + n * 2 ^ n) 空间: O(m + n * 2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private Set<String> wordSet;
            private Map<Integer, List<String>> cache;

            public List<String> wordBreak(String s, List<String> wordDict) {
                wordSet = new HashSet<>(wordDict);
                cache = new HashMap<>();
                return backtrack(s, 0);
            }

            private List<String> backtrack(String s, int i) {
                if (i == s.length())
                    return Arrays.asList("");
                if (cache.containsKey(i))
                    return cache.get(i);

                List<String> res = new ArrayList<>();
                for (int j = i; j < s.length(); j++) {
                    String w = s.substring(i, j + 1);
                    if (!wordSet.contains(w))
                        continue;
                    List<String> strings = backtrack(s, j + 1);
                    for (String substr : strings) {
                        String sentence = w;
                        if (!substr.isEmpty())
                            sentence += " " + substr;
                        res.add(sentence);
                    }
                }
                cache.put(i, res);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(140, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":140,\"name\":\"wordBreak\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"catsanddog\",[\"cat\",\"cats\",\"and\",\"sand\",\"dog\"]],\"expected\":[\"cats and dog\",\"cat sand dog\"]},{\"inputs\":[\"pineapplepenapple\",[\"apple\",\"pen\",\"applepen\",\"pine\",\"pineapple\"]],\"expected\":[\"pine apple pen apple\",\"pineapple pen apple\",\"pine applepen apple\"]},{\"inputs\":[\"catsandog\",[\"cats\",\"dog\",\"sand\",\"and\",\"cat\"]],\"expected\":[]}]}";
}
