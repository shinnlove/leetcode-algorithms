package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;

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
 * LeetCode 1463 · 摘樱桃 II / Cherry Pickup II · Hard
 * 配套笔记  ../LT_1463_动态规划_摘樱桃_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[3,1,1],[2,5,1],[1,5,5],[2,1,1]]] → 24
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #633
 * https://leetcode.cn/problems/cherry-pickup-ii/
 * 动态规划、动态规划（空间优化）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1463.Cherry%20Pickup%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup-ii.md
 */
public class LT1463CherryPickupII {
    public int cherryPickup(int[][] grid) {
        return new Method1.Solution().cherryPickup(grid);
    }

    public int cherryPickupV2(int[][] grid) {
        return new Method2.Solution().cherryPickup(grid);
    }

    public int cherryPickupV3(int[][] grid) {
        return new Method3.Solution().cherryPickup(grid);
    }

    /**
     * 解法 1 · 动态规划
     * 两个机器人同行向下，各可左/中/右一列。 $rows,cols≤ 70$，分别搜索路径会重复计算。同行同步后状态只需「行、两人列号」。 $f[i][j_1][j_2]$ 为两人在第 $i$ 行处于 $j_1,j_2$ 时的最大樱桃；同格只计一次。由上一行九种相邻列转移。答案取最后一行最大值。 我们定义 $f[i][j_1][j_2]$ 表示两个机器人分别在第 $i$ 行的位置 $j_1$ 和 $j_2$ 时能够摘到的最多樱桃数目。初始时 $f[0][0][n-1] = grid[0][0] + grid[0][n-1]$，其余值均为 $-1$。答案为 $max_{0 ≤ j_1, j_2 < n} f[m-1][j_1][j_2]$。
     * 时间复杂度 O(mn^2)，空间复杂度 O(mn^2)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1463.Cherry%20Pickup%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int cherryPickup(int[][] grid) {
                // 两个机器人同行向下，各可左/中/右一列。 rows,cols\le 70，分别搜索路径会重复计算。同行同步后状态只需「行、两人列号」。 f[i][j_1][j_2] 为两人在第 i 行处于 j_1,j_2 时的最大樱桃；同格只计一次。由上一行九种相邻列转移。答案取最后一行最大值。
                int m = grid.length, n = grid[0].length;
                int[][][] f = new int[m][n][n];
                for (int[][] g : f) {
                    for (int[] h : g) {
                        Arrays.fill(h, -1);
                    }
                }
                f[0][0][n - 1] = grid[0][0] + grid[0][n - 1];
                for (int i = 1; i < m; ++i) {
                    for (int j1 = 0; j1 < n; ++j1) {
                        for (int j2 = 0; j2 < n; ++j2) {
                            int x = grid[i][j1] + (j1 == j2 ? 0 : grid[i][j2]);
                            for (int y1 = j1 - 1; y1 <= j1 + 1; ++y1) {
                                for (int y2 = j2 - 1; y2 <= j2 + 1; ++y2) {
                                    if (y1 >= 0 && y1 < n && y2 >= 0 && y2 < n && f[i - 1][y1][y2] != -1) {
                                        // 1. 写入 f[i][j1][j2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                        f[i][j1][j2] = Math.max(f[i][j1][j2], f[i - 1][y1][y2] + x);
                                    }
                                }
                            }
                        }
                    }
                }
                int ans = 0;
                for (int j1 = 0; j1 < n; ++j1) {
                    for (int j2 = 0; j2 < n; ++j2) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, f[m - 1][j1][j2]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * 方法一的第 $i$ 层只依赖第 $i-1$ 层，用两张 $n× n$ 表滚动即可，时间不变、空间少一维。
     * 注意到 f[i][j_1][j_2] 的计算只和 f[i-1][y_1][y_2] 有关，因此我们可以使用滚动数组优化空间复杂度，空间复杂度优化后的时间复杂度为 O(n^2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1463.Cherry%20Pickup%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int cherryPickup(int[][] grid) {
                // 方法一的第 i 层只依赖第 i-1 层，用两张 n\times n 表滚动即可，时间不变、空间少一维。
                int m = grid.length, n = grid[0].length;
                int[][] f = new int[n][n];
                int[][] g = new int[n][n];
                for (int i = 0; i < n; ++i) {
                    Arrays.fill(f[i], -1);
                    Arrays.fill(g[i], -1);
                }
                f[0][n - 1] = grid[0][0] + grid[0][n - 1];
                for (int i = 1; i < m; ++i) {
                    for (int j1 = 0; j1 < n; ++j1) {
                        for (int j2 = 0; j2 < n; ++j2) {
                            int x = grid[i][j1] + (j1 == j2 ? 0 : grid[i][j2]);
                            for (int y1 = j1 - 1; y1 <= j1 + 1; ++y1) {
                                for (int y2 = j2 - 1; y2 <= j2 + 1; ++y2) {
                                    if (y1 >= 0 && y1 < n && y2 >= 0 && y2 < n && f[y1][y2] != -1) {
                                        g[j1][j2] = Math.max(g[j1][j2], f[y1][y2] + x);
                                    }
                                }
                            }
                        }
                    }
                    int[][] t = f;
                    f = g;
                    g = t;
                }
                int ans = 0;
                for (int j1 = 0; j1 < n; ++j1) {
                    for (int j2 = 0; j2 < n; ++j2) {
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, f[j1][j2]);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 递归
     * Two robots start at the top corners of the grid and move down simultaneously, one row at a time. At each row, each robot can move diagonally left, straight down, or diagonally right. We track both robot positions and explore all 9 combinations of moves (3 choices for robot 1 times 3 choices for robot 2). If both robots land on the same cell, we only count the cherries once. We enforce `c1 <= c2` to avoid duplicate states si…
     * 时间: O(m * 9 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public int cherryPickup(int[][] grid) {
                int ROWS = grid.length, COLS = grid[0].length;

                return dfs(0, 0, COLS - 1, grid, ROWS, COLS);
            }

            private int dfs(int r, int c1, int c2, int[][] grid, int ROWS, int COLS) {
                if (c1 < 0 || c2 < 0 || c1 >= COLS || c2 >= COLS || c1 > c2) {
                    return 0;
                }
                if (r == ROWS - 1) {
                    return grid[r][c1] + (c1 == c2 ? 0 : grid[r][c2]);
                }

                int res = 0;
                for (int c1_d = -1; c1_d <= 1; c1_d++) {
                    for (int c2_d = -1; c2_d <= 1; c2_d++) {
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, dfs(r + 1, c1 + c1_d, c2 + c2_d, grid, ROWS, COLS));
                    }
                }
                return res + grid[r][c1] + (c1 == c2 ? 0 : grid[r][c2]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1463, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1463,\"name\":\"cherryPickup\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,1,1],[2,5,1],[1,5,5],[2,1,1]]],\"expected\":24},{\"inputs\":[[[1,0,0,0,0,0,1],[2,0,0,0,0,3,0],[2,0,9,0,0,0,0],[0,3,0,5,4,0,0],[1,0,2,3,0,0,6]]],\"expected\":28}]}";
}
