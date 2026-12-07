package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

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
 * LeetCode 1102 · 得分最高的路径 / Path With Maximum Minimum Value · Medium
 * 07_图与网格搜索 / 03_最短路 · 全局 #995
 * https://leetcode.cn/problems/path-with-maximum-minimum-value/
 * 排序 + 并查集、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1102.Path%20With%20Maximum%20Minimum%20Value/README.md
 */
public class LT1102PathWithMaximumMinimumValue {
    public int maximumMinimumPath(int[][] grid) {
        return new Method1.Solution().maximumMinimumPath(grid);
    }

    public int maximumMinimumPathV2(int[][] grid) {
        return new Method2.Solution().maximumMinimumPath(grid);
    }

    /**
     * 解法 1 · 排序 + 并查集
     * 路径得分是路径上的最小格子值，要求从左上到右下最大化该值。枚举全部路径不可行。 将格子按值从大到小加入图中，并与已经加入的四邻用并查集合并。当前加入的值即「目前允许的最低分」；一旦起点与终点落入同一连通块，更小的格子尚未出现，无法再提高路径最小值，该值即为答案。 我们先将矩阵的每个元素构建一个三元组 $(v, i, j)$，其中 $v$ 表示元素值，而 $i$ 和 $j$ 分别表示元素在矩阵中的行和列。然后对这些三元组按照元素值从大到小进行排序，存放在列表 $q$ 中。 接下来，我们按顺序从 $q$ 中取出三元组，将其对应的元素值作为路径的分数，并且将该位置标记为已访问。然后我们检查该位置的上下左右四个相邻位置，如果某个相邻位置已经被访问过，那么我们就将该位置与当前位置进行合并。如果发现位置 $(0, 0)$ 和位置 $(m - 1, n - 1)$ 已经被合并，那么我们就可以直接返回当前路径的分数，即为答案。
     * 时间复杂度 O(mn(log (mn) + α(mn)))。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1102.Path%20With%20Maximum%20Minimum%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int maximumMinimumPath(int[][] grid) {
                // 路径得分是路径上的最小格子值，要求从左上到右下最大化该值。枚举全部路径不可行。 将格子按值从大到小加入图中，并与已经加入的四邻用并查集合并。当前加入的值即「目前允许的最低分」；一旦起点与终点落入同一连通块，更小的格子尚未出现，无法再提高路径最小值，该值即为答案。
                int m = grid.length, n = grid[0].length;
                p = new int[m * n];
                List<int[]> q = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        q.add(new int[] {grid[i][j], i, j});
                        p[i * n + j] = i * n + j;
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                q.sort((a, b) -> b[0] - a[0]);
                boolean[][] vis = new boolean[m][n];
                int[] dirs = {-1, 0, 1, 0, -1};
                int ans = 0;
                for (int i = 0; find(0) != find(m * n - 1); ++i) {
                    int[] t = q.get(i);
                    vis[t[1]][t[2]] = true;
                    ans = t[0];
                    for (int k = 0; k < 4; ++k) {
                        int x = t[1] + dirs[k], y = t[2] + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && vis[x][y]) {
                            p[find(x * n + y)] = find(t[1] * n + t[2]);
                        }
                    }
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 并查集与排序
     * 方法一用数组直接做路径压缩。方法二改为带按大小合并的并查集类，合并与查询接口更规整，最坏链长更短。仍按格子值从大到小加入，并在起点与终点连通时停止。
     * n=mn 个格点（即行数×列数）。按值排序 O(n log n)，并查集总 O(n·α(n))，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1102.Path%20With%20Maximum%20Minimum%20Value/README.md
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
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public void union(int a, int b) {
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
            public int maximumMinimumPath(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                UnionFind uf = new UnionFind(m * n);
                List<int[]> q = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        q.add(new int[] {grid[i][j], i, j});
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                q.sort((a, b) -> b[0] - a[0]);
                boolean[][] vis = new boolean[m][n];
                int[] dirs = {-1, 0, 1, 0, -1};
                int ans = 0;
                for (int i = 0; uf.find(0) != uf.find(m * n - 1); ++i) {
                    int[] t = q.get(i);
                    vis[t[1]][t[2]] = true;
                    ans = t[0];
                    for (int k = 0; k < 4; ++k) {
                        int x = t[1] + dirs[k], y = t[2] + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && vis[x][y]) {
                            // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
                            uf.union(x * n + y, t[1] * n + t[2]);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 优先队列、并查集、队列
     * 先把关系映射到代表元，再对代表元做合并或比较。候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/12-Backtracking-And-DFS/Type-3-FloodFill/1102-path-with-maximum-minimum-value/src/Solution4.java
     */
    public static class Method3 {
        public static class Solution {

            private int rows;
            private int cols;
            public static final int[][] DIRECTIONS = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

            public int maximumMinimumPath(int[][] A) {
                this.rows = A.length;
                this.cols = A[0].length;

                boolean[][] visited = new boolean[rows][cols];

                // [坐标，数值]
                PriorityQueue<int[]> maxHeap = new PriorityQueue<>((o1, o2) -> -o1[1] + o2[1]);
                maxHeap.offer(new int[]{0, A[0][0]});
                visited[0][0] = true;

                int res = Math.min(A[0][0], A[rows - 1][cols - 1]);
                while (!maxHeap.isEmpty()) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    int[] front = maxHeap.poll();
                    int currentX = front[0] / cols;
                    int currentY = front[0] % cols;

                    res = Math.min(res, front[1]);
                    if (currentX == rows - 1 && currentY == cols - 1) {
                        return res;
                    }

                    for (int[] direction : DIRECTIONS) {
                        int newX = currentX + direction[0];
                        int newY = currentY + direction[1];
                        if (inArea(newX, newY) && !visited[newX][newY]) {
                            maxHeap.offer(new int[]{newX * cols + newY, A[newX][newY]});
                            visited[newX][newY] = true;
                        }
                    }
                }
                return -1;
            }

            private boolean inArea(int x, int y) {
                return x >= 0 && x < rows && y >= 0 && y < cols;
            }

            /**
             * 最基本的并查集实现（只加了路径压缩，不维护连通分量的个数）
             */
            private class UnionFind {

                private int[] parent;

                public UnionFind(int n) {
                    this.parent = new int[n];
                    for (int i = 0; i < n; i++) {
                        parent[i] = i;
                    }
                }

                public int find(int x) {
                    while (x != parent[x]) {
                        parent[x] = parent[parent[x]];
                        x = parent[x];
                    }
                    return x;
                }

                public void union(int x, int y) {
                    int rootX = find(x);
                    int rootY = find(y);
                    if (rootX == rootY) {
                        return;
                    }

                    parent[rootX] = rootY;
                }

                public boolean isConnected(int x, int y) {
                    return find(x) == find(y);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1102, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1102,\"name\":\"maximumMinimumPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[5,4,5],[1,2,6],[7,4,6]]],\"expected\":4},{\"inputs\":[[[2,2,1,2,2,2],[1,2,2,2,1,2]]],\"expected\":2},{\"inputs\":[[[3,4,6,3,4],[0,2,1,1,7],[8,8,3,2,7],[3,2,4,9,8],[4,1,2,0,0],[4,6,5,4,3]]],\"expected\":3}]}";
}
