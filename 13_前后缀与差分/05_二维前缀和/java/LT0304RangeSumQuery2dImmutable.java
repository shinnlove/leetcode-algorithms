package com.shinnlove.springall.algorithm.leetcode.prefix_13.matrix;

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
 * LeetCode 304 · 二维区域和检索 - 矩阵不可变 / Range Sum Query 2D - Immutable · Medium
 * 配套笔记  ../LT_0304_前后缀与差分_二维区域和检索_-_矩阵不可变.md
 * 二维矩形和用容斥，边界多留一行一列。
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #440
 * https://leetcode.cn/problems/range-sum-query-2d-immutable/
 * 二维前缀和、One Dimensional 前缀和、Two Dimensional 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0304.Range%20Sum%20Query%202D%20-%20Immutable/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-2d-immutable.md
 */
public class LT0304RangeSumQuery2dImmutable {
    /**
     * 解法 1 · 二维前缀和
     * 矩阵只读，需多次求子矩形和。若每次对子矩形现场累加，询问次数一大则无法接受。 二维前缀和把矩形和化为四点容斥： $s[i+1][j+1]$ 表示左上角到 $(i,j)$ 的和，目标矩形等于右下前缀减去上方与左方、再加回重叠角。初始化 $O(mn)$ 后每次询问 $O(1)$。容斥顺序与代码中加减号一一对应。 我们用 $s[i + 1][j + 1]$ 表示第 $i$ 行第 $j$ 列左上部分所有元素之和，下标 $i$ 和 $j$ 均从 $0$ 开始。
     * 初始化的时间复杂度为 O(mn)，查询的时间复杂度为 O(1)。空间复杂度为 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0304.Range%20Sum%20Query%202D%20-%20Immutable/README.md
     */
    public static class Method1 {
        public static class NumMatrix {
            private int[][] s;

            public NumMatrix(int[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                s = new int[m + 1][n + 1];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        s[i + 1][j + 1] = s[i + 1][j] + s[i][j + 1] - s[i][j] + matrix[i][j];
                    }
                }
            }

            public int sumRegion(int row1, int col1, int row2, int col2) {
                // 矩阵只读，需多次求子矩形和。若每次对子矩形现场累加，询问次数一大则无法接受。 二维前缀和把矩形和化为四点容斥： s[i+1][j+1] 表示左上角到 (i,j) 的和，目标矩形等于右下前缀减去上方与左方、再加回重叠角。初始化 O(mn) 后每次询问 O(1)。容斥顺序与代码中加减号一一对应。
                return s[row2 + 1][col2 + 1] - s[row2 + 1][col1] - s[row1][col2 + 1] + s[row1][col1];
            }
        }
    }

    /**
     * 解法 2 · One Dimensional 前缀和
     * Instead of summing every cell for each query, we can precompute prefix sums for each row. Each `prefixSum[row][col]` stores the sum of all elements from `matrix[row][0]` to `matrix[row][col]`. This way, finding the sum of any range within a single row takes constant time. For a rectangular region spanning multiple rows, we sum each row's contribution using its prefix sum.
     * 时间: O(m) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-2d-immutable.md
     */
    public static class Method2 {
        public static class NumMatrix {

            private int[][] prefixSum;

            public NumMatrix(int[][] matrix) {
                int rows = matrix.length, cols = matrix[0].length;
                prefixSum = new int[rows][cols];

                for (int row = 0; row < rows; row++) {
                    prefixSum[row][0] = matrix[row][0];
                    for (int col = 1; col < cols; col++) {
                        prefixSum[row][col] = prefixSum[row][col - 1] + matrix[row][col];
                    }
                }
            }

            public int sumRegion(int row1, int col1, int row2, int col2) {
                int res = 0;
                for (int row = row1; row <= row2; row++) {
                    if (col1 > 0) {
                        // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  3 → 5 → 8 → 9。
                        res += prefixSum[row][col2] - prefixSum[row][col1 - 1];
                    } else {
                        // 2. 本轮对 res 的贡献是 prefixSum[row][col2]。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += prefixSum[row][col2];
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · Two Dimensional 前缀和
     * We can extend prefix sums to two dimensions. The idea is to precompute `sumMat[r][c]` as the sum of all elements in the rectangle from `(0, 0)` to `(r - 1, c - 1)`. To find the sum of any rectangular region, we use the inclusion-exclusion principle: take the sum up to the bottom-right corner, subtract the regions above and to the left, then add back the top-left corner (which was subtracted twice).
     * 时间: O(1) for each query. 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-2d-immutable.md
     */
    public static class Method3 {
        public static class NumMatrix {

            private int[][] sumMat;

            public NumMatrix(int[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                sumMat = new int[ROWS + 1][COLS + 1];

                for (int r = 0; r < ROWS; r++) {
                    int prefix = 0;
                    for (int c = 0; c < COLS; c++) {
                        // 样例 1 中，观察本行执行后 prefix 的变化（节选）  3 → 3 → 4 → 8。
                        prefix += matrix[r][c];
                        int above = sumMat[r][c + 1];
                        sumMat[r + 1][c + 1] = prefix + above;
                    }
                }
            }

            public int sumRegion(int row1, int col1, int row2, int col2) {
                row1++; col1++; row2++; col2++;
                int bottomRight = sumMat[row2][col2];
                int above = sumMat[row1 - 1][col2];
                int left = sumMat[row2][col1 - 1];
                int topLeft = sumMat[row1 - 1][col1 - 1];
                return bottomRight - above - left + topLeft;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(304, new Class<?>[]{Method1.NumMatrix.class, Method2.NumMatrix.class, Method3.NumMatrix.class}, CASES);
    }

    private static final String CASES = "{\"id\":304,\"name\":\"NumMatrix\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"NumMatrix\",\"sumRegion\",\"sumRegion\",\"sumRegion\"],[[[[3,0,1,4,2],[5,6,3,2,1],[1,2,0,1,5],[4,1,0,1,7],[1,0,3,0,5]]],[2,1,4,3],[1,1,2,2],[1,2,2,4]]],\"expected\":[null,8,11,12]}]}";
}
