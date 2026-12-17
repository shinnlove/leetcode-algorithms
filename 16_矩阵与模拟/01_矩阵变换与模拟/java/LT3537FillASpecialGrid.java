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
 * LeetCode 3537 · 填充特殊网格 / Fill a Special Grid · Medium
 * 配套笔记  ../LT_3537_矩阵与模拟_填充特殊网格.md
 * 手算样例 1（参数列表 → 参考结果）  [0] → [[0]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1940
 * https://leetcode.cn/problems/fill-a-special-grid/
 * 递归分治、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3537.Fill%20a%20Special%20Grid/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3537.%20Fill%20a%20Special%20Grid
 */
public class LT3537FillASpecialGrid {
    public int[][] specialGrid(int n) {
        return new Method1.Solution().specialGrid(n);
    }

    public int[][] specialGridV2(int n) {
        return new Method2.Solution().specialGrid(n);
    }

    /**
     * 解法 1 · 递归分治
     * 以 dfs(0, m - 1, m) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 特殊网格要求四个象限的取值范围满足右上 $<$ 右下 $<$ 左下 $<$ 左上，且每个象限自身也是特殊网格。直接按行填写难以同时满足局部与全局次序。 对边长为 $k$ 的子网格，按「右上 → 右下 → 左下 → 左上」递归填入连续整数；当 $k=1$ 时写入当前值。从右上角 $(0, 2^n-1)$ 启动即可。
     * 时间复杂度 O(4^n)，空间复杂度 O(4^n)。其中 n 是输入参数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3537.Fill%20a%20Special%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] ans;
            private int val;

            public int[][] specialGrid(int n) {
                int m = 1 << n;
                ans = new int[m][m];
                dfs(0, m - 1, m);
                return ans;
            }

            private void dfs(int x, int y, int k) {
                if (k == 1) {
                    ans[x][y] = val++;
                    return;
                }

                int h = k / 2;
                dfs(x, y, h);
                dfs(x + h, y, h);
                dfs(x + h, y - h, h);
                dfs(x, y - h, h);
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 时间 O(2^n · 2^n)，空间 O(2^n · 2^n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3537.%20Fill%20a%20Special%20Grid
     */
    public static class Method2 {
        public static class Solution {
          public int[][] specialGrid(int n) {
            final int sz = 1 << n;
            int[][] grid = new int[sz][sz];
            fill(grid, 0, sz, 0, sz);
            return grid;
          }

          private int count = 0;

          private void fill(int[][] grid, int x1, int x2, int y1, int y2) {
            if (x2 - x1 == 1) {
              grid[x1][y1] = count++;
              return;
            }
            int midRow = (x1 + x2) / 2;
            int midCol = (y1 + y2) / 2;
            fill(grid, x1, midRow, midCol, y2);
            fill(grid, midRow, x2, midCol, y2);
            fill(grid, midRow, x2, y1, midCol);
            fill(grid, x1, midRow, y1, midCol);
          }
        }
    }


    /**
     * 解法 3 · 递归
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3537_fill_a_special_grid/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[][] specialGrid(int n) {
                if (n == 0) {
                    return new int[][] {{0}};
                }
                int len = (int) Math.pow(2, n);
                int[][] ans = new int[len][len];
                int[] num = new int[] {(int) Math.pow(2, 2D * n) - 1};
                backtrack(ans, len, len, 0, 0, num);
                return ans;
            }

            private void backtrack(int[][] ans, int m, int n, int x, int y, int[] num) {
                if (m == 2 && n == 2) {
                    ans[x][y] = num[0];
                    ans[x + 1][y] = num[0] - 1;
                    ans[x + 1][y + 1] = num[0] - 2;
                    ans[x][y + 1] = num[0] - 3;
                    num[0] -= 4;
                    return;
                }
                backtrack(ans, m / 2, n / 2, x, y, num);
                backtrack(ans, m / 2, n / 2, x + m / 2, y, num);
                backtrack(ans, m / 2, n / 2, x + m / 2, y + n / 2, num);
                backtrack(ans, m / 2, n / 2, x, y + n / 2, num);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3537, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3537,\"name\":\"specialGrid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[0],\"expected\":[[0]]},{\"inputs\":[1],\"expected\":[[3,0],[2,1]]},{\"inputs\":[2],\"expected\":[[15,12,3,0],[14,13,2,1],[11,8,7,4],[10,9,6,5]]}]}";
}
