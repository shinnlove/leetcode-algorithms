package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 48 · 旋转图像 / Rotate Image · Medium
 * 配套笔记  ../LT_0048_矩阵与模拟_旋转图像.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [[7,4,1],[8,5,2],[9,6,3]]
 * 自测  旧坐标 (i,j) 应去往 (j,n−1−i)。先追踪四个角，可排除把顺时针写成逆时针的错误。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #30
 * https://leetcode.cn/problems/rotate-image/
 * 原地翻转、同心层内四点轮换、复制快照后按坐标旋转回写
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0048.Rotate%20Image/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/48.%20Rotate%20Image
 * 本版依据题面独立实现
 */
public class LT0048RotateImage {
    public void rotate(int[][] matrix) {
        new Method1.Solution().rotate(matrix);
    }

    public void rotateV2(int[][] matrix) {
        new Method2.Solution().rotate(matrix);
    }

    public void rotateV3(int[][] matrix) {
        new Method3.Solution().rotate(matrix);
    }

    /**
     * 解法 1 · 原地翻转
     * 顺时针旋转 $90^\circ$ 的映射是 $matrix[i][j] \to matrix[j][n-1-i]$。若新开矩阵按此赋值，时间和空间都是 $O(n^2)$。 $n ≤ 20$ 时额外空间足够，但题目要求原地修改。 该映射可拆成两个可原地完成的操作：先上下翻转，再沿主对角线翻转（转置）。 $(i, j)$ 先到 $(n-1-i, j)$，再转到 $(j, n-1-i)$，恰好是目标位置。两次交换即可，额外空间 $O(1)$。 根据题目要求，我们实际上需要将 $matrix[i][j]$ 旋转至 $matrix[j][n - i - 1]$。 我们可以先对矩阵进行上下翻转，即 $matrix[i][j]$ 和 $matrix[n - i - 1][j]$ 进行交换，然后再对矩阵进行主对角线翻转，即 $matrix[i][j]$ 和 $matrix[j][i]$ 进行交换。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0048.Rotate%20Image/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void rotate(int[][] matrix) {
                // 顺时针旋转 90^\circ 的映射是 matrix[i][j] \to matrix[j][n-1-i]。若新开矩阵按此赋值，时间和空间都是 O(n^2)。 n \le 20 时额外空间足够，但题目要求原地修改。 该映射可拆成两个可原地完成的操作：先上下翻转，再沿主对角线翻转（转置）。 (i, j) 先到 (n-1-i, j)，再转到 (j, n-1-i)，恰好是目标位置。两次交换即可，额外空间 O(1)。
                int n = matrix.length;
                for (int i = 0; i < n >> 1; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int t = matrix[i][j];
                        matrix[i][j] = matrix[n - i - 1][j];
                        matrix[n - i - 1][j] = t;
                    }
                }
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        int t = matrix[i][j];
                        matrix[i][j] = matrix[j][i];
                        matrix[j][i] = t;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 同心层内四点轮换
     * 一层一层缩小正方形，对该层每个偏移同时考虑上、左、下、右四个位置。先暂存顶边元素，再依次补位，最后写到右边。
     * 时间 O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/48.%20Rotate%20Image
     */
    public static class Method2 {
        public static class Solution {
          public void rotate(int[][] matrix) {
            for (int mn = 0; mn < matrix.length / 2; ++mn) {
              final int mx = matrix.length - mn - 1;
              for (int i = mn; i < mx; ++i) {
                final int offset = i - mn;
                final int top = matrix[mn][i];
                matrix[mn][i] = matrix[mx - offset][mn];
                matrix[mx - offset][mn] = matrix[mx][mx - offset];
                matrix[mx][mx - offset] = matrix[i][mx];
                matrix[i][mx] = top;
              }
            }
          }
        }
    }

    /**
     * 解法 3 · 复制快照后按坐标旋转回写
     * 原坐标 (r,c) 顺时针旋转后位于 (c,n−1−r)。读取旧矩阵，写入原对象；额外空间避免覆盖仍需读取的位置。
     * 时间 O(n²)，辅助 O(n²)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public void rotate(int[][] matrix) {
                int n=matrix.length;int[][] old=new int[n][];
                for(int r=0;r<n;r++)old[r]=matrix[r].clone();
                for(int r=0;r<n;r++)for(int c=0;c<n;c++)matrix[c][n-1-r]=old[r][c];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(48, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":48,\"name\":\"rotate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":[[7,4,1],[8,5,2],[9,6,3]]},{\"inputs\":[[[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]],\"expected\":[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]}]}";
}
