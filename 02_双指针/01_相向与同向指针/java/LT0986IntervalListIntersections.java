package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 986 · 区间列表的交集 / Interval List Intersections · Medium
 * 配套笔记  ../LT_0986_双指针_区间列表的交集.md
 * 两个有序不相交列表，用双指针求交集。
 * 手算样例 2（参数列表 → 参考结果）  [[[1,3],[5,9]],[]] → []
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #370
 * https://leetcode.cn/problems/interval-list-intersections/
 * 双指针、Line Sweep、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0986.Interval%20List%20Intersections/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/interval-list-intersections.md
 */
public class LT0986IntervalListIntersections {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        return new Method1.Solution().intervalIntersection(firstList, secondList);
    }

    public int[][] intervalIntersectionV2(int[][] firstList, int[][] secondList) {
        return new Method2.Solution().intervalIntersection(firstList, secondList);
    }

    public int[][] intervalIntersectionV3(int[][] firstList, int[][] secondList) {
        return new Method3.Solution().intervalIntersection(firstList, secondList);
    }

    /**
     * 解法 1 · 双指针
     * 两份闭区间列表各自已按端点排序且内部不相交，求所有交集。双指针指向当前区间，交集为 $[max(s_1,s_2),min(e_1,e_2)]$，若左端不超过右端则记录。结束较早的那条指针前进。 交集左端取两者较大起点，右端取较小终点；左端不大于右端才有交。结束更早的区间不可能与后续当前区间继续相交，因此移动其指针。
     * 时间 O(m+n)，辅助空间 O(1)，输出 O(m+n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0986.Interval%20List%20Intersections/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
                // 两份闭区间列表各自已按端点排序且内部不相交，求所有交集。双指针指向当前区间，交集为 [\max(s_1,s_2),\min(e_1,e_2)]，若左端不超过右端则记录。结束较早的那条指针前进。
                List<int[]> ans = new ArrayList<>();
                int m = firstList.length, n = secondList.length;
                for (int i = 0, j = 0; i < m && j < n;) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 5 → 8 → 13。
                    int l = Math.max(firstList[i][0], secondList[j][0]);
                    int r = Math.min(firstList[i][1], secondList[j][1]);
                    // 2. 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (l <= r) {
                        ans.add(new int[] {l, r});
                    }
                    if (firstList[i][1] < secondList[j][1]) {
                        ++i;
                    } else {
                        ++j;
                    }
                }
                return ans.toArray(new int[ans.size()][]);
            }
        }
    }

    /**
     * 解法 2 · Line Sweep
     * Line sweep treats intervals as events on a number line. At each interval's start, we increment an "active" counter; at each interval's end plus one, we decrement it. When the active count equals `2`, it means both an interval from the first list and one from the second list are covering that point simultaneously. By processing all events in sorted order, we can identify exactly where overlaps occur without directly comparin…
     * 时间: O((m + n) log (m + n)) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/interval-list-intersections.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
                TreeMap<Integer, Integer> mp = new TreeMap<>();
                for (int[] f : firstList) {
                    // 1. 查 mp 时，键 f[0] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    mp.put(f[0], mp.getOrDefault(f[0], 0) + 1);
                    mp.put(f[1] + 1, mp.getOrDefault(f[1] + 1, 0) - 1);
                }
                for (int[] s : secondList) {
                    // 2. 查 mp 时，键 s[0] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    mp.put(s[0], mp.getOrDefault(s[0], 0) + 1);
                    mp.put(s[1] + 1, mp.getOrDefault(s[1] + 1, 0) - 1);
                }

                List<int[]> res = new ArrayList<>();
                int active = 0, prev = 0;
                boolean started = false;
                for (int x : mp.keySet()) {
                    if (active == 2) {
                        res.add(new int[]{prev, x - 1});
                    }
                    // 3. 样例 1 中，观察本行执行后 active 的变化（节选）  1 → 2 → 1 → 2。
                    active += mp.get(x);
                    prev = x;
                }
                return res.toArray(new int[res.size()][]);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest way to find intersections is to check every interval in the first list against every interval in the second list. Two intervals overlap when one starts before the other ends and vice versa. If they do overlap, the intersection spans from the later start point to the earlier end point. This approach is straightforward but involves redundant comparisons since we ignore the fact that both lists are already sorted.
     * 时间: O(m * n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/interval-list-intersections.md
     */
    public static class Method3 {
        public static class Solution {
            public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
                List<int[]> res = new ArrayList<>();
                for (int i = 0; i < firstList.length; i++) {
                    // 样例 1 中，观察本行执行后 startA 的变化（节选）  0 → 5 → 13 → 24。
                    int startA = firstList[i][0], endA = firstList[i][1];
                    for (int j = 0; j < secondList.length; j++) {
                        int startB = secondList[j][0], endB = secondList[j][1];
                        if ((startA <= startB && startB <= endA) || (startB <= startA && startA <= endB)) {
                            res.add(new int[]{Math.max(startA, startB), Math.min(endA, endB)});
                        }
                    }
                }
                return res.toArray(new int[res.size()][]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(986, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":986,\"name\":\"intervalIntersection\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,2],[5,10],[13,23],[24,25]],[[1,5],[8,12],[15,24],[25,26]]],\"expected\":[[1,2],[5,5],[8,10],[15,23],[24,24],[25,25]]},{\"inputs\":[[[1,3],[5,9]],[]],\"expected\":[]}]}";
}
