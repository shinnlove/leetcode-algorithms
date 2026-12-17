package com.shinnlove.springall.algorithm.leetcode.interval_12.merge;
import java.util.Queue;
import java.util.PriorityQueue;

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
 * LeetCode 1288 · 删除被覆盖区间 / Remove Covered Intervals · Medium
 * 配套笔记  ../LT_1288_区间与扫描线_删除被覆盖区间.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4],[3,6],[2,8]]] → 2
 * 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
 * 12_区间与扫描线 / 01_合并插入与交集 · 全局 #522
 * https://leetcode.cn/problems/remove-covered-intervals/
 * 排序、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1288.Remove%20Covered%20Intervals/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-covered-intervals.md
 */
public class LT1288RemoveCoveredIntervals {
    public int removeCoveredIntervals(int[][] intervals) {
        return new Method1.Solution().removeCoveredIntervals(intervals);
    }

    public int removeCoveredIntervalsV2(int[][] intervals) {
        return new Method2.Solution().removeCoveredIntervals(intervals);
    }

    /**
     * 解法 1 · 排序
     * 判断区间是否被另一个完全覆盖。按左端升序、左端相同时右端降序排序后，靠前的区间不可能被后面更窄的区间盖住。只需维护已见最大右端：当前右端更大则不被覆盖。排序把二维包含变成一维右端比较。 我们可以按照区间的左端点升序排序，如果左端点相同，则按照右端点降序排序。 排序后，我们可以遍历区间，如果当前区间的右端点大于之前的右端点，说明当前区间不被覆盖，答案加一。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是区间的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1288.Remove%20Covered%20Intervals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int removeCoveredIntervals(int[][] intervals) {
                // 判断区间是否被另一个完全覆盖。按左端升序、左端相同时右端降序排序后，靠前的区间不可能被后面更窄的区间盖住。只需维护已见最大右端：当前右端更大则不被覆盖。排序把二维包含变成一维右端比较。
                Arrays.sort(intervals, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                int ans = 0, pre = Integer.MIN_VALUE;
                for (int[] e : intervals) {
                    int cur = e[1];
                    // 1. 边界自测  令 cur 恰好等于 pre，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (cur > pre) {
                        ++ans;
                        // 2. 样例 1 中，观察本行执行后 pre 的变化（节选）  4 → 8。
                        pre = cur;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * An interval is "covered" if another interval completely contains it. We check every pair of intervals to see if one covers the other. For interval `i` to be covered by interval `j`, we need `j`'s start to be at or before `i`'s start, and `j`'s end to be at or after `i`'s end. We count how many intervals are not covered by any other.
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-covered-intervals.md
     */
    public static class Method2 {
        public static class Solution {
            public int removeCoveredIntervals(int[][] intervals) {
                int n = intervals.length;
                int res = n;

                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        if (i != j && intervals[j][0] <= intervals[i][0] &&
                            intervals[j][1] >= intervals[i][1]) {
                            res--;
                            break;
                        }
                    }
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1201_1300/s1288_remove_covered_intervals/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int removeCoveredIntervals(int[][] intervals) {
                Queue<int[]> q = new PriorityQueue<>((a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                for (int[] interval : intervals) {
                    // 样例 1 中，观察本行执行后 q 的变化（节选）  [[1,4]] → [[1,4],[3,6]] → [[1,4],[3,6],[2,8]]。
                    q.offer(interval);
                }
                int[] prev = q.poll();
                int count = 0;
                while (!q.isEmpty()) {
                    int[] curr = q.poll();
                    if (curr[0] >= prev[0] && curr[1] <= prev[1]) {
                        count++;
                    } else {
                        prev = curr;
                    }
                }
                return intervals.length - count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1288, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1288,\"name\":\"removeCoveredIntervals\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4],[3,6],[2,8]]],\"expected\":2},{\"inputs\":[[[1,4],[2,3]]],\"expected\":1}]}";
}
