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
 * LeetCode 1254 · 统计封闭岛屿的数目 / Number of Closed Islands · Medium
 * 配套笔记  ../LT_1254_图与网格搜索_统计封闭岛屿的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,1,1,1,1,1,0],[1,0,0,0,0,1,1,0],[1,0,1,0,1,1,1,0],[1,0,0,0,0,1,0,1],[1,1,1,1,1,1,1,0]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #794
 * https://leetcode.cn/problems/number-of-closed-islands/
 * DFS、并查集、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1254.Number%20of%20Closed%20Islands/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-closed-islands.md
 */
public class LT1254NumberOfClosedIslands {
    public int closedIsland(int[][] grid) {
        return new Method1.Solution().closedIsland(grid);
    }

    public int closedIslandV2(int[][] grid) {
        return new Method2.Solution().closedIsland(grid);
    }

    public int closedIslandV3(int[][] grid) {
        return new Method3.Solution().closedIsland(grid);
    }

    /**
     * 解法 1 · DFS
     * 封闭岛是不碰边界的陆地连通块。 $m,n ≤ 100$，洪水填充即可。从每块未访陆地 DFS，途中把格子改成水以免重复；若整块都在内部则计数加一。 返回值用与运算汇合「当前格不在边界」与所有邻居的结果。现场修改兼作访问标记。 遍历矩阵，对于每个陆地，我们进行深度优先搜索，找到与其相连的所有陆地，然后判断是否存在边界上的陆地，如果存在，则不是封闭岛屿，否则是封闭岛屿，答案加一。 最后返回答案即可。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1254.Number%20of%20Closed%20Islands/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] grid;

            public int closedIsland(int[][] grid) {
                // 封闭岛是不碰边界的陆地连通块。 m,n \le 100，洪水填充即可。从每块未访陆地 DFS，途中把格子改成水以免重复；若整块都在内部则计数加一。 返回值用与运算汇合「当前格不在边界」与所有邻居的结果。现场修改兼作访问标记。
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 0) {
                            ans += dfs(i, j);
                        }
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 0 → 0 → 1。
                int res = i > 0 && i < m - 1 && j > 0 && j < n - 1 ? 1 : 0;
                grid[i][j] = 1;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 0) {
                        res &= dfs(x, y);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * DFS 依赖递归栈与现场改图。并查集把相邻陆地连成块，边界格子再与虚拟节点相连；统计根等于自身且未连到虚拟点的陆地即可。迭代合并避免递归，语义仍是「不与边界连通的陆地块」。 我们可以用并查集维护每一块连通的陆地。 遍历矩阵，如果当前位置是在边界上，我们将其与虚拟节点 $m × n$ 连接。如果当前位置是陆地，我们将其与下方和右方的陆地连接。 接着，我们再次遍历矩阵，对于每一块陆地，如果其根节点就是本身，那么答案加一。 最后返回答案即可。
     * 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1254.Number%20of%20Closed%20Islands/README.md
     */
    public static class Method2 {
        public static class UnionFind {
            private int[] p;
            private int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // DFS 依赖递归栈与现场改图。并查集把相邻陆地连成块，边界格子再与虚拟节点相连；统计根等于自身且未连到虚拟点的陆地即可。迭代合并避免递归，语义仍是「不与边界连通的陆地块」。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public void union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 1 → 2 → 3。
                int pa = find(a), pb = find(b);
                if (pa != pb) {
                    if (size[pa] > size[pb]) {
                        p[pb] = pa;
                        size[pa] += size[pb];
                    } else {
                        p[pa] = pb;
                        size[pb] += size[pa];
                    }
                }
            }
        }

        public static class Solution {
            public int closedIsland(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                UnionFind uf = new UnionFind(m * n + 1);
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                            uf.union(i * n + j, m * n);
                        }
                        if (grid[i][j] == 0) {
                            if (i + 1 < m && grid[i + 1][j] == 0) {
                                uf.union(i * n + j, (i + 1) * n + j);
                            }
                            if (j + 1 < n && grid[i][j + 1] == 0) {
                                uf.union(i * n + j, i * n + j + 1);
                            }
                        }
                    }
                }
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 0 && uf.find(i * n + j) == i * n + j) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * BFS provides an iterative alternative to `dfs` for exploring islands. Starting from a land cell, we use a queue to visit all connected land cells level by level. While exploring, if any neighbor would take us out of bounds, we know the island is not closed. We track this with a flag and only count the island if it never touched the boundary.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-closed-islands.md
     */
    public static class Method3 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
            private int ROWS, COLS;
            private boolean[][] visit;

            public int closedIsland(int[][] grid) {
                ROWS = grid.length;
                COLS = grid[0].length;
                visit = new boolean[ROWS][COLS];
                int res = 0;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] == 0 && !visit[r][c]) {
                            if (bfs(grid, r, c)) res++;
                        }
                    }
                }
                return res;
            }

            private boolean bfs(int[][] grid, int r, int c) {
                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[]{r, c});
                visit[r][c] = true;
                boolean isClosed = true;

                while (!q.isEmpty()) {
                    int[] cell = q.poll();
                    int x = cell[0], y = cell[1];

                    for (int[] d : directions) {
                        // 2. 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 0 → 1 → -1。
                        int nx = x + d[0], ny = y + d[1];
                        if (nx < 0 || ny < 0 || nx >= ROWS || ny >= COLS) {
                            isClosed = false;
                            continue;
                        }
                        if (grid[nx][ny] == 1 || visit[nx][ny]) continue;
                        visit[nx][ny] = true;
                        q.offer(new int[]{nx, ny});
                    }
                }
                return isClosed;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1254, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1254,\"name\":\"closedIsland\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1,1,1,1,1,0],[1,0,0,0,0,1,1,0],[1,0,1,0,1,1,1,0],[1,0,0,0,0,1,0,1],[1,1,1,1,1,1,1,0]]],\"expected\":2},{\"inputs\":[[[0,0,1,0,0],[0,1,0,1,0],[0,1,1,1,0]]],\"expected\":1},{\"inputs\":[[[1,1,1,1,1,1,1],[1,0,0,0,0,0,1],[1,0,1,1,1,0,1],[1,0,1,0,1,0,1],[1,0,1,1,1,0,1],[1,0,0,0,0,0,1],[1,1,1,1,1,1,1]]],\"expected\":2}]}";
}
