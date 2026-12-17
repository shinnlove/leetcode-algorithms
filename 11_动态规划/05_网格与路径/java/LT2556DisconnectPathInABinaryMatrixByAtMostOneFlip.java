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
 * LeetCode 2556 · 二进制矩阵中翻转最多一次使路径不连通 / Disconnect Path in a Binary Matrix by at Most One Flip · Medium
 * 配套笔记  ../LT_2556_动态规划_二进制矩阵中翻转最多一次使路径不连通.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,0,0],[1,1,1]]] → true
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1646
 * https://leetcode.cn/problems/disconnect-path-in-a-binary-matrix-by-at-most-one-flip/
 * 两次 DFS、两次显式栈、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2556.Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2556.%20Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip
 */
public class LT2556DisconnectPathInABinaryMatrixByAtMostOneFlip {
    public boolean isPossibleToCutPath(int[][] grid) {
        return new Method1.Solution().isPossibleToCutPath(grid);
    }

    public boolean isPossibleToCutPathV2(int[][] grid) {
        return new Method2.Solution().isPossibleToCutPath(grid);
    }

    public boolean isPossibleToCutPathV3(int[][] grid) {
        return new Method3.Solution().isPossibleToCutPath(grid);
    }

    /**
     * 解法 1 · 两次 DFS
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 只能向右或向下走，问能否翻转至多一个非端点格子，使左上到右下不连通。枚举翻转位置再判连通是立方级。 网格上若存在两条顶点内部不交的路径，则必须翻两格才能切断。先 DFS 找一条路径并把途经格（除恢复的两端）置 $0$，再 DFS 一次：若仍能到达，说明存在第二条不相交路径，无法用一次翻转断开。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2556.Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] grid;
            private int m;
            private int n;

            public boolean isPossibleToCutPath(int[][] grid) {
                this.grid = grid;
                m = grid.length;
                n = grid[0].length;
                boolean a = dfs(0, 0);
                grid[0][0] = 1;
                grid[m - 1][n - 1] = 1;
                boolean b = dfs(0, 0);
                return !(a && b);
            }

            private boolean dfs(int i, int j) {
                if (i >= m || j >= n || grid[i][j] == 0) {
                    return false;
                }
                if (i == m - 1 && j == n - 1) {
                    return true;
                }
                grid[i][j] = 0;
                return dfs(i + 1, j) || dfs(i, j + 1);
            }
        }
    }

    /**
     * 解法 2 · 两次显式栈
     * 以 dfs(grid, m, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 只能向右或向下走，问能否翻转至多一个非端点格子，使左上到右下不连通。枚举翻转位置再判连通是立方级。网格上若存在两条内部不相交的路径，一次翻转就不够。先向下优先找出一条路径，把经过的格子清零，两端再恢复，然后同样再搜一次。行数可以到 $1000$，而第一步总是向下，调用深度就是 $m$。因此用显式栈保持同一顺序：先压入右方，再压入下方。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2556.Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPossibleToCutPath(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                boolean a = dfs(grid, m, n);
                grid[0][0] = 1;
                grid[m - 1][n - 1] = 1;
                boolean b = dfs(grid, m, n);
                return !(a && b);
            }

            private boolean dfs(int[][] grid, int m, int n) {
                int[] stk = new int[m * n * 2];
                int top = 0;
                stk[top++] = 0;
                while (top > 0) {
                    // 样例 1 中，观察本行执行后 cur 的变化（节选）  0 → 3 → 6 → 7。
                    int cur = stk[--top];
                    int i = cur / n;
                    int j = cur % n;
                    if (i >= m || j >= n || grid[i][j] == 0) {
                        continue;
                    }
                    grid[i][j] = 0;
                    if (i == m - 1 && j == n - 1) {
                        return true;
                    }
                    if (j + 1 < n) {
                        stk[top++] = i * n + j + 1;
                    }
                    if (i + 1 < m) {
                        stk[top++] = (i + 1) * n + j;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 状态递推
     * 时间 O(mn)，空间 O(m + n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2556.%20Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip
     */
    public static class Method3 {
        public static class Solution {
          public boolean isPossibleToCutPath(int[][] grid) {
            if (!hasPath(grid, 0, 0))
              return true;
            // Reassign (0, 0) as 1.
            grid[0][0] = 1;
            return !hasPath(grid, 0, 0);
          }

          // Returns true is there's a path from (0, 0) to (m - 1, n - 1).
          // Also marks the visited path as 0 except (m - 1, n - 1).
          private boolean hasPath(int[][] grid, int i, int j) {
            if (i == grid.length || j == grid[0].length)
              return false;
            if (i == grid.length - 1 && j == grid[0].length - 1)
              return true;
            if (grid[i][j] == 0)
              return false;

            grid[i][j] = 0;
            // Go down first. Since we use OR logic, we'll only mark one path.
            return hasPath(grid, i + 1, j) || hasPath(grid, i, j + 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2556, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2556,\"name\":\"isPossibleToCutPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1],[1,0,0],[1,1,1]]],\"expected\":true},{\"inputs\":[[[1,1,1],[1,0,1],[1,1,1]]],\"expected\":false}]}";
}
