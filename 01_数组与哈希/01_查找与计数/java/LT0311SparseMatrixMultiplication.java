package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 311 · 稀疏矩阵的乘法 / Sparse Matrix Multiplication · Medium
 * 配套笔记  ../LT_0311_数组与哈希_稀疏矩阵的乘法.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,0],[-1,0,3]],[[7,0,0],[0,0,0],[0,0,1]]] → [[7,0,0],[-7,0,3]]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #682
 * https://leetcode.cn/problems/sparse-matrix-multiplication/
 * 直接相乘、预处理、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0311.Sparse%20Matrix%20Multiplication/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/311.%20Sparse%20Matrix%20Multiplication
 */
public class LT0311SparseMatrixMultiplication {
    public int[][] multiply(int[][] mat1, int[][] mat2) {
        return new Method1.Solution().multiply(mat1, mat2);
    }

    public int[][] multiplyV2(int[][] mat1, int[][] mat2) {
        return new Method2.Solution().multiply(mat1, mat2);
    }

    public int[][] multiplyV3(int[][] mat1, int[][] mat2) {
        return new Method3.Solution().multiply(mat1, mat2);
    }

    /**
     * 解法 1 · 直接相乘
     * 矩阵乘法按定义对每个 $(i,j)$ 累加 $k$ 维内积，规模受约束时 $O(mnk)$ 可接受。稀疏矩阵中大量乘积为零，但仍按三层循环完整计算。 为此先写出三重循环，保证语义正确，再考虑跳过零元。 我们可以直接按照矩阵乘法的定义，计算出结果矩阵中的每一个元素。
     * 时间复杂度 O(mnk)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 mat1 的行数和矩阵 mat2 的列数，而 k 是矩阵 mat1 的列数或矩阵 mat2 的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0311.Sparse%20Matrix%20Multiplication/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] multiply(int[][] mat1, int[][] mat2) {
                // 矩阵乘法按定义对每个 (i,j) 累加 k 维内积，规模受约束时 O(mnk) 可接受。稀疏矩阵中大量乘积为零，但仍按三层循环完整计算。 为此先写出三重循环，保证语义正确，再考虑跳过零元。
                int m = mat1.length, n = mat2[0].length;
                int[][] ans = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k = 0; k < mat2.length; ++k) {
                            ans[i][j] += mat1[i][k] * mat2[k][j];
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 预处理
     * 方法一仍会把零与任意数相乘。将两矩阵压成每行非零 $(\text{列},\text{值})$ 列表后，只对非零对累加 $ans[i][j]\mathrel{+}=x· y$。零元不再进入内层，常数显著下降，最坏仍为 $O(mnk)$。 我们可以预处理出两个矩阵的稀疏表示，即 $g1[i]$ 表示矩阵 $mat1$ 第 $i$ 行中所有非零元素的列下标和值，而 $g2[i]$ 表示矩阵 $mat2$ 第 $i$ 行中所有非零元素的列下标和值。 接下来，我们遍历每一行 $i$，遍历 $g1[i]$ 中的每一个元素 $(k, x)$，遍历 $g2[k]$ 中的每一个元素 $(j, y)$，那么最终 $mat1[i][k] × mat2[k][j]$ 就会对应到结果矩阵中的 $ans[i][j]$，我们将所有的结果累加即可。
     * 时间复杂度 O(mnk)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 mat1 的行数和矩阵 mat2 的列数，而 k 是矩阵 mat1 的列数或矩阵 mat2 的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0311.Sparse%20Matrix%20Multiplication/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] multiply(int[][] mat1, int[][] mat2) {
                // 方法一仍会把零与任意数相乘。将两矩阵压成每行非零 (列,值) 列表后，只对非零对累加 ans[i][j]\mathrel{+}=x\cdot y。零元不再进入内层，常数显著下降，最坏仍为 O(mnk)。
                int m = mat1.length, n = mat2[0].length;
                int[][] ans = new int[m][n];
                List<int[]>[] g1 = f(mat1);
                List<int[]>[] g2 = f(mat2);
                for (int i = 0; i < m; ++i) {
                    for (int[] p : g1[i]) {
                        int k = p[0], x = p[1];
                        for (int[] q : g2[k]) {
                            int j = q[0], y = q[1];
                            ans[i][j] += x * y;
                        }
                    }
                }
                return ans;
            }

            private List<int[]>[] f(int[][] mat) {
                int m = mat.length, n = mat[0].length;
                List<int[]>[] g = new List[m];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (mat[i][j] != 0) {
                            g[i].add(new int[] {j, mat[i][j]});
                        }
                    }
                }
                return g;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * 时间 O(mnl)，空间 O(nl)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/311.%20Sparse%20Matrix%20Multiplication
     */
    public static class Method3 {
        public static class Solution {
          public int[][] multiply(int[][] mat1, int[][] mat2) {
            final int m = mat1.length;
            final int n = mat2.length;
            final int l = mat2[0].length;
            int[][] ans = new int[m][l];
            List<Integer>[] nonZeroColIndicesInMat2 = new List[n];

            for (int i = 0; i < n; ++i) {
              List<Integer> colIndices = new ArrayList<>();
              for (int j = 0; j < l; ++j)
                if (mat2[i][j] != 0)
                  colIndices.add(j);
              nonZeroColIndicesInMat2[i] = colIndices;
            }

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j) {
                if (mat1[i][j] == 0)
                  continue;
                // mat1s j-th column matches mat2's j-th row
                for (final int colIndex : nonZeroColIndicesInMat2[j])
                  ans[i][colIndex] += mat1[i][j] * mat2[j][colIndex];
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(311, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":311,\"name\":\"multiply\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,0],[-1,0,3]],[[7,0,0],[0,0,0],[0,0,1]]],\"expected\":[[7,0,0],[-7,0,3]]},{\"inputs\":[[[0]],[[0]]],\"expected\":[[0]]}]}";
}
