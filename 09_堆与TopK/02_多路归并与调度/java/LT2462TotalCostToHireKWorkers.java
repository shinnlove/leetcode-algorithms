package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;
import java.util.PriorityQueue;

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
 * LeetCode 2462 · 雇佣 K 位工人的总代价 / Total Cost to Hire K Workers · Medium
 * 配套笔记  ../LT_2462_堆与TopK_雇佣_K_位工人的总代价.md
 * 手算样例 1（参数列表 → 参考结果）  [[17,12,10,2,7,2,11,20,8],3,4] → 11
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #1016
 * https://leetcode.cn/problems/total-cost-to-hire-k-workers/
 * 优先队列（小根堆）、堆, 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-cost-to-hire-k-workers.cpp
 */
public class LT2462TotalCostToHireKWorkers {
    public long totalCost(int[] costs, int k, int candidates) {
        return new Method1.Solution().totalCost(costs, k, candidates);
    }

    public long totalCostV2(int[] costs, int k, int candidates) {
        return new Method2.Solution().totalCost(costs, k, candidates);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 每次从两端各 $candidates$ 人中选最便宜者，共 $k$ 次， $n ≤ 10^5$。若两端覆盖整段，直接取全局最小的 $k$ 个。 否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。 我们首先判断 $candidates × 2$ 是否大于等于 $n$，如果是，我们直接返回前 $k$ 个最小的工人的代价之和。 否则，我们使用一个小根堆 $pq$ 来维护前 $candidates$ 个工人和后 $candidates$ 个工人的代价。 我们首先将前 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中，然后将后 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中。用两个指针 $l$ 和 $r$ 分别指向前后待选工人的下标，初始时 $l = candidates$, $r = n - candidates - 1$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 costs 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long totalCost(int[] costs, int k, int candidates) {
                // 每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。 否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。
                int n = costs.length;
                long ans = 0;
                if (candidates * 2 >= n) {
                    // 1. 直接重排 costs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(costs);
                    for (int i = 0; i < k; ++i) {
                        // 2. 本轮对 ans 的贡献是 costs[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += costs[i];
                    }
                    return ans;
                }
                PriorityQueue<int[]> pq
                    = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
                for (int i = 0; i < candidates; ++i) {
                    pq.offer(new int[] {costs[i], i});
                    pq.offer(new int[] {costs[n - i - 1], n - i - 1});
                }
                int l = candidates, r = n - candidates - 1;
                while (k-- > 0) {
                    int[] p = pq.poll();
                    // 3. 本轮对 ans 的贡献是 p[0]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += p[0];
                    if (l > r) {
                        continue;
                    }
                    if (p[1] < l) {
                        pq.offer(new int[] {costs[l], l++});
                    } else {
                        pq.offer(new int[] {costs[r], r--});
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆, 双指针
     * 时间 O(c + klogc)，空间 O(c)；时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2462.%20Total%20Cost%20to%20Hire%20K%20Workers
     */
    public static class Method2 {
        public static class Solution {
          public long totalCost(int[] costs, int k, int candidates) {
            long ans = 0;
            int i = 0;
            // 1. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int j = costs.length - 1;
            Queue<Integer> minHeapL = new PriorityQueue<>();
            Queue<Integer> minHeapR = new PriorityQueue<>();

            for (int hired = 0; hired < k; ++hired) {
              while (minHeapL.size() < candidates && i <= j)
                minHeapL.offer(costs[i++]);
              while (minHeapR.size() < candidates && i <= j)
                minHeapR.offer(costs[j--]);
              if (minHeapL.isEmpty())
                // 2. 本轮对 ans 的贡献是 minHeapR.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += minHeapR.poll();
              else if (minHeapR.isEmpty())
                // 3. 本轮对 ans 的贡献是 minHeapL.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += minHeapL.poll();
              // Both `minHeapL` and `minHeapR` are not empty.
              else if (minHeapL.peek() <= minHeapR.peek())
                ans += minHeapL.poll();
              else
                ans += minHeapR.poll();
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2462.java
     */
    public static class Method3 {
        public static class Solution {
        public long totalCost(int[] costs, int k, int candidates) {
            PriorityQueue<Integer> leftHeap = new PriorityQueue<>();
            PriorityQueue<Integer> rightHeap = new PriorityQueue<>();
            int left = 0;
            // 1. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int right = costs.length - 1;
            long totalCost = 0;
            while (k-- > 0) {
                while (leftHeap.size() < candidates && left <= right) {
                    // 2. 样例 1 中，观察本行执行后 leftHeap 的变化（节选）  [17] → [12,17] → [10,17,12] → [2,10,12,17]。
                    leftHeap.add(costs[left++]);
                }
                while (rightHeap.size() < candidates && left <= right) {
                    rightHeap.add(costs[right--]);
                }

                //this means we've run out of candidates to choose from, so we break
                if (leftHeap.isEmpty() && rightHeap.isEmpty()) {
                    break;
                }

                //get min values from each heap
                int leftMin = !leftHeap.isEmpty() ? leftHeap.peek() : Integer.MAX_VALUE;
                int rightMin = !rightHeap.isEmpty() ? rightHeap.peek() : Integer.MAX_VALUE;

                //this less than or equal handles the tie breaking part
                if (leftMin <= rightMin) {
                    totalCost += leftHeap.poll();
                } else {
                    totalCost += rightHeap.poll();
                }
            }
            return totalCost;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2462, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2462,\"name\":\"totalCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[17,12,10,2,7,2,11,20,8],3,4],\"expected\":11},{\"inputs\":[[1,2,4,1],3,3],\"expected\":4}]}";
}
