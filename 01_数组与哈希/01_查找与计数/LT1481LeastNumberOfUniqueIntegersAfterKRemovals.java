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
 * LeetCode 1481 · 不同整数的最少数目 / Least Number of Unique Integers after K Removals · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1350
 * https://leetcode.cn/problems/least-number-of-unique-integers-after-k-removals/
 * 哈希表 + 排序、Min-堆、Bucket Sort
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1481.Least%20Number%20of%20Unique%20Integers%20after%20K%20Removals/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/least-number-of-unique-integers-after-k-removals.md
 */
public class LT1481LeastNumberOfUniqueIntegersAfterKRemovals {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        return new Method1.Solution().findLeastNumOfUniqueInts(arr, k);
    }

    public int findLeastNumOfUniqueIntsV2(int[] arr, int k) {
        return new Method2.Solution().findLeastNumOfUniqueInts(arr, k);
    }

    public int findLeastNumOfUniqueIntsV3(int[] arr, int k) {
        return new Method3.Solution().findLeastNumOfUniqueInts(arr, k);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 去掉 $k$ 个数后希望剩下的不同整数尽量少，应优先删出现次数少的。计数后把频次升序，依次用 $k$ 抵消，无法抵消时剩余种类数为尚未删完的个数。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1481.Least%20Number%20of%20Unique%20Integers%20after%20K%20Removals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLeastNumOfUniqueInts(int[] arr, int k) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : arr) {
                    cnt.merge(x, 1, Integer::sum);
                }
                List<Integer> nums = new ArrayList<>(cnt.values());
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(nums);
                for (int i = 0, m = nums.size(); i < m; ++i) {
                    k -= nums.get(i);
                    if (k < 0) {
                        return m - i;
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · Min-堆
     * A min-heap naturally gives us access to the smallest frequency first. Instead of sorting all frequencies upfront, we can repeatedly extract the minimum frequency and try to remove that integer. This approach works similarly to sorting but uses a heap data structure for extraction.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/least-number-of-unique-integers-after-k-removals.md
     */
    public static class Method2 {
        public static class Solution {
            public int findLeastNumOfUniqueInts(int[] arr, int k) {
                Map<Integer, Integer> freqMap = new HashMap<>();
                for (int num : arr) {
                    freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
                }

                PriorityQueue<Integer> minHeap = new PriorityQueue<>(freqMap.values());

                int res = minHeap.size();
                while (k > 0 && !minHeap.isEmpty()) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    int f = minHeap.poll();
                    if (k >= f) {
                        k -= f;
                        res--;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · Bucket Sort
     * Since frequencies are bounded by the array length, we can use bucket sort to avoid comparison-based sorting. We create buckets where bucket `f` contains the count of integers with frequency `f`. Then we iterate through buckets from frequency `1` upward, removing as many complete integers as possible at each frequency level.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/least-number-of-unique-integers-after-k-removals.md
     */
    public static class Method3 {
        public static class Solution {
            public int findLeastNumOfUniqueInts(int[] arr, int k) {
                Map<Integer, Integer> freqMap = new HashMap<>();
                for (int num : arr) {
                    freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
                }

                int[] freqList = new int[arr.length + 1];
                for (int f : freqMap.values()) {
                    freqList[f]++;
                }

                int res = freqMap.size();
                for (int f = 1; f < freqList.length; f++) {
                    int remove = freqList[f];
                    if (k >= f * remove) {
                        k -= f * remove;
                        res -= remove;
                    } else {
                        remove = k / f;
                        res -= remove;
                        break;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1481, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1481,\"name\":\"findLeastNumOfUniqueInts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,5,4],1],\"expected\":1},{\"inputs\":[[4,3,1,1,3,3,2],3],\"expected\":2}]}";
}
