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
 * LeetCode 2812 · 找出最安全路径 / Find the Safest Path in a Grid · Medium
 * 配套笔记  ../LT_2812_图与网格搜索_找出最安全路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,0],[0,0,0],[0,0,1]]] → 0
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #562
 * https://leetcode.cn/problems/find-the-safest-path-in-a-grid/
 * 多源 BFS + 排序 + 并查集、Multi Source BFS + Dijkstra's Algorithm、Multi Source BFS + Dijkstra's Algorithm (Overwriting the Input)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2812.Find%20the%20Safest%20Path%20in%20a%20Grid/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-safest-path-in-a-grid.md
 */
public class LT2812FindTheSafestPathInAGrid {
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        return new Method1.Solution().maximumSafenessFactor(grid);
    }

    public int maximumSafenessFactorV2(int[][] grid) {
        return new Method2.Solution().maximumSafenessFactor(grid);
    }

    public int maximumSafenessFactorV3(int[][] grid) {
        return new Method3.Solution().maximumSafenessFactor(grid);
    }

    /**
     * 解法 1 · 多源 BFS + 排序 + 并查集
     * 路径安全系数是其上到最近小偷的最小距离，要求最大化该值。先从所有小偷做多源 BFS 得到每格距离，再按距离从大到小把格子加入并查集；一旦起点与终点连通，当前距离即为最优安全系数。 我们可以先找出所有小偷的位置，然后从这些位置开始进行多源 BFS，得到每个位置到小偷的最短距离，然后按照距离从大到小排序，将每个位置逐个加入并查集，如果最终起点和终点在同一个连通分量中，那么当前距离就是答案。
     * 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2812.Find%20the%20Safest%20Path%20in%20a%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumSafenessFactor(List<List<Integer>> grid) {
                // 路径安全系数是其上到最近小偷的最小距离，要求最大化该值。先从所有小偷做多源 BFS 得到每格距离，再按距离从大到小把格子加入并查集；一旦起点与终点连通，当前距离即为最优安全系数。
                int n = grid.size();
                if (grid.get(0).get(0) == 1 || grid.get(n - 1).get(n - 1) == 1) {
                    return 0;
                }
                Deque<int[]> q = new ArrayDeque<>();
                int[][] dist = new int[n][n];
                final int inf = 1 << 30;
                for (int[] d : dist) {
                    Arrays.fill(d, inf);
                }
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid.get(i).get(j) == 1) {
                            dist[i][j] = 0;
                            q.offer(new int[] {i, j});
                        }
                    }
                }
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int i = p[0], j = p[1];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < n && y >= 0 && y < n && dist[x][y] == inf) {
                            dist[x][y] = dist[i][j] + 1;
                            q.offer(new int[] {x, y});
                        }
                    }
                }
                List<int[]> t = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        t.add(new int[] {dist[i][j], i, j});
                    }
                }
                t.sort((a, b) -> Integer.compare(b[0], a[0]));
                UnionFind uf = new UnionFind(n * n);
                for (int[] p : t) {
                    int d = p[0], i = p[1], j = p[2];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < n && y >= 0 && y < n && dist[x][y] >= d) {
                            uf.union(i * n + j, x * n + y);
                        }
                    }
                    if (uf.find(0) == uf.find(n * n - 1)) {
                        return d;
                    }
                }
                return 0;
            }
        }

        public static class UnionFind {
            public int[] p;
            public int n;

            public UnionFind(int n) {
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                this.n = n;
            }

            public boolean union(int a, int b) {
                int pa = find(a);
                int pb = find(b);
                if (pa == pb) {
                    return false;
                }
                p[pa] = pb;
                --n;
                return true;
            }

            public int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · Multi Source BFS + Dijkstra's Algorithm
     * The safeness factor of a path is the minimum distance to any thief along that path. We want to maximize this minimum. First, we need to know the distance from every cell to the nearest thief, which we can compute using multi-source BFS from all thief positions. Then, finding the safest path becomes a modified shortest path problem where we maximize the minimum edge weight along the path, which Dijkstra's algorithm with a ma…
     * 时间: O(n ^ 2 log n) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-safest-path-in-a-grid.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumSafenessFactor(int[][] grid) {
                int N = grid.length;
                int[][] minDist = precompute(grid, N);
                PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                boolean[][] visit = new boolean[N][N];

                maxHeap.offer(new int[]{minDist[0][0], 0, 0});
                visit[0][0] = true;

                while (!maxHeap.isEmpty()) {
                    int[] curr = maxHeap.poll();
                    int dist = curr[0], r = curr[1], c = curr[2];

                    if (r == N - 1 && c == N - 1) {
                        return dist;
                    }

                    for (int[] dir : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                        int r2 = r + dir[0], c2 = c + dir[1];
                        if (inBounds(r2, c2, N) && !visit[r2][c2]) {
                            visit[r2][c2] = true;
                            int dist2 = Math.min(dist, minDist[r2][c2]);
                            maxHeap.offer(new int[]{dist2, r2, c2});
                        }
                    }
                }
                return 0;
            }

            private int[][] precompute(int[][] grid, int N) {
                int[][] minDist = new int[N][N];
                for (int[] row : minDist) Arrays.fill(row, -1);
                Queue<int[]> q = new LinkedList<>();

                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) {
                        if (grid[r][c] == 1) {
                            q.offer(new int[]{r, c, 0});
                            minDist[r][c] = 0;
                        }
                    }
                }

                while (!q.isEmpty()) {
                    int[] curr = q.poll();
                    // 样例 1 中，观察本行执行后 r 的变化（节选）  0 → 2 → 1 → 0。
                    int r = curr[0], c = curr[1], dist = curr[2];

                    for (int[] dir : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                        int r2 = r + dir[0], c2 = c + dir[1];
                        if (inBounds(r2, c2, N) && minDist[r2][c2] == -1) {
                            minDist[r2][c2] = dist + 1;
                            q.offer(new int[]{r2, c2, dist + 1});
                        }
                    }
                }
                return minDist;
            }

            private boolean inBounds(int r, int c, int N) {
                return r >= 0 && c >= 0 && r < N && c < N;
            }
        }
    }

    /**
     * 解法 3 · Multi Source BFS + Dijkstra's Algorithm (Overwriting the Input)
     * This approach is identical to the previous one but optimizes space by reusing the input grid to store the precomputed minimum distances. Additionally, it uses a `safeFactor` array to track the best safeness factor found so far for each cell, allowing us to skip cells if we have already found a better path to them.
     * 时间: O(n ^ 2 log n) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-safest-path-in-a-grid.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumSafenessFactor(int[][] grid) {
                int N = grid.length;
                int[][] minDist = new int[N][N];
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] directions = {0, 1, 0, -1, 0};

                Queue<Integer> q = new LinkedList<>();
                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) {
                        if (grid[r][c] == 1) {
                            // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,8]。
                            q.offer(r * N + c);
                            minDist[r][c] = 0;
                        } else {
                            minDist[r][c] = -1;
                        }
                    }
                }

                while (!q.isEmpty()) {
                    int node = q.poll();
                    int r = node / N, c = node % N;
                    for (int i = 0; i < 4; i++) {
                        int r2 = r + directions[i], c2 = c + directions[i + 1];
                        if (r2 >= 0 && c2 >= 0 && r2 < N && c2 < N && minDist[r2][c2] == -1) {
                            minDist[r2][c2] = minDist[r][c] + 1;
                            q.offer(r2 * N + c2);
                        }
                    }
                }

                PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
                int[] safeFactor = new int[N * N];
                Arrays.fill(safeFactor, -1);
                safeFactor[0] = minDist[0][0];
                maxHeap.offer(new int[]{safeFactor[0], 0});

                while (!maxHeap.isEmpty()) {
                    int[] top = maxHeap.poll();
                    int dist = top[0], node = top[1];
                    int r = node / N, c = node % N;
                    if (r == N - 1 && c == N - 1) {
                        return dist;
                    }
                    if (safeFactor[node] > dist) {
                        continue;
                    }

                    for (int i = 0; i < 4; i++) {
                        int r2 = r + directions[i], c2 = c + directions[i + 1];
                        int node2 = r2 * N + c2;
                        if (r2 >= 0 && c2 >= 0 && r2 < N && c2 < N) {
                            int dist2 = Math.min(dist, minDist[r2][c2]);
                            if (dist2 > safeFactor[node2]) {
                                safeFactor[node2] = dist2;
                                maxHeap.offer(new int[]{dist2, node2});
                            }
                        }
                    }
                }
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2812, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2812,\"name\":\"maximumSafenessFactor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,0],[0,0,0],[0,0,1]]],\"expected\":0},{\"inputs\":[[[0,0,1],[0,0,0],[0,0,0]]],\"expected\":2},{\"inputs\":[[[0,0,0,1],[0,0,0,0],[0,0,0,0],[1,0,0,0]]],\"expected\":2}]}";
}
