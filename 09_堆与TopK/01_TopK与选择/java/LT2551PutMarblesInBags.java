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
 * LeetCode 2551 · 将珠子放入背包中 / Put Marbles in Bags · Hard
 * 配套笔记  ../LT_2551_堆与TopK_将珠子放入背包中.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,5,1],2] → 4
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #611
 * https://leetcode.cn/problems/put-marbles-in-bags/
 * 问题转化 + 排序、动态规划 (自顶向下)、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
 */
public class LT2551PutMarblesInBags {
    public long putMarbles(int[] weights, int k) {
        return new Method1.Solution().putMarbles(weights, k);
    }

    public long putMarblesV2(int[] weights, int k) {
        return new Method2.Solution().putMarbles(weights, k);
    }

    public long putMarblesV3(int[] weights, int k) {
        return new Method3.Solution().putMarbles(weights, k);
    }

    /**
     * 解法 1 · 问题转化 + 排序
     * 把大理石按顺序分成 $k$ 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 $w_i+w_{i+1}$ 上加一次。 因此切点互不影响。把所有相邻和排序，最大的 $k-1$ 个之和减去最小的 $k-1$ 个之和即为两端固定贡献抵消后的差值。 我们可以将问题转化为：将数组 `weights` 分成 $k$ 个连续的子数组，也就是说，我们要找到 $k-1$ 个分割点，每个分割点的价格是分割点左右两个元素的和，求最大的 $k-1$ 个分割点的价格之和与最小的 $k-1$ 个分割点的价格之和的差值，即为答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 weights 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long putMarbles(int[] weights, int k) {
                // 把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。 因此切点互不影响。把所有相邻和排序，最大的 k-1 个之和减去最小的 k-1 个之和即为两端固定贡献抵消后的差值。
                int n = weights.length;
                int[] arr = new int[n - 1];
                for (int i = 0; i < n - 1; ++i) {
                    arr[i] = weights[i] + weights[i + 1];
                }
                // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                long ans = 0;
                for (int i = 0; i < k - 1; ++i) {
                    ans -= arr[i];
                    // 2. 本轮对 ans 的贡献是 arr[n - 2 - i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += arr[n - 2 - i];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * 以 dfs(0, k - 1, weights, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * We need to partition marbles into k bags and find the difference between maximum and minimum possible scores. Each bag's cost is the sum of its first and last marble weights. Using memoization, we can explore all possible partition points. At each position, we decide whether to make a cut (starting a new bag) or continue the current bag, tracking both max and min scores simultaneously.
     * 时间: O(n * k) 空间: O(n * k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
     */
    public static class Method2 {
        public static class Solution {
            Map<String, long[]> cache = new HashMap<>();

            public long putMarbles(int[] weights, int k) {
                int n = weights.length;
                long[] ans = dfs(0, k - 1, weights, n);
                return ans[0] - ans[1];
            }

            private long[] dfs(int i, int k, int[] weights, int n) {
                // 样例 1 中，观察本行执行后 key 的变化（节选）  "0,1" → "1,0" → "1,1" → "2,0"。
                String key = i + "," + k;
                if (cache.containsKey(key)) return cache.get(key);
                if (k == 0) return new long[]{0L, 0L};
                if (i == n - 1 || n - i - 1 < k) {
                    return new long[]{(long)-1e15, (long)1e15};
                }

                long[] res = new long[]{0L, (long)1e15};

                long[] cur = dfs(i + 1, k - 1, weights, n);
                res[0] = Math.max(res[0], weights[i] + weights[i + 1] + cur[0]);
                res[1] = Math.min(res[1], weights[i] + weights[i + 1] + cur[1]);

                cur = dfs(i + 1, k, weights, n);
                res[0] = Math.max(res[0], cur[0]);
                res[1] = Math.min(res[1], cur[1]);

                cache.put(key, res);
                return res;
            }
        }
    }

    /**
     * 解法 3 · 堆
     * Instead of sorting all adjacent pair sums, we can use two heaps to efficiently track just the k-1 largest and k-1 smallest values. A min-heap keeps the k-1 largest sums (evicting smaller ones), while a max-heap keeps the k-1 smallest sums (evicting larger ones). This is more efficient when k is small relative to n.
     * 时间: O(n log k) 空间: O(k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
     */
    public static class Method3 {
        public static class Solution {
            public long putMarbles(int[] weights, int k) {
                if (k == 1) return 0L;

                PriorityQueue<Integer> minHeap = new PriorityQueue<>();
                PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

                for (int i = 0; i < weights.length - 1; i++) {
                    // 样例 1 中，观察本行执行后 split 的变化（节选）  4 → 8 → 6。
                    int split = weights[i] + weights[i + 1];

                    if (minHeap.size() < k - 1) minHeap.offer(split);
                    else if (split > minHeap.peek()) {
                        minHeap.poll();
                        minHeap.offer(split);
                    }

                    if (maxHeap.size() < k - 1) maxHeap.offer(split);
                    else if (split < maxHeap.peek()) {
                        maxHeap.poll();
                        maxHeap.offer(split);
                    }
                }

                long maxScore = 0, minScore = 0;
                for (int val : minHeap) maxScore += val;
                for (int val : maxHeap) minScore += val;

                return maxScore - minScore;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2551, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2551,\"name\":\"putMarbles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5,1],2],\"expected\":4},{\"inputs\":[[1,3],2],\"expected\":0}]}";
}
