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
 * LeetCode 1260 · 二维网格迁移 / Shift 2D Grid · Easy
 * 配套笔记  ../LT_1260_矩阵与模拟_二维网格迁移.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],1] → [[9,1,2],[3,4,5],[6,7,8]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #864
 * https://leetcode.cn/problems/shift-2d-grid/
 * 二维数组展开、Convert to One Dimensional Array
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1260.Shift%202D%20Grid/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shift-2d-grid.md
 */
public class LT1260Shift2dGrid {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        return new Method1.Solution().shiftGrid(grid, k);
    }

    public List<List<Integer>> shiftGridV2(int[][] grid, int k) {
        return new Method2.Solution().shiftGrid(grid, k);
    }

    /**
     * 解法 1 · 二维数组展开
     * 每次把末格挪到开头并把其余右移一格，等价于把二维数组按行展平后整体右旋 $k$ 位。 $m,n ≤ 50$，可直接计算每个元素的终态下标，而不必真的旋转 $k$ 次。 展平坐标为 $i· n+j$，加上 $k$ 再对 $mn$ 取模，还原行、列写入新矩阵。一次遍历完成映射。 根据题目描述，如果我们将二维数组展开成一维数组，那么每次迁移操作就是将数组中的元素向右移动一个位置，最后一个元素移动到数组的首位。 因此，我们可以将二维数组展开成一维数组，然后计算每个元素在最后的位置 $idx = (x, y)$，更新答案数组 `ans[x][y] = grid[i][j]` 即可。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是二维数组 grid 的行数和列数。需要遍历二维数组 grid 一次，计算每个元素在最后的位置。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1260.Shift%202D%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> shiftGrid(int[][] grid, int k) {
                int m = grid.length, n = grid[0].length;
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    List<Integer> row = new ArrayList<>();
                    for (int j = 0; j < n; ++j) {
                        // 样例 1 中，观察本行执行后 row 的变化（节选）  [0] → [0,0] → [0,0,0] → [0]。
                        row.add(0);
                    }
                    ans.add(row);
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int idx = (i * n + j + k) % (m * n);
                        int x = idx / n, y = idx % n;
                        ans.get(x).set(y, grid[i][j]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Convert to One Dimensional Array
     * A 2D grid can be viewed as a 1D array if we flatten it row by row. Shifting in a 1D array is simply rotating elements to the right. The classic way to rotate an array by k positions is to use three reversals: reverse the entire array, then reverse the first k elements, then reverse the remaining elements.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shift-2d-grid.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> shiftGrid(int[][] grid, int k) {
                int m = grid.length, n = grid[0].length;
                int N = m * n;
                k %= N;

                int[] arr = new int[N];
                for (int r = 0; r < m; r++) {
                    for (int c = 0; c < n; c++) {
                        arr[r * n + c] = grid[r][c];
                    }
                }

                reverse(arr, 0, N - 1);
                reverse(arr, 0, k - 1);
                reverse(arr, k, N - 1);

                List<List<Integer>> res = new ArrayList<>();
                for (int r = 0; r < m; r++) {
                    List<Integer> tmp = new ArrayList<>();
                    for (int c = 0; c < n; c++) {
                        tmp.add(arr[r * n + c]);
                    }
                    res.add(tmp);
                }
                return res;
            }

            private void reverse(int[] arr, int l, int r) {
                // 1. 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (l < r) {
                    int temp = arr[l];
                    arr[l] = arr[r];
                    arr[r] = temp;
                    // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 4。
                    l++;
                    r--;
                }
            }
        }
    }


    /**
     * 解法 3 · 模拟 (使用辅助缓冲区)
     * Shifting a 2D grid is like rotating all elements forward by one position. Each element moves to the next column, and elements at the end of a row wrap around to the start of the next row. The last element of the grid wraps to position (0, 0). By simulating this process k times, we can achieve the desired result. For each shift, we copy each element to its new position in a fresh grid.
     * 时间: O(k * m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shift-2d-grid.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> shiftGrid(int[][] grid, int k) {
                int m = grid.length, n = grid[0].length;

                // 1. 边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (k > 0) {
                    int[][] cur = new int[m][n];

                    for (int r = 0; r < m; r++) {
                        for (int c = 0; c < n - 1; c++) {
                            cur[r][c + 1] = grid[r][c];
                        }
                    }

                    for (int r = 0; r < m; r++) {
                        cur[(r + 1) % m][0] = grid[r][n - 1];
                    }

                    grid = cur;
                    k--;
                }

                List<List<Integer>> res = new ArrayList<>();
                for (int r = 0; r < m; r++) {
                    List<Integer> tmp = new ArrayList<>();
                    for (int c = 0; c < n; c++) {
                        tmp.add(grid[r][c]);
                    }
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[9,1,2]] → [[9,1,2],[3,4,5]] → [[9,1,2],[3,4,5],[6,7,8]]。
                    res.add(tmp);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1260, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1260,\"name\":\"shiftGrid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]],1],\"expected\":[[9,1,2],[3,4,5],[6,7,8]]},{\"inputs\":[[[3,8,1,9],[19,7,2,5],[4,6,11,10],[12,0,21,13]],4],\"expected\":[[12,0,21,13],[3,8,1,9],[19,7,2,5],[4,6,11,10]]},{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]],9],\"expected\":[[1,2,3],[4,5,6],[7,8,9]]}]}";
}
