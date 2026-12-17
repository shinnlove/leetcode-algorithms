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
 * LeetCode 1813 · 句子相似性 III / Sentence Similarity III · Medium
 * 配套笔记  ../LT_1813_双指针_句子相似性_III.md
 * 手算样例 1（参数列表 → 参考结果）  ["My name is Haley","My Haley"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1379
 * https://leetcode.cn/problems/sentence-similarity-iii/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1813.Sentence%20Similarity%20III/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1813.%20Sentence%20Similarity%20III
 */
public class LT1813SentenceSimilarityIii {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        return new Method1.Solution().areSentencesSimilar(sentence1, sentence2);
    }

    public boolean areSentencesSimilarV2(String sentence1, String sentence2) {
        return new Method2.Solution().areSentencesSimilar(sentence1, sentence2);
    }

    /**
     * 解法 1 · 双指针
     * 较短句须能通过在某一处插入一段连续单词变成较长句，即较短句是较长句的一个「前缀加后缀」拼接。若枚举插入位置并逐词比较，单词数虽不大，但逻辑易与「可在多处插入」混淆。 将两句按空格拆成词数组并保证第一句不短于第二句。从左对齐统计公共前缀，从右对齐统计公共后缀；若二者长度之和覆盖较短句的全部单词，则中间缺口至多一段，恰为一次插入。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为两个句子的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1813.Sentence%20Similarity%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean areSentencesSimilar(String sentence1, String sentence2) {
                var words1 = sentence1.split(" ");
                var words2 = sentence2.split(" ");
                if (words1.length < words2.length) {
                    var t = words1;
                    words1 = words2;
                    words2 = t;
                }
                int m = words1.length, n = words2.length;
                int i = 0, j = 0;
                while (i < n && words1[i].equals(words2[i])) {
                    ++i;
                }
                while (j < n && words1[m - 1 - j].equals(words2[n - 1 - j])) {
                    ++j;
                }
                return i + j >= n;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1813.%20Sentence%20Similarity%20III
     */
    public static class Method2 {
        public static class Solution {
          public boolean areSentencesSimilar(String sentence1, String sentence2) {
            if (sentence1.length() == sentence2.length())
              return sentence1.equals(sentence2);

            String[] words1 = sentence1.split(" ");
            String[] words2 = sentence2.split(" ");
            final int m = words1.length;
            final int n = words2.length;
            // 边界自测  令 m 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (m > n)
              return areSentencesSimilar(sentence2, sentence1);

            int i = 0; // words1's index
            while (i < m && words1[i].equals(words2[i]))
              ++i;
            while (i < m && words1[i].equals(words2[i + n - m]))
              ++i;

            return i == m;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1813, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1813,\"name\":\"areSentencesSimilar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"My name is Haley\",\"My Haley\"],\"expected\":true},{\"inputs\":[\"of\",\"A lot of words\"],\"expected\":false},{\"inputs\":[\"Eating right now\",\"Eating\"],\"expected\":true}]}";
}
