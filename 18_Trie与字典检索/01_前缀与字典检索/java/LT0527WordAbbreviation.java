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
 * LeetCode 527 · 单词缩写 / Word Abbreviation · Hard
 * 配套笔记  ../LT_0527_Trie与字典检索_单词缩写.md
 * 手算样例 2（参数列表 → 参考结果）  [["aa","aaa"]] → ["aa","aaa"]
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1806
 * https://leetcode.cn/problems/word-abbreviation/
 * 分组字典树、枚举所有候选、Group + Least Common Prefix
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0527.Word%20Abbreviation/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/527.%20Word%20Abbreviation
 */
public class LT0527WordAbbreviation {
    public List<String> wordsAbbreviation(List<String> words) {
        return new Method1.Solution().wordsAbbreviation(words);
    }

    public List<String> wordsAbbreviationV2(List<String> words) {
        return new Method2.Solution().wordsAbbreviation(words);
    }

    public List<String> wordsAbbreviationV3(List<String> words) {
        return new Method3.Solution().wordsAbbreviation(words);
    }

    /**
     * 解法 1 · 分组字典树
     * 缩写形如「首字母 + 中间长度 + 尾字母」，冲突时要加长前缀直到唯一。对每对单词比较前缀在 $n ≤ 400$ 时尚可，但要反复求最长公共前缀。 只有长度与尾字母都相同的单词才会缩写冲突，故按 $(|w|, w[-1])$ 分组。组内插入字典树并在节点上计数；查询时走到计数为 $1$ 的深度就是可区分前缀长度。短于「缩写所能节省」时退回原词。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有单词的长度和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0527.Word%20Abbreviation/README.md
     */
    public static class Method1 {
        public static class Trie {
            private final Trie[] children = new Trie[26];
            private int cnt;

            public void insert(String w) {
                Trie node = this;
                for (char c : w.toCharArray()) {
                    int idx = c - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                    ++node.cnt;
                }
            }

            public int search(String w) {
                Trie node = this;
                int ans = 0;
                for (char c : w.toCharArray()) {
                    ++ans;
                    int idx = c - 'a';
                    node = node.children[idx];
                    if (node.cnt == 1) {
                        return ans;
                    }
                }
                return w.length();
            }
        }

        public static class Solution {
            public List<String> wordsAbbreviation(List<String> words) {
                Map<List<Integer>, Trie> tries = new HashMap<>();
                for (var w : words) {
                    // 样例 1 中，观察本行执行后 key 的变化（节选）  [4,4] → [3,3] → [8,11] → [2,4]。
                    var key = List.of(w.length(), w.charAt(w.length() - 1) - 'a');
                    tries.putIfAbsent(key, new Trie());
                    tries.get(key).insert(w);
                }
                List<String> ans = new ArrayList<>();
                for (var w : words) {
                    int m = w.length();
                    var key = List.of(m, w.charAt(m - 1) - 'a');
                    int cnt = tries.get(key).search(w);
                    ans.add(cnt + 2 >= m ? w : w.substring(0, cnt) + (m - cnt - 1) + w.substring(m - 1));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * 时间 O((\Sigma ／words[i]／)^2)，空间 O(\Sigma ／words[i]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/527.%20Word%20Abbreviation
     */
    public static class Method2 {
        public static class Solution {
          public List<String> wordsAbbreviation(List<String> words) {
            record IndexedWord(String word, int index) {}
            String[] ans = new String[words.size()];
            Map<String, List<IndexedWord>> abbrevToIndexedWords = new HashMap<>();

            for (int i = 0; i < words.size(); ++i) {
              final String abbrev = getAbbrev(words.get(i), 0);
              abbrevToIndexedWords.putIfAbsent(abbrev, new ArrayList<>());
              abbrevToIndexedWords.get(abbrev).add(new IndexedWord(words.get(i), i));
            }

            for (List<IndexedWord> indexedWords : abbrevToIndexedWords.values()) {
              Collections.sort(indexedWords, (a, b) -> a.word.compareTo(b.word));
              int[] lcp = new int[indexedWords.size()];
              for (int i = 1; i < indexedWords.size(); ++i) {
                final int k = longestCommonPrefix(indexedWords.get(i - 1).word, indexedWords.get(i).word);
                lcp[i - 1] = Math.max(lcp[i - 1], k);
                lcp[i] = k;
              }
              for (int i = 0; i < indexedWords.size(); ++i)
                ans[indexedWords.get(i).index] = getAbbrev(indexedWords.get(i).word, lcp[i]);
            }

            return Arrays.asList(ans);
          }

          private String getAbbrev(final String s, int prefixIndex) {
            final int n = s.length();
            final int num = n - (prefixIndex + 1) - 1;
            final int numLength = num < 10 ? 1 : num < 100 ? 2 : 3;
            final int abbrevLength = (prefixIndex + 1) + numLength + 1;
            // 边界自测  令 abbrevLength 恰好等于 n，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (abbrevLength >= n)
              return s;
            return s.substring(0, prefixIndex + 1) + num + s.charAt(n - 1);
          }

          private int longestCommonPrefix(final String s1, final String s2) {
            int i = 0;
            while (i < s1.length() && i < s2.length() && s1.charAt(i) == s2.charAt(i))
              ++i;
            return i;
          }
        }
    }

    /**
     * 解法 3 · Group + Least Common Prefix
     * 时间 O(\Sigma ／words[i]／log\Sigma ／words[i]／)，空间 O(\Sigma ／words[i]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/527.%20Word%20Abbreviation
     */
    public static class Method3 {
        public static class TrieNode {
          public TrieNode[] children = new TrieNode[26];
          public int count = 0;
        }

        public static class Solution {
          public List<String> wordsAbbreviation(List<String> words) {
            record IndexedWord(String word, int index) {}
            String[] ans = new String[words.size()];
            Map<String, List<IndexedWord>> abbrevToIndexedWords = new HashMap<>();

            for (int i = 0; i < words.size(); ++i) {
              final String abbrev = getAbbrev(words.get(i), 0);
              abbrevToIndexedWords.putIfAbsent(abbrev, new ArrayList<>());
              abbrevToIndexedWords.get(abbrev).add(new IndexedWord(words.get(i), i));
            }

            for (List<IndexedWord> indexedWords : abbrevToIndexedWords.values()) {
              TrieNode root = new TrieNode();
              for (IndexedWord iw : indexedWords)
                insertWord(root, iw.word);
              for (IndexedWord iw : indexedWords) {
                final int index = firstUniqueIndex(root, iw.word);
                ans[iw.index] = getAbbrev(iw.word, index);
              }
            }

            return Arrays.asList(ans);
          }

          private String getAbbrev(final String s, int prefixIndex) {
            final int n = s.length();
            final int num = n - (prefixIndex + 1) - 1;
            final int numLength = num < 10 ? 1 : num < 100 ? 2 : 3;
            final int abbrevLength = (prefixIndex + 1) + numLength + 1;
            // 边界自测  令 abbrevLength 恰好等于 n，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (abbrevLength >= n)
              return s;
            return s.substring(0, prefixIndex + 1) + num + s.charAt(n - 1);
          }

          private void insertWord(TrieNode root, final String word) {
            TrieNode node = root;
            for (final char c : word.toCharArray()) {
              final int i = c - 'a';
              if (node.children[i] == null)
                node.children[i] = new TrieNode();
              node = node.children[i];
              ++node.count;
            }
          }

          private int firstUniqueIndex(TrieNode root, final String word) {
            TrieNode node = root;
            for (int i = 0; i < word.length(); ++i) {
              node = node.children[word.charAt(i) - 'a'];
              if (node.count == 1)
                return i;
            }
            return word.length();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(527, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":527,\"name\":\"wordsAbbreviation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"like\",\"god\",\"internal\",\"me\",\"internet\",\"interval\",\"intension\",\"face\",\"intrusion\"]],\"expected\":[\"l2e\",\"god\",\"internal\",\"me\",\"i6t\",\"interval\",\"inte4n\",\"f2e\",\"intr4n\"]},{\"inputs\":[[\"aa\",\"aaa\"]],\"expected\":[\"aa\",\"aaa\"]}]}";
}
