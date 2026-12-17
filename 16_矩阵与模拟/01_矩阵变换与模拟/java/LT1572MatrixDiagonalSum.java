package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 1572 · 矩阵对角线元素的和 / Matrix Diagonal Sum · Easy
 * 配套笔记  ../LT_1572_矩阵与模拟_矩阵对角线元素的和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → 25
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #798
 * https://leetcode.cn/problems/matrix-diagonal-sum/
 * 逐行遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1572.Matrix%20Diagonal%20Sum/README.md
 */
public class LT1572MatrixDiagonalSum {
    public int diagonalSum(int[][] mat) {
        return new Method1.Solution().diagonalSum(mat);
    }

    /**
     * 解法 1 · 逐行遍历
     * 求方阵主副对角线之和，中心在奇数阶时会被加两次。 $n$ 不大，按行各取两个对角元即可，注意中心只加一次。 第 $i$ 行主对角为 $row[i]$，副对角为 $row[n-i-1]$。当 $j=i$ 时只累加一个；否则两个都加。一遍行扫描完成。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是矩阵的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1572.Matrix%20Diagonal%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int diagonalSum(int[][] mat) {
                int ans = 0;
                int n = mat.length;
                for (int i = 0; i < n; ++i) {
                    int j = n - i - 1;
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  4 → 9 → 25。
                    ans += mat[i][i] + (i == j ? 0 : mat[i][j]);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 读取 n 个主/副对角位置，直接扫描 O(n)；遍历整张矩阵的实现 O(n²)。辅助 O(1)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1572.java
     */
    public static class Method2 {
        public static class Solution {
        public int diagonalSum(int[][] mat) {
            int m = mat.length;
            Set<Integer> added = new HashSet<>();
            int sum = 0;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < m; j++) {
                    if (i == j) {
                        added.add(i * m + j);
                        // 1. 本轮对 sum 的贡献是 mat[i][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += mat[i][j];
                    }
                }
            }
            for (int i = 0; i < m; i++) {
                for (int j = m - 1; j >= 0; j--) {
                    if (i + j == m - 1 && added.add(i * m + j)) {
                        // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  18 → 25。
                        sum += mat[i][j];
                    }
                }
            }
            return sum;
        }

        }
    }


    /**
     * 解法 3 · 双指针
     * The matrix has two diagonals: the primary diagonal (top-left to bottom-right) and the secondary diagonal (top-right to bottom-left). We can collect elements from both diagonals by reversing each row after processing the primary diagonal, then processing it again. The center element appears on both diagonals for odd-sized matrices, so we subtract it once to avoid double-counting.
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matrix-diagonal-sum.md
     */
    public static class Method3 {
        public static class Solution {
            public int diagonalSum(int[][] mat) {
                int n = mat.length;
                return helper(mat) + helper(mat) - (n % 2 == 1 ? mat[n / 2][n / 2] : 0);
            }

            int helper(int[][] matrix) {
                int res = 0, n = matrix.length;
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        if (i == j) {
                            // 1. 本轮对 res 的贡献是 matrix[i][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                            res += matrix[i][j];
                        }
                    }
                    reverse(matrix[i]);
                }
                return res;
            }

            void reverse(int[] row) {
                // 2. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int left = 0, right = row.length - 1;
                while (left < right) {
                    int temp = row[left];
                    row[left++] = row[right];
                    row[right--] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1572, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1572,\"name\":\"diagonalSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":25},{\"inputs\":[[[1,1,1,1],[1,1,1,1],[1,1,1,1],[1,1,1,1]]],\"expected\":8},{\"inputs\":[[[5]]],\"expected\":5}]}";
}
