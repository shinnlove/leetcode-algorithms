package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 676 · 实现一个魔法字典 / Implement Magic Dictionary · Medium
 * 配套笔记  ../LT_0676_数据结构设计_实现一个魔法字典.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1609
 * https://leetcode.cn/problems/implement-magic-dictionary/
 * 前缀树 + DFS、哈希表、字典树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0676.Implement%20Magic%20Dictionary/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/676.%20Implement%20Magic%20Dictionary
 */
public class LT0676ImplementMagicDictionary {
    /**
     * 解法 1 · 前缀树 + DFS
     * 以 dfs(w, 0, this, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 查询须与词典中某词恰好差一个字母。对每个查询扫全部词，词数与长度乘积在多次查询时偏大。 词插入字典树。搜索时 DFS：能沿原字母走则先走；尚未改过则可改走别的孩子并把 $diff$ 置 $1$。结束时 $diff$ 必须恰为 $1$ 且在词尾。
     * 时间复杂度 O(nl + ql／\Sigma／)，空间复杂度 O(nl)。其中 n 和 l 分别是字典中的单词数量和单词的平均长度，而 q 是搜索的单词数量。另外 ／\Sigma／ 表示字符集的大小，这里字符集为小写英文字母，因此 ／\Sigma／=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0676.Implement%20Magic%20Dictionary/README.md
     */
    public static class Method1 {
        public static class Trie {
            private Trie[] children = new Trie[26];
            private boolean isEnd;

            public void insert(String w) {
                Trie node = this;
                for (char c : w.toCharArray()) {
                    int i = c - 'a';
                    if (node.children[i] == null) {
                        node.children[i] = new Trie();
                    }
                    node = node.children[i];
                }
                node.isEnd = true;
            }

            public boolean search(String w) {
                return dfs(w, 0, this, 0);
            }

            private boolean dfs(String w, int i, Trie node, int diff) {
                if (i == w.length()) {
                    return diff == 1 && node.isEnd;
                }
                int j = w.charAt(i) - 'a';
                if (node.children[j] != null) {
                    if (dfs(w, i + 1, node.children[j], diff)) {
                        return true;
                    }
                }
                if (diff == 0) {
                    for (int k = 0; k < 26; k++) {
                        if (k != j && node.children[k] != null) {
                            if (dfs(w, i + 1, node.children[k], 1)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        }

        public static class MagicDictionary {
            private Trie trie = new Trie();

            public MagicDictionary() {
            }

            public void buildDict(String[] dictionary) {
                for (String w : dictionary) {
                    trie.insert(w);
                }
            }

            public boolean search(String searchWord) {
                return trie.search(searchWord);
            }
        }

        /**
         * Your MagicDictionary object will be instantiated and called as such:
         * MagicDictionary obj = new MagicDictionary();
         * obj.buildDict(dictionary);
         * boolean param_2 = obj.search(searchWord);
         */
    }

    /**
     * 解法 2 · 哈希表
     * 时间 Constructor: O(1) buildDict(dictionary: list[str]): O(\Sigma ／dictionary[i]／^2) search(searchWord: str): O(／searchWord／^2)，空间 O(\Sigma ／dictionary[i]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/676.%20Implement%20Magic%20Dictionary
     */
    public static class Method2 {
        public static class TrieNode {
          public TrieNode[] children = new TrieNode[26];
          public boolean isWord = false;
        }

        public static class MagicDictionary {
          public void buildDict(String[] dictionary) {
            for (final String word : dictionary)
              insert(word);
          }

          public boolean search(final String searchWord) {
            TrieNode node = root;
            for (int i = 0; i < searchWord.length(); ++i) {
              final int index = searchWord.charAt(i) - 'a';
              for (int j = 0; j < 26; ++j) {
                if (j == index)
                  continue;
                TrieNode child = node.children[j];
                if (child == null)
                  continue;
                // Replace the searchWord[i] with ('a' + j), then check if
                // searchWord[i + 1..n) matches `child`.
                if (find(child, searchWord, i + 1))
                  return true;
              }
              if (node.children[index] == null)
                return false;
              node = node.children[index];
            }
            return false;
          }

          private TrieNode root = new TrieNode();

          private void insert(final String word) {
            TrieNode node = root;
            for (final char c : word.toCharArray()) {
              final int i = c - 'a';
              if (node.children[i] == null)
                node.children[i] = new TrieNode();
              node = node.children[i];
            }
            node.isWord = true;
          }

          private boolean find(TrieNode node, final String word, int s) {
            for (int i = s; i < word.length(); ++i) {
              final int index = word.charAt(i) - 'a';
              if (node.children[index] == null)
                return false;
              node = node.children[index];
            }
            return node.isWord;
          }
        }
    }

    /**
     * 解法 3 · 字典树
     * 时间 Constructor: O(1) buildDict(dictionary: list[str]): O(\Sigma ／dictionary[i]／) search(searchWord: str): O(26／searchWord／ · k), 其中 k is average number of children a node has，空间 O(\Sigma ／dictionary[i]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/676.%20Implement%20Magic%20Dictionary
     */
    public static class Method3 {
        public static class MagicDictionary {
          public void buildDict(String[] dictionary) {
            for (final String word : dictionary)
              for (int i = 0; i < word.length(); ++i) {
                final String replaced = getReplaced(word, i);
                // 样例 1 中，观察本行执行后 dict 的变化（节选）  {"*ello":h} → {"h*llo":e,"*ello":h} → {"h*llo":e,"he*lo":l,"*ello":h}。
                dict.put(replaced, dict.containsKey(replaced) ? '*' : word.charAt(i));
              }
          }

          public boolean search(final String searchWord) {
            for (int i = 0; i < searchWord.length(); ++i) {
              final String replaced = getReplaced(searchWord, i);
              if (dict.getOrDefault(replaced, searchWord.charAt(i)) != searchWord.charAt(i))
                return true;
            }
            return false;
          }

          private Map<String, Character> dict = new HashMap<>();

          private String getReplaced(final String s, int i) {
            return s.substring(0, i) + '*' + s.substring(i + 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(676, new Class<?>[]{Method1.MagicDictionary.class, Method2.MagicDictionary.class, Method3.MagicDictionary.class}, CASES);
    }

    private static final String CASES = "{\"id\":676,\"name\":\"MagicDictionary\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MagicDictionary\",\"buildDict\",\"search\",\"search\",\"search\",\"search\"],[[],[[\"hello\",\"leetcode\"]],[\"hello\"],[\"hhllo\"],[\"hell\"],[\"leetcoded\"]]],\"expected\":[null,null,false,true,false,false]}]}";
}
