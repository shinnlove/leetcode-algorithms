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
 * LeetCode 661 · 图片平滑器 / Image Smoother · Easy
 * 配套笔记  ../LT_0661_矩阵与模拟_图片平滑器.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,0,1],[1,1,1]]] → [[0,0,0],[0,0,0],[0,0,0]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #897
 * https://leetcode.cn/problems/image-smoother/
 * 直接遍历、Bit Mask
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0661.Image%20Smoother/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/image-smoother.md
 */
public class LT0661ImageSmoother {
    public int[][] imageSmoother(int[][] img) {
        return new Method1.Solution().imageSmoother(img);
    }

    public int[][] imageSmootherV2(int[][] img) {
        return new Method2.Solution().imageSmoother(img);
    }

    /**
     * 解法 1 · 直接遍历
     * 每个格子变成自身与周围至多 $8$ 邻的平均值（向下取整）。图像最大 $200× 200$，直接按格计算即可。 对 $(i,j)$ 枚举 $[i-1,i+1]×[j-1,j+1]$ 中越界的跳过，累加和与个数后整除写入新图，避免原地覆盖影响邻居。 我们创建一个大小为 $m × n$ 的二维数组 $ans$，其中 $ans[i][j]$ 表示图像中第 $i$ 行第 $j$ 列的单元格的平滑值。 对于 $ans[i][j]$，我们遍历 $img$ 中第 $i$ 行第 $j$ 列的单元格及其周围的 $8$ 个单元格，计算它们的和 $s$ 以及个数 $cnt$，然后计算平均值 $s / cnt$ 并将其存入 $ans[i][j]$ 中。 遍历结束后，我们返回 $ans$ 即可。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是 img 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0661.Image%20Smoother/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] imageSmoother(int[][] img) {
                int m = img.length;
                int n = img[0].length;
                int[][] ans = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int s = 0;
                        int cnt = 0;
                        for (int x = i - 1; x <= i + 1; ++x) {
                            for (int y = j - 1; y <= j + 1; ++y) {
                                if (x >= 0 && x < m && y >= 0 && y < n) {
                                    ++cnt;
                                    // 本轮对 s 的贡献是 img[x][y]。手推时保留累加前后的两个值，检查是否多算了一次。
                                    s += img[x][y];
                                }
                            }
                        }
                        ans[i][j] = s / cnt;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Bit Mask
     * This approach is similar to the previous one but uses bit manipulation instead of multiplication and division. We use XOR and bit shifting to store the new average in the upper 8 bits. The original value occupies the lower 8 bits (since values are 0 to 255). This is slightly more efficient as bit operations are faster than arithmetic operations.
     * 时间: O(n * m) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/image-smoother.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] imageSmoother(int[][] img) {
                int ROWS = img.length, COLS = img[0].length;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        int total = 0, cnt = 0;
                        for (int i = r - 1; i <= r + 1; i++) {
                            for (int j = c - 1; j <= c + 1; j++) {
                                if (i < 0 || i >= ROWS || j < 0 || j >= COLS) {
                                    continue;
                                }
                                // 样例 1 中，观察本行执行后 total 的变化（节选）  1 → 2 → 3 → 3。
                                total += img[i][j] % 256;
                                cnt++;
                            }
                        }
                        img[r][c] ^= ((total / cnt) << 8);
                    }
                }

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        img[r][c] >>= 8;
                    }
                }
                return img;
            }
        }
    }


    /**
     * 解法 3 · 层次
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0661_image_smoother/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[][] imageSmoother(int[][] matrix) {
                if (matrix == null || matrix.length == 0) {
                    return matrix;
                }
                int m = matrix.length;
                int n = matrix[0].length;
                int[][] result = new int[m][n];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        bfs(matrix, i, j, result, m, n);
                    }
                }
                return result;
            }

            private void bfs(int[][] matrix, int i, int j, int[][] result, int m, int n) {
                // 1. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 1 → 1 → 1。
                int sum = matrix[i][j];
                int denominator = 1;
                if (j + 1 < n) {
                    // 2. 本轮对 sum 的贡献是 matrix[i][j + 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += matrix[i][j + 1];
                    denominator++;
                }
                if (i + 1 < m && j + 1 < n) {
                    // 3. 本轮对 sum 的贡献是 matrix[i + 1][j + 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += matrix[i + 1][j + 1];
                    denominator++;
                }
                if (i + 1 < m) {
                    // 4. 本轮对 sum 的贡献是 matrix[i + 1][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += matrix[i + 1][j];
                    denominator++;
                }
                if (i + 1 < m && j - 1 >= 0) {
                    sum += matrix[i + 1][j - 1];
                    denominator++;
                }
                if (j - 1 >= 0) {
                    sum += matrix[i][j - 1];
                    denominator++;
                }
                if (i - 1 >= 0 && j - 1 >= 0) {
                    sum += matrix[i - 1][j - 1];
                    denominator++;
                }
                if (i - 1 >= 0) {
                    sum += matrix[i - 1][j];
                    denominator++;
                }
                if (i - 1 >= 0 && j + 1 < n) {
                    sum += matrix[i - 1][j + 1];
                    denominator++;
                }
                result[i][j] = sum / denominator;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(661, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":661,\"name\":\"imageSmoother\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1],[1,0,1],[1,1,1]]],\"expected\":[[0,0,0],[0,0,0],[0,0,0]]},{\"inputs\":[[[100,200,100],[200,50,200],[100,200,100]]],\"expected\":[[137,141,137],[141,138,141],[137,141,137]]}]}";
}
