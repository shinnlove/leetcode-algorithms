package com.shinnlove.springall.algorithm.leetcode.math_20.geometry;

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
 * LeetCode 3027 · 人员站位的方案数 II / Find the Number of Ways to Place People II · Hard
 * 配套笔记  ../LT_3027_数学与数论_人员站位的方案数_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,3]]] → 0
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1665
 * https://leetcode.cn/problems/find-the-number-of-ways-to-place-people-ii/
 * 排序 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3027.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20II/README.md
 */
public class LT3027FindTheNumberOfWaysToPlacePeopleIi {
    public int numberOfPairs(int[][] points) {
        return new Method1.Solution().numberOfPairs(points);
    }

    /**
     * 解法 1 · 排序 + 枚举
     * 题意与 I 相同，但 $n ≤ 1000$，原先若采用 $O(n^3)$ 检查矩形内部则会超时。 I 中「排序后 $y$ 严格递增」的观察与 $n$ 无关，枚举点对已是 $O(n^2)$，恰好落在本约束可接受的范围内。 因此沿用同一排序与 $maxY$ 扫描，无需再检查矩形内部的其它点。
     * 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3027.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfPairs(int[][] points) {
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
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3027.%20Find%20the%20Number%20of%20Ways%20to%20Place%20People%20II
     */
    public static class Method2 {
        public static class Solution {
          // Same as 3025. Find the Number of Ways to Place People I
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
        ExampleRunner.run(3027, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3027,\"name\":\"numberOfPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,2],[3,3]]],\"expected\":0},{\"inputs\":[[[6,2],[4,4],[2,6]]],\"expected\":2},{\"inputs\":[[[3,1],[1,3],[1,1]]],\"expected\":2}]}";
}
