package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 347 · 前 K 个高频元素 / Top K Frequent Elements · Medium
 * 09_堆与TopK / 01_TopK与选择 · 全局 #15
 * https://leetcode.cn/problems/top-k-frequent-elements/
 * 哈希表 + 优先队列（小根堆）、按出现次数分桶、按频次全量排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
 */
public class LT0347TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        return new Method1.Solution().topKFrequent(nums, k);
    }

    public int[] topKFrequentV2(int[] nums, int k) {
        return new Method2.Solution().topKFrequent(nums, k);
    }

    public int[] topKFrequentV3(int[] nums, int k) {
        return new Method3.Solution().topKFrequent(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 优先队列（小根堆）
     * 前 $k$ 个高频元素。全排序为 $O(n log n)$。只需前 $k$，用频次堆或选择即可。 先计数，再取频次最高的 $k$ 个。Python 中 `Counter.most_common(k)` 即小根堆/堆选择，时间 $O(n log k)$。
     * 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] topKFrequent(int[] nums, int k) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    cnt.merge(x, 1, Integer::sum);
                }
                PriorityQueue<Map.Entry<Integer, Integer>> pq
                    = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
                for (var e : cnt.entrySet()) {
                    pq.offer(e);
                    if (pq.size() > k) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        pq.poll();
                    }
                }
                return pq.stream().mapToInt(Map.Entry::getKey).toArray();
            }
        }
    }

    /**
     * 解法 2 · 按出现次数分桶
     * Each number in the array appears a certain number of times, and the maximum possible frequency is the length of the array. We can use this idea by creating a list where the index represents a frequency, and at each index we store all numbers that appear exactly that many times. For example: - All numbers that appear `1` time go into group `freq[1]`. - All numbers that appear `2` times go into group `freq[2]`. - And so on.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] topKFrequent(int[] nums, int k) {
                Map<Integer, Integer> count = new HashMap<>();
                List<Integer>[] freq = new List[nums.length + 1];

                for (int i = 0; i < freq.length; i++) {
                    freq[i] = new ArrayList<>();
                }

                for (int n : nums) {
                    count.put(n, count.getOrDefault(n, 0) + 1);
                }
                for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
                    freq[entry.getValue()].add(entry.getKey());
                }

                int[] res = new int[k];
                int index = 0;
                for (int i = freq.length - 1; i > 0 && index < k; i--) {
                    for (int n : freq[i]) {
                        res[index++] = n;
                        if (index == k) {
                            return res;
                        }
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 按频次全量排序
     * To find the `k` most frequent elements, we first need to know how often each number appears. Once we count the frequencies, we can sort the unique numbers based on how many times they occur. After sorting, the numbers with the highest frequencies will naturally appear at the end of the list. By taking the last `k` entries, we get the `k` most frequent elements. This approach is easy to reason about: count the frequencies → …
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] topKFrequent(int[] nums, int k) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                List<int[]> arr = new ArrayList<>();
                for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
                    arr.add(new int[] {entry.getValue(), entry.getKey()});
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                arr.sort((a, b) -> b[0] - a[0]);

                int[] res = new int[k];
                for (int i = 0; i < k; i++) {
                    res[i] = arr.get(i)[1];
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(347, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":347,\"name\":\"topKFrequent\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,2,2,3],2],\"expected\":[1,2]},{\"inputs\":[[1],1],\"expected\":[1]},{\"inputs\":[[1,2,1,2,1,2,3,1,3,2],2],\"expected\":[1,2]}]}";
}
