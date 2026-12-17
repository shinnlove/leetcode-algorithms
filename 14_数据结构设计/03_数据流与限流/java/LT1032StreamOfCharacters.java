package com.shinnlove.springall.algorithm.leetcode.design_14.stream;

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
 * LeetCode 1032 · 字符流 / Stream of Characters · Hard
 * 配套笔记  ../LT_1032_数据结构设计_字符流.md
 * 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
 * 14_数据结构设计 / 03_数据流与限流 · 全局 #1124
 * https://leetcode.cn/problems/stream-of-characters/
 * 前缀树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1032.Stream%20of%20Characters/README.md
 */
public class LT1032StreamOfCharacters {
    /**
     * 解法 1 · 前缀树
     * 每次查询都对历史字符流做一次多模式匹配， $q≤ 4× 10^4$ 且模式总长可观，朴素扫描会重复读同一后缀。询问的是「当前流是否以某个单词结尾」，因此应按后缀匹配。 把每个单词反转后插入前缀树，查询时从流的末尾往前走树。单词最长 $200$，故只需回看有限界长。 构造时建反向前缀树，查询把新字母追加到缓冲并在树上走至多 $201$ 步，遇到结束标记即成功。
     * 时间复杂度方面，构造函数的时间复杂度为 O(L)，而 query 函数的时间复杂度为 O(M)。其中 L 为字符串数组 words 中所有字符串的长度之和，而 M 为字符串数组 words 中字符串的最大长度。空间复杂度 O(L)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1032.Stream%20of%20Characters/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isEnd = false;

            public void insert(String w) {
                Trie node = this;
                for (int i = w.length() - 1; i >= 0; --i) {
                    int idx = w.charAt(i) - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                }
                node.isEnd = true;
            }

            public boolean query(StringBuilder s) {
                Trie node = this;
                for (int i = s.length() - 1; i >= 0; --i) {
                    int idx = s.charAt(i) - 'a';
                    if (node.children[idx] == null) {
                        return false;
                    }
                    node = node.children[idx];
                    if (node.isEnd) {
                        return true;
                    }
                }
                return false;
            }
        }

        public static class StreamChecker {
            private StringBuilder sb = new StringBuilder();
            private Trie trie = new Trie();

            public StreamChecker(String[] words) {
                for (String w : words) {
                    trie.insert(w);
                }
            }

            public boolean query(char letter) {
                sb.append(letter);
                return trie.query(sb);
            }
        }

        /**
         * Your StreamChecker object will be instantiated and called as such:
         * StreamChecker obj = new StreamChecker(words);
         * boolean param_1 = obj.query(letter);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(1032, new Class<?>[]{Method1.StreamChecker.class}, CASES);
    }

    private static final String CASES = "{\"id\":1032,\"name\":\"StreamChecker\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"StreamChecker\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\",\"query\"],[[[\"cd\",\"f\",\"kl\"]],[\"a\"],[\"b\"],[\"c\"],[\"d\"],[\"e\"],[\"f\"],[\"g\"],[\"h\"],[\"i\"],[\"j\"],[\"k\"],[\"l\"]]],\"expected\":[null,false,false,false,true,false,true,false,false,false,false,false,true]}]}";
}
