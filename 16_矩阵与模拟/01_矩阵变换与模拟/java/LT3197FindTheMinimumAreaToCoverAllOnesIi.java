package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 3197 · 包含所有 1 的最小矩形面积 II / Find the Minimum Area to Cover All Ones II · Hard
 * 配套笔记  ../LT_3197_矩阵与模拟_包含所有_1_的最小矩形面积_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[1,1,1]]] → 5
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1730
 * https://leetcode.cn/problems/find-the-minimum-area-to-cover-all-ones-ii/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3197.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20II/README.md
 */
public class LT3197FindTheMinimumAreaToCoverAllOnesIi {
    public int minimumSum(int[][] grid) {
        return new Method1.Solution().minimumSum(grid);
    }

    /**
     * 解法 1 · 枚举
     * 三个边平行矩形盖住全部 $1$，矩形不可重叠地分割平面。枚举三个矩形的位置高达坐标四次方以上。 三个矩形对网格的剖分只有六种拓扑：两刀全横、两刀全竖，以及一横一竖的四种「先切再切一半」。 函数 $f$ 计算一块子矩形内 $1$ 的外接面积。枚举分割线，把三块面积相加取最小。网格不大，四重循环可过。
     * 时间复杂度 O(m^2n^2)，空间复杂度 O(1)。其中 m 和 n 分别是矩形的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3197.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int inf = 1 << 30;
            private int[][] grid;

            public int minimumSum(int[][] grid) {
                this.grid = grid;
                int m = grid.length;
                int n = grid[0].length;
                int ans = m * n;

                for (int i1 = 0; i1 < m - 1; i1++) {
                    for (int i2 = i1 + 1; i2 < m - 1; i2++) {
                        ans = Math.min(
                            ans, f(0, 0, i1, n - 1) + f(i1 + 1, 0, i2, n - 1) + f(i2 + 1, 0, m - 1, n - 1));
                    }
                }

                for (int j1 = 0; j1 < n - 1; j1++) {
                    for (int j2 = j1 + 1; j2 < n - 1; j2++) {
                        ans = Math.min(
                            ans, f(0, 0, m - 1, j1) + f(0, j1 + 1, m - 1, j2) + f(0, j2 + 1, m - 1, n - 1));
                    }
                }

                for (int i = 0; i < m - 1; i++) {
                    for (int j = 0; j < n - 1; j++) {
                        ans = Math.min(
                            ans, f(0, 0, i, j) + f(0, j + 1, i, n - 1) + f(i + 1, 0, m - 1, n - 1));
                        ans = Math.min(
                            ans, f(0, 0, i, n - 1) + f(i + 1, 0, m - 1, j) + f(i + 1, j + 1, m - 1, n - 1));

                        ans = Math.min(
                            ans, f(0, 0, i, j) + f(i + 1, 0, m - 1, j) + f(0, j + 1, m - 1, n - 1));
                        ans = Math.min(
                            ans, f(0, 0, m - 1, j) + f(0, j + 1, i, n - 1) + f(i + 1, j + 1, m - 1, n - 1));
                    }
                }
                return ans;
            }

            private int f(int i1, int j1, int i2, int j2) {
                int x1 = inf, y1 = inf;
                int x2 = -inf, y2 = -inf;
                for (int i = i1; i <= i2; i++) {
                    for (int j = j1; j <= j2; j++) {
                        if (grid[i][j] == 1) {
                            // 1. x1 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
                            x1 = Math.min(x1, i);
                            y1 = Math.min(y1, j);
                            // 2. x2 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
                            x2 = Math.max(x2, i);
                            y2 = Math.max(y2, j);
                        }
                    }
                }
                return (x2 - x1 + 1) * (y2 - y1 + 1);
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(mn)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3197.%20Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20II
     */
    public static class Method2 {
        public static class Solution {
          public int minimumSum(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            int ans = m * n;

            for (int i = 0; i < m; ++i) {
              final int top = minimumArea(grid, 0, i, 0, n - 1);
              for (int j = 0; j < n; ++j)
                ans = Math.min(ans, top + /*left*/ minimumArea(grid, i + 1, m - 1, 0, j) +
                                        /*right*/ minimumArea(grid, i + 1, m - 1, j + 1, n - 1));
            }

            for (int i = 0; i < m; ++i) {
              final int bottom = minimumArea(grid, i, m - 1, 0, n - 1);
              for (int j = 0; j < n; ++j)
                ans = Math.min(ans, bottom + /*left*/ minimumArea(grid, 0, i - 1, 0, j) +
                                        /*right*/ minimumArea(grid, 0, i - 1, j + 1, n - 1));
            }

            for (int j = 0; j < n; ++j) {
              final int left = minimumArea(grid, 0, m - 1, 0, j);
              for (int i = 0; i < m; ++i)
                ans = Math.min(ans, left + /*top*/ minimumArea(grid, 0, i, j + 1, n - 1) +
                                        /*bottom*/ minimumArea(grid, i + 1, m - 1, j + 1, n - 1));
            }

            for (int j = 0; j < n; ++j) {
              final int right = minimumArea(grid, 0, m - 1, j, n - 1);
              for (int i = 0; i < m; ++i)
                ans = Math.min(ans, right + /*top*/ minimumArea(grid, 0, i, 0, j - 1) +
                                        /*bottom*/ minimumArea(grid, i + 1, m - 1, 0, j - 1));
            }

            for (int i1 = 0; i1 < m; ++i1)
              for (int i2 = i1 + 1; i2 < m; ++i2)
                ans = Math.min(ans, /*top*/ minimumArea(grid, 0, i1, 0, n - 1) +
                                        /*middle*/ minimumArea(grid, i1 + 1, i2, 0, n - 1) +
                                        /*bottom*/ minimumArea(grid, i2 + 1, m - 1, 0, n - 1));

            for (int j1 = 0; j1 < n; ++j1)
              for (int j2 = j1 + 1; j2 < n; ++j2)
                ans = Math.min(ans, /*left*/ minimumArea(grid, 0, m - 1, 0, j1) +
                                        /*middle*/ minimumArea(grid, 0, m - 1, j1 + 1, j2) +
                                        /*right*/ minimumArea(grid, 0, m - 1, j2 + 1, n - 1));

            return ans;
          }

          private int minimumArea(int[][] grid, int si, int ei, int sj, int ej) {
            // 1. 给 x1 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int x1 = Integer.MAX_VALUE;
            int y1 = Integer.MAX_VALUE;
            int x2 = 0;
            int y2 = 0;
            for (int i = si; i <= ei; ++i)
              for (int j = sj; j <= ej; ++j)
                if (grid[i][j] == 1) {
                  // 2. x1 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
                  x1 = Math.min(x1, i);
                  y1 = Math.min(y1, j);
                  // 3. x2 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
                  x2 = Math.max(x2, i);
                  y2 = Math.max(y2, j);
                }
            return x1 == Integer.MAX_VALUE ? 0 : (x2 - x1 + 1) * (y2 - y1 + 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3197, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3197,\"name\":\"minimumSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,1],[1,1,1]]],\"expected\":5},{\"inputs\":[[[1,0,1,0],[0,1,0,1]]],\"expected\":5}]}";
}
