package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;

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
 * LeetCode 1631 · 最小体力消耗路径 / Path With Minimum Effort · Medium
 * 配套笔记  ../LT_1631_图与网格搜索_最小体力消耗路径.md
 * 给定体力阈值后判断可达。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,2],[3,8,2],[5,3,5]]] → 2
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #418
 * https://leetcode.cn/problems/path-with-minimum-effort/
 * 并查集、二分查找 + BFS、堆优化的 Dijkstra 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
 */
public class LT1631PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        return new Method1.Solution().minimumEffortPath(heights);
    }

    public int minimumEffortPathV2(int[][] heights) {
        return new Method2.Solution().minimumEffortPath(heights);
    }

    public int minimumEffortPathV3(int[][] heights) {
        return new Method3.Solution().minimumEffortPath(heights);
    }

    /**
     * 解法 1 · 并查集
     * 路径代价是相邻高度差的最大值，求左上到右下的最小可能代价。若二分答案，每次还要搜连通性；也可以把格子当点、高度差当边权，按权从小到大连边。 并查集按边权升序合并，一旦起点与终点连通，当前边权即为最小瓶颈。 先收集四连通边并排序，再依次 $union$，用 $connected(0,mn-1)$ 作为停止条件。 对于本题，我们可以把每个格子当做图的一个节点，把相邻两个格子的高度差绝对值当做边的权重，因此本题是求解从最左上角的节点到最右下角的节点的连通性问题。 我们先构建一个边集，然后按照边的权重从小到大进行排序，逐个添加边，直到最左上角的节点和最右下角的节点连通为止，此时的边的权重就是题目的最小体力消耗值。
     * 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // 路径代价是相邻高度差的最大值，求左上到右下的最小可能代价。若二分答案，每次还要搜连通性；也可以把格子当点、高度差当边权，按权从小到大连边。 并查集按边权升序合并，一旦起点与终点连通，当前边权即为最小瓶颈。 先收集四连通边并排序，再依次 \texttt{union}，用 \texttt{connected}(0,mn-1) 作为停止条件。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }

            public boolean connected(int a, int b) {
                return find(a) == find(b);
            }
        }

        public static class Solution {
            public int minimumEffortPath(int[][] heights) {
                int m = heights.length, n = heights[0].length;
                UnionFind uf = new UnionFind(m * n);
                List<int[]> edges = new ArrayList<>();
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {1, 0, 1};
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k = 0; k < 2; ++k) {
                            int x = i + dirs[k], y = j + dirs[k + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n) {
                                // 3. 样例 1 中，观察本行执行后 d 的变化（节选）  2 → 1 → 6 → 0。
                                int d = Math.abs(heights[i][j] - heights[x][y]);
                                edges.add(new int[] {d, i * n + j, x * n + y});
                            }
                        }
                    }
                }
                Collections.sort(edges, (a, b) -> a[0] - b[0]);
                for (int[] e : edges) {
                    uf.union(e[1], e[2]);
                    if (uf.connected(0, m * n - 1)) {
                        return e[0];
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 二分查找 + BFS
     * 方法一需要排序全部边。代价 $h$ 可行当且仅当只走差值 $≤ h$ 的边能从起点到达终点，该判定关于 $h$ 单调。 在 $[0,10^6]$ 上二分 $h$，每次 BFS 检验，从而不必维护并查集。 我们注意到，如果一个路径的最大体力消耗值为 $x$，那么对于任意 $y > x$，该路径也是满足条件的，这存在着单调性，因此我们可以使用二分查找的方法，找到最小的满足条件的体力消耗值。 我们定义二分查找的左边界 $l=0$，右边界 $r=10^6$，每次取 $mid=(l+r)/2$，然后使用 BFS 判断是否存在一条从左上角到右下角的路径，使得路径上相邻节点的高度差绝对值都不大于 $mid$，如果存在，那么说明 $mid$ 还有可能是最小的满足条件的体力消耗值，因此令 $r=mid$，否则令 $l=mid+1$。
     * 时间复杂度 O(mn log M)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数，而 M 是二维数组中的最大值，本题中 M=10^6。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumEffortPath(int[][] heights) {
                // 方法一需要排序全部边。代价 h 可行当且仅当只走差值 \le h 的边能从起点到达终点，该判定关于 h 单调。 在 [0,10^6] 上二分 h，每次 BFS 检验，从而不必维护并查集。
                int l = 0, r = 1000000;
                while (l < r) {
                    // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  500000 → 250000 → 125000 → 62500。
                    int mid = (l + r) >> 1;
                    if (check(heights, mid)) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }

            private boolean check(int[][] heights, int h) {
                int m = heights.length, n = heights[0].length;
                boolean[][] vis = new boolean[m][n];
                Deque<int[]> q = new ArrayDeque<>();
                q.add(new int[] {0, 0});
                // 2. 记录已访问的位置 0, 0。若其他路径也能到达这里，需要判断标记的有效期。
                vis[0][0] = true;
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int i = p[0], j = p[1];
                    if (i == m - 1 && j == n - 1) {
                        return true;
                    }
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]
                            && Math.abs(heights[x][y] - heights[i][j]) <= h) {
                            q.add(new int[] {x, y});
                            // 3. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[x][y] = true;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 堆优化的 Dijkstra 算法
     * 前两法分别依赖全局排序或反复搜图。把边权看成「走到邻格后的新瓶颈」，则是最短路，只是松弛用 $max$ 而非加法。 堆优化 Dijkstra 维护到各格的最小瓶颈 $dist$，弹出时向四邻松弛 $max(t,\lvert h_i-h_j \rvert)$，终点即为答案。 我们可以把每个格子当做图的一个节点，把相邻两个格子的高度差绝对值当做边的权重，因此本题是求解从最左上角的节点到最右下角的节点的最短路径问题。 我们用优先队列（堆）来存储节点，每次从优先队列（堆）中取出权重最小的节点，然后更新其相邻节点的权重，如果相邻节点的权重发生了改变，那么就把该节点加入优先队列（堆）中。当优先队列（堆）为空时，说明我们已经找到了最短路径。
     * 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumEffortPath(int[][] heights) {
                // 前两法分别依赖全局排序或反复搜图。把边权看成「走到邻格后的新瓶颈」，则是最短路，只是松弛用 \max 而非加法。 堆优化 Dijkstra 维护到各格的最小瓶颈 dist，弹出时向四邻松弛 \max(t,\lvert h_i-h_j \rvert)，终点即为答案。
                int m = heights.length, n = heights[0].length;
                int[][] dist = new int[m][n];
                for (int[] row : dist) {
                    Arrays.fill(row, 1 << 30);
                }
                dist[0][0] = 0;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                pq.offer(new int[] {0, 0, 0});
                while (!pq.isEmpty()) {
                    int[] p = pq.poll();
                    int t = p[0], i = p[1], j = p[2];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n) {
                            // 2. 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 2 → 1 → 6。
                            int d = Math.max(t, Math.abs(heights[x][y] - heights[i][j]));
                            if (d < dist[x][y]) {
                                dist[x][y] = d;
                                pq.offer(new int[] {d, x, y});
                            }
                        }
                    }
                }
                return dist[m - 1][n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1631, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1631,\"name\":\"minimumEffortPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,2],[3,8,2],[5,3,5]]],\"expected\":2},{\"inputs\":[[[1,2,3],[3,8,4],[5,3,5]]],\"expected\":1},{\"inputs\":[[[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]],\"expected\":0}]}";
}
