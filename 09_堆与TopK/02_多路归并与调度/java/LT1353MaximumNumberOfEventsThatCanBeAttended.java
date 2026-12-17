package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;
import java.util.Arrays;
import java.util.Comparator;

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
 * LeetCode 1353 · 最多可以参加的会议数目 / Maximum Number of Events That Can Be Attended · Medium
 * 配套笔记  ../LT_1353_堆与TopK_最多可以参加的会议数目.md
 * 按天选最早结束的可参加会议。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[3,4]]] → 3
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #360
 * https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/
 * 哈希表 + 贪心 + 优先队列、堆、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1353.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1353.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended
 */
public class LT1353MaximumNumberOfEventsThatCanBeAttended {
    public int maxEvents(int[][] events) {
        return new Method1.Solution().maxEvents(events);
    }

    public int maxEventsV2(int[][] events) {
        return new Method2.Solution().maxEvents(events);
    }

    /**
     * 解法 1 · 哈希表 + 贪心 + 优先队列
     * 每天只能参加一场，区间 $[s,e]$ 内任选一天。 $n$ 与天数均可达 $10^5$，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。 我们用一个哈希表 $g$ 记录每个会议的开始和结束时间。键为会议的开始时间，值为一个列表，包含所有在该开始时间开始的会议的结束时间。用两个变量 $l$ 和 $r$ 分别记录会议的最小开始时间和最大结束时间。 对于从小到大每个在 $l$ 到 $r$ 的时间点 $s$，我们需要做以下操作： 1. 从优先队列中移除所有结束时间小于当前时间 $s$ 的会议。 2. 将所有开始时间等于当前时间 $s$ 的会议的结束时间加入优先队列中。 3. 如果优先队列不为空，则取出结束时间最小的会议，累加答案数，并从优先队列中移除该会议。
     * 时间复杂度 O(M log n)，空间复杂度 O(n)。其中 M 和 n 分别为会议的最大结束时间和会议的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1353.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxEvents(int[][] events) {
                // 每天只能参加一场，区间 [s,e] 内任选一天。 n 与天数均可达 10^5，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。
                Map<Integer, List<Integer>> g = new HashMap<>();
                int l = Integer.MAX_VALUE, r = 0;
                for (int[] event : events) {
                    int s = event[0], e = event[1];
                    // 1. 只有第一次遇到键 s 才创建并写入 g，后续操作都复用同一份值。
                    g.computeIfAbsent(s, k -> new ArrayList<>()).add(e);
                    l = Math.min(l, s);
                    // 2. r 是滚动维护的历史最大值。新候选 e 不能改进时保留原值。
                    r = Math.max(r, e);
                }
                PriorityQueue<Integer> pq = new PriorityQueue<>();
                int ans = 0;
                for (int s = l; s <= r; s++) {
                    while (!pq.isEmpty() && pq.peek() < s) {
                        pq.poll();
                    }
                    for (int e : g.getOrDefault(s, Arrays.asList())) {
                        // 3. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [3] → [4]。
                        pq.offer(e);
                    }
                    if (!pq.isEmpty()) {
                        pq.poll();
                        ans++;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆、排序
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1353.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended
     */
    public static class Method2 {
        public static class Solution {
          public int maxEvents(int[][] events) {
            int ans = 0;
            int d = 0; // the current day
            int i = 0; // events' index
            Queue<Integer> minHeap = new PriorityQueue<>();

            Arrays.sort(events, Comparator.comparingInt(event -> event[0]));

            while (!minHeap.isEmpty() || i < events.length) {
              // If no events are available to attend today, let time flies to the next
              // available event.
              if (minHeap.isEmpty())
                d = events[i][0];
              // All the events starting from today are newly available.
              while (i < events.length && events[i][0] == d)
                minHeap.offer(events[i++][1]);
              // Greedily attend the event that'll end the earliest since it has higher
              // chance can't be attended in the future.
              minHeap.poll();
              ++ans;
              ++d;
              // Pop the events that can't be attended.
              while (!minHeap.isEmpty() && minHeap.peek() < d)
                minHeap.poll();
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1353_maximum_number_of_events_that_can_be_attended/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxEvents(int[][] events) {
                Arrays.sort(events, Comparator.comparingInt(e -> e[1]));
                int[] root = new int[events[events.length - 1][1] + 2];
                for (int i = 1; i < root.length; i++) {
                    root[i] = i;
                }
                int res = 0;
                for (int[] e : events) {
                    int nxtAvailable = find(root, e[0]);
                    // 边界自测  令 nxtAvailable 恰好等于 e[1]，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (nxtAvailable <= e[1]) {
                        res++;
                        root[nxtAvailable] = find(root, nxtAvailable + 1);
                    }
                }
                return res;
            }

            private int find(int[] root, int i) {
                if (root[i] != i) {
                    root[i] = find(root, root[i]);
                    return root[i];
                }
                return i;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1353, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1353,\"name\":\"maxEvents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,3],[3,4]]],\"expected\":3},{\"inputs\":[[[1,2],[2,3],[3,4],[1,2]]],\"expected\":4}]}";
}
