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
 * LeetCode 2022 · 将一维数组转变成二维数组 / Convert 1D Array Into 2D Array · Easy
 * 配套笔记  ../LT_2022_矩阵与模拟_将一维数组转变成二维数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],2,2] → [[1,2],[3,4]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1762
 * https://leetcode.cn/problems/convert-1d-array-into-2d-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2022.Convert%201D%20Array%20Into%202D%20Array/README.md
 */
public class LT2022Convert1dArrayInto2dArray {
    public int[][] construct2DArray(int[] original, int m, int n) {
        return new Method1.Solution().construct2DArray(original, m, n);
    }

    /**
     * 解法 1 · 模拟
     * 能否整形仅取决于 $m n$ 是否等于原长度。长度至多 $5 × 10^4$，按行切分即可。 不满足则返回空数组；否则步长 $n$ 切片得到各行。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为二维数组的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2022.Convert%201D%20Array%20Into%202D%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] construct2DArray(int[] original, int m, int n) {
                if (m * n != original.length) {
                    return new int[0][0];
                }
                int[][] ans = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        ans[i][j] = original[i * n + j];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2022, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2022,\"name\":\"construct2DArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],2,2],\"expected\":[[1,2],[3,4]]},{\"inputs\":[[1,2,3],1,3],\"expected\":[[1,2,3]]},{\"inputs\":[[1,2],1,1],\"expected\":[]},{\"inputs\":[[3],1,2],\"expected\":[]}]}";
}
