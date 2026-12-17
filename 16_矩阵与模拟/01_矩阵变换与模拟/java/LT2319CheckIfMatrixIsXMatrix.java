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
 * LeetCode 2319 · 判断矩阵是否是一个 X 矩阵 / Check if Matrix Is X-Matrix · Easy
 * 配套笔记  ../LT_2319_矩阵与模拟_判断矩阵是否是一个_X_矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,0,0,1],[0,3,1,0],[0,5,2,0],[4,0,0,2]]] → true
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1754
 * https://leetcode.cn/problems/check-if-matrix-is-x-matrix/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2319.Check%20if%20Matrix%20Is%20X-Matrix/README.md
 */
public class LT2319CheckIfMatrixIsXMatrix {
    public boolean checkXMatrix(int[][] grid) {
        return new Method1.Solution().checkXMatrix(grid);
    }

    /**
     * 解法 1 · 模拟
     * $X$ 矩阵要求两条对角线上非零、其余位置为零。 $n ≤ 100$，扫描每个格子即可判定。 下标满足 $i=j$ 或 $i+j=n-1$ 时拒绝 $0$，否则拒绝非零。中途失败立即返回，无需额外结构。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为矩阵的行数或列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2319.Check%20if%20Matrix%20Is%20X-Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkXMatrix(int[][] grid) {
                int n = grid.length;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i == j || i + j == n - 1) {
                            if (grid[i][j] == 0) {
                                return false;
                            }
                        } else if (grid[i][j] != 0) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2319, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2319,\"name\":\"checkXMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,0,0,1],[0,3,1,0],[0,5,2,0],[4,0,0,2]]],\"expected\":true},{\"inputs\":[[[5,7,0],[0,3,1],[0,5,0]]],\"expected\":false}]}";
}
