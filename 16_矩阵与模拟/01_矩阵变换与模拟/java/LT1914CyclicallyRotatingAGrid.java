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
 * LeetCode 1914 · 循环轮转矩阵 / Cyclically Rotating a Grid · Medium
 * 配套笔记  ../LT_1914_矩阵与模拟_循环轮转矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [[[40,10],[30,20]],1] → [[10,20],[40,30]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1066
 * https://leetcode.cn/problems/cyclically-rotating-a-grid/
 * 逐层模拟、逐项迭代、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1914.Cyclically%20Rotating%20a%20Grid/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1914.%20Cyclically%20Rotating%20a%20Grid
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/247/b/1914.md
 */
public class LT1914CyclicallyRotatingAGrid {
    public int[][] rotateGrid(int[][] grid, int k) {
        return new Method1.Solution().rotateGrid(grid, k);
    }

    public int[][] rotateGridV2(int[][] grid, int k) {
        return new Method2.Solution().rotateGrid(grid, k);
    }

    public int[][] rotateGridV3(int[][] grid, int k) {
        return new Method3.Solution().rotateGrid(grid, k);
    }

    /**
     * 解法 1 · 逐层模拟
     * 各层是互不相交的环， $k$ 可能大于环长，按格逐步旋转会重复劳动。应将一层顺时针展开成一维，对 $k$ 取模后再写回。 从上、右、下、左四条边依次收集，旋转后再按同一顺序放回，层与层独立，总时间为矩阵规模的线性。 我们先计算得到矩阵的层数 $p$，然后从外到内逐层模拟循环轮转的过程。 对于每一层，我们按照顺时针方向，将上、右、下、左四条边的元素依次放入数组 $nums$ 中。记数组 $nums$ 的长度为 $l$。接下来，我们将 $k$ 模 $l$。然后从数组的第 $k$ 个位置开始，将数组中的元素依次放回矩阵的上、右、下、左四条边。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1914.Cyclically%20Rotating%20a%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] grid;

            public int[][] rotateGrid(int[][] grid, int k) {
                // 各层是互不相交的环， k 可能大于环长，按格逐步旋转会重复劳动。应将一层顺时针展开成一维，对 k 取模后再写回。 从上、右、下、左四条边依次收集，旋转后再按同一顺序放回，层与层独立，总时间为矩阵规模的线性。
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                for (int p = 0; p < Math.min(m, n) / 2; ++p) {
                    rotate(p, k);
                }
                return grid;
            }

            private void rotate(int p, int k) {
                List<Integer> nums = new ArrayList<>();
                for (int j = p; j < n - p - 1; ++j) {
                    nums.add(grid[p][j]);
                }
                for (int i = p; i < m - p - 1; ++i) {
                    nums.add(grid[i][n - p - 1]);
                }
                for (int j = n - p - 1; j > p; --j) {
                    nums.add(grid[m - p - 1][j]);
                }
                for (int i = m - p - 1; i > p; --i) {
                    nums.add(grid[i][p]);
                }
                int l = nums.size();
                k %= l;
                if (k == 0) {
                    return;
                }
                for (int j = p; j < n - p - 1; ++j) {
                    grid[p][j] = nums.get(k++ % l);
                }
                for (int i = p; i < m - p - 1; ++i) {
                    grid[i][n - p - 1] = nums.get(k++ % l);
                }
                for (int j = n - p - 1; j > p; --j) {
                    grid[m - p - 1][j] = nums.get(k++ % l);
                }
                for (int i = m - p - 1; i > p; --i) {
                    grid[i][p] = nums.get(k++ % l);
                }
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(mnk)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1914.%20Cyclically%20Rotating%20a%20Grid
     */
    public static class Method2 {
        public static class Solution {
          public int[][] rotateGrid(int[][] grid, int k) {
            final int m = grid.length;
            final int n = grid[0].length;
            int t = 0;     // the top
            int l = 0;     // the left
            int b = m - 1; // the bottom
            int r = n - 1; // the right

            while (t < b && l < r) {
              final int elementInThisLayer = 2 * (b - t + 1) + 2 * (r - l + 1) - 4;
              final int netRotations = k % elementInThisLayer;
              for (int rotate = 0; rotate < netRotations; ++rotate) {
                final int topLeft = grid[t][l];
                for (int j = l; j < r; ++j)
                  grid[t][j] = grid[t][j + 1];
                for (int i = t; i < b; ++i)
                  grid[i][r] = grid[i + 1][r];
                for (int j = r; j > l; --j)
                  grid[b][j] = grid[b][j - 1];
                for (int i = b; i > t; --i)
                  grid[i][l] = grid[i - 1][l];
                grid[t + 1][l] = topLeft;
              }
              ++t;
              ++l;
              --b;
              --r;
            }

            return grid;
          }
        }
    }

    /**
     * 解法 3 · 双指针
     * - 时间复杂度：$O(mn)$，其中 $m$ 和 $n$ 分别是 $grid$ 的行数和列数。 - 空间复杂度：$O(m+n)$。 利用 189. 轮转数组 的技巧，可以做到 $O(1)$ 空间。详见 我的题解。
     * 行列为 m,n。每个环抽取并写回一次，时间 O(mn)，单环缓冲 O(m+n)，若复制整个矩阵则 O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/247/b/1914.md
     */
    public static class Method3 {
        public static class Solution {
            public int[][] rotateGrid(int[][] grid, int k) {
                int m0 = grid.length, n0 = grid[0].length;

                // 从外到内枚举圈
                for (int i = 0; i < Math.min(m0, n0) / 2; i++) {
                    int m = m0 - i * 2 - 1, n = n0 - i * 2 - 1; // 注意这里减一了

                    // 189. 轮转数组（改成向左轮转）
                    int size = (m + n) * 2;
                    int shift = k % size;
                    reverse(grid, i, m, n, 0, shift - 1);
                    reverse(grid, i, m, n, shift, size - 1);
                    reverse(grid, i, m, n, 0, size - 1);
                }

                return grid;
            }

            private void reverse(int[][] grid, int i, int m, int n, int l, int r) {
                // 1. 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (l < r) {
                    int[] p1 = index(i, m, n, l);
                    int[] p2 = index(i, m, n, r);
                    int x1 = p1[0], y1 = p1[1];
                    int x2 = p2[0], y2 = p2[1];

                    int tmp = grid[x1][y1];
                    grid[x1][y1] = grid[x2][y2];
                    grid[x2][y2] = tmp;

                    // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  2 → 1 → 2。
                    l++;
                    r--;
                }
            }

            private int[] index(int i, int m, int n, int p) {
                // 左上角在 (i, i)
                if (p < n) {
                    return new int[]{i, i + p};
                }
                if (p < n + m) {
                    return new int[]{i + p - n, i + n};
                }
                if (p < n * 2 + m) {
                    return new int[]{i + m, i - p + n * 2 + m};
                }
                return new int[]{i - p + (n + m) * 2, i};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1914, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1914,\"name\":\"rotateGrid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[40,10],[30,20]],1],\"expected\":[[10,20],[40,30]]},{\"inputs\":[[[1,2,3,4],[5,6,7,8],[9,10,11,12],[13,14,15,16]],2],\"expected\":[[3,4,8,12],[2,11,10,16],[1,7,6,15],[5,9,13,14]]}]}";
}
