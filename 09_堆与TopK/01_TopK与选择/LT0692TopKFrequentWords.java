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
 * LeetCode 692 · 前K个高频单词 / Top K Frequent Words · Medium
 * 09_堆与TopK / 01_TopK与选择 · 全局 #383
 * https://leetcode.cn/problems/top-k-frequent-words/
 * 哈希表 + 排序、桶排序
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
     * 要频率最高的 $k$ 个词，频率相同按字典序。堆可以 $O(n log k)$，词数不大时全排序更直接。 计数后按 $(-\text{次数}, \text{单词})$ 排序，取前 $k$ 个键。 我们可以用一个哈希表 $cnt$ 记录每一个单词出现的次数，然后对哈希表中的键值对按照值进行排序，如果值相同，按照键进行排序。 最后取出前 $k$ 个键即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为单词的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> topKFrequent(String[] words, int k) {
                // 要频率最高的 k 个词，频率相同按字典序。堆可以 O(n \log k)，词数不大时全排序更直接。 计数后按 (-次数, 单词) 排序，取前 k 个键。
                Map<String, Integer> cnt = new HashMap<>();
                for (String w : words) {
                    cnt.merge(w, 1, Integer::sum);
                }
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(words, (a, b) -> {
                    int c1 = cnt.get(a), c2 = cnt.get(b);
                    return c1 == c2 ? a.compareTo(b) : c2 - c1;
                });
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < words.length && ans.size() < k; ++i) {
                    if (i == 0 || !words[i].equals(words[i - 1])) {
                        ans.add(words[i]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 桶排序
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
     */
    public static class Method2 {
        public static class Solution {
          public List<String> topKFrequent(String[] words, int k) {
            record T(String word, int freq) {}
            List<String> ans = new ArrayList<>();
            Map<String, Integer> count = new HashMap<>();
            // Words with higher frequency and lower alphabetical order are in the
            // bottom of the heap because we'll pop words with lower frequency and
            // higher alphabetical order if the heap's size > k.
            Queue<T> heap = new PriorityQueue<>(
                Comparator.comparingInt(T::freq).thenComparing(T::word, Comparator.reverseOrder()));

            for (final String word : words)
              count.merge(word, 1, Integer::sum);

            for (final String word : count.keySet()) {
              heap.offer(new T(word, count.get(word)));
              if (heap.size() > k)
                heap.poll();
            }

            while (!heap.isEmpty())
              ans.add(heap.poll().word);

            Collections.reverse(ans);
            return ans;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * n 次单词输入形成 U 个唯一词。堆或排序最多 O(n+U log U) 次哈希/比较，词长成本另计；索引 O(U)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0692_top_k_frequent_words/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            /*
             * O(n) extra space
             * O(nlogk) time
             */
            public List<String> topKFrequent(String[] words, int k) {
                Map<String, Integer> map = new HashMap<>();
                for (String word : words) {
                    map.put(word, map.getOrDefault(word, 0) + 1);
                }
                SortedSet<Map.Entry<String, Integer>> sortedset =
                        new TreeSet<>(
                                (e1, e2) -> {
                                    if (e1.getValue().intValue() != e2.getValue().intValue()) {
                                        return Integer.compare(e2.getValue(), e1.getValue());
                                    } else {
                                        return e1.getKey().compareToIgnoreCase(e2.getKey());
                                    }
                                });
                sortedset.addAll(map.entrySet());
                List<String> result = new ArrayList<>();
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
