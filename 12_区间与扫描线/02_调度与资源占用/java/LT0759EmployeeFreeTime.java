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
 * LeetCode 759 · 员工空闲时间 / Employee Free Time · Hard
 * 配套笔记  ../LT_0759_区间与扫描线_员工空闲时间.md
 * 所有员工忙碌区间合并后找有限空隙。
 * 手算样例 1（参数列表 → 参考结果）  [[[[1,2],[5,6]],[[1,3]],[[4,10]]]] → [[3,4]]
 * 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
 * 12_区间与扫描线 / 02_调度与资源占用 · 全局 #476
 * https://leetcode.cn/problems/employee-free-time/
 * 区间合并
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0759.Employee%20Free%20Time/README.md
 */
public class LT0759EmployeeFreeTime {
    /**
     * 解法 1 · 区间合并
     * 求所有员工都空闲的交集空隙。每人的区间已各自有序，但跨人之后整体并不有序。人数与区间总数有限，全部摊平再处理即可。 全体都忙的时段是所有忙区间的并。并集之间的空隙即所有人都空闲的时间。 按起点排序后做一次区间合并，再取相邻合并段之间 $[a.end,b.start)$。 我们可以将所有员工的工作时间区间合并成一个列表，然后对该列表进行排序并合并重叠的区间。最后，遍历合并后的区间列表，找出相邻区间之间的空闲时间段。
     * 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为员工数量和每个员工的工作时间区间数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0759.Employee%20Free%20Time/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Interval> employeeFreeTime(List<List<Interval>> schedule) {
                // 求所有员工都空闲的交集空隙。每人的区间已各自有序，但跨人之后整体并不有序。人数与区间总数有限，全部摊平再处理即可。 全体都忙的时段是所有忙区间的并。并集之间的空隙即所有人都空闲的时间。 按起点排序后做一次区间合并，再取相邻合并段之间 [a.end,b.start)。
                List<Interval> intervals = new ArrayList<>();
                for (List<Interval> e : schedule) {
                    intervals.addAll(e);
                }

                intervals.sort((a, b) -> a.start == b.start ? a.end - b.end : a.start - b.start);

                List<Interval> merged = new ArrayList<>();
                merged.add(intervals.get(0));
                for (int i = 1; i < intervals.size(); ++i) {
                    Interval last = merged.get(merged.size() - 1);
                    Interval cur = intervals.get(i);
                    if (last.end < cur.start) {
                        merged.add(cur);
                    } else {
                        last.end = Math.max(last.end, cur.end);
                    }
                }

                List<Interval> ans = new ArrayList<>();
                for (int i = 1; i < merged.size(); ++i) {
                    Interval a = merged.get(i - 1);
                    Interval b = merged.get(i);
                    ans.add(new Interval(a.end, b.start));
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(759, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":759,\"name\":\"employeeFreeTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[[1,2],[5,6]],[[1,3]],[[4,10]]]],\"expected\":[[3,4]]},{\"inputs\":[[[[1,3],[6,7]],[[2,4]],[[2,5],[9,12]]]],\"expected\":[[5,6],[7,9]]}]}";
}
