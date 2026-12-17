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
 * LeetCode 54 · 螺旋矩阵 / Spiral Matrix · Medium
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #9
 * https://leetcode.cn/problems/spiral-matrix/
 * 模拟、模拟（空间优化）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0054.Spiral%20Matrix/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/spiral-matrix.md
 */
public class LT0054SpiralMatrix {
    public List<Integer> spiralOrder(int[][] matrix) {
        return new Method1.Solution().spiralOrder(matrix);
    }

    public List<Integer> spiralOrderV2(int[][] matrix) {
        return new Method2.Solution().spiralOrder(matrix);
    }

    public List<Integer> spiralOrderV3(int[][] matrix) {
        return new Method3.Solution().spiralOrder(matrix);
    }

    /**
     * 解法 1 · 模拟
     * 矩阵规模至多 $10 × 10$，按层剥皮、每层四向走一圈再收缩边界可以通过，但剩下一行或一列时边界很容易写错。 螺旋的本质是沿当前方向前进，下一步越界或已访问则右转。四种方向可用数组循环切换，访问过的格子用 $vis$ 标记。 从左上角出发走满 $m × n$ 步，即可得到遍历序列。 我们可以模拟整个遍历的过程，用 $i$ 和 $j$ 分别表示当前访问到的元素的行和列，用 $k$ 表示当前的方向，用数组或哈希表 $vis$ 记录每个元素是否被访问过。每次我们访问到一个元素后，将其标记为已访问，然后按照当前的方向前进一步，如果前进一步后发现越界或者已经访问过，则改变方向继续前进，直到遍历完整个矩阵。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0054.Spiral%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> spiralOrder(int[][] matrix) {
                // 矩阵规模至多 10 \times 10，按层剥皮、每层四向走一圈再收缩边界可以通过，但剩下一行或一列时边界很容易写错。 螺旋的本质是沿当前方向前进，下一步越界或已访问则右转。四种方向可用数组循环切换，访问过的格子用 vis 标记。 从左上角出发走满 m \times n 步，即可得到遍历序列。
                int m = matrix.length, n = matrix[0].length;
                int[] dirs = {0, 1, 0, -1, 0};
                int i = 0, j = 0, k = 0;
                List<Integer> ans = new ArrayList<>();
                boolean[][] vis = new boolean[m][n];
                for (int h = m * n; h > 0; --h) {
                    ans.add(matrix[i][j]);
                    vis[i][j] = true;
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x < 0 || x >= m || y < 0 || y >= n || vis[x][y]) {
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
     * 解法 2 · 模拟（空间优化）
     * 方法一已经线性扫完矩阵，但 $vis$ 仍需 $O(mn)$ 额外空间。元素取值范围为 $[-100, 100]$，访问信息可以编码进格子本身。 将走过的格子加上足够大的偏移，即可用数值是否越出原范围来判断是否访问过，遍历结束后再减回，额外空间降至 $O(1)$。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0054.Spiral%20Matrix/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> spiralOrder(int[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                int[] dirs = {0, 1, 0, -1, 0};
                int i = 0, j = 0, k = 0;
                List<Integer> ans = new ArrayList<>();
                for (int h = m * n; h > 0; --h) {
                    ans.add(matrix[i][j]);
                    matrix[i][j] += 300;
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x < 0 || x >= m || y < 0 || y >= n || matrix[x][y] > 100) {
                        k = (k + 1) % 4;
                    }
                    i += dirs[k];
                    j += dirs[k + 1];
                }
                for (i = 0; i < m; ++i) {
                    for (j = 0; j < n; ++j) {
                        matrix[i][j] -= 300;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 递归
     * We want to print the matrix in spiral order (right → down → left → up, repeating). This solution treats the spiral as a sequence of smaller and smaller “rings”. Each ring can be described by: - how many rows are left to cover - how many columns are left to cover - a current position `(r, c)` - a direction `(dr, dc)` that tells us where to move next At each step, we do two things: 1. Walk straight in the current direction an…
     * 时间: O(m * n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/spiral-matrix.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> spiralOrder(int[][] matrix) {
                int m = matrix.length, n = matrix[0].length;
                List<Integer> res = new ArrayList<>();

                // append all the elements in the given direction
                dfs(m, n, 0, -1, 0, 1, matrix, res);
                return res;
            }

            private void dfs(int row, int col, int r, int c,
                             int dr, int dc, int[][] matrix, List<Integer> res) {
                if (row == 0 || col == 0) return;

                for (int i = 0; i < col; i++) {
                    r += dr;
                    c += dc;
                    res.add(matrix[r][c]);
                }

                // sub-problem
                dfs(col, row - 1, r, c, dc, -dr, matrix, res);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(54, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":54,\"name\":\"spiralOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":[1,2,3,6,9,8,7,4,5]},{\"inputs\":[[[1,2,3,4],[5,6,7,8],[9,10,11,12]]],\"expected\":[1,2,3,4,8,12,11,10,9,5,6,7]}]}";
}
