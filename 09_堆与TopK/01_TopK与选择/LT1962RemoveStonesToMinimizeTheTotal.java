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
 * LeetCode 1962 · 移除石子使总数最小 / Remove Stones to Minimize the Total · Medium
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1563
 * https://leetcode.cn/problems/remove-stones-to-minimize-the-total/
 * 贪心 + 优先队列（大根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md
 */
public class LT1962RemoveStonesToMinimizeTheTotal {
    public int minStoneSum(int[] piles, int k) {
        return new Method1.Solution().minStoneSum(piles, k);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（大根堆）
     * 每次把某一堆减半向下取整，要让剩余总和最小，应总是操作当前最大堆。 $k$ 次选择用大根堆维护。 堆内存堆石数的相反数，每次把堆顶替换为减半后的值。 $k$ 次后求和取负。
     * 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 piles 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minStoneSum(int[] piles, int k) {
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
                for (int x : piles) {
                    pq.offer(x);
                }
                while (k-- > 0) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    int x = pq.poll();
                    pq.offer(x - x / 2);
                }
                int ans = 0;
                while (!pq.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    ans += pq.poll();
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 堆
     * 代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(klog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1962.%20Remove%20Stones%20to%20Minimize%20the%20Total
     */
    public static class Method2 {
        public static class Solution {
          public int minStoneSum(int[] piles, int k) {
            int ans = Arrays.stream(piles).sum();
            Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

            for (final int pile : piles)
              maxHeap.offer(pile);

            for (int i = 0; i < k; ++i) {
              // 取出当前优先级最高的候选，后续更新可能产生新的候选。
              final int maxPile = maxHeap.poll();
              maxHeap.offer(maxPile - maxPile / 2);
              ans -= maxPile / 2;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1962, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1962,\"name\":\"minStoneSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,9],2],\"expected\":12},{\"inputs\":[[4,3,6,7],3],\"expected\":12}]}";
}
