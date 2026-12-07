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
 * LeetCode 56 · 合并区间 / Merge Intervals · Medium
 * 12_区间与扫描线 / 01_合并插入与交集 · 全局 #3
 * https://leetcode.cn/problems/merge-intervals/
 * 排序 + 一次遍历、起点与终点事件扫描、以左端点为下标记录最远右端
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
 */
public class LT0056MergeIntervals {
    public int[][] merge(int[][] intervals) {
        return new Method1.Solution().merge(intervals);
    }

    public int[][] mergeV2(int[][] intervals) {
        return new Method2.Solution().merge(intervals);
    }

    public int[][] mergeV3(int[][] intervals) {
        return new Method3.Solution().merge(intervals);
    }

    /**
     * 解法 1 · 排序 + 一次遍历
     * 重叠关系在无序时难以定位。若反复任取区间与其余区间两两合并，最坏时间 $O(n^2)$，且合并顺序杂乱。 $n ≤ 10^4$ 偏紧。 按左端点排序后，一个区间只会与「当前尚未闭合的那段」重叠：后续区间的起点更大，不可能跳过中间再叠回来。 因此排序后扫一遍，用一对端点维护正在合并的区间，一旦与下一个断开就写入答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] merge(int[][] intervals) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
                int st = intervals[0][0], ed = intervals[0][1];
                List<int[]> ans = new ArrayList<>();
                for (int i = 1; i < intervals.length; ++i) {
                    int s = intervals[i][0], e = intervals[i][1];
                    if (ed < s) {
                        ans.add(new int[] {st, ed});
                        st = s;
                        ed = e;
                    } else {
                        ed = Math.max(ed, e);
                    }
                }
                ans.add(new int[] {st, ed});
                return ans.toArray(new int[ans.size()][]);
            }
        }
    }

    /**
     * 解法 2 · 起点与终点事件扫描
     * This approach treats each interval as a pair of events on a number line: - an interval starts at `start` - an interval ends at `end` Instead of merging intervals directly, we track how many intervals are currently active as we move from left to right along the number line. The key idea: - when the number of active intervals goes from `0 → positive`, a merged interval starts - when it goes from `positive → 0`, a merged inter…
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] merge(int[][] intervals) {
                TreeMap<Integer, Integer> map = new TreeMap<>();

                for (int[] interval : intervals) {
                    map.put(interval[0], map.getOrDefault(interval[0], 0) + 1);
                    map.put(interval[1], map.getOrDefault(interval[1], 0) - 1);
                }

                List<int[]> res = new ArrayList<>();
                int have = 0;
                int[] interval = new int[2];

                for (int point : map.keySet()) {
                    if (have == 0) interval[0] = point;
                    have += map.get(point);
                    if (have == 0) {
                        interval[1] = point;
                        res.add(new int[] {interval[0], interval[1]});
                    }
                }

                return res.toArray(new int[res.size()][]);
            }
        }
    }

    /**
     * 解法 3 · 以左端点为下标记录最远右端
     * We want to merge all overlapping intervals so the result contains only non-overlapping ranges. This solution uses a greedy idea with an auxiliary array: - For every possible start point `start`, we record the farthest end of any interval that begins at `start` - Then we scan from left to right, maintaining the farthest point we must still cover (`have`) While scanning:
     * 时间: O(n + m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
     */
    public static class Method3 {
        public static class Solution {
            public int[][] merge(int[][] intervals) {
                int max = 0;
                for (int i = 0; i < intervals.length; i++) {
                    max = Math.max(intervals[i][0], max);
                }

                int[] mp = new int[max + 1];
                for (int i = 0; i < intervals.length; i++) {
                    int start = intervals[i][0];
                    int end = intervals[i][1];
                    mp[start] = Math.max(end + 1, mp[start]);
                }

                int r = 0;
                int have = -1;
                int intervalStart = -1;
                for (int i = 0; i < mp.length; i++) {
                    if (mp[i] != 0) {
                        if (intervalStart == -1) intervalStart = i;
                        have = Math.max(mp[i] - 1, have);
                    }
                    if (have == i) {
                        intervals[r++] = new int[] { intervalStart, have };
                        have = -1;
                        intervalStart = -1;
                    }
                }

                if (intervalStart != -1) {
                    intervals[r++] = new int[] { intervalStart, have };
                }
                if (intervals.length == r) {
                    return intervals;
                }

                int[][] res = new int[r][];
                for (int i = 0; i < r; i++) {
                    res[i] = intervals[i];
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(56, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":56,\"name\":\"merge\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[2,6],[8,10],[15,18]]],\"expected\":[[1,6],[8,10],[15,18]]},{\"inputs\":[[[1,4],[4,5]]],\"expected\":[[1,5]]},{\"inputs\":[[[4,7],[1,4]]],\"expected\":[[1,7]]}]}";
}
