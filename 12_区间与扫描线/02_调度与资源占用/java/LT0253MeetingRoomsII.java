package com.shinnlove.springall.algorithm.leetcode.interval_12.schedule;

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
 * LeetCode 253 · 会议室 II / Meeting Rooms II · Medium
 * 12_区间与扫描线 / 02_调度与资源占用 · 全局 #131
 * https://leetcode.cn/problems/meeting-rooms-ii/
 * 差分数组、差分（哈希表）、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
 */
public class LT0253MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals) {
        return new Method1.Solution().minMeetingRooms(intervals);
    }

    public int minMeetingRoomsV2(int[][] intervals) {
        return new Method2.Solution().minMeetingRooms(intervals);
    }

    public int minMeetingRoomsV3(int[][] intervals) {
        return new Method3.Solution().minMeetingRooms(intervals);
    }

    /**
     * 解法 1 · 差分数组
     * 所需会议室数等于同一时刻正在进行的会议数的最大值。在开始处 $+1$、结束处 $-1$，前缀和即当前占用。 用差分数组覆盖到最大结束时间，再扫一遍取前缀和的峰值。 我们可以用差分数组来实现。 我们首先找到所有会议的最大结束时间，记为 $m$，然后创建一个长度为 $m + 1$ 的差分数组 $d$，将每个会议的开始时间和结束时间分别加到差分数组的对应位置上，即 $d[l] = d[l] + 1$，而 $d[r] = d[r] - 1$。 然后，我们计算差分数组的前缀和，找出前缀和的最大值，即为所需会议室的最小数量。
     * 时间复杂度 O(n + m)，空间复杂度 O(m)。其中 n 和 m 分别为会议数量和最大结束时间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMeetingRooms(int[][] intervals) {
                // 所需会议室数等于同一时刻正在进行的会议数的最大值。在开始处 +1、结束处 -1，前缀和即当前占用。 用差分数组覆盖到最大结束时间，再扫一遍取前缀和的峰值。
                int m = 0;
                for (int[] e : intervals) {
                    m = Math.max(m, e[1]);
                }
                int[] d = new int[m + 1];
                for (int[] e : intervals) {
                    ++d[e[0]];
                    --d[e[1]];
                }
                int ans = 0, s = 0;
                for (int v : d) {
                    s += v;
                    ans = Math.max(ans, s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 差分（哈希表）
     * 结束时间很大时，长度为 $m$ 的数组浪费空间。改用哈希表只在出现过的端点上加减，按键排序后同样求前缀和最大值。 如果题目中的会议时间跨度很大，那么我们可以使用哈希表来代替差分数组。 我们首先创建一个哈希表 $d$，将每个会议的开始时间和结束时间分别加到哈希表的对应位置上，即 $d[l] = d[l] + 1$，而 $d[r] = d[r] - 1$。 然后，我们将哈希表按照键进行排序，计算哈希表的前缀和，找出前缀和的最大值，即为所需会议室的最小数量。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为会议数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minMeetingRooms(int[][] intervals) {
                // 结束时间很大时，长度为 m 的数组浪费空间。改用哈希表只在出现过的端点上加减，按键排序后同样求前缀和最大值。
                Map<Integer, Integer> d = new TreeMap<>();
                for (int[] e : intervals) {
                    d.merge(e[0], 1, Integer::sum);
                    d.merge(e[1], -1, Integer::sum);
                }
                int ans = 0, s = 0;
                for (int e : d.values()) {
                    s += e;
                    ans = Math.max(ans, s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
     */
    public static class Method3 {
        public static class Solution {
          public int minMeetingRooms(int[][] intervals) {
            // Store the end times of each room.
            Queue<Integer> minHeap = new PriorityQueue<>();

            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));

            for (int[] interval : intervals) {
              // There's no overlap, so we can reuse the same room.
              if (!minHeap.isEmpty() && interval[0] >= minHeap.peek())
                minHeap.poll();
              minHeap.offer(interval[1]);
            }

            return minHeap.size();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(253, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":253,\"name\":\"minMeetingRooms\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,30],[5,10],[15,20]]],\"expected\":2},{\"inputs\":[[[7,10],[2,4]]],\"expected\":1}]}";
}
