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
 * 学习笔记：../LT_0056_区间与扫描线_合并区间.md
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
     * 按起点升序处理，只让最后一段继续生长。看到空隙时，后续区间的起点只会更大，当前段可以安全写出。
     * 时间 O(n log n)，辅助空间 O(n)，另计输出 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] merge(int[][] intervals) {
                // 1. 起点从小到大排列，输入顺序随之改变。
                Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
                // 2. st 和 ed 是暂未写入答案的左右端点。题目保证至少一个区间。
                int st = intervals[0][0], ed = intervals[0][1];
                List<int[]> ans = new ArrayList<>();
                // 3. 第一段已用于初始化，从第二段起判断能否接上。
                for (int i = 1; i < intervals.length; ++i) {
                    int s = intervals[i][0], e = intervals[i][1];
                    // 4. 严格小于才有空隙，右端点恰等于下一个左端点也要合并。
                    if (ed < s) {
                        ans.add(new int[] {st, ed});
                        // 接下来要保留眼前这一段。若再向后跳一格，会漏掉它，还可能越界。
                        st = s;
                        ed = e;
                    } else {
                        // 5. [1,8] 包含 [2,6]，直接赋值会把终点从 8 错缩到 6。
                        ed = Math.max(ed, e);
                    }
                }
                // 6. 最后一段等不到新的空隙，必须在循环结束后手动写出。
                ans.add(new int[] {st, ed});
                return ans.toArray(new int[ans.size()][]);
            }
        }
    }

    /**
     * 解法 2 · 起点与终点事件扫描
     * 把每个区间拆成起点 +1、终点 −1。同坐标的起止量一起处理，可让 [1,4] 与 [4,5] 接成一段。
     * 时间 O(n log n)，空间 O(n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] merge(int[][] intervals) {
                // 1. 收集端点变化量。即使两项相消为 0，也要保留该坐标以处理 [x,x]。
                TreeMap<Integer, Integer> map = new TreeMap<>();

                for (int[] interval : intervals) {
                    map.put(interval[0], map.getOrDefault(interval[0], 0) + 1);
                    map.put(interval[1], map.getOrDefault(interval[1], 0) - 1);
                }

                List<int[]> res = new ArrayList<>();
                int have = 0;
                int[] interval = new int[2];

                // 2. 按端点升序走。进入某点前若没有尚未闭合的区间，该点就是新起点。
                for (int point : map.keySet()) {
                    if (have == 0) interval[0] = point;
                    have += map.get(point);
                    // 3. 累加后已经没有延伸到右侧的区间，这里可以结束当前段。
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
     * 坐标范围较小时可以省去比较排序。每个左端点只保留最长区间，边扫描边维护必须覆盖到的最右位置。
     * 时间 O(n + m)，辅助空间 O(m)，m 为最大左端点加一，另计输出 O(n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
     */
    public static class Method3 {
        public static class Solution {
            public int[][] merge(int[][] intervals) {
                // 1. 数组只按起点寻址，因此上限由最大左端点决定。
                int max = 0;
                for (int i = 0; i < intervals.length; i++) {
                    max = Math.max(intervals[i][0], max);
                }

                int[] mp = new int[max + 1];
                for (int i = 0; i < intervals.length; i++) {
                    int start = intervals[i][0];
                    int end = intervals[i][1];
                    // 2. 右端点加一后再保存，桶值 0 专指没有区间从此处起步。
                    mp[start] = Math.max(end + 1, mp[start]);
                }

                int r = 0;
                int have = -1;
                int intervalStart = -1;
                for (int i = 0; i < mp.length; i++) {
                    // 3. 先吸收当前位置开始的新区间，再决定是否结束，避免把相接的区间拆开。
                    if (mp[i] != 0) {
                        if (intervalStart == -1) intervalStart = i;
                        have = Math.max(mp[i] - 1, have);
                    }
                    // have 是已遇区间能到达的最远位置。扫到它时，后面已不可能再与本段相接。
                    if (have == i) {
                        intervals[r++] = new int[] { intervalStart, have };
                        have = -1;
                        intervalStart = -1;
                    }
                }

                // 4. 若真实终点大于最大左端点，数组会先扫完。补上仍然敞开的最后一段。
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
