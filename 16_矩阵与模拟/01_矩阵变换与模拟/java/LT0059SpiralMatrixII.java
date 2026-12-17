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
 * LeetCode 59 · 螺旋矩阵 II / Spiral Matrix II · Medium
 * 配套笔记  ../LT_0059_矩阵与模拟_螺旋矩阵_II.md
 * 同样路径，改为顺序填数。
 * 手算样例 1（参数列表 → 参考结果）  [3] → [[1,2,3],[8,9,4],[7,6,5]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #381
 * https://leetcode.cn/problems/spiral-matrix-ii/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0059.Spiral%20Matrix%20II/README.md
 */
public class LT0059SpiralMatrixII {
    public int[][] generateMatrix(int n) {
        return new Method1.Solution().generateMatrix(n);
    }

    /**
     * 解法 1 · 模拟
     * 与螺旋读取相对，本题要把 $1$ 到 $n^2$ 按同样顺序填入方阵。若按层填充、每层四条边分别赋值再收缩边界， $n ≤ 20$ 可以通过，但边界同样容易写错。 沿当前方向前进，下一步越界或已填则右转。空白格子为 $0$，已填非零，因此不必另开访问数组。 用方向数组循环四种走法，依次填入即可。 我们可以直接模拟螺旋矩阵的生成过程。 定义一个二维数组 $ans$，用于存储螺旋矩阵。用 $i$ 和 $j$ 分别表示当前位置的行号和列号，用 $k$ 表示当前的方向编号， $dirs$ 表示方向编号与方向的对应关系。 从 $1$ 开始，依次填入矩阵中的每个位置。每次填入一个位置后，计算下一个位置的行号和列号，如果下一个位置不在矩阵中或者已经被填过，则改变方向，再计算下一个位置的行号和列号。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0059.Spiral%20Matrix%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] generateMatrix(int n) {
                // 与螺旋读取相对，本题要把 1 到 n^2 按同样顺序填入方阵。若按层填充、每层四条边分别赋值再收缩边界， n \le 20 可以通过，但边界同样容易写错。 沿当前方向前进，下一步越界或已填则右转。空白格子为 0，已填非零，因此不必另开访问数组。 用方向数组循环四种走法，依次填入即可。
                int[][] ans = new int[n][n];
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {0, 1, 0, -1, 0};
                int i = 0, j = 0, k = 0;
                for (int v = 1; v <= n * n; ++v) {
                    ans[i][j] = v;
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x < 0 || x >= n || y < 0 || y >= n || ans[x][y] != 0) {
                        k = (k + 1) % 4;
                    }
                    i += dirs[k];
                    j += dirs[k + 1];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归
     * The recursive approach mirrors the iterative one but uses function calls to handle each layer. We fill one complete ring of the spiral (top row, right column, bottom row, left column) and then recursively fill the inner portion. The base case is when the boundaries cross, meaning the entire matrix is filled.
     * 时间: O(n ^ 2) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/spiral-matrix-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] generateMatrix(int n) {
                int[][] mat = new int[n][n];
                fill(mat, 0, n - 1, 0, n - 1, 1);
                return mat;
            }

            private void fill(int[][] mat, int left, int right, int top, int bottom, int val) {
                if (left > right || top > bottom) return;

                // Fill every val in top row
                for (int c = left; c <= right; c++) {
                    mat[top][c] = val++;
                }
                // 样例 1 中，观察本行执行后 top 的变化（节选）  1 → 2。
                top++;

                // Fill every val in right col
                for (int r = top; r <= bottom; r++) {
                    mat[r][right] = val++;
                }
                right--;

                // Fill every val in bottom row (reverse order)
                for (int c = right; c >= left; c--) {
                    mat[bottom][c] = val++;
                }
                bottom--;

                // Fill every val in the left col (reverse order)
                for (int r = bottom; r >= top; r--) {
                    mat[r][left] = val++;
                }
                left++;

                // Recur for the inner layer
                fill(mat, left, right, top, bottom, val);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(59, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":59,\"name\":\"generateMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":[[1,2,3],[8,9,4],[7,6,5]]},{\"inputs\":[1],\"expected\":[[1]]}]}";
}
