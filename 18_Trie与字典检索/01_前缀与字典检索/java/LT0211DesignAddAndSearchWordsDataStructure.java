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
 * LeetCode 211 · 添加与搜索单词 - 数据结构设计 / Design Add and Search Words Data Structure · Medium
 * 配套笔记  ../LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md
 * 点可以匹配任意字母，需要分支 DFS。
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #136
 * https://leetcode.cn/problems/design-add-and-search-words-data-structure/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md
 */
public class LT0211DesignAddAndSearchWordsDataStructure {
    /**
     * 解法 1 · Trie 分支搜索通配符
     * 精确匹配可用哈希表，但模式中的 $.$ 可代表任一字母，按词枚举无法高效处理通配。单词由小写字母构成，适合前缀树。 添加时沿 $26$ 叉路径建结点；搜索遇到普通字符则走固定边，遇到 $.$ 则对所有非空孩子分支，终点需为词尾。
     * 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isEnd;
        }

        public static class WordDictionary {
            private Trie trie;

            /** Initialize your data structure here. */
            public WordDictionary() {
                trie = new Trie();
            }

            public void addWord(String word) {
                Trie node = trie;
                for (char c : word.toCharArray()) {
                    // 样例 1 中，观察本行执行后 idx 的变化（节选）  1 → 0 → 3 → 3。
                    int idx = c - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                }
                node.isEnd = true;
            }

            public boolean search(String word) {
                return search(word, trie);
            }

            private boolean search(String word, Trie node) {
                for (int i = 0; i < word.length(); ++i) {
                    char c = word.charAt(i);
                    int idx = c - 'a';
                    if (c != '.' && node.children[idx] == null) {
                        return false;
                    }
                    if (c == '.') {
                        for (Trie child : node.children) {
                            if (child != null && search(word.substring(i + 1), child)) {
                                return true;
                            }
                        }
                        return false;
                    }
                    node = node.children[idx];
                }
                return node.isEnd;
            }
        }

        /**
         * Your WordDictionary object will be instantiated and called as such:
         * WordDictionary obj = new WordDictionary();
         * obj.addWord(word);
         * boolean param_2 = obj.search(word);
         */
    }


    /**
     * 解法 2 · 字典树
     * 以 dfs(word, 0, root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/211.%20Add%20and%20Search%20Word%20-%20Data%20structure%20design
     */
    public static class Method2 {
        public static class TrieNode {
          public TrieNode[] children = new TrieNode[26];
          public boolean isWord = false;
        }

        public static class WordDictionary {
          public void addWord(final String word) {
            TrieNode node = root;
            for (final char c : word.toCharArray()) {
              final int i = c - 'a';
              if (node.children[i] == null)
                node.children[i] = new TrieNode();
              node = node.children[i];
            }
            node.isWord = true;
          }

          public boolean search(final String word) {
            return dfs(word, 0, root);
          }

          private TrieNode root = new TrieNode();

          private boolean dfs(final String word, int s, TrieNode node) {
            if (s == word.length())
              return node.isWord;
            if (word.charAt(s) != '.') {
              TrieNode next = node.children[word.charAt(s) - 'a'];
              return next == null ? false : dfs(word, s + 1, next);
            }

            // If word[s] == '.', then search all the 26 children.
            for (int i = 0; i < 26; ++i)
              if (node.children[i] != null && dfs(word, s + 1, node.children[i]))
                return true;

            return false;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(211, new Class<?>[]{Method1.WordDictionary.class, Method2.WordDictionary.class}, CASES);
    }

    private static final String CASES = "{\"id\":211,\"name\":\"WordDictionary\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"WordDictionary\",\"addWord\",\"addWord\",\"addWord\",\"search\",\"search\",\"search\",\"search\"],[[],[\"bad\"],[\"dad\"],[\"mad\"],[\"pad\"],[\"bad\"],[\".ad\"],[\"b..\"]]],\"expected\":[null,null,null,null,false,true,true,true]}]}";
}
