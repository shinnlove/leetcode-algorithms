package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 3025 · 人员站位的方案数 I / Find the Number of Ways to Place People I · Medium
 * 配套笔记  ../LT_3025_排序与分治_人员站位的方案数_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,3]]] → 0
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #835
 * https://leetcode.cn/problems/find-the-number-of-ways-to-place-people-i/
 * 排序 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3025.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20I/README.md
 */
public class LT3025FindTheNumberOfWaysToPlacePeopleI {
    public int numberOfPairs(int[][] points) {
        return new Method1.Solution().numberOfPairs(points);
    }

    /**
     * 解法 1 · 排序 + 枚举
     * $n ≤ 50$，枚举左上角与右下角后检查矩形内是否有其它点，最坏 $O(n^3)$ 可过，但重复检查较多。 将点按 $x$ 升序、 $x$ 相同时按 $y$ 降序排列后，从左到右扫描时候选右下角的 $y$ 必须严格递增，否则会落入已形成的矩形内部。 为此对每个左上角维护已选用的最大 $y_2$，仅当 $maxY < y_2 ≤ y_1$ 时计一对并更新 $maxY$。 我们不妨考虑枚举矩形左上角的点 $(x_1, y_1)$，那么根据题目，右下角的点 $(x_2, y_2)$ 随着 $x$ 的增大，纵坐标 $y$ 也会要严格增大，才符合题意。 因此，我们对所有点按照 $x$ 坐标升序排序，如果 $x$ 坐标相同，按照 $y$ 坐标降序排序。 然后我们枚举左上角的点 $(x_1, y_1)$，并且维护一个最大的 $y_2$，记为 $maxY$，表示所有右下角的点的纵坐标的最大值。
     * 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3025.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfPairs(int[][] points) {
                // n \le 50，枚举左上角与右下角后检查矩形内是否有其它点，最坏 O(n^3) 可过，但重复检查较多。 将点按 x 升序、 x 相同时按 y 降序排列后，从左到右扫描时候选右下角的 y 必须严格递增，否则会落入已形成的矩形内部。 为此对每个左上角维护已选用的最大 y_2，仅当 maxY < y_2 \le y_1 时计一对并更新 maxY。
                Arrays.sort(points, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                int ans = 0;
                int n = points.length;
                final int inf = 1 << 30;
                for (int i = 0; i < n; ++i) {
                    int y1 = points[i][1];
                    // 1. 给 maxY 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                    int maxY = -inf;
                    for (int j = i + 1; j < n; ++j) {
                        // 2. 样例 1 中，观察本行执行后 y2 的变化（节选）  2 → 3 → 3。
                        int y2 = points[j][1];
                        if (maxY < y2 && y2 <= y1) {
                            maxY = y2;
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 时间 O(n^2)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3025.%20Find%20the%20Number%20of%20Ways%20to%20Place%20People%20I
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfPairs(int[][] points) {
            int ans = 0;

            Arrays.sort(points, Comparator.comparingInt((int[] point) -> point[0])
                                    .thenComparingInt((int[] point) -> - point[1]));

            for (int i = 0; i < points.length; ++i) {
              // 给 maxY 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
              int maxY = Integer.MIN_VALUE;
              for (int j = i + 1; j < points.length; ++j)
                if (points[i][1] >= points[j][1] && points[j][1] > maxY) {
                  ++ans;
                  maxY = points[j][1];
                }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3025, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3025,\"name\":\"numberOfPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,2],[3,3]]],\"expected\":0},{\"inputs\":[[[6,2],[4,4],[2,6]]],\"expected\":2},{\"inputs\":[[[3,1],[1,3],[1,1]]],\"expected\":2}]}";
}
