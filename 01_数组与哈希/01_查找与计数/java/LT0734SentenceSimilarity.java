package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 734 · 句子相似性 / Sentence Similarity · Easy
 * 配套笔记  ../LT_0734_数组与哈希_句子相似性.md
 * 手算样例 2（参数列表 → 参考结果）  [["great"],["great"],[]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1913
 * https://leetcode.cn/problems/sentence-similarity/
 * 哈希表、哈希计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0734.Sentence%20Similarity/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/734.%20Sentence%20Similarity
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sentence-similarity.cpp
 */
public class LT0734SentenceSimilarity {
    public boolean areSentencesSimilar(String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
        return new Method1.Solution().areSentencesSimilar(sentence1, sentence2, similarPairs);
    }

    public boolean areSentencesSimilarV2(String[] sentence1, String[] sentence2,
                                     List<List<String>> similarPairs) {
        return new Method2.Solution().areSentencesSimilar(sentence1, sentence2, similarPairs);
    }

    public boolean areSentencesSimilarV3(String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
        return new Method3.Solution().areSentencesSimilar(sentence1, sentence2, similarPairs);
    }

    /**
     * 解法 1 · 哈希表
     * 两句等长时，对应位置要么相同，要么是给定的相似对。相似关系不传递。线性扫一遍即可，需要快速判断一对词是否相似。 把 $similarPairs$ 放进集合，查询为 $O(1)$。对无序对要同时存放两种顺序，或查询时试两个方向。 长度不同直接否；否则逐位比较，既不相同也不在集合中则失败。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为题目中所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0734.Sentence%20Similarity/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean areSentencesSimilar(
                String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
                if (sentence1.length != sentence2.length) {
                    return false;
                }
                Set<List<String>> s = new HashSet<>();
                for (var p : similarPairs) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  [["great","fine"]] → [["drama","acting"],["great","fine"]]。
                    s.add(p);
                }
                for (int i = 0; i < sentence1.length; i++) {
                    if (!sentence1[i].equals(sentence2[i])
                        && !s.contains(List.of(sentence1[i], sentence2[i]))
                        && !s.contains(List.of(sentence2[i], sentence1[i]))) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(max(／sentence1／, ／sentence2／) + ／similarPairs／)，空间 O(／similarPairs／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/734.%20Sentence%20Similarity
     */
    public static class Method2 {
        public static class Solution {
          public boolean areSentencesSimilar(String[] sentence1, String[] sentence2,
                                             List<List<String>> similarPairs) {
            if (sentence1.length != sentence2.length)
              return false;

            // map[key] := all the similar words of key
            Map<String, Set<String>> map = new HashMap<>();

            for (List<String> pair : similarPairs) {
              map.putIfAbsent(pair.get(0), new HashSet<>());
              map.putIfAbsent(pair.get(1), new HashSet<>());
              map.get(pair.get(1)).add(pair.get(0));
              map.get(pair.get(0)).add(pair.get(1));
            }

            for (int i = 0; i < sentence1.length; ++i) {
              if (sentence1[i].equals(sentence2[i]))
                continue;
              if (!map.containsKey(sentence1[i]))
                return false;
              if (!map.get(sentence1[i]).contains(sentence2[i]))
                return false;
            }

            return true;
          }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * Two sentences are similar if they have the same length and each pair of corresponding words is either identical or defined as similar in the given pairs. To check similarity efficiently, we build a lookup structure: a hash map where each word maps to a set of its similar words. Since similarity is symmetric, we add both directions for each pair. Then we simply iterate through both sentences and verify each word pair using `…
     * 时间 O(n + p)，空间 O(p)；时间: O((n + k) · m) 空间: O(k· m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sentence-similarity.md
     */
    public static class Method3 {
        public static class Solution {
        public boolean areSentencesSimilar(String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
                if (sentence1.length != sentence2.length) {
                    return false;
                }

                Map<String, Set<String>> wordToSimilarWords = new HashMap<>();

                for (List<String> pair : similarPairs) {
                    wordToSimilarWords.computeIfAbsent(pair.get(0), value->new HashSet<String>()).add(pair.get(1));
                    wordToSimilarWords.computeIfAbsent(pair.get(1), value->new HashSet<String>()).add(pair.get(0));
                }

                for (int i = 0; i < sentence1.length; i++) {
                    // If the words are equal, continue.
                    if (sentence1[i].equals(sentence2[i])) {
                        continue;
                    }

                    // If the words form a similar pair, continue.
                    if (wordToSimilarWords.containsKey(sentence1[i]) &&
                        wordToSimilarWords.get(sentence1[i]).contains(sentence2[i])) {
                        continue;
                    }
                    return false;
                }

                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(734, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":734,\"name\":\"areSentencesSimilar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"great\",\"acting\",\"skills\"],[\"fine\",\"drama\",\"talent\"],[[\"great\",\"fine\"],[\"drama\",\"acting\"],[\"skills\",\"talent\"]]],\"expected\":true},{\"inputs\":[[\"great\"],[\"great\"],[]],\"expected\":true},{\"inputs\":[[\"great\"],[\"doubleplus\",\"good\"],[[\"great\",\"doubleplus\"]]],\"expected\":false}]}";
}
