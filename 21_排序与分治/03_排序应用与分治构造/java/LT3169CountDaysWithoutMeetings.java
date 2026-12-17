package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3169 · 无需开会的工作日 / Count Days Without Meetings · Medium
 * 配套笔记  ../LT_3169_排序与分治_无需开会的工作日.md
 * 手算样例 1（参数列表 → 参考结果）  [10,[[5,7],[1,3],[9,10]]] → 2
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1370
 * https://leetcode.cn/problems/count-days-without-meetings/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3169.Count%20Days%20Without%20Meetings/README.md
 */
public class LT3169CountDaysWithoutMeetings {
    public int countDays(int days, int[][] meetings) {
        return new Method1.Solution().countDays(days, meetings);
    }

    /**
     * 解法 1 · 排序
     * 统计 $[1,days]$ 中未被任何会议覆盖的天数。会议可重叠，逐日标记在 $days$ 很大时不可行。 按开始时间排序后合并区间，相邻间隙即为空闲。维护已覆盖的最右端 $last$。 若 $last<st$ 则加上 $st-last-1$ 天空，并更新 $last=max(last,ed)$。最后补上 $days-last$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为会议的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3169.Count%20Days%20Without%20Meetings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countDays(int days, int[][] meetings) {
                Arrays.sort(meetings, (a, b) -> a[0] - b[0]);
                int ans = 0, last = 0;
                for (var e : meetings) {
                    // 1. 样例 1 中，观察本行执行后 st 的变化（节选）  1 → 5 → 9。
                    int st = e[0], ed = e[1];
                    if (last < st) {
                        // 2. 本轮对 ans 的贡献是 st - last - 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += st - last - 1;
                    }
                    // 3. last 是滚动维护的历史最大值。新候选 ed 不能改进时保留原值。
                    last = Math.max(last, ed);
                }
                // 4. 本轮对 ans 的贡献是 days - last。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += days - last;
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3101_3200/s3169_count_days_without_meetings/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int countDays(int days, int[][] meetings) {
                List<int[]> availableDays = new ArrayList<>();
                availableDays.add(new int[] {1, days});
                // Iterate through each meeting
                for (int[] meeting : meetings) {
                    // 1. 样例 1 中，观察本行执行后 start 的变化（节选）  5 → 1 → 9。
                    int start = meeting[0];
                    int end = meeting[1];
                    List<int[]> newAvailableDays = new ArrayList<>();
                    // Iterate through available days and split the intervals
                    for (int[] interval : availableDays) {
                        if (start > interval[1] || end < interval[0]) {
                            // No overlap, keep the interval
                            newAvailableDays.add(interval);
                        } else {
                            // Overlap, split the interval
                            // 2. 边界自测  令 interval[0] 恰好等于 start，不会进入这一分支。若改变比较符号，最小反例是什么？
                            if (interval[0] < start) {
                                newAvailableDays.add(new int[] {interval[0], start - 1});
                            }
                            if (interval[1] > end) {
                                newAvailableDays.add(new int[] {end + 1, interval[1]});
                            }
                        }
                    }
                    availableDays = newAvailableDays;
                }
                // Count the remaining available days
                int availableDaysCount = 0;
                for (int[] interval : availableDays) {
                    availableDaysCount += interval[1] - interval[0] + 1;
                }
                return availableDaysCount;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3169, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3169,\"name\":\"countDays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,[[5,7],[1,3],[9,10]]],\"expected\":2},{\"inputs\":[5,[[2,4],[1,3]]],\"expected\":1},{\"inputs\":[6,[[1,6]]],\"expected\":0}]}";
}
