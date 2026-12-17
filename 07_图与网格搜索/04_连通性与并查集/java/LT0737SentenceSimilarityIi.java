package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 737 · 句子相似性 II / Sentence Similarity II · Medium
 * 配套笔记  ../LT_0737_图与网格搜索_句子相似性_II.md
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1229
 * https://leetcode.cn/problems/sentence-similarity-ii/
 * 题解实现、DFS、哈希计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0737.Sentence%20Similarity%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/737.%20Sentence%20Similarity%20II
 */
public class LT0737SentenceSimilarityIi {
    public boolean areSentencesSimilarTwo(String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
        return new Method1.Solution().areSentencesSimilarTwo(sentence1, sentence2, similarPairs);
    }

    public boolean areSentencesSimilarTwoV2(String[] words1, String[] words2,
                                        List<List<String>> pairs) {
        return new Method2.Solution().areSentencesSimilarTwo(words1, words2, pairs);
    }

    /**
     * 解法 1 · 并查集传递相似性
     * 与「句子相似性」不同，相似关系可传递。直接存边对不够，需要知道两词是否落在同一连通分量。词数由相似对规模限制，并查集合适。 先给出现过的词编号，相似对做一次合并。比较句子时，相同词通过；否则两者都必须出现在并查集中且根相同。 长度不同直接失败。查找带路径压缩，总时间与词数及句长近线性。
     * 设 N 为两句长度，M 为相似词对数，U 为不同词数，哈希并查集的保守摊还上界 O((M+N) log(U+1))，辅助 O(U+M)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0737.Sentence%20Similarity%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public boolean areSentencesSimilarTwo(
                String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
                if (sentence1.length != sentence2.length) {
                    return false;
                }
                int n = similarPairs.size();
                p = new int[n << 1];
                for (int i = 0; i < p.length; ++i) {
                    p[i] = i;
                }
                Map<String, Integer> words = new HashMap<>();
                int idx = 0;
                for (List<String> e : similarPairs) {
                    String a = e.get(0), b = e.get(1);
                    if (!words.containsKey(a)) {
                        words.put(a, idx++);
                    }
                    if (!words.containsKey(b)) {
                        words.put(b, idx++);
                    }
                    p[find(words.get(a))] = find(words.get(b));
                }
                for (int i = 0; i < sentence1.length; ++i) {
                    if (Objects.equals(sentence1[i], sentence2[i])) {
                        continue;
                    }
                    if (!words.containsKey(sentence1[i]) || !words.containsKey(sentence2[i])
                        || find(words.get(sentence1[i])) != find(words.get(sentence2[i]))) {
                        return false;
                    }
                }
                return true;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · DFS、哈希计数、哈希集合
     * 时间 O(max(／sentence1／, ／sentence2／) · ／similarPairs／)，空间 O(／similarPairs／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/737.%20Sentence%20Similarity%20II
     */
    public static class Method2 {
        public static class Solution {
          public boolean areSentencesSimilarTwo(String[] words1, String[] words2,
                                                List<List<String>> pairs) {
            if (words1.length != words2.length)
              return false;

            // graph[key] := all the similar words of key
            Map<String, Set<String>> graph = new HashMap<>();

            for (List<String> pair : pairs) {
              graph.putIfAbsent(pair.get(0), new HashSet<>());
              graph.putIfAbsent(pair.get(1), new HashSet<>());
              graph.get(pair.get(1)).add(pair.get(0));
              graph.get(pair.get(0)).add(pair.get(1));
            }

            for (int i = 0; i < words1.length; ++i) {
              if (words1[i].equals(words2[i]))
                continue;
              if (!graph.containsKey(words1[i]))
                return false;
              if (!dfs(graph, words1[i], words2[i], new HashSet<>()))
                return false;
            }

            return true;
          }

          private boolean dfs(Map<String, Set<String>> graph, final String source, final String target,
                              Set<String> seen) {
            if (graph.get(source).contains(target))
              return true;

            seen.add(source);

            for (final String child : graph.get(source)) {
              if (seen.contains(child))
                continue;
              if (dfs(graph, child, target, seen))
                return true;
            }

            return false;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(737, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":737,\"name\":\"areSentencesSimilarTwo\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"great\",\"acting\",\"skills\"],[\"fine\",\"drama\",\"talent\"],[[\"great\",\"good\"],[\"fine\",\"good\"],[\"drama\",\"acting\"],[\"skills\",\"talent\"]]],\"expected\":true},{\"inputs\":[[\"I\",\"love\",\"leetcode\"],[\"I\",\"love\",\"onepiece\"],[[\"manga\",\"onepiece\"],[\"platform\",\"anime\"],[\"leetcode\",\"platform\"],[\"anime\",\"manga\"]]],\"expected\":true},{\"inputs\":[[\"I\",\"love\",\"leetcode\"],[\"I\",\"love\",\"onepiece\"],[[\"manga\",\"hunterXhunter\"],[\"platform\",\"anime\"],[\"leetcode\",\"platform\"],[\"anime\",\"manga\"]]],\"expected\":false}]}";
}
