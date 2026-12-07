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
 * LeetCode 296 · 最佳的碰头地点 / Best Meeting Point · Hard
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1051
 * https://leetcode.cn/problems/best-meeting-point/
 * 排序 + 中位数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0296.Best%20Meeting%20Point/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/296.%20Best%20Meeting%20Point
 */
public class LT0296BestMeetingPoint {
    public int minTotalDistance(int[][] grid) {
        return new Method1.Solution().minTotalDistance(grid);
    }

    public int minTotalDistanceV2(int[][] grid) {
        return new Method2.Solution().minTotalDistance(grid);
    }

    /**
     * 解法 1 · 排序 + 中位数
     * 曼哈顿距离可拆成横坐标差之和与纵坐标差之和。一维上到各点距离之和在中位数处最小。 收集所有 $1$ 的行号（已有序）与列号（再排序），取中位数为碰头点，再累加绝对差。 对于每一行，我们可以将所有的 $1$ 的下标排序，然后取中位数 $i$ 作为碰头地点的横坐标。 对于每一列，我们可以将所有的 $1$ 的下标排序，然后取中位数 $i$ 作为碰头地点的纵坐标。 最后，我们计算所有 $1$ 到碰头地点 $(i, j)$ 的曼哈顿距离之和即可。 相似题目： - 462. 最少移动次数使数组元素相等 II - 2448. 使数组相等的最小开销
     * 时间复杂度 O(mn log(mn))。最多有 m× n 个 1，排序的时间复杂度为 log(m× n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0296.Best%20Meeting%20Point/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minTotalDistance(int[][] grid) {
                // 曼哈顿距离可拆成横坐标差之和与纵坐标差之和。一维上到各点距离之和在中位数处最小。 收集所有 1 的行号（已有序）与列号（再排序），取中位数为碰头点，再累加绝对差。
                int m = grid.length, n = grid[0].length;
                List<Integer> rows = new ArrayList<>();
                List<Integer> cols = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            rows.add(i);
                            cols.add(j);
                        }
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(cols);
                int i = rows.get(rows.size() >> 1);
                int j = cols.get(cols.size() >> 1);
                return f(rows, i) + f(cols, j);
            }

            private int f(List<Integer> arr, int x) {
                int s = 0;
                for (int v : arr) {
                    s += Math.abs(v - x);
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return sum` 给出了这一版最终取值的位置。
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/296.%20Best%20Meeting%20Point
     */
    public static class Method2 {
        public static class Solution {
          public int minTotalDistance(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            List<Integer> I = new ArrayList<>(); // i indices s.t. grid[i][j] == 1
            List<Integer> J = new ArrayList<>(); // j indices s.t. grid[i][j] == 1

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                if (grid[i][j] == 1)
                  I.add(i);

            for (int j = 0; j < n; ++j)
              for (int i = 0; i < m; ++i)
                if (grid[i][j] == 1)
                  J.add(j);

            // sum(i - median(I)) + sum(j - median(J))
            return minTotalDistance(I) + minTotalDistance(J);
          }

          private int minTotalDistance(List<Integer> grid) {
            int sum = 0;
            int i = 0;
            int j = grid.size() - 1;
            while (i < j)
              sum += grid.get(j--) - grid.get(i++);
            return sum;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(296, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":296,\"name\":\"minTotalDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,0,0,1],[0,0,0,0,0],[0,0,1,0,0]]],\"expected\":6},{\"inputs\":[[[1,1]]],\"expected\":1}]}";
}
