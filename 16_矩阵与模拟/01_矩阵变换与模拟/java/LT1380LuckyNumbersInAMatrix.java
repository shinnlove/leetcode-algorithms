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
 * LeetCode 1380 · 矩阵中的幸运数 / Lucky Numbers in a Matrix · Easy
 * 配套笔记  ../LT_1380_矩阵与模拟_矩阵中的幸运数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[3,7,8],[9,11,13],[15,16,17]]] → [15]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1648
 * https://leetcode.cn/problems/lucky-numbers-in-a-matrix/
 * 维护行最小值和列最大值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1380.Lucky%20Numbers%20in%20a%20Matrix/README.md
 */
public class LT1380LuckyNumbersInAMatrix {
    public List<Integer> luckyNumbers(int[][] matrix) {
        return new Method1.Solution().luckyNumbers(matrix);
    }

    /**
     * 解法 1 · 维护行最小值和列最大值
     * 幸运数是所在行之最小、所在列之最大。元素互异，故行最小集合与列最大集合的交集即为全部幸运数。先求出每行最小值、每列最大值，再取交。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1380.Lucky%20Numbers%20in%20a%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> luckyNumbers(int[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                int[] rows = new int[m];
                int[] cols = new int[n];
                Arrays.fill(rows, 1 << 30);
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        rows[i] = Math.min(rows[i], matrix[i][j]);
                        cols[j] = Math.max(cols[j], matrix[i][j]);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (rows[i] == cols[j]) {
                            ans.add(rows[i]);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(mn)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1380.%20Lucky%20Numbers%20in%20a%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public List<Integer> luckyNumbers(int[][] matrix) {
            for (int[] row : matrix) {
              final int minIndex = getMinIndex(row);
              if (row[minIndex] == maxNumOfColumn(matrix, minIndex))
                return List.of(row[minIndex]);
            }
            return new ArrayList<>();
          }

          private int getMinIndex(int[] row) {
            int minIndex = 0;
            for (int j = 0; j < row.length; ++j)
              if (row[j] < row[minIndex])
                minIndex = j;
            return minIndex;
          }

          private int maxNumOfColumn(int[][] matrix, int j) {
            int res = 0;
            for (int i = 0; i < matrix.length; ++i)
              // res 是滚动维护的历史最大值。新候选 matrix[i][j] 不能改进时保留原值。
              res = Math.max(res, matrix[i][j]);
            return res;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1380, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1380,\"name\":\"luckyNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,7,8],[9,11,13],[15,16,17]]],\"expected\":[15]},{\"inputs\":[[[1,10,4,2],[9,3,8,7],[15,16,17,12]]],\"expected\":[12]},{\"inputs\":[[[7,8],[1,2]]],\"expected\":[7]}]}";
}
