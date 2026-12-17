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
 * LeetCode 1636 · 按照频率将数组升序排序 / Sort Array by Increasing Frequency · Easy
 * 配套笔记  ../LT_1636_数组与哈希_按照频率将数组升序排序.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,2,3]] → [3,1,1,2,2,2]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #735
 * https://leetcode.cn/problems/sort-array-by-increasing-frequency/
 * 数组或哈希表计数、堆、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1636.Sort%20Array%20by%20Increasing%20Frequency/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1636.%20Sort%20Array%20by%20Increasing%20Frequency
 */
public class LT1636SortArrayByIncreasingFrequency {
    public int[] frequencySort(int[] nums) {
        return new Method1.Solution().frequencySort(nums);
    }

    public int[] frequencySortV2(int[] nums) {
        return new Method2.Solution().frequencySort(nums);
    }

    /**
     * 解法 1 · 数组或哈希表计数
     * 排序关键字是频次升序、频次相同则数值降序。 $n ≤ 100$，先计数再自定义排序即可。 哈希表（或平移后的数组）得到 $cnt$，排序键取 $(cnt[x], -x)$。 用数组或者哈希表统计 `nums` 中每个数字出现的次数，由于题目中数字的范围是 $[-100, 100]$，我们可以直接创建一个大小为 $201$ 的数组来统计。 然后对 `nums` 按照数字出现次数升序排序，如果出现次数相同，则按照数字降序排序。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1636.Sort%20Array%20by%20Increasing%20Frequency/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] frequencySort(int[] nums) {
                int[] cnt = new int[201];
                List<Integer> t = new ArrayList<>();
                for (int v : nums) {
                    v += 100;
                    // cnt 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[v];
                    t.add(v);
                }
                t.sort((a, b) -> cnt[a] == cnt[b] ? b - a : cnt[a] - cnt[b]);
                int[] ans = new int[nums.length];
                int i = 0;
                for (int v : t) {
                    ans[i++] = v - 100;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆、哈希计数
     * 统计 n 项频数再按频数和数值排序，O(n log n) 时间，辅助 O(n)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1636.%20Sort%20Array%20by%20Increasing%20Frequency
     */
    public static class Method2 {
        public static class Solution {
          public int[] frequencySort(int[] nums) {
            record T(int num, int freq) {}
            int[] ans = new int[nums.length];
            int ansIndex = 0;
            Map<Integer, Integer> count = new HashMap<>();
            Queue<T> heap = new PriorityQueue<>(
                Comparator.comparingInt(T::freq).thenComparing(T::num, Comparator.reverseOrder()));

            for (final int num : nums)
              // count 用 num 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(num, 1, Integer::sum);

            for (Map.Entry<Integer, Integer> entry : count.entrySet())
              heap.offer(new T(entry.getKey(), entry.getValue()));

            while (!heap.isEmpty()) {
              final int num = heap.peek().num;
              final int freq = heap.poll().freq;
              for (int i = 0; i < freq; ++i)
                ans[ansIndex++] = num;
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · Custom 排序
     * We need to sort elements by how often they appear, with less frequent elements coming first. When two elements have the same frequency, the larger one should come first. A custom comparator lets us define this two-level sorting logic: primary sort by frequency (ascending), secondary sort by value (descending).
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-array-by-increasing-frequency.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] frequencySort(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    // 1. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                Integer[] arr = Arrays.stream(nums).boxed().toArray(Integer[]::new);
                Arrays.sort(arr, (a, b) -> {
                    // 2. 样例 1 中，观察本行执行后 freqA 的变化（节选）  2 → 3 → 3 → 3。
                    int freqA = count.get(a), freqB = count.get(b);
                    if (freqA != freqB) return Integer.compare(freqA, freqB);
                    return Integer.compare(b, a);
                });

                return Arrays.stream(arr).mapToInt(i -> i).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1636, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1636,\"name\":\"frequencySort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2,2,2,3]],\"expected\":[3,1,1,2,2,2]},{\"inputs\":[[2,3,1,3,2]],\"expected\":[1,3,3,2,2]},{\"inputs\":[[-1,1,-6,4,5,-6,1,4,1]],\"expected\":[5,-1,4,4,-6,-6,1,1,1]}]}";
}
