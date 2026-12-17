package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1905 · 统计子岛屿 / Count Sub Islands · Medium
 * 配套笔记  ../LT_1905_图与网格搜索_统计子岛屿.md
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1562
 * https://leetcode.cn/problems/count-sub-islands/
 * DFS、显式栈、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-sub-islands.md
 */
public class LT1905CountSubIslands {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        return new Method1.Solution().countSubIslands(grid1, grid2);
    }

    public int countSubIslandsV2(int[][] grid1, int[][] grid2) {
        return new Method2.Solution().countSubIslands(grid1, grid2);
    }

    public int countSubIslandsV3(int[][] grid1, int[][] grid2) {
        return new Method3.Solution().countSubIslands(grid1, grid2);
    }

    /**
     * 解法 1 · DFS
     * 对 $grid2$ 的每一座岛，需判断其全部陆地是否也落在 $grid1$ 的陆地上。若对每个格子单独比对而不连通，无法以岛为单位计数。 一次 DFS（或 BFS）即可遍历一座岛，并在遍历中把 $grid2$ 置零以免重复访问；同时用 $grid1$ 对应格是否为陆地把该岛标记为合法或非法。 对整张图扫描，每遇到 $grid2$ 中仍为 $1$ 的格子便启动一次搜索，返回值累加即为子岛屿个数。时间与格数成线性。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 grid1 和 grid2 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private int[][] grid1;
            private int[][] grid2;
            private int m;
            private int n;

            public int countSubIslands(int[][] grid1, int[][] grid2) {
                m = grid1.length;
                n = grid1[0].length;
                this.grid1 = grid1;
                this.grid2 = grid2;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid2[i][j] == 1) {
                            ans += dfs(i, j);
                        }
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                // 2. 样例 1 中，观察本行执行后 ok 的变化（节选）  1 → 1 → 1 → 1。
                int ok = grid1[i][j];
                grid2[i][j] = 0;
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y] == 1) {
                        ok &= dfs(x, y);
                    }
                }
                return ok;
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * $grid2$ 的一座岛是子岛屿，当且仅当其中每个陆地格在 $grid1$ 里也是陆地。格子若不按连通块归并，就无法按岛计数。 从一块陆地递归走向下一个邻居时，一条 $1000$ 格的蛇形岛就会超出递归上限，而 $m,n≤ 500$ 容得下这条蛇。 判定只要求走完整座岛，把 $grid2$ 置零，并把 $grid1$ 对应格按位与起来。这不依赖递归返回。 因此遇到仍为 $1$ 的格子就压入显式栈。弹出后与上 $grid1$ 的值，再把四个方向上的陆地标零并入栈。每次搜索的结果累加，就是子岛屿个数。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 grid1 和 grid2 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countSubIslands(int[][] grid1, int[][] grid2) {
                int m = grid1.length, n = grid1[0].length;
                int ans = 0;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                Deque<int[]> stk = new ArrayDeque<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid2[i][j] == 1) {
                            ans += flood(grid1, grid2, stk, dirs, i, j);
                        }
                    }
                }
                return ans;
            }

            private int flood(int[][] grid1, int[][] grid2, Deque<int[]> stk, int[] dirs, int i, int j) {
                int m = grid1.length, n = grid1[0].length;
                int ok = 1;
                grid2[i][j] = 0;
                stk.push(new int[] {i, j});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    i = cur[0];
                    j = cur[1];
                    // 2. 样例 1 中，观察本行执行后 ok 的变化（节选）  1 → 1 → 1 → 1。
                    ok &= grid1[i][j];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y] == 1) {
                            grid2[x][y] = 0;
                            stk.push(new int[] {x, y});
                        }
                    }
                }
                return ok;
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * Similar to DFS, we can use BFS to explore islands in `grid2`. Starting from any unvisited land cell, we use a queue to visit all connected land cells level by level. During the traversal, we check if each cell also exists as land in `grid1`. If any cell fails this check, the island is not a sub-island, but we continue exploring to mark all cells as visited.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-sub-islands.md
     */
    public static class Method3 {
        public static class Solution {
            private boolean[][] visit;
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private int[] directions = {1, 0, -1, 0, 1};

            public int countSubIslands(int[][] grid1, int[][] grid2) {
                int ROWS = grid1.length, COLS = grid1[0].length;
                visit = new boolean[ROWS][COLS];
                int count = 0;
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid2[r][c] == 1 && !visit[r][c]) {
                            if (bfs(r, c, grid1, grid2)) {
                                count++;
                            }
                        }
                    }
                }
                return count;
            }

            private boolean bfs(int r, int c, int[][] grid1, int[][] grid2) {
                Queue<int[]> queue = new LinkedList<>();
                queue.add(new int[]{r, c});
                visit[r][c] = true;
                boolean res = true;

                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    // 2. 样例 1 中，观察本行执行后 cr 的变化（节选）  0 → 0 → 0 → 1。
                    int cr = cell[0], cc = cell[1];
                    if (grid1[cr][cc] == 0) {
                        res = false;
                    }

                    for (int i = 0; i < 4; i++) {
                        int nr = cr + directions[i], nc = cc + directions[i + 1];
                        if (nr >= 0 && nr < grid1.length && nc >= 0 && nc < grid1[0].length &&
                            grid2[nr][nc] == 1 && !visit[nr][nc]) {
                            visit[nr][nc] = true;
                            queue.add(new int[]{nr, nc});
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1905, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1905,\"name\":\"countSubIslands\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1,0,0],[0,1,1,1,1],[0,0,0,0,0],[1,0,0,0,0],[1,1,0,1,1]],[[1,1,1,0,0],[0,0,1,1,1],[0,1,0,0,0],[1,0,1,1,0],[0,1,0,1,0]]],\"expected\":3},{\"inputs\":[[[1,0,1,0,1],[1,1,1,1,1],[0,0,0,0,0],[1,1,1,1,1],[1,0,1,0,1]],[[0,0,0,0,0],[1,1,1,1,1],[0,1,0,1,0],[0,1,0,1,0],[1,0,0,0,1]]],\"expected\":2}]}";
}
