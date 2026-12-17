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
 * LeetCode 766 · 托普利茨矩阵 / Toeplitz Matrix · Easy
 * 配套笔记  ../LT_0766_矩阵与模拟_托普利茨矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3,4],[5,1,2,3],[9,5,1,2]]] → true
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #623
 * https://leetcode.cn/problems/toeplitz-matrix/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0766.Toeplitz%20Matrix/README.md
 */
public class LT0766ToeplitzMatrix {
    public boolean isToeplitzMatrix(int[][] matrix) {
        return new Method1.Solution().isToeplitzMatrix(matrix);
    }

    /**
     * 解法 1 · 一次遍历
     * 托普利茨矩阵要求每条对角线元素相同，即每个格子等于左上角。行列至多 $20$，逐格比较即可。 从 $(1,1)$ 扫到右下，任一处与 $(i-1,j-1)$ 不同则否。首行首列没有左上，不必检查。 根据题目描述，托普利茨矩阵的特点是：矩阵中每个元素都与其左上角的元素相等。因此，我们只需要遍历矩阵中的每个元素，检查它是否与左上角的元素相等即可。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0766.Toeplitz%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isToeplitzMatrix(int[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; ++j) {
                        if (matrix[i][j] != matrix[i - 1][j - 1]) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(766, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":766,\"name\":\"isToeplitzMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3,4],[5,1,2,3],[9,5,1,2]]],\"expected\":true},{\"inputs\":[[[1,2],[2,2]]],\"expected\":false}]}";
}
