package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1065 · 字符串的索引对 / Index Pairs of a String · Easy
 * 配套笔记  ../LT_1065_字符串专项_字符串的索引对.md
 * 手算样例 1（参数列表 → 参考结果）  ["thestoryofleetcodeandme",["story","fleet","leetcode"]] → [[3,7],[9,13],[10,17]]
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1949
 * https://leetcode.cn/problems/index-pairs-of-a-string/
 * 暴力枚举、前缀树、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/index-pairs-of-a-string.md
 */
public class LT1065IndexPairsOfAString {
    public int[][] indexPairs(String text, String[] words) {
        return new Method1.Solution().indexPairs(text, words);
    }

    public int[][] indexPairsV2(String text, String[] words) {
        return new Method2.Solution().indexPairs(text, words);
    }

    public int[][] indexPairsV3(String text, String[] words) {
        return new Method3.Solution().indexPairs(text, words);
    }

    /**
     * 解法 1 · 暴力枚举
     * 对 $text$ 每个子串查询是否落在单词表中。文本与单词都不长，把单词放入集合后枚举全部 $[i,j]$ 切片即可。 集合给出 $O(1)$ 平均查询，按下标序枚举自然有序。
     * 文本长 n，词表总长 D，最长词 W。Trie 版 O(D+nW+输出数) 时间、O(D) 辅助；枚举子串切片核对最长 W 时最坏 O(nW²)，另计结果排序。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] indexPairs(String text, String[] words) {
                Set<String> s = new HashSet<>(Arrays.asList(words));
                int n = text.length();
                List<int[]> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    for (int j = i; j < n; ++j) {
                        if (s.contains(text.substring(i, j + 1))) {
                            ans.add(new int[] {i, j});
                        }
                    }
                }
                return ans.toArray(new int[ans.size()][2]);
            }
        }
    }

    /**
     * 解法 2 · 前缀树
     * 枚举全部切片在文本较长时做许多失败查询。单词共享前缀时，从每个起点沿前缀树走，失配即可停止。 先把单词插入字典树，对每个 $i$ 从根向右延伸，遇到结束标记则记录 $[i,j]$。
     * 文本长 n，词表总长 D，最长词 W。Trie 版 O(D+nW+输出数) 时间、O(D) 辅助；枚举子串切片核对最长 W 时最坏 O(nW²)，另计结果排序。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
     */
    public static class Method2 {
        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isEnd = false;

            void insert(String word) {
                Trie node = this;
                for (char c : word.toCharArray()) {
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
            public int[][] indexPairs(String text, String[] words) {
                Trie trie = new Trie();
                for (String w : words) {
                    trie.insert(w);
                }
                int n = text.length();
                List<int[]> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    Trie node = trie;
                    for (int j = i; j < n; ++j) {
                        int idx = text.charAt(j) - 'a';
                        if (node.children[idx] == null) {
                            break;
                        }
                        node = node.children[idx];
                        if (node.isEnd) {
                            ans.add(new int[] {i, j});
                        }
                    }
                }
                return ans.toArray(new int[ans.size()][2]);
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * 时间: O(m * k + n ^ 3) 空间: O(m * k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/index-pairs-of-a-string.md
     */
    public static class Method3 {
        public static class Solution {
            public int[][] indexPairs(String text, String[] words) {
                Set<String> wordSet = new HashSet<>(Arrays.asList(words));
                int n = text.length();
                List<int[]> res = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    for (int j = i; j < n; j++) {
                        if (wordSet.contains(text.substring(i, j + 1))) {
                            res.add(new int[] { i, j });
                        }
                    }
                }
                return res.toArray(new int[0][]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1065, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1065,\"name\":\"indexPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"thestoryofleetcodeandme\",[\"story\",\"fleet\",\"leetcode\"]],\"expected\":[[3,7],[9,13],[10,17]]},{\"inputs\":[\"ababa\",[\"aba\",\"ab\"]],\"expected\":[[0,1],[0,2],[2,3],[2,4]]}]}";
}
