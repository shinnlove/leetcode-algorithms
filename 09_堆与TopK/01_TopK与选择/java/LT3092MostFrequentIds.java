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
 * LeetCode 3092 · 最高频率的 ID / Most Frequent IDs · Medium
 * 配套笔记  ../LT_3092_堆与TopK_最高频率的_ID.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,2,1],[3,2,-3,1]] → [3,3,2,2]
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1631
 * https://leetcode.cn/problems/most-frequent-ids/
 * 哈希表 + 优先队列（大根堆）、哈希计数、有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs
 */
public class LT3092MostFrequentIds {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        return new Method1.Solution().mostFrequentIDs(nums, freq);
    }

    public long[] mostFrequentIDsV2(int[] nums, int[] freq) {
        return new Method2.Solution().mostFrequentIDs(nums, freq);
    }

    /**
     * 解法 1 · 哈希表 + 优先队列（大根堆）
     * 动态维护每个 ID 的次数，每次操作后输出当前最大次数。 $n ≤ 10^5$，不能每次扫描。 次数可增可减，堆无法直接改旧值。把过期次数记入懒删除表，堆顶若已过期则弹出。 哈希表存真实次数，另一表记某次次数被作废的个数；每次把新次数压入大根堆并清理堆顶。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long[] mostFrequentIDs(int[] nums, int[] freq) {
                Map<Integer, Long> cnt = new HashMap<>();
                Map<Long, Integer> lazy = new HashMap<>();
                int n = nums.length;
                long[] ans = new long[n];
                PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
                for (int i = 0; i < n; ++i) {
                    int x = nums[i], f = freq[i];
                    // 1. 样例 1 中，观察本行执行后 lazy 的变化（节选）  {0:1} → {0:2} → {0:2,3:1} → {0:3,3:0}。
                    lazy.merge(cnt.getOrDefault(x, 0L), 1, Integer::sum);
                    cnt.merge(x, (long) f, Long::sum);
                    pq.add(cnt.get(x));
                    // 2. 查 lazy 时，键 pq.peek() 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    while (!pq.isEmpty() && lazy.getOrDefault(pq.peek(), 0) > 0) {
                        lazy.merge(pq.poll(), -1, Integer::sum);
                    }
                    ans[i] = pq.isEmpty() ? 0 : pq.peek();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、有序集合
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs
     */
    public static class Method2 {
        public static class Solution {
          public long[] mostFrequentIDs(int[] nums, int[] freq) {
            long[] ans = new long[nums.length];
            Map<Integer, Long> numCount = new HashMap<>();      // {num: freq}
            TreeMap<Long, Integer> freqCount = new TreeMap<>(); // {num's freq: freq}

            for (int i = 0; i < nums.length; ++i) {
              final int num = nums[i];
              final int f = freq[i];
              if (numCount.containsKey(num)) {
                final long numFreq = numCount.get(num);
                if (freqCount.merge(numFreq, -1, Integer::sum) == 0)
                  freqCount.remove(numFreq);
              }
              final long newFreq = numCount.getOrDefault(num, 0L) + f;
              if (newFreq == 0) {
                numCount.remove(num);
              } else {
                numCount.put(num, newFreq);
                // freqCount 用 newFreq 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                freqCount.merge(newFreq, 1, Integer::sum);
              }
              ans[i] = freqCount.isEmpty() ? 0 : freqCount.lastKey();
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3092, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3092,\"name\":\"mostFrequentIDs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,2,1],[3,2,-3,1]],\"expected\":[3,3,2,2]},{\"inputs\":[[5,5,3],[2,-2,1]],\"expected\":[2,0,1]}]}";
}
