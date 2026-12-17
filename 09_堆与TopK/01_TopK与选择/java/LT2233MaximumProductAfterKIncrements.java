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
 * LeetCode 2233 · K 次增加后的最大乘积 / Maximum Product After K Increments · Medium
 * 配套笔记  ../LT_2233_堆与TopK_K_次增加后的最大乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,4],5] → 20
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1504
 * https://leetcode.cn/problems/maximum-product-after-k-increments/
 * 贪心 + 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2233.Maximum%20Product%20After%20K%20Increments/README.md
 */
public class LT2233MaximumProductAfterKIncrements {
    public int maximumProduct(int[] nums, int k) {
        return new Method1.Solution().maximumProduct(nums, k);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（小根堆）
     * 每次把某个元素加一，做 $k$ 次后乘积最大。 $n,k ≤ 10^5$，不能搜索加在哪些位置。对乘积而言，把增量给当前最小的数收益最大：在正数上， $\frac{x+1}{x}$ 随 $x$ 递减。 用小根堆维护数组，每次取出堆顶加一后放回，重复 $k$ 次，最后把堆中所有数乘起来取模。 $0$ 会被优先加一，从而避免整段乘积为 $0$。
     * 时间复杂度 O(k log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2233.Maximum%20Product%20After%20K%20Increments/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumProduct(int[] nums, int k) {
                PriorityQueue<Integer> pq = new PriorityQueue<>();
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 pq 的变化（节选）  [0] → [0,4]。
                    pq.offer(x);
                }
                while (k-- > 0) {
                    pq.offer(pq.poll() + 1);
                }
                final int mod = (int) 1e9 + 7;
                long ans = 1;
                for (int x : pq) {
                    ans = (ans * x) % mod;
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 堆
     * 时间 O(klog n + nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2233.%20Maximum%20Product%20After%20K%20Increments
     */
    public static class Method2 {
        public static class Solution {
          public int maximumProduct(int[] nums, int k) {
            final int MOD = 1_000_000_007;
            long ans = 1;
            Queue<Integer> minHeap = new PriorityQueue<>();

            for (final int num : nums)
              minHeap.offer(num);

            for (int i = 0; i < k; ++i) {
              final int minNum = minHeap.poll();
              // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [1,4] → [2,4] → [3,4] → [4,4]。
              minHeap.offer(minNum + 1);
            }

            while (!minHeap.isEmpty()) {
              ans *= minHeap.poll();
              ans %= MOD;
            }

            return (int) ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2233, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2233,\"name\":\"maximumProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,4],5],\"expected\":20},{\"inputs\":[[6,3,3,2],2],\"expected\":216}]}";
}
