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
 * LeetCode 498 · 对角线遍历 / Diagonal Traverse · Medium
 * 配套笔记  ../LT_0498_矩阵与模拟_对角线遍历.md
 * 按行列和的奇偶决定每条对角线的方向。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [1,2,4,7,5,3,6,8,9]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #400
 * https://leetcode.cn/problems/diagonal-traverse/
 * 定点遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0498.Diagonal%20Traverse/README.md
 */
public class LT0498DiagonalTraverse {
    public int[] findDiagonalOrder(int[][] mat) {
        return new Method1.Solution().findDiagonalOrder(mat);
    }

    /**
     * 解法 1 · 定点遍历
     * 按对角线来回遍历矩阵。模拟方向并处理撞边，边界分支较多。对角线条数为 $m+n-1$，每条的起点可以闭式给出。 第 $k$ 条从右上往左下收进临时数组，起点为 $k<n$ 时 $(0,k)$，否则 $(k-n+1,n-1)$。 $k$ 为偶数再反转，以符合题目的往返方向。 先统一往左下走，再用奇偶决定是否翻转，省去在边界上切换方向向量。 对于每一轮 $k$，我们固定从右上方开始往左下方遍历，得到 $t$。如果 $k$ 为偶数，再将 $t$ 逆序。然后将 $t$ 添加到结果数组 $ans$ 中。 问题的关键在于确定轮数以及每一轮的起始坐标点 $(i, j)$。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0498.Diagonal%20Traverse/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findDiagonalOrder(int[][] mat) {
                // 按对角线来回遍历矩阵。模拟方向并处理撞边，边界分支较多。对角线条数为 m+n-1，每条的起点可以闭式给出。 第 k 条从右上往左下收进临时数组，起点为 k<n 时 (0,k)，否则 (k-n+1,n-1)。 k 为偶数再反转，以符合题目的往返方向。 先统一往左下走，再用奇偶决定是否翻转，省去在边界上切换方向向量。
                int m = mat.length, n = mat[0].length;
                int[] ans = new int[m * n];
                int idx = 0;
                List<Integer> t = new ArrayList<>();
                for (int k = 0; k < m + n - 1; ++k) {
                    int i = k < n ? 0 : k - n + 1;
                    int j = k < n ? k : n - 1;
                    while (i < m && j >= 0) {
                        t.add(mat[i][j]);
                        ++i;
                        --j;
                    }
                    if (k % 2 == 0) {
                        Collections.reverse(t);
                    }
                    for (int v : t) {
                        ans[idx++] = v;
                    }
                    t.clear();
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(498, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":498,\"name\":\"findDiagonalOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":[1,2,4,7,5,3,6,8,9]},{\"inputs\":[[[1,2],[3,4]]],\"expected\":[1,2,3,4]}]}";
}
