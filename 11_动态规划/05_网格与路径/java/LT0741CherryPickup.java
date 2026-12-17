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
 * LeetCode 741 · 摘樱桃 / Cherry Pickup · Hard
 * 配套笔记  ../LT_0741_动态规划_摘樱桃.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,-1],[1,0,-1],[1,1,1]]] → 5
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #833
 * https://leetcode.cn/problems/cherry-pickup/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0741.Cherry%20Pickup/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup.md
 */
public class LT0741CherryPickup {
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
     * 要从起点走到终点再走回，格子至多 $50$，两条路径分别搜索状态过多。同一格子的樱桃只能摘一次，分开走两次难以处理重叠。 往返等价于两人同时从起点各走 $k$ 步：步数相同则列由行决定，状态可压成 $(k,i_1,i_2)$。两人落到同一格时樱桃只加一次，障碍格不可达。 $f[k][i_1][i_2]$ 由上一步行号 $i_1$ 或 $i_1-1$、 $i_2$ 或 $i_2-1$ 转移，加上当前格的樱桃。答案为 $max(0, f[2n-2][n-1][n-1])$。 根据题目描述，玩家从 $(0, 0)$ 出发，到达 $(n-1, n-1)$ 后，又重新返回到起始点 $(0, 0)$，我们可以视为玩家两次从 $(0, 0)$ 出发，到达 $(n-1, n-1)$。 因此，我们定义 $f[k][i_1][i_2]$ 表示两次都走了 $k$ 步，分别到达 $(i_1, k-i_1)$ 和 $(i_2, k-i_2)$ 时，能够摘到的最多樱桃数。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 表示网格的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0741.Cherry%20Pickup/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int cherryPickup(int[][] grid) {
                // 要从起点走到终点再走回，格子至多 50，两条路径分别搜索状态过多。同一格子的樱桃只能摘一次，分开走两次难以处理重叠。 往返等价于两人同时从起点各走 k 步：步数相同则列由行决定，状态可压成 (k,i_1,i_2)。两人落到同一格时樱桃只加一次，障碍格不可达。 f[k][i_1][i_2] 由上一步行号 i_1 或 i_1-1、 i_2 或 i_2-1 转移，加上当前格的樱桃。答案为 \max(0, f[2n-2][n-1][n-1])。
                int n = grid.length;
                int[][][] f = new int[n * 2][n][n];
                f[0][0][0] = grid[0][0];
                for (int k = 1; k < n * 2 - 1; ++k) {
                    for (int i1 = 0; i1 < n; ++i1) {
                        for (int i2 = 0; i2 < n; ++i2) {
                            // 1. 样例 1 中，观察本行执行后 j1 的变化（节选）  1 → 1 → 1 → 0。
                            int j1 = k - i1, j2 = k - i2;
                            f[k][i1][i2] = Integer.MIN_VALUE;
                            if (j1 < 0 || j1 >= n || j2 < 0 || j2 >= n || grid[i1][j1] == -1
                                || grid[i2][j2] == -1) {
                                continue;
                            }
                            int t = grid[i1][j1];
                            if (i1 != i2) {
                                t += grid[i2][j2];
                            }
                            for (int x1 = i1 - 1; x1 <= i1; ++x1) {
                                for (int x2 = i2 - 1; x2 <= i2; ++x2) {
                                    if (x1 >= 0 && x2 >= 0) {
                                        // 2. 写入 f[k][i1][i2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                        f[k][i1][i2] = Math.max(f[k][i1][i2], f[k - 1][x1][x2] + t);
                                    }
                                }
                            }
                        }
                    }
                }
                return Math.max(0, f[n * 2 - 2][n - 1][n - 1]);
            }
        }
    }

    /**
     * 解法 2 · 递归
     * Instead of thinking about one person going from the top-left to the bottom-right and then back, we can simulate two people starting from the top-left and moving simultaneously toward the bottom-right. Since both paths must eventually reach the destination, we track their positions using four variables `(r1, c1)` and `(r2, c2)`. At each step, both move either down or right, giving us 4 combinations of moves. When they land o…
     * 时间: O(16 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup.md
     */
    public static class Method2 {
        public static class Solution {
            public int cherryPickup(int[][] grid) {
                int n = grid.length;
                return Math.max(0, dfs(0, 0, 0, 0, grid, n));
            }

            private int dfs(int r1, int c1, int r2, int c2, int[][] grid, int n) {
                if (r1 >= n || c1 >= n || r2 >= n || c2 >= n || grid[r1][c1] == -1 || grid[r2][c2] == -1)
                    return -1000;

                if (r1 == n - 1 && c1 == n - 1 && r2 == n - 1 && c2 == n - 1)
                    // 1. 需要交出的状态是 grid[r1][c1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return grid[r1][c1];

                int res = dfs(r1 + 1, c1, r2 + 1, c2, grid, n);
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = Math.max(res, dfs(r1 + 1, c1, r2, c2 + 1, grid, n));
                res = Math.max(res, dfs(r1, c1 + 1, r2 + 1, c2, grid, n));
                // 3. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 1 → 2。
                res = Math.max(res, dfs(r1, c1 + 1, r2, c2 + 1, grid, n));
                res += grid[r1][c1] + grid[r2][c2];
                if (r1 == r2 && c1 == c2) res -= grid[r1][c1];
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems since the same combination of positions can be reached through different paths. By storing the results of each state `(r1, c1, r2, c2)` in a 4D memoization table, we avoid redundant calculations. This transforms the exponential time complexity into polynomial time.
     * 时间: O(n ^ 4) 空间: O(n ^ 4)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup.md
     */
    public static class Method3 {
        public static class Solution {
            int n;
            int[][][][] dp;
            int[][] grid;

            public int cherryPickup(int[][] grid) {
                this.n = grid.length;
                this.grid = grid;
                dp = new int[n][n][n][n];
                for (int a = 0; a < n; a++)
                    for (int b = 0; b < n; b++)
                        for (int c = 0; c < n; c++)
                            for (int d = 0; d < n; d++)
                                dp[a][b][c][d] = Integer.MIN_VALUE;
                return Math.max(0, dfs(0, 0, 0, 0));
            }

            private int dfs(int r1, int c1, int r2, int c2) {
                if (r1 >= n || c1 >= n || r2 >= n || c2 >= n ||
                    grid[r1][c1] == -1 || grid[r2][c2] == -1) {
                    return -1000;
                }
                if (r1 == n - 1 && c1 == n - 1 && r2 == n - 1 && c2 == n - 1) {
                    // 1. 需要交出的状态是 grid[r1][c1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return grid[r1][c1];
                }
                if (dp[r1][c1][r2][c2] != Integer.MIN_VALUE) {
                    // 2. 需要交出的状态是 dp[r1][c1][r2][c2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[r1][c1][r2][c2];
                }
                int res = dfs(r1 + 1, c1, r2 + 1, c2);
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = Math.max(res, dfs(r1 + 1, c1, r2, c2 + 1));
                res = Math.max(res, dfs(r1, c1 + 1, r2 + 1, c2));
                // 4. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 2 → 2。
                res = Math.max(res, dfs(r1, c1 + 1, r2, c2 + 1));
                res += grid[r1][c1] + grid[r2][c2];
                if (r1 == r2 && c1 == c2) res -= grid[r1][c1];
                dp[r1][c1][r2][c2] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(741, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":741,\"name\":\"cherryPickup\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,-1],[1,0,-1],[1,1,1]]],\"expected\":5},{\"inputs\":[[[1,1,-1],[1,-1,1],[-1,1,1]]],\"expected\":0}]}";
}
