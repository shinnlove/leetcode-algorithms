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
 * 配套笔记  ../LT_0253_区间与扫描线_会议室_II.md
 * 要同时满足的会议数，用最小堆或事件扫描。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,30],[5,10],[15,20]]] → 2
 * 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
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
                    // 1. m 是滚动维护的历史最大值。新候选 e[1] 不能改进时保留原值。
                    m = Math.max(m, e[1]);
                }
                int[] d = new int[m + 1];
                for (int[] e : intervals) {
                    ++d[e[0]];
                    --d[e[1]];
                }
                int ans = 0, s = 0;
                for (int v : d) {
                    // 2. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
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
                    // 1. d 用 e[0] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    d.merge(e[0], 1, Integer::sum);
                    d.merge(e[1], -1, Integer::sum);
                }
                int ans = 0, s = 0;
                for (int e : d.values()) {
                    // 2. 本轮对 s 的贡献是 e。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += e;
                    ans = Math.max(ans, s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
     */
    public static class Method3 {
        public static class Solution {
          public int minMeetingRooms(int[][] intervals) {
            // Store the end times of each room.
            Queue<Integer> minHeap = new PriorityQueue<>();

            Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));

            for (int[] interval : intervals) {
              // There's no overlap, so we can reuse the same room.
              if (!minHeap.isEmpty() && interval[0] >= minHeap.peek())
                minHeap.poll();
              // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [30] → [10,30] → [20,30]。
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
