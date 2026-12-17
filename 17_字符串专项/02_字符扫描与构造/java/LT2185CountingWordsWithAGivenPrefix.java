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
 * LeetCode 2185 · 统计包含给定前缀的字符串 / Counting Words With a Given Prefix · Easy
 * 配套笔记  ../LT_2185_字符串专项_统计包含给定前缀的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [["pay","attention","practice","attend"],"at"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1185
 * https://leetcode.cn/problems/counting-words-with-a-given-prefix/
 * 一次遍历、前缀树、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2185.Counting%20Words%20With%20a%20Given%20Prefix/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/counting-words-with-a-given-prefix.md
 */
public class LT2185CountingWordsWithAGivenPrefix {
    public int prefixCount(String[] words, String pref) {
        return new Method1.Solution().prefixCount(words, pref);
    }

    public int prefixCountV2(String[] words, String pref) {
        return new Method2.Solution().prefixCount(words, pref);
    }

    public int prefixCountV3(String[] words, String pref) {
        return new Method3.Solution().prefixCount(words, pref);
    }

    /**
     * 解法 1 · 一次遍历
     * 统计以 $pref$ 开头的单词个数。单词数量与长度都不大，对每个词做前缀判断即可。 $startswith$ 比较至多 $|pref|$ 个字符。 答案为真值之和。
     * 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别是字符串数组 words 和字符串 pref 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2185.Counting%20Words%20With%20a%20Given%20Prefix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int prefixCount(String[] words, String pref) {
                int ans = 0;
                for (String w : words) {
                    if (w.startsWith(pref)) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀树
     * 方法一已线性扫过所有字符。若同一词表上还有多次前缀询问，可先建字典树，把前缀计数存在结点上。 插入时沿路径增加 $cnt$，查询则走到 $pref$ 对应结点读取 $cnt$，中途缺失则返回 $0$。 本题只有一次查询，字典树作为可扩展的第二种写法。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 是字符串数组 words 中所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2185.Counting%20Words%20With%20a%20Given%20Prefix/README.md
     */
    public static class Method2 {
        public static class Trie {
            private Trie[] children = new Trie[26];
            private int cnt;

            public void insert(String w) {
                Trie node = this;
                for (int i = 0; i < w.length(); ++i) {
                    int j = w.charAt(i) - 'a';
                    if (node.children[j] == null) {
                        node.children[j] = new Trie();
                    }
                    node = node.children[j];
                    ++node.cnt;
                }
            }

            public int search(String pref) {
                Trie node = this;
                for (int i = 0; i < pref.length(); ++i) {
                    int j = pref.charAt(i) - 'a';
                    if (node.children[j] == null) {
                        return 0;
                    }
                    node = node.children[j];
                }
                return node.cnt;
            }
        }

        public static class Solution {
            public int prefixCount(String[] words, String pref) {
                Trie tree = new Trie();
                for (String w : words) {
                    tree.insert(w);
                }
                return tree.search(pref);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * To check if a word has a given prefix, we compare the first few characters of the word with the prefix string. If the word is shorter than the prefix, it cannot have that prefix. Otherwise, we check character by character until we either find a mismatch or confirm all prefix characters match.
     * 时间: O(m * n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/counting-words-with-a-given-prefix.md
     */
    public static class Method3 {
        public static class Solution {
            public int prefixCount(String[] words, String pref) {
                int N = pref.length(), res = 0;

                for (String w : words) {
                    if (w.length() < N) continue;
                    int inc = 1;
                    for (int i = 0; i < N; i++) {
                        if (w.charAt(i) != pref.charAt(i)) {
                            inc = 0;
                            break;
                        }
                    }
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 1 → 2。
                    res += inc;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2185, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2185,\"name\":\"prefixCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"pay\",\"attention\",\"practice\",\"attend\"],\"at\"],\"expected\":2},{\"inputs\":[[\"leetcode\",\"win\",\"loops\",\"success\"],\"code\"],\"expected\":0}]}";
}
