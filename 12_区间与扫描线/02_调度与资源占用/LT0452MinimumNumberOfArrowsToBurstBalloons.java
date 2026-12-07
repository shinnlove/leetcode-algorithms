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
 * LeetCode 452 · 用最少数量的箭引爆气球 / Minimum Number of Arrows to Burst Balloons · Medium
 * 12_区间与扫描线 / 02_调度与资源占用 · 全局 #191
 * https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/
 * 排序 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0452.Minimum%20Number%20of%20Arrows%20to%20Burst%20Balloons/README.md
 */
public class LT0452MinimumNumberOfArrowsToBurstBalloons {
    public int findMinArrowShots(int[][] points) {
        return new Method1.Solution().findMinArrowShots(points);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 一支箭射穿所有覆盖该点的气球，求最少箭数。这与「用最少点刺穿所有区间」相同。 按右端升序：当前箭钉在上一个被射中气球的右端；下一个左端若超过该点，必须新射一箭并更新钉点。 钉在已选区间的右端，能覆盖尽可能多的后续气球；按右端排序保证这一贪心最优。 我们可以将所有气球按照右端点升序排序，然后从左到右遍历气球，维护当前的箭所能覆盖的最右端点 $last$，如果当前气球的左端点 $a$ 大于 $last$，说明当前箭无法覆盖当前气球，需要额外射出一支箭，那么答案加一，同时更新 $last$ 为当前气球的右端点 $b$。 遍历结束后，即可得到答案。 相似题目： - 757. 设置交集大小至少为 2
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为气球的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0452.Minimum%20Number%20of%20Arrows%20to%20Burst%20Balloons/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMinArrowShots(int[][] points) {
                // 一支箭射穿所有覆盖该点的气球，求最少箭数。这与「用最少点刺穿所有区间」相同。 按右端升序：当前箭钉在上一个被射中气球的右端；下一个左端若超过该点，必须新射一箭并更新钉点。 钉在已选区间的右端，能覆盖尽可能多的后续气球；按右端排序保证这一贪心最优。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(points, Comparator.comparingInt(a -> a[1]));
                int ans = 0;
                long last = -(1L << 60);
                for (int[] p : points) {
                    int a = p[0], b = p[1];
                    if (a > last) {
                        ++ans;
                        last = b;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 贪心 (排序 By Start Value)
     * Think of each balloon as a horizontal range on a number line. If two balloons overlap, a single arrow can pop both. The key insight is that by sorting balloons by their starting position, we can process them left to right and greedily merge overlapping intervals. When we encounter a new balloon, we check if it overlaps with the previous group. If it does, we shrink the overlap region by taking the minimum of the end values.…
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-arrows-to-burst-balloons.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMinArrowShots(int[][] points) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));
                int res = points.length, prevEnd = points[0][1];

                for (int i = 1; i < points.length; i++) {
                    int[] curr = points[i];
                    if (curr[0] <= prevEnd) {
                        res--;
                        prevEnd = Math.min(curr[1], prevEnd);
                    } else {
                        prevEnd = curr[1];
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(452, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":452,\"name\":\"findMinArrowShots\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[10,16],[2,8],[1,6],[7,12]]],\"expected\":2},{\"inputs\":[[[1,2],[3,4],[5,6],[7,8]]],\"expected\":4},{\"inputs\":[[[1,2],[2,3],[3,4],[4,5]]],\"expected\":2}]}";
}
