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
 * LeetCode 73 · 矩阵置零 / Set Matrix Zeroes · Medium
 * 配套笔记  ../LT_0073_矩阵与模拟_矩阵置零.md
 * 第一行第一列复用为标记，原始是否含零要单独保存。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,0,1],[1,1,1]]] → [[1,0,1],[0,0,0],[1,0,1]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #57
 * https://leetcode.cn/problems/set-matrix-zeroes/
 * 数组标记、原地标记、Iteration (空间压缩)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0073.Set%20Matrix%20Zeroes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/set-zeroes-in-matrix.md
 */
public class LT0073SetMatrixZeroes {
    public void setZeroes(int[][] matrix) {
        new Method1.Solution().setZeroes(matrix);
    }

    public void setZeroesV2(int[][] matrix) {
        new Method2.Solution().setZeroes(matrix);
    }

    public void setZeroesV3(int[][] matrix) {
        new Method3.Solution().setZeroes(matrix);
    }

    /**
     * 解法 1 · 数组标记
     * 若遇到 $0$ 立刻把该行该列清零，尚未扫描到的原有 $0$ 会被覆盖，后续无法区分哪些零是原始的。另开一份 $O(mn)$ 矩阵再写回可以避免混淆，但进阶已经否定这笔空间。 $m, n ≤ 200$，两遍扫描在时间上可行。 因此先记录「哪些行、哪些列应当置零」，再统一修改。长度为 $m$ 的行标记与长度为 $n$ 的列标记已经足够：第一遍遇零只打标，第二遍按标记置零。额外空间从 $O(mn)$ 降到 $O(m+n)$，尚未达到进阶要求的常数空间。 设矩阵的行数和列数分别为 $m$ 和 $n$。我们用长度为 $m$ 的数组 $row$ 和长度为 $n$ 的数组 $col$ 记录哪些行、列需要被置零。 先遍历矩阵，遇到零元素就把对应行、列标记为 $true$。即若 $matrix[i][j] = 0$，则 $row[i] = col[j] = true$。 再遍历一遍矩阵，根据 $row$ 和 $col$ 的标记更新元素。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0073.Set%20Matrix%20Zeroes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void setZeroes(int[][] matrix) {
                // 若遇到 0 立刻把该行该列清零，尚未扫描到的原有 0 会被覆盖，后续无法区分哪些零是原始的。另开一份 O(mn) 矩阵再写回可以避免混淆，但进阶已经否定这笔空间。 m, n \le 200，两遍扫描在时间上可行。 因此先记录「哪些行、哪些列应当置零」，再统一修改。长度为 m 的行标记与长度为 n 的列标记已经足够：第一遍遇零只打标，第二遍按标记置零。额外空间从 O(mn) 降到 O(m+n)，尚未达到进阶要求的常数空间。
                int m = matrix.length, n = matrix[0].length;
                boolean[] row = new boolean[m];
                boolean[] col = new boolean[n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (matrix[i][j] == 0) {
                            row[i] = col[j] = true;
                        }
                    }
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (row[i] || col[j]) {
                            matrix[i][j] = 0;
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 原地标记
     * 方法一仍需 $O(m+n)$ 的标记数组，而进阶要求 $O(1)$ 额外空间。 矩阵的第一行与第一列本身可以充当行、列标记。由于这两条带同时保存原有数据，必须先用 $i0$、 $j0$ 记下它们自身是否含零，再处理内部，最后才根据 $i0$、 $j0$ 清零第一行与第一列，以免标记被提前覆盖。 方法一中使用了额外的数组标记待清零的行和列，实际上我们也可以直接用矩阵的第一行和第一列来标记，不需要开辟额外的数组空间。 由于第一行、第一列用来做标记，它们的值可能会因为标记而发生改变，因此，我们需要额外的变量 $i0$, $j0$ 来标记第一行、第一列是否需要被清零。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0073.Set%20Matrix%20Zeroes/README.md
     */
    public static class Method2 {
        public static class Solution {
            public void setZeroes(int[][] matrix) {
                // 方法一仍需 O(m+n) 的标记数组，而进阶要求 O(1) 额外空间。 矩阵的第一行与第一列本身可以充当行、列标记。由于这两条带同时保存原有数据，必须先用 i0、 j0 记下它们自身是否含零，再处理内部，最后才根据 i0、 j0 清零第一行与第一列，以免标记被提前覆盖。
                int m = matrix.length, n = matrix[0].length;
                boolean i0 = false, j0 = false;
                for (int j = 0; j < n; ++j) {
                    if (matrix[0][j] == 0) {
                        i0 = true;
                        break;
                    }
                }
                for (int i = 0; i < m; ++i) {
                    if (matrix[i][0] == 0) {
                        j0 = true;
                        break;
                    }
                }
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; ++j) {
                        if (matrix[i][j] == 0) {
                            matrix[i][0] = 0;
                            matrix[0][j] = 0;
                        }
                    }
                }
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; ++j) {
                        if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                            matrix[i][j] = 0;
                        }
                    }
                }
                if (i0) {
                    for (int j = 0; j < n; ++j) {
                        matrix[0][j] = 0;
                    }
                }
                if (j0) {
                    for (int i = 0; i < m; ++i) {
                        matrix[i][0] = 0;
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 迭代推进 (空间压缩)
     * We need to set an entire row and column to `0` if any cell in that row or column is `0`. The common two-array solution uses extra space to remember which rows/columns should be zeroed. To optimize space, we can reuse the matrix itself as the "marker storage": - Use the first row to mark which columns should become zero - Use the first column to mark which rows should become zero One complication:
     * 时间: O(m * n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/set-zeroes-in-matrix.md
     */
    public static class Method3 {
        public static class Solution {
            public void setZeroes(int[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                boolean rowZero = false;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (matrix[r][c] == 0) {
                            matrix[0][c] = 0;
                            // 边界自测  令 r 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                            if (r > 0) {
                                matrix[r][0] = 0;
                            } else {
                                rowZero = true;
                            }
                        }
                    }
                }

                for (int r = 1; r < ROWS; r++) {
                    for (int c = 1; c < COLS; c++) {
                        if (matrix[0][c] == 0 || matrix[r][0] == 0) {
                            matrix[r][c] = 0;
                        }
                    }
                }

                if (matrix[0][0] == 0) {
                    for (int r = 0; r < ROWS; r++) {
                        matrix[r][0] = 0;
                    }
                }

                if (rowZero) {
                    for (int c = 0; c < COLS; c++) {
                        matrix[0][c] = 0;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(73, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":73,\"name\":\"setZeroes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1],[1,0,1],[1,1,1]]],\"expected\":[[1,0,1],[0,0,0],[1,0,1]]},{\"inputs\":[[[0,1,2,0],[3,4,5,2],[1,3,1,5]]],\"expected\":[[0,0,0,0],[0,4,5,0],[0,3,1,0]]}]}";
}
