package com.shinnlove.springall.algorithm.leetcode.interval_12.merge;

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
 * LeetCode 57 · 插入区间 / Insert Interval · Medium
 * 配套笔记  ../LT_0057_区间与扫描线_插入区间.md
 * 输入已排序且不重叠，只需处理插入区间相交段。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3],[6,9]],[2,5]] → [[1,5],[6,9]]
 * 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
 * 12_区间与扫描线 / 01_合并插入与交集 · 全局 #142
 * https://leetcode.cn/problems/insert-interval/
 * 排序 + 区间合并、一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0057.Insert%20Interval/README.md
 */
public class LT0057InsertInterval {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        return new Method1.Solution().insert(intervals, newInterval);
    }

    public int[][] insertV2(int[][] intervals, int[] newInterval) {
        return new Method2.Solution().insert(intervals, newInterval);
    }

    /**
     * 解法 1 · 排序 + 区间合并
     * 原区间已按左端排好且互不重叠。将 $newInterval$ 并入列表后，即可当作普通的「合并区间」处理： $n ≤ 10^4$，排序加一次扫描的 $O(n log n)$ 可以通过。 这一写法没有用上「已经有序」的条件，但实现最短，把插入化归为已有过程。 我们可以先将新区间 $newInterval$ 加入到区间列表 `intervals` 中，然后按照区间合并的常规方法进行合并。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是区间的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0057.Insert%20Interval/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] insert(int[][] intervals, int[] newInterval) {
                // 原区间已按左端排好且互不重叠。将 newInterval 并入列表后，即可当作普通的「合并区间」处理： n \le 10^4，排序加一次扫描的 O(n \log n) 可以通过。 这一写法没有用上「已经有序」的条件，但实现最短，把插入化归为已有过程。
                int[][] newIntervals = new int[intervals.length + 1][2];
                for (int i = 0; i < intervals.length; ++i) {
                    newIntervals[i] = intervals[i];
                }
                newIntervals[intervals.length] = newInterval;
                return merge(newIntervals);
            }

            private int[][] merge(int[][] intervals) {
                Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
                List<int[]> ans = new ArrayList<>();
                ans.add(intervals[0]);
                for (int i = 1; i < intervals.length; ++i) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  2 → 6。
                    int s = intervals[i][0], e = intervals[i][1];
                    if (ans.get(ans.size() - 1)[1] < s) {
                        ans.add(intervals[i]);
                    } else {
                        ans.get(ans.size() - 1)[1] = Math.max(ans.get(ans.size() - 1)[1], e);
                    }
                }
                return ans.toArray(new int[ans.size()][]);
            }
        }
    }

    /**
     * 解法 2 · 一次遍历
     * 方法一重新排序，没有利用原序列已经有序这一条件，时间多出一个对数因子。 区间已经有序且互不重叠，插入段与原区间的相对位置只有「在左、相交、在右」三类，一次线性扫描即可完成插入与合并，无需再次排序。 我们可以遍历区间列表 `intervals`，记当前区间为 $interval$，对于每个区间有三种情况： - 当前区间在新区间的右侧，即 $newInterval[1] \lt interval[0]$，此时如果新区间还没有被加入，那么将新区间加入到答案中，然后将当前区间加入到答案中。 - 当前区间在新区间的左侧，即 $interval[1] \lt newInterval[0]$，此时将当前区间加入到答案中。 - 否则，说明当前区间与新区间有交集，我们取当前区间的左端点和新区间的左端点的最小值，以及当前区间的右端点和新区间的右端点的最大值，作为新区间的左右端点，然后继续遍历区间列表。 遍历结束，如果新区间还没有被加入，那么将新区间加入到答案中。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是区间的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0057.Insert%20Interval/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] insert(int[][] intervals, int[] newInterval) {
                // 方法一重新排序，没有利用原序列已经有序这一条件，时间多出一个对数因子。 区间已经有序且互不重叠，插入段与原区间的相对位置只有「在左、相交、在右」三类，一次线性扫描即可完成插入与合并，无需再次排序。
                List<int[]> ans = new ArrayList<>();
                int st = newInterval[0], ed = newInterval[1];
                boolean insert = false;
                for (int[] interval : intervals) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 6。
                    int s = interval[0], e = interval[1];
                    if (ed < s) {
                        if (!insert) {
                            ans.add(new int[] {st, ed});
                            insert = true;
                        }
                        ans.add(interval);
                    } else if (e < st) {
                        ans.add(interval);
                    } else {
                        // 2. st 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
                        st = Math.min(st, s);
                        ed = Math.max(ed, e);
                    }
                }
                if (!insert) {
                    ans.add(new int[] {st, ed});
                }
                return ans.toArray(new int[ans.size()][]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(57, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":57,\"name\":\"insert\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[6,9]],[2,5]],\"expected\":[[1,5],[6,9]]},{\"inputs\":[[[1,2],[3,5],[6,7],[8,10],[12,16]],[4,8]],\"expected\":[[1,2],[3,10],[12,16]]}]}";
}
