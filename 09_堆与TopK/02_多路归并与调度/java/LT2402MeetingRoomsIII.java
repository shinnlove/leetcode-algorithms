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
 * LeetCode 2402 · 会议室 III / Meeting Rooms III · Hard
 * 配套笔记  ../LT_2402_堆与TopK_会议室_III.md
 * 空闲会议室堆与忙碌结束时间堆协作。
 * 手算样例 1（参数列表 → 参考结果）  [2,[[0,10],[1,5],[2,7],[3,4]]] → 0
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #336
 * https://leetcode.cn/problems/meeting-rooms-iii/
 * 优先队列（小根堆）、排序 + 枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2402.Meeting%20Rooms%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/meeting-rooms-iii.md
 */
public class LT2402MeetingRoomsIII {
    public int mostBooked(int n, int[][] meetings) {
        return new Method1.Solution().mostBooked(n, meetings);
    }

    public int mostBookedV2(int n, int[][] meetings) {
        return new Method2.Solution().mostBooked(n, meetings);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * $n ≤ 100$、 $m ≤ 10^5$，若每次为会议线性扫描全部会议室找最早空闲者，时间为 $O(mn)$，在上限附近偏紧。会议开始时间互不相同，必须按时间顺序分配。 空闲会议室只需按编号取最小者，占用中的会议室则按结束时间出队。用两个堆分别维护这两类：会议按开始时间排序后，先把已结束的房间归还空闲堆；有空闲则取编号最小者，否则取出最早结束的那间并顺延时长。顺延后的结束时刻等于上一场结束时刻加上会议时长，连续占用可以超过 $2^{31}$，因此该时刻用 $64$ 位整数。 我们定义两个优先队列，分别表示空闲会议室、使用中的会议室。其中：空闲会议室 $idle$ 依据下标排序；而使用中的会议室 $busy$ 依据结束时间、下标排序。
     * 时间复杂度 O(m (log m + log n))，空间复杂度 O(n + m)。其中 n 和 m 分别为会议室数量和会议数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2402.Meeting%20Rooms%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int mostBooked(int n, int[][] meetings) {
                // n \le 100、 m \le 10^5，若每次为会议线性扫描全部会议室找最早空闲者，时间为 O(mn)，在上限附近偏紧。会议开始时间互不相同，必须按时间顺序分配。 空闲会议室只需按编号取最小者，占用中的会议室则按结束时间出队。用两个堆分别维护这两类：会议按开始时间排序后，先把已结束的房间归还空闲堆；有空闲则取编号最小者，否则取出最早结束的那间并顺延时长。顺延后的结束时刻等于上一场结束时刻加上会议时长，连续占用可以超过 2^{31}，因此该时刻用 64 位整数。
                Arrays.sort(meetings, (a, b) -> a[0] - b[0]);
                PriorityQueue<long[]> busy = new PriorityQueue<>(
                    (a, b) -> a[0] == b[0] ? Long.compare(a[1], b[1]) : Long.compare(a[0], b[0]));
                PriorityQueue<Integer> idle = new PriorityQueue<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 idle 的变化（节选）  [0] → [0,1]。
                    idle.offer(i);
                }
                int[] cnt = new int[n];
                for (int[] v : meetings) {
                    int s = v[0], e = v[1];
                    while (!busy.isEmpty() && busy.peek()[0] <= s) {
                        idle.offer((int) busy.poll()[1]);
                    }
                    int i = 0;
                    if (!idle.isEmpty()) {
                        i = idle.poll();
                        busy.offer(new long[] {e, i});
                    } else {
                        long[] x = busy.poll();
                        i = (int) x[1];
                        busy.offer(new long[] {x[0] + e - s, i});
                    }
                    // 2. cnt 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[i];
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (cnt[ans] < cnt[i]) {
                        ans = i;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 枚举所有候选
     * Meetings must be processed in order of their start times. For each meeting, we check rooms in order from `0` to `n - 1`. If a room is free by the meeting's start time, we assign the meeting there. Otherwise, we find the room that becomes free earliest and delay the meeting until that room is available. We track how many meetings each room hosts and return the room with the most meetings, breaking ties by smallest room number.
     * 时间: O(mlog m + n * m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/meeting-rooms-iii.md
     */
    public static class Method2 {
        public static class Solution {
            public int mostBooked(int n, int[][] meetings) {
                Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
                long[] rooms = new long[n]; // end times of meetings in rooms
                int[] meetingCount = new int[n];

                for (int[] meeting : meetings) {
                    // 1. 样例 1 中，观察本行执行后 start 的变化（节选）  0 → 1 → 2 → 3。
                    int start = meeting[0], end = meeting[1];
                    int minRoom = 0;
                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (rooms[i] <= start) {
                            // 2. meetingCount 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                            meetingCount[i]++;
                            rooms[i] = end;
                            found = true;
                            break;
                        }
                        if (rooms[minRoom] > rooms[i]) {
                            minRoom = i;
                        }
                    }
                    if (found) continue;

                    // 3. meetingCount 以 minRoom 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    meetingCount[minRoom]++;
                    rooms[minRoom] += end - start;
                }

                int maxIndex = 0;
                for (int i = 1; i < n; i++) {
                    if (meetingCount[i] > meetingCount[maxIndex]) {
                        maxIndex = i;
                    }
                }
                return maxIndex;
            }
        }
    }


    /**
     * 解法 3 · 堆、排序
     * 时间 O(sort(meetings))，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2402.%20Meeting%20Rooms%20III
     */
    public static class Method3 {
        public static class Solution {
          public int mostBooked(int n, int[][] meetings) {
            record T(long endTime, int roomId) {}
            int[] count = new int[n];

            Arrays.sort(meetings, Comparator.comparingInt(meeting -> meeting[0]));

            Queue<T> occupied =
                new PriorityQueue<>(Comparator.comparingLong(T::endTime).thenComparingInt(T::roomId));
            Queue<Integer> availableRoomIds = new PriorityQueue<>();

            for (int i = 0; i < n; ++i)
              availableRoomIds.offer(i);

            for (int[] meeting : meetings) {
              final int start = meeting[0];
              final int end = meeting[1];
              // Push meetings ending before this `meeting` in occupied to the
              // `availableRoomsIds`.
              while (!occupied.isEmpty() && occupied.peek().endTime <= start)
                availableRoomIds.offer(occupied.poll().roomId);
              if (availableRoomIds.isEmpty()) {
                T t = occupied.poll();
                // 1. count 以 t.roomId 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[t.roomId];
                occupied.offer(new T(t.endTime + (end - start), t.roomId));
              } else {
                final int roomId = availableRoomIds.poll();
                // 2. count 以 roomId 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count[roomId];
                occupied.offer(new T(end, roomId));
              }
            }

            int maxIndex = 0;
            for (int i = 0; i < n; ++i)
              if (count[i] > count[maxIndex])
                maxIndex = i;
            return maxIndex;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2402, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2402,\"name\":\"mostBooked\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[[0,10],[1,5],[2,7],[3,4]]],\"expected\":0},{\"inputs\":[3,[[1,20],[2,10],[3,5],[4,9],[6,8]]],\"expected\":1}]}";
}
