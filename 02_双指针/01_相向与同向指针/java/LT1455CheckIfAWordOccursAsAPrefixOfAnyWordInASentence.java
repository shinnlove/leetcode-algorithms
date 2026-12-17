package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 1455 · 检查单词是否为句中其他单词的前缀 / Check If a Word Occurs As a Prefix of Any Word in a Sentence · Easy
 * 配套笔记  ../LT_1455_双指针_检查单词是否为句中其他单词的前缀.md
 * 手算样例 1（参数列表 → 参考结果）  ["i love eating burger","burg"] → 4
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1827
 * https://leetcode.cn/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/
 * 字符串分割
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1455.Check%20If%20a%20Word%20Occurs%20As%20a%20Prefix%20of%20Any%20Word%20in%20a%20Sentence/README.md
 */
public class LT1455CheckIfAWordOccursAsAPrefixOfAnyWordInASentence {
    public int isPrefixOfWord(String sentence, String searchWord) {
        return new Method1.Solution().isPrefixOfWord(sentence, searchWord);
    }

    /**
     * 解法 1 · 字符串分割
     * 句子很短。按空格拆成单词后，检查 $searchWord$ 是否为某个词的前缀，返回 $1$ 起始下标。
     * 时间复杂度 O(mn)，空间复杂度 O(m)。其中 m 和 n 分别是 sentence 和 searchWord 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1455.Check%20If%20a%20Word%20Occurs%20As%20a%20Prefix%20of%20Any%20Word%20in%20a%20Sentence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int isPrefixOfWord(String sentence, String searchWord) {
                String[] words = sentence.split(" ");
                for (int i = 0; i < words.length; ++i) {
                    if (words[i].startsWith(searchWord)) {
                        return i + 1;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1455, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1455,\"name\":\"isPrefixOfWord\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"i love eating burger\",\"burg\"],\"expected\":4},{\"inputs\":[\"this problem is an easy problem\",\"pro\"],\"expected\":2},{\"inputs\":[\"i am tired\",\"you\"],\"expected\":-1}]}";
}
