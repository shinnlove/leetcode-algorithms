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
 * LeetCode 934 · 最短的桥 / Shortest Bridge · Medium
 * 配套笔记  ../LT_0934_图与网格搜索_最短的桥.md
 * 先找一座岛，再多源 BFS 找连接距离。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → 1
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #319
 * https://leetcode.cn/problems/shortest-bridge/
 * DFS + BFS、并查集 + 广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0934.Shortest%20Bridge/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-bridge.md
 */
public class LT0934ShortestBridge {
    public int shortestBridge(int[][] grid) {
        return new Method1.Solution().shortestBridge(grid);
    }

    public int shortestBridgeV2(int[][] grid) {
        return new Method2.Solution().shortestBridge(grid);
    }

    /**
     * 解法 1 · DFS + BFS
     * 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 恰有两座岛，最少翻转次数等于两岛之间的最短距离。先 DFS 把其中一座岛全部入队并标成已访，再从这圈陆地向外 BFS 扩张水域；第一次碰到另一座岛时的层数即为答案。 题目求解的是最小翻转次数，使得两个岛屿相连，实际上等价于求解两个岛屿之间的最短距离。 因此，我们可以先通过 DFS 将其中一个岛屿的所有点找出来，放到一个队列 $q$ 中。然后通过 BFS 一层层向外扩展，直至碰到另一个岛屿，此时将当前扩展的层数作为答案返回即可。 在 DFS 和 BFS 搜索的过程中，我们直接将已经访问过的点标记为 $2$，这样就不会重复访问。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为矩阵的行数或列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0934.Shortest%20Bridge/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private int[] dirs = {-1, 0, 1, 0, -1};
            private Deque<int[]> q = new ArrayDeque<>();
            private int[][] grid;
            private int n;

            public int shortestBridge(int[][] grid) {
                // 恰有两座岛，最少翻转次数等于两岛之间的最短距离。先 DFS 把其中一座岛全部入队并标成已访，再从这圈陆地向外 BFS 扩张水域；第一次碰到另一座岛时的层数即为答案。
                this.grid = grid;
                n = grid.length;
                for (int i = 0, x = 1; i < n && x == 1; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            dfs(i, j);
                            x = 0;
                            break;
                        }
                    }
                }
                int ans = 0;
                while (true) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int i = q.size(); i > 0; --i) {
                        int[] p = q.pollFirst();
                        for (int k = 0; k < 4; ++k) {
                            int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                            if (x >= 0 && x < n && y >= 0 && y < n) {
                                if (grid[x][y] == 1) {
                                    return ans;
                                }
                                if (grid[x][y] == 0) {
                                    grid[x][y] = 2;
                                    q.offer(new int[] {x, y});
                                }
                            }
                        }
                    }
                    ++ans;
                }
            }

            private void dfs(int i, int j) {
                grid[i][j] = 2;
                q.offer(new int[] {i, j});
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 1) {
                        dfs(x, y);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 并查集 + 广度优先搜索
     * A Disjoint Set Union (DSU) data structure can identify connected components. By scanning the grid and unioning adjacent land cells, we naturally group cells into their respective islands. Once we know which cells belong to the first island (tracked during the initial union phase), we start BFS from the boundary cells of that island. As we expand, we union newly visited cells with the first island. When a union operation con…
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-bridge.md
     */
    public static class Method2 {
        public static class DSU {
            private int[] parent, rank;

            public DSU(int n) {
                parent = new int[n];
                rank = new int[n];
                for (int i = 0; i < n; i++) parent[i] = i;
                Arrays.fill(rank, 1);
            }

            public int find(int node) {
                if (parent[node] != node) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    parent[node] = find(parent[node]);
                }
                return parent[node];
            }

            public boolean union(int u, int v) {
                int pu = find(u), pv = find(v);
                if (pu == pv) return false;

                if (rank[pv] > rank[pu]) {
                    int temp = pu;
                    pu = pv;
                    pv = temp;
                }
                parent[pv] = pu;
                rank[pu] += rank[pv];
                return true;
            }
        }

        public static class Solution {
            private int n;
            private int idx(int r, int c) {
                return r * n + c + 1;
            }

            public int shortestBridge(int[][] grid) {
                n = grid.length;
                int[][] direct = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
                DSU dsu = new DSU(n * n + 1);
                Queue<int[]> q = new LinkedList<>();


                int firstIsland = -1;
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < n; c++) {
                        if (grid[r][c] == 1) {
                            // 2. 样例 1 中，观察本行执行后 firstIsland 的变化（节选）  2 → 3。
                            firstIsland = dsu.find(idx(r, c));
                            if (c + 1 < n && grid[r][c + 1] == 1)
                                dsu.union(idx(r, c), idx(r, c + 1));
                            if (r + 1 < n && grid[r + 1][c] == 1)
                                dsu.union(idx(r, c), idx(r + 1, c));
                        }
                    }
                }

                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < n; c++) {
                        if (grid[r][c] == 1 && dsu.find(idx(r, c)) == firstIsland) {
                            for (int[] d : direct) {
                                int nr = r + d[0], nc = c + d[1];
                                if (nr >= 0 && nc >= 0 && nr < n && nc < n && grid[nr][nc] == 0) {
                                    q.offer(new int[]{r, c});
                                    break;
                                }
                            }
                        }
                    }
                }

                int res = 0;
                while (!q.isEmpty()) {
                    for (int i = q.size(); i > 0; i--) {
                        int[] cell = q.poll();
                        int r = cell[0], c = cell[1];

                        for (int[] d : direct) {
                            int nr = r + d[0], nc = c + d[1];
                            if (nr >= 0 && nc >= 0 && nr < n && nc < n) {
                                if (grid[nr][nc] == 1 && dsu.union(idx(r, c), idx(nr, nc))) {
                                    return res;
                                }
                                if (grid[nr][nc] == 0) {
                                    grid[nr][nc] = 1;
                                    dsu.union(idx(r, c), idx(nr, nc));
                                    q.offer(new int[]{nr, nc});
                                }
                            }
                        }
                    }
                    res++;
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 广度优先搜索
     * We can use BFS for both phases: identifying the first island and expanding to find the bridge. This avoids the recursive overhead of DFS and may be preferable for very large islands. The first BFS explores all connected land cells starting from the first land cell found, marking them as visited. The second BFS then expands from all boundary cells of the first island simultaneously, searching for the second island.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-bridge.md
     */
    public static class Method3 {
        public static class Solution {
            public int shortestBridge(int[][] grid) {
                int N = grid.length;
                int[][] direct = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
                Queue<int[]> q2 = new LinkedList<>();

                boolean found = false;
                for (int r = 0; r < N; r++) {
                    if (found) break;
                    for (int c = 0; c < N; c++) {
                        if (grid[r][c] == 1) {
                            Queue<int[]> q1 = new LinkedList<>();
                            q1.offer(new int[]{r, c});
                            grid[r][c] = 2;

                            while (!q1.isEmpty()) {
                                int[] cell = q1.poll();
                                int x = cell[0], y = cell[1];
                                q2.offer(new int[]{x, y});

                                for (int[] d : direct) {
                                    // 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 0 → 1 → -1。
                                    int nx = x + d[0], ny = y + d[1];
                                    if (nx >= 0 && ny >= 0 && nx < N && ny < N && grid[nx][ny] == 1) {
                                        grid[nx][ny] = 2;
                                        q1.offer(new int[]{nx, ny});
                                    }
                                }
                            }
                            found = true;
                            break;
                        }
                    }
                }

                int res = 0;
                while (!q2.isEmpty()) {
                    for (int i = q2.size(); i > 0; i--) {
                        int[] cell = q2.poll();
                        int x = cell[0], y = cell[1];

                        for (int[] d : direct) {
                            int nx = x + d[0], ny = y + d[1];

                            if (nx >= 0 && ny >= 0 && nx < N && ny < N) {
                                if (grid[nx][ny] == 1) return res;
                                if (grid[nx][ny] == 0) {
                                    grid[nx][ny] = 2;
                                    q2.offer(new int[]{nx, ny});
                                }
                            }
                        }
                    }
                    res++;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(934, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":934,\"name\":\"shortestBridge\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,0]]],\"expected\":1},{\"inputs\":[[[0,1,0],[0,0,0],[0,0,1]]],\"expected\":2},{\"inputs\":[[[1,1,1,1,1],[1,0,0,0,1],[1,0,1,0,1],[1,0,0,0,1],[1,1,1,1,1]]],\"expected\":1}]}";
}
