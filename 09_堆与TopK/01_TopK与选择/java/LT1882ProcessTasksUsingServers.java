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
 * LeetCode 1882 · 使用服务器处理任务 / Process Tasks Using Servers · Medium
 * 配套笔记  ../LT_1882_堆与TopK_使用服务器处理任务.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,3,2],[1,2,3,2,1,2]] → [2,2,0,2,1,2]
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1656
 * https://leetcode.cn/problems/process-tasks-using-servers/
 * 优先队列（小根堆）、枚举所有候选 (模拟)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md
 */
public class LT1882ProcessTasksUsingServers {
    public int[] assignTasks(int[] servers, int[] tasks) {
        return new Method1.Solution().assignTasks(servers, tasks);
    }

    public int[] assignTasksV2(int[] servers, int[] tasks) {
        return new Method2.Solution().assignTasks(servers, tasks);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 任务按时间 $0,1,2,\ldots$ 到达，空闲时选权重最小、下标最小的服务器；若都忙则等最早空闲者。每次线性找服务器为 $O(n)$，任务数达 $10^5$ 不可行。 空闲堆存 $(\text{权重},\text{下标})$，忙碌堆存 $(\text{空闲时刻},\text{权重},\text{下标})$。到第 $j$ 个任务时先把已完成的搬回空闲堆；若仍无空闲，则从忙碌堆取出最早结束者并接上该任务。同一台服务器被连续占用时，空闲时刻是任务时长之和，最大约为 $4× 10^{10}$，因此该字段用 $64$ 位整数。
     * 时间复杂度 O((n + m) log n)。其中 n 为服务器的数量， m 为任务的数量。空间复杂度 O(n)。其中 n 和 m 分别为服务器和任务的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] assignTasks(int[] servers, int[] tasks) {
                int n = servers.length;
                PriorityQueue<int[]> idle = new PriorityQueue<>((a, b) -> {
                    if (a[0] != b[0]) {
                        return a[0] - b[0];
                    }
                    return a[1] - b[1];
                });
                PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> {
                    if (a[0] != b[0]) {
                        return Long.compare(a[0], b[0]);
                    }
                    if (a[1] != b[1]) {
                        return Long.compare(a[1], b[1]);
                    }
                    return Long.compare(a[2], b[2]);
                });
                for (int i = 0; i < n; i++) {
                    idle.offer(new int[] {servers[i], i});
                }
                int m = tasks.length;
                int[] ans = new int[m];
                for (int j = 0; j < m; ++j) {
                    int t = tasks[j];
                    while (!busy.isEmpty() && busy.peek()[0] <= j) {
                        long[] p = busy.poll();
                        idle.offer(new int[] {(int) p[1], (int) p[2]});
                    }
                    if (!idle.isEmpty()) {
                        int i = idle.poll()[1];
                        ans[j] = i;
                        busy.offer(new long[] {(long) j + t, servers[i], i});
                    } else {
                        long[] p = busy.poll();
                        int i = (int) p[2];
                        ans[j] = i;
                        busy.offer(new long[] {p[0] + t, p[1], i});
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选 (模拟)
     * We simulate the process step by step. For each task, we advance `time` to when the task becomes available, mark all servers that have finished as available, then pick the best available server (lowest weight, then lowest index). If no server is free, we wait until the earliest one finishes. This direct simulation is easy to understand but slow due to repeated linear scans.
     * 时间: O(m * n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] assignTasks(int[] servers, int[] tasks) {
                int n = servers.length, m = tasks.length;
                boolean[] available = new boolean[n];
                Arrays.fill(available, true);
                int[] finishTime = new int[n];
                int[] res = new int[m];
                int time = 0;

                for (int t = 0; t < m; t++) {
                    // 1. time 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                    time = Math.max(time, t);
                    for (int i = 0; i < n; i++) {
                        if (finishTime[i] <= time) {
                            available[i] = true;
                        }
                    }

                    if (!anyAvailable(available)) {
                        time = Arrays.stream(finishTime).min().getAsInt();
                        for (int i = 0; i < n; i++) {
                            if (finishTime[i] <= time) {
                                available[i] = true;
                            }
                        }
                    }

                    int minIdx = -1;
                    for (int i = 0; i < n; i++) {
                        if (available[i] && (minIdx == -1 || servers[i] < servers[minIdx] ||
                            (servers[i] == servers[minIdx] && i < minIdx))) {
                            // 2. 样例 1 中，观察本行执行后 minIdx 的变化（节选）  0 → 2 → 0 → 2。
                            minIdx = i;
                        }
                    }

                    res[t] = minIdx;
                    available[minIdx] = false;
                    finishTime[minIdx] = time + tasks[t];
                }
                return res;
            }

            private boolean anyAvailable(boolean[] available) {
                for (boolean v : available) {
                    if (v) return true;
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 堆
     * 时间 O((n + m)log n)，空间 O(n + m)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1882.%20Process%20Tasks%20Using%20Servers
     */
    public static class Method3 {
        public static class T {
          public int weight;
          public int index;
          public int freeTime;
          public T(int weight, int index, int freeTime) {
            this.weight = weight;
            this.index = index;
            this.freeTime = freeTime;
          }
        }

        public static class Solution {
          public int[] assignTasks(int[] servers, int[] tasks) {
            final int n = servers.length;
            final int m = tasks.length;
            int[] ans = new int[m];
            Queue<T> free = new PriorityQueue<>(
                Comparator.comparing((T t) -> t.weight).thenComparing((T t) -> t.index));
            Queue<T> used = new PriorityQueue<>(Comparator.comparing((T t) -> t.freeTime)
                                                    .thenComparing((T t) -> t.weight)
                                                    .thenComparing((T t) -> t.index));

            for (int i = 0; i < n; ++i)
              free.offer(new T(servers[i], i, 0));

            for (int i = 0; i < m; ++i) { // i := the current time
              final int executionTime = tasks[i];
              // Poll all servers that'll be free at time i.
              while (!used.isEmpty() && used.peek().freeTime <= i)
                free.offer(used.poll());
              if (free.isEmpty()) {
                T server = used.poll();
                ans[i] = server.index;
                server.freeTime += executionTime;
                used.offer(server);
              } else {
                T server = free.poll();
                ans[i] = server.index;
                server.freeTime = i + executionTime;
                used.offer(server);
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1882, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1882,\"name\":\"assignTasks\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,3,2],[1,2,3,2,1,2]],\"expected\":[2,2,0,2,1,2]},{\"inputs\":[[5,1,4,3,2],[2,1,2,4,5,2,1]],\"expected\":[1,4,1,4,1,3,2]}]}";
}
