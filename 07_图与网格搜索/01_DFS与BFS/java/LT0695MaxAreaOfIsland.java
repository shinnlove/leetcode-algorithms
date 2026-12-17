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
 * LeetCode 695 · 岛屿的最大面积 / Max Area of Island · Medium
 * 配套笔记  ../LT_0695_图与网格搜索_岛屿的最大面积.md
 * 每个连通块还要累计面积。
 * 手算样例 2（参数列表 → 参考结果）  [[[0,0,0,0,0,0,0,0]]] → 0
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #235
 * https://leetcode.cn/problems/max-area-of-island/
 * DFS、广度优先搜索、并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0695.Max%20Area%20of%20Island/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
 */
public class LT0695MaxAreaOfIsland {
    public int maxAreaOfIsland(int[][] grid) {
        return new Method1.Solution().maxAreaOfIsland(grid);
    }

    public int maxAreaOfIslandV2(int[][] grid) {
        return new Method2.Solution().maxAreaOfIsland(grid);
    }

    public int maxAreaOfIslandV3(int[][] grid) {
        return new Method3.Solution().maxAreaOfIsland(grid);
    }

    /**
     * 解法 1 · DFS
     * 岛屿面积是四连通陆地格数，求最大。每个格子至多访问一次。 遇到陆地就 DFS，把格子改成 $0$ 并累加四向递归结果。对所有起点取最大。 我们可以遍历每一个格子 $(i, j)$，从每个格子开始进行深度优先搜索，如果搜索到的格子是陆地，就将当前格子标记为已访问，并且继续搜索上、下、左、右四个方向的格子。搜索结束后，计算标记的陆地的数量，即为岛屿的面积。我们找出最大的岛屿面积即为答案。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0695.Max%20Area%20of%20Island/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] grid;

            public int maxAreaOfIsland(int[][] grid) {
                // 岛屿面积是四连通陆地格数，求最大。每个格子至多访问一次。 遇到陆地就 DFS，把格子改成 0 并累加四向递归结果。对所有起点取最大。
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 1. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                        ans = Math.max(ans, dfs(i, j));
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                if (grid[i][j] == 0) {
                    return 0;
                }
                int ans = 1;
                grid[i][j] = 0;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        ans += dfs(x, y);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * An island is a group of connected `1`s. To find the maximum area, we explore each island completely and count how many cells it has. Using Breadth First Search (`bfs`): - Start from a land cell (`1`) - Visit all connected land cells level by level - Count each visited cell as part of the island - Mark cells as `0` to avoid revisiting - Track the largest island size found
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
     */
    public static class Method2 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private static final int[][] directions = {{1, 0}, {-1, 0},
                                                       {0, 1}, {0, -1}};

            public int maxAreaOfIsland(int[][] grid) {
                int ROWS = grid.length, COLS = grid[0].length;
                int area = 0;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] == 1) {
                            // 2. area 是滚动维护的历史最大值。新候选 bfs(grid, r, c) 不能改进时保留原值。
                            area = Math.max(area, bfs(grid, r, c));
                        }
                    }
                }

                return area;
            }

            private int bfs(int[][] grid, int r, int c) {
                Queue<int[]> q = new LinkedList<>();
                grid[r][c] = 0;
                q.add(new int[]{r, c});
                int res = 1;

                while (!q.isEmpty()) {
                    int[] node = q.poll();
                    // 3. 样例 1 中，观察本行执行后 row 的变化（节选）  0 → 0 → 1 → 1。
                    int row = node[0], col = node[1];

                    for (int[] dir : directions) {
                        int nr = row + dir[0], nc = col + dir[1];
                        if (nr >= 0 && nc >= 0 && nr < grid.length &&
                            nc < grid[0].length && grid[nr][nc] == 1) {
                            q.add(new int[]{nr, nc});
                            grid[nr][nc] = 0;
                            res++;
                        }
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 并查集
     * Think of each land cell (`1`) as a node in a graph. If two land cells are adjacent (up, down, left, right), they belong to the same island. Using Disjoint Set Union (Union-Find): - Each land cell starts as its own component - When two neighboring land cells are found, we union them - The size of a connected component represents the area of that island - Track the maximum component size This approach is useful when you want …
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
     */
    public static class Method3 {
        public static class DSU {
            private int[] Parent, Size;

            public DSU(int n) {
                Parent = new int[n + 1];
                Size = new int[n + 1];
                for (int i = 0; i <= n; i++) {
                    Parent[i] = i;
                    Size[i] = 1;
                }
            }

            public int find(int node) {
                if (node != Parent[node]) {
                    Parent[node] = find(Parent[node]);
                }
                return Parent[node];
            }

            public boolean union(int u, int v) {
                int pu = find(u);
                int pv = find(v);
                if (pu == pv) return false;
                if (Size[pu] >= Size[pv]) {
                    Size[pu] += Size[pv];
                    Parent[pv] = pu;
                } else {
                    Size[pv] += Size[pu];
                    Parent[pu] = pv;
                }
                return true;
            }

            public int getSize(int node) {
                return Size[find(node)];
            }
        }

        public static class Solution {
            public int maxAreaOfIsland(int[][] grid) {
                int ROWS = grid.length;
                int COLS = grid[0].length;
                DSU dsu = new DSU(ROWS * COLS);

                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
                int area = 0;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] == 1) {
                            for (int[] d : directions) {
                                // 2. 样例 1 中，观察本行执行后 nr 的变化（节选）  1 → -1 → 0 → 0。
                                int nr = r + d[0];
                                int nc = c + d[1];
                                if (nr >= 0 && nc >= 0 && nr < ROWS &&
                                    nc < COLS && grid[nr][nc] == 1) {
                                    dsu.union(r * COLS + c, nr * COLS + nc);
                                }
                            }
                            // 3. area 是滚动维护的历史最大值。新候选 dsu.getSize(r * COLS + c) 不能改进时保留原值。
                            area = Math.max(area, dsu.getSize(r * COLS + c));
                        }
                    }
                }

                return area;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(695, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":695,\"name\":\"maxAreaOfIsland\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,1,1,0,1,0,0,0,0,0,0,0,0],[0,1,0,0,1,1,0,0,1,0,1,0,0],[0,1,0,0,1,1,0,0,1,1,1,0,0],[0,0,0,0,0,0,0,0,0,0,1,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,0,0,0,0,0,0,1,1,0,0,0,0]]],\"expected\":6},{\"inputs\":[[[0,0,0,0,0,0,0,0]]],\"expected\":0},{\"inputs\":[[[1,0,0,1],[0,1,1,0],[1,1,1,1],[0,1,0,1]]],\"expected\":8},{\"inputs\":[[[0,1,0,1],[1,1,0,1],[0,1,1,0],[0,1,0,1]]],\"expected\":6},{\"inputs\":[[[0,0,0,1],[0,0,1,1],[1,1,1,0],[1,0,0,1]]],\"expected\":7},{\"inputs\":[[[1,0,0,1],[1,0,0,0],[1,0,0,1],[0,1,0,1]]],\"expected\":3},{\"inputs\":[[[1,0,1,0],[1,0,1,0],[1,1,1,1],[1,1,0,1]]],\"expected\":11},{\"inputs\":[[[1,0,0,0],[1,1,0,1],[0,1,0,0],[0,1,1,0]]],\"expected\":6},{\"inputs\":[[[1,0,1,1],[1,1,0,1],[0,1,1,0],[1,0,0,1]]],\"expected\":5},{\"inputs\":[[[0,1,1,1],[1,0,1,0],[0,1,0,1],[1,0,0,0]]],\"expected\":4},{\"inputs\":[[[0,0,1,1],[1,1,0,0],[1,0,1,0],[1,1,0,0]]],\"expected\":5},{\"inputs\":[[[0,1,0,1],[0,0,0,0],[0,1,1,0],[1,1,0,0]]],\"expected\":4},{\"inputs\":[[[0,1,0,0],[1,1,0,1],[0,1,1,0],[1,1,0,1]]],\"expected\":7},{\"inputs\":[[[0,0,0,1],[1,1,1,1],[1,0,1,1],[0,1,1,1]]],\"expected\":11},{\"inputs\":[[[1,1,1,1],[0,1,0,1],[0,1,0,1],[0,1,1,0]]],\"expected\":10},{\"inputs\":[[[0,0,0,1],[1,1,1,1],[0,1,1,1],[1,1,0,1]]],\"expected\":11},{\"inputs\":[[[1,0,0,0],[0,1,0,1],[0,0,0,1],[1,0,1,0]]],\"expected\":2},{\"inputs\":[[[1,0,0,1],[0,1,0,1],[0,0,0,0],[0,1,0,1]]],\"expected\":2},{\"inputs\":[[[1,0,1,0],[0,0,1,0],[1,0,1,1],[0,0,1,1]]],\"expected\":6},{\"inputs\":[[[1,1,1,1],[1,0,0,0],[0,0,1,0],[1,1,1,0]]],\"expected\":5},{\"inputs\":[[[1,0,0,0],[0,0,1,0],[1,1,1,0],[1,0,0,0]]],\"expected\":5},{\"inputs\":[[[1,1,0,1],[1,1,1,0],[1,1,0,1],[0,0,1,1]]],\"expected\":7},{\"inputs\":[[[1,0,1,1],[0,0,0,1],[1,0,0,1],[1,1,1,1]]],\"expected\":9},{\"inputs\":[[[1,1,0,0],[1,0,1,1],[1,0,0,1],[0,0,0,0]]],\"expected\":4},{\"inputs\":[[[1,1,0,1],[1,0,0,0],[0,0,1,1],[0,0,1,1]]],\"expected\":4},{\"inputs\":[[[1,0,0,0],[1,1,1,0],[1,1,0,0],[1,0,0,1]]],\"expected\":7},{\"inputs\":[[[0,1,0,0],[1,0,1,1],[0,0,1,0],[1,1,1,1]]],\"expected\":7},{\"inputs\":[[[1,1,1,0],[1,0,1,0],[0,1,0,1],[1,0,1,0]]],\"expected\":5},{\"inputs\":[[[0,1,1,0],[1,0,0,1],[1,1,1,1],[1,1,1,0]]],\"expected\":9},{\"inputs\":[[[0,0,0,1],[1,0,1,0],[1,0,1,0],[0,1,0,0]]],\"expected\":2},{\"inputs\":[[[0,0,0,0],[0,0,0,0],[1,1,1,0],[0,0,0,1]]],\"expected\":3},{\"inputs\":[[[0,1,0,1],[1,0,0,1],[0,0,1,0],[1,0,1,1]]],\"expected\":3},{\"inputs\":[[[0,1,1,0],[1,0,1,0],[0,0,1,0],[0,1,0,1]]],\"expected\":4},{\"inputs\":[[[0,1,0,0],[0,0,0,1],[0,0,1,0],[0,1,0,1]]],\"expected\":1}]}";
}
