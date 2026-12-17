package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.List;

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
 * 学习笔记：../LT_0692_堆与TopK_前K个高频单词.md
 * LeetCode 692 · 前K个高频单词 / Top K Frequent Words · Medium
 * 09_堆与TopK / 01_TopK与选择 · 全局 #383
 * https://leetcode.cn/problems/top-k-frequent-words/
 * 哈希表 + 排序、哈希表 + 小顶堆、哈希表 + TreeSet
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
 */
public class LT0692TopKFrequentWords {
    public List<String> topKFrequent(String[] words, int k) {
        return new Method1.Solution().topKFrequent(words, k);
    }

    public List<String> topKFrequentV2(String[] words, int k) {
        return new Method2.Solution().topKFrequent(words, k);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 统计次数后，按次数从多到少、同频按单词从小到大排列。
     * 平均时间 O(n log n)，空间 O(n)，排序原始 n 个词，忽略词长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> topKFrequent(String[] words, int k) {

                // 1. 词是键，次数是值。计数完成后再按频率排序，保证比较过程中优先级不变。
                Map<String, Integer> cnt = new HashMap<>();
                for (String w : words) {
                    cnt.merge(w, 1, Integer::sum);
                }

                // 2. 按次数降序、词典序升序排列原始数组。排序会改变 words 的顺序。
                Arrays.sort(words, (a, b) -> {
                    int c1 = cnt.get(a), c2 = cnt.get(b);
                    return c1 == c2 ? a.compareTo(b) : c2 - c1;
                });
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < words.length && ans.size() < k; ++i) {
                    // 3. 相同单词排序后连在一起，只有第一次出现时才占一个名额。
                    if (i == 0 || !words[i].equals(words[i - 1])) {
                        ans.add(words[i]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 + 小顶堆
     * 堆中保留暂时领先的 k 个不同单词。每轮多放一个，再剔除频率最低、同频时字典序最大的词。
     * 平均时间 O(n + U log(k + 1))，空间 O(U + k)，U 为不同词数，忽略词长。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
     */
    public static class Method2 {
        public static class Solution {
          public List<String> topKFrequent(String[] words, int k) {
            record T(String word, int freq) {}
            List<String> ans = new ArrayList<>();
            Map<String, Integer> count = new HashMap<>();

            // 1. 先定义淘汰顺序。paris 与 shanghai 同频时，堆顶应当先取出 shanghai。
            Queue<T> heap = new PriorityQueue<>(
                Comparator.comparingInt(T::freq).thenComparing(T::word, Comparator.reverseOrder()));

            for (final String word : words)
              count.merge(word, 1, Integer::sum);

            // 2. 每个不同单词只入堆一次。超过 k 个就移除最弱的一项，入选者始终不超过 k 个。
            for (final String word : count.keySet()) {
              heap.offer(new T(word, count.get(word)));
              if (heap.size() > k)
                heap.poll();
            }

            // 3. 每次取出的都是剩余候选中排名最低的单词，直接遍历堆不能得到相同顺序。
            while (!heap.isEmpty())
              ans.add(heap.poll().word);

            // 4. Collections.reverse 原地翻转结果，没有返回值。
            Collections.reverse(ans);
            return ans;
          }
        }
    }

    /**
     * 解法 3 · 哈希表 + TreeSet
     * 将词频表的条目树形排序，先按频率降序，再按单词升序。所有词均为小写。
     * 平均时间 O(n + U log U)，空间 O(U)，U 为不同词数，忽略词长。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0692_top_k_frequent_words/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public List<String> topKFrequent(String[] words, int k) {
                Map<String, Integer> map = new HashMap<>();
                for (String word : words) {
                    map.put(word, map.getOrDefault(word, 0) + 1);
                }
                // 1. 树把比较结果为 0 的项当作同一个键。同频必须继续比较词名，否则会丢词。
                SortedSet<Map.Entry<String, Integer>> sortedset =
                        new TreeSet<>(
                                (e1, e2) -> {
                                    if (e1.getValue().intValue() != e2.getValue().intValue()) {
                                        return Integer.compare(e2.getValue(), e1.getValue());
                                    } else {
                                        return e1.getKey().compareToIgnoreCase(e2.getKey());
                                    }
                                });
                // 2. 全部 U 个不同词都进树，不能把构建成本算成只维护 k 个候选。
                sortedset.addAll(map.entrySet());
                List<String> result = new ArrayList<>();
                // 3. 树的迭代顺序就是最终榜单顺序，读 k 项即可。
                Iterator<Map.Entry<String, Integer>> iterator = sortedset.iterator();
                while (iterator.hasNext() && k-- > 0) {
                    result.add(iterator.next().getKey());
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(692, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":692,\"name\":\"topKFrequent\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"i\",\"love\",\"leetcode\",\"i\",\"love\",\"coding\"],2],\"expected\":[\"i\",\"love\"]},{\"inputs\":[[\"the\",\"day\",\"is\",\"sunny\",\"the\",\"the\",\"the\",\"sunny\",\"is\",\"is\"],4],\"expected\":[\"the\",\"is\",\"sunny\",\"day\"]}]}";
}
