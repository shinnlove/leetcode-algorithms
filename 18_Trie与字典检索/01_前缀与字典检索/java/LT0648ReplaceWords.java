package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;
import java.util.List;
import java.util.Comparator;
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
 * LeetCode 648 · 单词替换 / Replace Words · Medium
 * 配套笔记  ../LT_0648_Trie与字典检索_单词替换.md
 * 手算样例 1（参数列表 → 参考结果）  [["cat","bat","rat"],"the cattle was rattled by the battery"] → "the cat was rat by the bat"
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1227
 * https://leetcode.cn/problems/replace-words/
 * 前缀树、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0648.Replace%20Words/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/648.%20Replace%20Words
 */
public class LT0648ReplaceWords {
    public String replaceWords(List<String> dictionary, String sentence) {
        return new Method1.Solution().replaceWords(dictionary, sentence);
    }

    public String replaceWordsV2(List<String> dictionary, String sentence) {
        return new Method2.Solution().replaceWords(dictionary, sentence);
    }

    /**
     * 解法 1 · 前缀树
     * 句子中每个词要用词典里最短词根替换。对每个词扫描全部词根是 $O(\sum|dict||word|)$。 词根插入字典树，沿单词往下走，第一次碰到 $is\_end$ 即最短词根。所有词共享前缀比较。 我们可以使用前缀树来存储词典中的所有词根。定义前缀树节点类 $Trie$，其中包含一个长度为 $26$ 的数组 $children$ 来存储子节点，以及一个布尔变量 $is\_end$ 来标记是否为一个完整的词根。 对于每个词根，我们将其插入前缀树中。对于句子中的每个单词，我们在前缀树中搜索其最短的词根，如果找到了，则替换该单词，否则保持不变。
     * 时间复杂度 O(n／w／ + L)，空间复杂度 O(n／w／)。其中 n 和 ／w／ 分别是词典中词根的数量和平均长度，而 L 是句子中单词的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0648.Replace%20Words/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isEnd = false;

            void insert(String w) {
                Trie node = this;
                for (char c : w.toCharArray()) {
                    int idx = c - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                }
                node.isEnd = true;
            }

            String search(String w) {
                Trie node = this;
                for (int i = 0; i < w.length(); i++) {
                    int idx = w.charAt(i) - 'a';
                    if (node.children[idx] == null) {
                        return w;
                    }
                    node = node.children[idx];
                    if (node.isEnd) {
                        return w.substring(0, i + 1);
                    }
                }
                return w;
            }
        }

        public static class Solution {
            public String replaceWords(List<String> dictionary, String sentence) {
                // 句子中每个词要用词典里最短词根替换。对每个词扫描全部词根是 O(\sum|dict||word|)。 词根插入字典树，沿单词往下走，第一次碰到 is\_end 即最短词根。所有词共享前缀比较。
                Trie trie = new Trie();
                for (String w : dictionary) {
                    trie.insert(w);
                }

                String[] words = sentence.split(" ");
                for (int i = 0; i < words.length; i++) {
                    words[i] = trie.search(words[i]);
                }
                return String.join(" ", words);
            }
        }
    }

    /**
     * 解法 2 · 字典树
     * 词根总长度 D，句中词总长 S。Trie 版期望 O(D+S) 时间、O(D) 辅助，答案占 O(S)；若为每词枚举全部前缀并切片，需另计复制。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/648.%20Replace%20Words
     */
    public static class Method2 {
        public static class TrieNode {
          private TrieNode[] children = new TrieNode[26];
          private String word;
        }

        public static class Solution {
          public String replaceWords(List<String> dictionary, String sentence) {
            StringBuilder sb = new StringBuilder();

            for (final String word : dictionary)
              insert(word);

            final String[] words = sentence.split(" ");
            for (final String word : words)
              sb.append(' ').append(search(word));

            return sb.substring(1).toString();
          }

          private TrieNode root = new TrieNode();

          private void insert(final String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
              final int i = c - 'a';
              if (node.children[i] == null)
                node.children[i] = new TrieNode();
              node = node.children[i];
            }
            node.word = word;
          }

          private String search(final String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
              if (node.word != null)
                return node.word;
              final int i = c - 'a';
              if (node.children[i] == null)
                return word;
              node = node.children[i];
            }
            return word;
          }
        }
    }


    /**
     * 解法 3 · 字典树、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/23-trie/0648-replace-words-2/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public String replaceWords(List<String> dictionary, String sentence) {
                // 按照单词的长度从小到大排序（为什么）
                // Collections.sort(dictionary, (s1, s2) -> s1.length() - s2.length());
                Collections.sort(dictionary, Comparator.comparingInt(String::length));

                // 建树
                Trie trie = new Trie();
                for (String word : dictionary) {
                    trie.insert(word);
                }

                String[] words = sentence.split(" ");
                StringBuilder stringBuilder = new StringBuilder();
                for (String word : words) {
                    // 这句话是核心，搜到前缀停下
                    stringBuilder.append(trie.search(word)).append(" ");
                }

                int len = stringBuilder.length();
                stringBuilder.deleteCharAt(len - 1);
                return stringBuilder.toString();
            }


            private class Trie {

                private class TrieNode {
                    private boolean isWord;
                    private TrieNode[] children = new TrieNode[26];

                    public TrieNode() {
                        this.isWord = false;
                    }
                }

                private TrieNode root;

                public Trie() {
                    root = new TrieNode();
                }

                public void insert(String s) {
                    TrieNode currNode = root;
                    for (char c : s.toCharArray()) {
                        int index = c - 'a';
                        if (currNode.children[index] == null) {
                            currNode.children[index] = new TrieNode();
                        }
                        currNode = currNode.children[index];
                    }
                    currNode.isWord = true;
                }

                public String search(String s) {
                    TrieNode currNode = root;
                    StringBuilder stringBuilder = new StringBuilder();
                    char[] charArray = s.toCharArray();
                    for (char c : charArray) {
                        int index = c - 'a';
                        if (currNode.children[index] == null) {
                            return s;
                        }
                        stringBuilder.append(c);
                        currNode = currNode.children[index];
                        if (currNode.isWord) {
                            return stringBuilder.toString();
                        }
                    }
                    return s;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(648, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":648,\"name\":\"replaceWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"cat\",\"bat\",\"rat\"],\"the cattle was rattled by the battery\"],\"expected\":\"the cat was rat by the bat\"},{\"inputs\":[[\"a\",\"b\",\"c\"],\"aadsfasf absbs bbab cadsfafs\"],\"expected\":\"a a b c\"}]}";
}
