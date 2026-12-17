package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.Arrays;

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
 * LeetCode 3394 · 判断网格图能否被切割成块 / Check if Grid can be Cut into Sections · Medium
 * 配套笔记  ../LT_3394_排序与分治_判断网格图能否被切割成块.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]] → true
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1348
 * https://leetcode.cn/problems/check-if-grid-can-be-cut-into-sections/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3394.Check%20if%20Grid%20can%20be%20Cut%20into%20Sections/README.md
 */
public class LT3394CheckIfGridCanBeCutIntoSections {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        return new Method1.Solution().checkValidCuts(n, rectangles);
    }

    /**
     * 解法 1 · 排序
     * 矩形互不重叠，问能否用两条平行于轴的直线把它们切成三块非空。 $n$ 可达 $10^9$，只能看投影。 把每个矩形的左右（或上下）端点做成扫描线：起点 $+1$、终点 $-1$，相同坐标时终点优先，以便贴边处断开。 覆盖数回到 $0$ 就形成一条完整缝。横竖任一方向的缝不少于 $3$（两刀形成三块）即合法。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3394.Check%20if%20Grid%20can%20be%20Cut%20into%20Sections/README.md
     */
    public static class Method1 {
        public static class Solution {
            // Helper class to mimic C++ pair<int, int>
            static class Pair {
                int value;
                int type;

                Pair(int value, int type) {
                    this.value = value;
                    this.type = type;
                }
            }

            private boolean countLineIntersections(List<Pair> coordinates) {
                int lines = 0;
                int overlap = 0;

                for (Pair coord : coordinates) {
                    if (coord.type == 0) {
                        overlap--;
                    } else {
                        // 样例 1 中，观察本行执行后 overlap 的变化（节选）  1 → 1 → 2 → 1。
                        overlap++;
                    }

                    if (overlap == 0) {
                        lines++;
                    }
                }

                return lines >= 3;
            }

            public boolean checkValidCuts(int n, int[][] rectangles) {
                List<Pair> yCoordinates = new ArrayList<>();
                List<Pair> xCoordinates = new ArrayList<>();

                for (int[] rectangle : rectangles) {
                    // rectangle = [x1, y1, x2, y2]
                    yCoordinates.add(new Pair(rectangle[1], 1)); // y1, start
                    yCoordinates.add(new Pair(rectangle[3], 0)); // y2, end

                    xCoordinates.add(new Pair(rectangle[0], 1)); // x1, start
                    xCoordinates.add(new Pair(rectangle[2], 0)); // x2, end
                }

                Comparator<Pair> comparator = (a, b) -> {
                    if (a.value != b.value) return Integer.compare(a.value, b.value);
                    return Integer.compare(a.type, b.type); // End (0) before Start (1)
                };

                Collections.sort(yCoordinates, comparator);
                Collections.sort(xCoordinates, comparator);

                return countLineIntersections(yCoordinates) || countLineIntersections(xCoordinates);
            }
        }
    }


    /**
     * 解法 2 · 位掩码、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3394_check_if_grid_can_be_cut_into_sections/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings({"unused", "java:S1172"})
        public static class Solution {
            private static final int MASK = (1 << 30) - 1;

            public boolean checkValidCuts(int m, int[][] rectangles) {
                int n = rectangles.length;
                long[] start = new long[n];
                for (int i = 0; i < n; i++) {
                    start[i] = ((long) rectangles[i][1] << 32) + rectangles[i][3];
                }
                // 1. 直接重排 start 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(start);
                if (validate(start)) {
                    return true;
                }
                for (int i = 0; i < n; i++) {
                    start[i] = ((long) rectangles[i][0] << 32) + rectangles[i][2];
                }
                Arrays.sort(start);
                return validate(start);
            }

            private boolean validate(long[] arr) {
                int cut = 0;
                int n = arr.length;
                int max = (int) arr[0] & MASK;
                for (long l : arr) {
                    // 2. 样例 1 中，观察本行执行后 start 的变化（节选）  0 → 2 → 2 → 4。
                    int start = (int) (l >> 32);
                    if (start >= max && ++cut == 2) {
                        return true;
                    }
                    // 3. max 是滚动维护的历史最大值。新候选 (int) (l & MASK) 不能改进时保留原值。
                    max = Math.max(max, (int) (l & MASK));
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3394, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3394,\"name\":\"checkValidCuts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]],\"expected\":true},{\"inputs\":[4,[[0,0,1,1],[2,0,3,4],[0,2,2,3],[3,0,4,3]]],\"expected\":true},{\"inputs\":[4,[[0,2,2,4],[1,0,3,2],[2,2,3,4],[3,0,4,2],[3,2,4,4]]],\"expected\":false}]}";
}
