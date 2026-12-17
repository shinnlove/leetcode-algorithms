package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;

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
 * LeetCode 1834 · 单线程 CPU / Single-Threaded CPU · Medium
 * 配套笔记  ../LT_1834_堆与TopK_单线程_CPU.md
 * 按到达时间排序，再按耗时和编号选任务。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,4],[3,2],[4,1]]] → [0,2,3,1]
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #359
 * https://leetcode.cn/problems/single-threaded-cpu/
 * 排序 + 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1834.Single-Threaded%20CPU/README.md
 */
public class LT1834SingleThreadedCpu {
    public int[] getOrder(int[][] tasks) {
        return new Method1.Solution().getOrder(tasks);
    }

    /**
     * 解法 1 · 排序 + 优先队列（小根堆）
     * CPU 空闲时在已到达任务中选处理时间最短、下标最小者，求执行顺序。若每次在全部任务中扫描，单次 $O(n)$，总时间 $O(n^2)$。 $n≤ 10^5$，无法通过。 按入队时间排序，用小根堆存放当前已到达任务的 $(processingTime,index)$。时间跳到下一任务或堆顶任务结束，再把新到达者入堆。堆保证每次取出的即调度规则所选任务。 我们先将任务按照 `enqueueTime` 从小到大排序，接下来用一个优先队列（小根堆）维护当前可执行的任务，队列中的元素为 `(processingTime, index)`，即任务的执行时间和任务的编号。另外用一个变量 $t$ 表示当前时间，初始值为 $0$。 接下来我们模拟任务的执行过程。 如果当前队列为空，说明当前没有可执行的任务，我们将 $t$ 更新为下一个任务的 `enqueueTime` 与当前时间 $t$ 中的较大值。
     * 时间复杂度 O(n log n)。其中 n 为任务的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1834.Single-Threaded%20CPU/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] getOrder(int[][] tasks) {
                // CPU 空闲时在已到达任务中选处理时间最短、下标最小者，求执行顺序。若每次在全部任务中扫描，单次 O(n)，总时间 O(n^2)。 n\le 10^5，无法通过。 按入队时间排序，用小根堆存放当前已到达任务的 (processingTime,index)。时间跳到下一任务或堆顶任务结束，再把新到达者入堆。堆保证每次取出的即调度规则所选任务。
                int n = tasks.length;
                int[][] ts = new int[n][3];
                for (int i = 0; i < n; ++i) {
                    ts[i] = new int[] {tasks[i][0], tasks[i][1], i};
                }
                Arrays.sort(ts, (a, b) -> a[0] - b[0]);
                int[] ans = new int[n];
                PriorityQueue<int[]> q
                    = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
                int i = 0, t = 0, k = 0;
                while (!q.isEmpty() || i < n) {
                    if (q.isEmpty()) {
                        // t 是滚动维护的历史最大值。新候选 ts[i][0] 不能改进时保留原值。
                        t = Math.max(t, ts[i][0]);
                    }
                    while (i < n && ts[i][0] <= t) {
                        q.offer(new int[] {ts[i][1], ts[i][2]});
                        ++i;
                    }
                    int[] p = q.poll();
                    ans[k++] = p[1];
                    t += p[0];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · Two Min-Heaps
     * A single-threaded CPU processes one task at a time. At any moment, we need to know which tasks are available (enqueue time has passed) and pick the one with the shortest processing time. A min-heap efficiently gives us the task with minimum processing time among available tasks. We use two heaps: one for pending tasks (sorted by enqueue time) and one for available tasks (sorted by processing time, then by index).
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-threaded-cpu.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] getOrder(int[][] tasks) {
                PriorityQueue<int[]> available = new PriorityQueue<>((a, b) ->
                    a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0])
                );
                PriorityQueue<int[]> pending = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

                int n = tasks.length;
                for (int i = 0; i < n; i++) {
                    pending.offer(new int[]{tasks[i][0], tasks[i][1], i});
                }

                long time = 0;
                int idx = 0;
                int[] res = new int[n];
                while (!pending.isEmpty() || !available.isEmpty()) {
                    while (!pending.isEmpty() && pending.peek()[0] <= time) {
                        int[] task = pending.poll();
                        available.offer(new int[]{task[1], task[2]});
                    }

                    if (available.isEmpty()) {
                        time = pending.peek()[0];
                        continue;
                    }

                    int[] task = available.poll();
                    // 样例 1 中，观察本行执行后 time 的变化（节选）  3 → 5 → 6 → 10。
                    time += task[0];
                    res[idx++] = task[1];
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · 堆、排序
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1834.%20Single-Threaded%20CPU
     */
    public static class Method3 {
        public static class Solution {
          public int[] getOrder(int[][] tasks) {
            record T(int procTime, int index) {}
            final int n = tasks.length;
            int[][] A = new int[n][3];

            for (int i = 0; i < n; ++i) {
              A[i][0] = tasks[i][0];
              A[i][1] = tasks[i][1];
              A[i][2] = i;
            }

            int[] ans = new int[n];
            int ansIndex = 0;
            Queue<T> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(T::procTime).thenComparingInt(T::index));
            int i = 0;     // tasks' index
            long time = 0; // the current time

            Arrays.sort(A, Comparator.comparingInt(a -> a[0]));

            while (i < n || !minHeap.isEmpty()) {
              if (minHeap.isEmpty())
                // 1. time 是滚动维护的历史最大值。新候选 (long) A[i][0] 不能改进时保留原值。
                time = Math.max(time, (long) A[i][0]);
              while (i < n && time >= (long) A[i][0]) {
                minHeap.offer(new T(A[i][1], A[i][2]));
                ++i;
              }
              final int procTime = minHeap.peek().procTime;
              final int index = minHeap.poll().index;
              // 2. 样例 1 中，观察本行执行后 time 的变化（节选）  3 → 5 → 6 → 10。
              time += procTime;
              ans[ansIndex++] = index;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1834, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1834,\"name\":\"getOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,4],[3,2],[4,1]]],\"expected\":[0,2,3,1]},{\"inputs\":[[[7,10],[7,12],[7,5],[7,4],[7,2]]],\"expected\":[4,3,2,0,1]}]}";
}
