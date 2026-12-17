package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 1020 · 飞地的数量 / Number of Enclaves · Medium
 * 配套笔记  ../LT_1020_图与网格搜索_飞地的数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]] → 3
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #871
 * https://leetcode.cn/problems/number-of-enclaves/
 * DFS、BFS、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
 */
public class LT1020NumberOfEnclaves {
    public int numEnclaves(int[][] grid) {
        return new Method1.Solution().numEnclaves(grid);
    }

    public int numEnclavesV2(int[][] grid) {
        return new Method2.Solution().numEnclaves(grid);
    }

    public int numEnclavesV3(int[][] grid) {
        return new Method3.Solution().numEnclaves(grid);
    }

    /**
     * 解法 1 · DFS
     * 对每一块陆地判断是否能走到边界，最坏要对整张图反复搜索， $m,n≤ 500$ 时常数不佳。飞地是无法走到边界的陆地，其补集恰为「与边界连通的陆地」。 从四条边界上的 $1$ 出发淹没所有能走到的陆地，剩下的 $1$ 便无法离岛。 深度优先搜索即可完成淹没，最后统计网格中剩余 $1$ 的个数。 我们可以从边界上的陆地开始进行深度优先搜索，将所有与边界相连的陆地都标记为 $0$。最后，统计剩余的 $1$ 的个数，即为答案。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] grid;

            public int numEnclaves(int[][] grid) {
                // 对每一块陆地判断是否能走到边界，最坏要对整张图反复搜索， m,n\le 500 时常数不佳。飞地是无法走到边界的陆地，其补集恰为「与边界连通的陆地」。 从四条边界上的 1 出发淹没所有能走到的陆地，剩下的 1 便无法离岛。 深度优先搜索即可完成淹没，最后统计网格中剩余 1 的个数。
                this.grid = grid;
                int m = grid.length, n = grid[0].length;
                for (int j = 0; j < n; j++) {
                    for (int i : Arrays.asList(0, m - 1)) {
                        if (grid[i][j] == 1) {
                            dfs(i, j);
                        }
                    }
                }
                for (int i = 0; i < m; i++) {
                    for (int j : Arrays.asList(0, n - 1)) {
                        if (grid[i][j] == 1) {
                            dfs(i, j);
                        }
                    }
                }
                int ans = 0;
                for (int[] row : grid) {
                    for (int x : row) {
                        // 1. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += x;
                    }
                }
                return ans;
            }

            private void dfs(int i, int j) {
                grid[i][j] = 0;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; k++) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] == 1) {
                        dfs(x, y);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一从边界递归淹没陆地。贴着边界的长链会先用尽调用栈。连通性不依赖搜索顺序，也可以把边界陆地放入队列按层扩展。 队列弹出后同样把四个方向上的 $1$ 标成 $0$。四条边界处理完后，剩下的 $1$ 仍是飞地。 我们也可以使用广度优先搜索的方法，将边界上的陆地入队，然后进行广度优先搜索，将所有与边界相连的陆地都标记为 $0$。最后，统计剩余的 $1$ 的个数，即为答案。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numEnclaves(int[][] grid) {
                // 方法一从边界递归淹没陆地。贴着边界的长链会先用尽调用栈。连通性不依赖搜索顺序，也可以把边界陆地放入队列按层扩展。 队列弹出后同样把四个方向上的 1 标成 0。四条边界处理完后，剩下的 1 仍是飞地。
                int m = grid.length;
                int n = grid[0].length;
                Deque<int[]> q = new ArrayDeque<>();
                for (int j = 0; j < n; ++j) {
                    for (int i : Arrays.asList(0, m - 1)) {
                        if (grid[i][j] == 1) {
                            q.offer(new int[] {i, j});
                            grid[i][j] = 0;
                        }
                    }
                }
                for (int i = 0; i < m; ++i) {
                    for (int j : Arrays.asList(0, n - 1)) {
                        if (grid[i][j] == 1) {
                            q.offer(new int[] {i, j});
                            grid[i][j] = 0;
                        }
                    }
                }
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int i = p[0], j = p[1];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                            q.offer(new int[] {x, y});
                            grid[x][y] = 0;
                        }
                    }
                }
                int ans = 0;
                for (int[] row : grid) {
                    for (int x : row) {
                        // 2. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 显式栈
     * 飞地是到不了边界的陆地。对每一块陆地单独判断能否离岛，会在同一张图上反复搜索。 $m,n≤ 500$，补集是「与边界连通的陆地」。 从边界上的 $1$ 递归淹没时，一条贴着边界蜿蜒的陆地链会长到上千格，调用栈会先被用尽。 淹没只要求把能走到的格子标成 $0$，不依赖递归返回值。 因此用显式栈保存待淹没的格子。弹出后把四个方向上仍为 $1$ 的邻居标 $0$ 并入栈。四条边界都处理完后，网格里剩下的 $1$ 就是飞地。 从四条边界上的陆地出发，用显式栈淹没所有能走到的陆地，将其标为 $0$。最后统计网格中剩余 $1$ 的个数。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int numEnclaves(int[][] grid) {
                // 飞地是到不了边界的陆地。对每一块陆地单独判断能否离岛，会在同一张图上反复搜索。 m,n\le 500，补集是「与边界连通的陆地」。 从边界上的 1 递归淹没时，一条贴着边界蜿蜒的陆地链会长到上千格，调用栈会先被用尽。 淹没只要求把能走到的格子标成 0，不依赖递归返回值。 因此用显式栈保存待淹没的格子。弹出后把四个方向上仍为 1 的邻居标 0 并入栈。四条边界都处理完后，网格里剩下的 1 就是飞地。
                int m = grid.length, n = grid[0].length;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                Deque<int[]> stk = new ArrayDeque<>();
                for (int j = 0; j < n; j++) {
                    for (int i : Arrays.asList(0, m - 1)) {
                        if (grid[i][j] == 1) {
                            flood(grid, stk, dirs, i, j);
                        }
                    }
                }
                for (int i = 0; i < m; i++) {
                    for (int j : Arrays.asList(0, n - 1)) {
                        if (grid[i][j] == 1) {
                            flood(grid, stk, dirs, i, j);
                        }
                    }
                }
                int ans = 0;
                for (int[] row : grid) {
                    for (int x : row) {
                        // 2. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += x;
                    }
                }
                return ans;
            }

            private void flood(int[][] grid, Deque<int[]> stk, int[] dirs, int i, int j) {
                int m = grid.length, n = grid[0].length;
                grid[i][j] = 0;
                stk.push(new int[] {i, j});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    i = cur[0];
                    j = cur[1];
                    for (int k = 0; k < 4; k++) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                            grid[x][y] = 0;
                            stk.push(new int[] {x, y});
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1020, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1020,\"name\":\"numEnclaves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]],\"expected\":3},{\"inputs\":[[[0,1,1,0],[0,0,1,0],[0,0,1,0],[0,0,0,0]]],\"expected\":0}]}";
}
