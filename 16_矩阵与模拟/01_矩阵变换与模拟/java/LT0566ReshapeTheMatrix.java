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
 * LeetCode 566 · 重塑矩阵 / Reshape the Matrix · Easy
 * 配套笔记  ../LT_0566_矩阵与模拟_重塑矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]],1,4] → [[1,2,3,4]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #596
 * https://leetcode.cn/problems/reshape-the-matrix/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0566.Reshape%20the%20Matrix/README.md
 */
public class LT0566ReshapeTheMatrix {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        return new Method1.Solution().matrixReshape(mat, r, c);
    }

    /**
     * 解法 1 · 模拟
     * 重塑只是按行优先把元素重新切成 $r × c$。元素总数对不上则无法重塑，返回原矩阵。 二维下标与一维序号一一对应：新位置 $i$ 来自原矩阵的 $i//n,\ i\% n$，写入 $i//c,\ i\% c$。一次线性搬运即可。 我们先获取原矩阵的行数和列数，分别记为 $m$ 和 $n$。如果 $m × n \neq r × c$，则无法重塑矩阵，直接返回原矩阵。 否则，我们创建一个新矩阵，新矩阵的行数为 $r$，列数为 $c$。我们从原矩阵的第一个元素开始，按照行优先的顺序遍历原矩阵的所有元素，将遍历到的元素按顺序放入新矩阵中。 遍历完原矩阵的所有元素后，我们即可得到答案。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是原矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0566.Reshape%20the%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] matrixReshape(int[][] mat, int r, int c) {
                int m = mat.length, n = mat[0].length;
                if (m * n != r * c) {
                    return mat;
                }
                int[][] ans = new int[r][c];
                for (int i = 0; i < m * n; ++i) {
                    ans[i / c][i % c] = mat[i / n][i % n];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(566, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":566,\"name\":\"matrixReshape\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,4]],1,4],\"expected\":[[1,2,3,4]]},{\"inputs\":[[[1,2],[3,4]],2,4],\"expected\":[[1,2],[3,4]]}]}";
}
