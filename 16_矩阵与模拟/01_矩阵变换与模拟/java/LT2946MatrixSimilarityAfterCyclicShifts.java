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
 * LeetCode 2946 · 循环移位后的矩阵相似检查 / Matrix Similarity After Cyclic Shifts · Easy
 * 配套笔记  ../LT_2946_矩阵与模拟_循环移位后的矩阵相似检查.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],4] → false
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1306
 * https://leetcode.cn/problems/matrix-similarity-after-cyclic-shifts/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2946.Matrix%20Similarity%20After%20Cyclic%20Shifts/README.md
 */
public class LT2946MatrixSimilarityAfterCyclicShifts {
    public boolean areSimilar(int[][] mat, int k) {
        return new Method1.Solution().areSimilar(mat, k);
    }

    /**
     * 解法 1 · 模拟
     * 奇数行右移 $k$、偶数行左移 $k$ 后须与原矩阵相同。 $k$ 可先对列数取模，但直接比较「移位后应对齐的格子」不必真的旋转。 对每个 $(i,j)$，奇数行看 $mat[i][(j+k)\bmod n]$，偶数行看 $mat[i][(j-k+n)\bmod n]$，有一处不等即否。矩阵不超过 $25 × 25$。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2946.Matrix%20Similarity%20After%20Cyclic%20Shifts/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean areSimilar(int[][] mat, int k) {
                int m = mat.length, n = mat[0].length;
                k %= n;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i % 2 == 1 && mat[i][j] != mat[i][(j + k) % n]) {
                            return false;
                        }
                        if (i % 2 == 0 && mat[i][j] != mat[i][(j - k + n) % n]) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2946, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2946,\"name\":\"areSimilar\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]],4],\"expected\":false},{\"inputs\":[[[1,2,1,2],[5,5,5,5],[6,3,6,3]],2],\"expected\":true},{\"inputs\":[[[2,2],[2,2]],3],\"expected\":true}]}";
}
