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
 * LeetCode 621 · 任务调度器 / Task Scheduler · Medium
 * 配套笔记  ../LT_0621_堆与TopK_任务调度器.md
 * 相同任务有冷却，区分数学计数与实际时间线。
 * 手算样例 1（参数列表 → 参考结果）  [["A","A","A","B","B","B"],2] → 8
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #216
 * https://leetcode.cn/problems/task-scheduler/
 * 贪心 + 构造、Max-堆、贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
 */
public class LT0621TaskScheduler {
    public int leastInterval(char[] tasks, int n) {
        return new Method1.Solution().leastInterval(tasks, n);
    }

    public int leastIntervalV2(char[] tasks, int n) {
        return new Method2.Solution().leastInterval(tasks, n);
    }

    public int leastIntervalV3(char[] tasks, int n) {
        return new Method3.Solution().leastInterval(tasks, n);
    }

    /**
     * 解法 1 · 贪心 + 构造
     * 相同任务之间至少间隔 $n$，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。 次数最多的任务决定「框架」： $(x-1)$ 个完整间隔加上最后一批 $s$ 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 $max(m, (x-1)(n+1)+s)$。 不妨设 $m$ 是任务的个数，统计每种任务出现的次数，记录在数组 `cnt` 中。 假设出现次数最多的任务为 `A`，出现次数为 $x$，则至少需要 $(x-1)×(n+1) + 1$ 个时间单位才能安排完所有任务。如果出现次数最多的任务有 $s$ 个，则需要再加上出现次数最多的任务的个数。 答案是 $max ((x-1) ×(n+1)+s, m)$。
     * 时间复杂度 O(m+／\Sigma／)。其中 ／\Sigma／ 是任务的种类数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int leastInterval(char[] tasks, int n) {
                // 相同任务之间至少间隔 n，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。 次数最多的任务决定「框架」： (x-1) 个完整间隔加上最后一批 s 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 \max(m, (x-1)(n+1)+s)。
                int[] cnt = new int[26];
                int x = 0;
                for (char c : tasks) {
                    c -= 'A';
                    // cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[c];
                    x = Math.max(x, cnt[c]);
                }
                int s = 0;
                for (int v : cnt) {
                    if (v == x) {
                        ++s;
                    }
                }
                return Math.max(tasks.length, (x - 1) * (n + 1) + s);
            }
        }
    }

    /**
     * 解法 2 · Max-堆
     * We always want to run the task that still has the most remaining occurrences, because those are the hardest to fit into the schedule (they need more slots with cooldown gaps). So we: - Keep a max-heap of tasks by their remaining count (most frequent on top). - At each time unit, we take the most frequent available task and run it. - After running a task, it goes into a cooldown queue with the time when it will be available …
     * 时间: O(m) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
     */
    public static class Method2 {
        public static class Solution {
            public int leastInterval(char[] tasks, int n) {
                int[] count = new int[26];
                for (char task : tasks) {
                    // 1. count 以 task - 'A' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[task - 'A']++;
                }

                PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
                for (int cnt : count) {
                    if (cnt > 0) {
                        // 2. 样例 1 中，观察本行执行后 maxHeap 的变化（节选）  [3] → [3,3]。
                        maxHeap.add(cnt);
                    }
                }

                int time = 0;
                Queue<int[]> q = new LinkedList<>();
                while (!maxHeap.isEmpty() || !q.isEmpty()) {
                    time++;

                    if (maxHeap.isEmpty()) {
                        time = q.peek()[1];
                    } else {
                        int cnt = maxHeap.poll() - 1;
                        if (cnt > 0) {
                            q.add(new int[]{cnt, time + n});
                        }
                    }

                    if (!q.isEmpty() && q.peek()[1] == time) {
                        maxHeap.add(q.poll()[0]);
                    }
                }

                return time;
            }
        }
    }

    /**
     * 解法 3 · 贪心
     * Instead of simulating the whole schedule, we can think in terms of slots: - Let `maxf` be the maximum frequency of any task (e.g., if `A` appears 5 times, `B` 3 times, then `maxf = 5`). - Imagine placing all copies of the most frequent task in a row: `A _ _ A _ _ A _ _ A _ _ A` - There are `maxf - 1` gaps between these most frequent tasks. - Each gap must be at least size `n` to satisfy the cooldown. - So initial idle slots…
     * 时间: O(m) 空间: O(1) since we have at most 26 different characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
     */
    public static class Method3 {
        public static class Solution {
            public int leastInterval(char[] tasks, int n) {
                int[] count = new int[26];
                for (char task : tasks) {
                    // 1. count 以 task - 'A' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[task - 'A']++;
                }

                // 2. 先确定 count 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(count);
                int maxf = count[25];
                int idle = (maxf - 1) * n;

                for (int i = 24; i >= 0; i--) {
                    idle -= Math.min(maxf - 1, count[i]);
                }
                return Math.max(0, idle) + tasks.length;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(621, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":621,\"name\":\"leastInterval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"A\",\"A\",\"A\",\"B\",\"B\",\"B\"],2],\"expected\":8},{\"inputs\":[[\"A\",\"C\",\"A\",\"B\",\"D\",\"B\"],1],\"expected\":6},{\"inputs\":[[\"A\",\"A\",\"A\",\"B\",\"B\",\"B\"],3],\"expected\":10}]}";
}
