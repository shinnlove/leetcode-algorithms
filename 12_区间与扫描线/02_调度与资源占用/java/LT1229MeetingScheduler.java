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
 * LeetCode 1229 · 安排会议日程 / Meeting Scheduler · Medium
 * 配套笔记  ../LT_1229_区间与扫描线_安排会议日程.md
 * 手算样例 1（参数列表 → 参考结果）  [[[10,50],[60,120],[140,210]],[[0,15],[60,70]],8] → [60,68]
 * 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
 * 12_区间与扫描线 / 02_调度与资源占用 · 全局 #738
 * https://leetcode.cn/problems/meeting-scheduler/
 * 排序 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1229.Meeting%20Scheduler/README.md
 */
public class LT1229MeetingScheduler {
    public List<Integer> minAvailableDuration(int[][] slots1, int[][] slots2, int duration) {
        return new Method1.Solution().minAvailableDuration(slots1, slots2, duration);
    }

    /**
     * 解法 1 · 排序 + 双指针
     * 两人各有最多 $10^4$ 段空闲，两两求交为 $O(mn)$。各自按起点排序后，交集只可能发生在当前两段之间：交区间为起点取大、终点取小。 若长度达到 $duration$，取最早的一段即可。否则结束较早的一段不可能再与对方更靠后的段产生更早的可行交，对应指针前进。 排序保证候选按时间推进，双指针每次丢弃已无前途的一段，总比较次数线性。 我们可以将两个人的空闲时间分别排序，然后使用双指针遍历两个数组，找到两个人的空闲时间段的交集，如果交集的长度大于等于 $duration$，则返回交集的起始时间和起始时间加上 $duration$。否则，如果第一个人的空闲时间段的结束时间小于第二个人的空闲时间段的结束时间，我们就移动第一个人的指针，否则移动第二个人的指针。继续遍历，直到找到满足条件的时间段或者遍历结束。
     * 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。其中 m 和 n 分别为两个数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1229.Meeting%20Scheduler/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> minAvailableDuration(int[][] slots1, int[][] slots2, int duration) {
                // 两人各有最多 10^4 段空闲，两两求交为 O(mn)。各自按起点排序后，交集只可能发生在当前两段之间：交区间为起点取大、终点取小。 若长度达到 duration，取最早的一段即可。否则结束较早的一段不可能再与对方更靠后的段产生更早的可行交，对应指针前进。 排序保证候选按时间推进，双指针每次丢弃已无前途的一段，总比较次数线性。
                Arrays.sort(slots1, (a, b) -> a[0] - b[0]);
                Arrays.sort(slots2, (a, b) -> a[0] - b[0]);
                int m = slots1.length, n = slots2.length;
                int i = 0, j = 0;
                while (i < m && j < n) {
                    // 样例 1 中，观察本行执行后 start 的变化（节选）  10 → 60 → 60。
                    int start = Math.max(slots1[i][0], slots2[j][0]);
                    int end = Math.min(slots1[i][1], slots2[j][1]);
                    if (end - start >= duration) {
                        return Arrays.asList(start, start + duration);
                    }
                    if (slots1[i][1] < slots2[j][1]) {
                        ++i;
                    } else {
                        ++j;
                    }
                }
                return Collections.emptyList();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1229, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1229,\"name\":\"minAvailableDuration\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[10,50],[60,120],[140,210]],[[0,15],[60,70]],8],\"expected\":[60,68]},{\"inputs\":[[[10,50],[60,120],[140,210]],[[0,15],[60,70]],12],\"expected\":[]}]}";
}
