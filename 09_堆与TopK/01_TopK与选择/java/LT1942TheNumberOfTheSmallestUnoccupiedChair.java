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
 * LeetCode 1942 · 最小未被占据椅子的编号 / The Number of the Smallest Unoccupied Chair · Medium
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1717
 * https://leetcode.cn/problems/the-number-of-the-smallest-unoccupied-chair/
 * 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1942.The%20Number%20of%20the%20Smallest%20Unoccupied%20Chair/README.md
 */
public class LT1942TheNumberOfTheSmallestUnoccupiedChair {
    public int smallestChair(int[][] times, int targetFriend) {
        return new Method1.Solution().smallestChair(times, targetFriend);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 按到达顺序分配当前最小空椅，离开后椅子归还。若每次扫描全部椅子， $nlog n$ 之外还要线性找空位，常数偏大。 空闲椅号与「离开时间、椅号」分别用小根堆维护。处理到达时先弹出所有已离开者归还椅号，再取堆顶空椅。 目标朋友取到椅号即可停止。排序加堆操作为 $O(n log n)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为朋友的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1942.The%20Number%20of%20the%20Smallest%20Unoccupied%20Chair/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestChair(int[][] times, int targetFriend) {
                int n = times.length;
                PriorityQueue<Integer> idle = new PriorityQueue<>();
                PriorityQueue<int[]> busy = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                for (int i = 0; i < n; ++i) {
                    times[i] = new int[] {times[i][0], times[i][1], i};
                    idle.offer(i);
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(times, Comparator.comparingInt(a -> a[0]));
                for (var e : times) {
                    int arrival = e[0], leaving = e[1], i = e[2];
                    while (!busy.isEmpty() && busy.peek()[0] <= arrival) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        idle.offer(busy.poll()[1]);
                    }
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    int j = idle.poll();
                    if (i == targetFriend) {
                        return j;
                    }
                    busy.offer(new int[] {leaving, j});
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1942, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1942,\"name\":\"smallestChair\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4],[2,3],[4,6]],1],\"expected\":1},{\"inputs\":[[[3,10],[1,5],[2,6]],0],\"expected\":2}]}";
}
