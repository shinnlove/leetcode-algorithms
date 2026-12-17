package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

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
 * LeetCode 1976 · 到达目的地的方案数 / Number of Ways to Arrive at Destination · Medium
 * 配套笔记  ../LT_1976_图与网格搜索_到达目的地的方案数.md
 * 手算样例 1（参数列表 → 参考结果）  [7,[[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]] → 4
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #597
 * https://leetcode.cn/problems/number-of-ways-to-arrive-at-destination/
 * 朴素 Dijkstra 算法、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1976.Number%20of%20Ways%20to%20Arrive%20at%20Destination/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1976.%20Number%20of%20Ways%20to%20Arrive%20at%20Destination
 */
public class LT1976NumberOfWaysToArriveAtDestination {
    public int countPaths(int n, int[][] roads) {
        return new Method1.Solution().countPaths(n, roads);
    }

    public int countPathsV2(int n, int[][] roads) {
        return new Method2.Solution().countPaths(n, roads);
    }

    /**
     * 解法 1 · 朴素 Dijkstra 算法
     * 既要最短路又要统计条数。 $n≤ 200$，朴素 Dijkstra 的 $O(n^2)$ 可接受，不必堆优化。 松弛时若找到更短距离则重置方案数为来源点数；若距离相同则累加。终点方案数对 $10^9+7$ 取模。 我们定义以下几个数组，其中： - `g` 表示图的邻接矩阵，`g[i][j]` 表示点 `i` 到点 `j` 的最短路径长度，初始时全部为 $\infty$，而 `g[0][0]` 为 $0$；然后我们遍历 `roads`，将 `g[u][v]` 和 `g[v][u]` 更新为 `t`； - `dist[i]` 表示从起点到点 `i` 的最短路径长度，初始时全部为 $\infty$，而 `dist[0]` 为 $0$； - `f[i]` 表示从起点到点 `i` 的最短路径的条数，初始时全部为 $0$，而 `f[0]` 为 $1$； - `vis[i]` 表示点 `i` 是否已经被访问过，初始时全部为 `False`。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为点的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1976.Number%20of%20Ways%20to%20Arrive%20at%20Destination/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPaths(int n, int[][] roads) {
                // 既要最短路又要统计条数。 n\le 200，朴素 Dijkstra 的 O(n^2) 可接受，不必堆优化。 松弛时若找到更短距离则重置方案数为来源点数；若距离相同则累加。终点方案数对 10^9+7 取模。
                final long inf = Long.MAX_VALUE / 2;
                final int mod = (int) 1e9 + 7;
                long[][] g = new long[n][n];
                for (long[] e : g) {
                    Arrays.fill(e, inf);
                }
                for (int[] r : roads) {
                    int u = r[0], v = r[1], t = r[2];
                    g[u][v] = t;
                    g[v][u] = t;
                }
                g[0][0] = 0;
                long[] dist = new long[n];
                Arrays.fill(dist, inf);
                dist[0] = 0;
                long[] f = new long[n];
                f[0] = 1;
                boolean[] vis = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    int t = -1;
                    for (int j = 0; j < n; ++j) {
                        if (!vis[j] && (t == -1 || dist[j] < dist[t])) {
                            t = j;
                        }
                    }
                    // 1. 记录已访问的位置 t。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[t] = true;
                    for (int j = 0; j < n; ++j) {
                        if (j == t) {
                            continue;
                        }
                        // 2. 样例 1 中，观察本行执行后 ne 的变化（节选）  2 → 4611686018427387903 → 4611686018427387903 → 5。
                        long ne = dist[t] + g[t][j];
                        if (dist[j] > ne) {
                            dist[j] = ne;
                            f[j] = f[t];
                        } else if (dist[j] == ne) {
                            f[j] = (f[j] + f[t]) % mod;
                        }
                    }
                }
                return (int) f[n - 1];
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 时间 O((／V／ + ／E／)log ／V／)，空间 O(／E／ + ／V／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1976.%20Number%20of%20Ways%20to%20Arrive%20at%20Destination
     */
    public static class Method2 {
        public static class Solution {
          public int countPaths(int n, int[][] roads) {
            List<Pair<Integer, Integer>>[] graph = new List[n];

            for (int i = 0; i < n; i++)
              graph[i] = new ArrayList<>();

            for (int[] road : roads) {
              final int u = road[0];
              final int v = road[1];
              final int w = road[2];
              graph[u].add(new Pair<>(v, w));
              graph[v].add(new Pair<>(u, w));
            }

            return dijkstra(graph, 0, n - 1);
          }

          private int dijkstra(List<Pair<Integer, Integer>>[] graph, int src, int dst) {
            final int MOD = 1_000_000_007;
            long[] ways = new long[graph.length];
            Arrays.fill(ways, 0);
            long[] dist = new long[graph.length];
            Arrays.fill(dist, Long.MAX_VALUE);

            ways[src] = 1;
            dist[src] = 0;
            Queue<Pair<Long, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingLong(Pair::getKey)) {
                  { offer(new Pair<>(dist[src], src)); }
                };

            while (!minHeap.isEmpty()) {
              final long d = minHeap.peek().getKey();
              final int u = minHeap.poll().getValue();
              // 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (d > dist[u])
                continue;
              for (Pair<Integer, Integer> pair : graph[u]) {
                final int v = pair.getKey();
                final int w = pair.getValue();
                if (d + w < dist[v]) {
                  dist[v] = d + w;
                  ways[v] = ways[u];
                  minHeap.offer(new Pair<>(dist[v], v));
                } else if (d + w == dist[v]) {
                  ways[v] += ways[u];
                  ways[v] %= MOD;
                }
              }
            }

            return (int) ways[dst];
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 堆序图搜索 O((V+E)log(V+E+1)) 时间，邻接与堆空间 O(V+E)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1901_2000/s1976_number_of_ways_to_arrive_at_destination/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private int dijkstra(int[][] roads, int n) {
                long mod = (int) 1e9 + 7L;
                Queue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(l -> l[1]));
                long[] ways = new long[n];
                long[] dist = new long[n];
                Arrays.fill(dist, (long) 1e18);
                dist[0] = 0;
                ways[0] = 1;
                ArrayList<long[]>[] graph = new ArrayList[n];
                for (int i = 0; i < graph.length; i++) {
                    graph[i] = new ArrayList<>();
                }
                for (int[] road : roads) {
                    graph[road[0]].add(new long[] {road[1], road[2]});
                    graph[road[1]].add(new long[] {road[0], road[2]});
                }
                pq.add(new long[] {0, 0});
                if (!pq.isEmpty()) {
                    while (!pq.isEmpty()) {
                        long[] ele = pq.remove();
                        // 样例 1 中，观察本行执行后 dis 的变化（节选）  0 → 2 → 5 → 5。
                        long dis = ele[1];
                        long node = ele[0];
                        for (long[] e : graph[(int) node]) {
                            long wt = e[1];
                            long adjNode = e[0];
                            if (wt + dis < dist[(int) adjNode]) {
                                dist[(int) adjNode] = wt + dis;
                                ways[(int) adjNode] = ways[(int) node];
                                pq.add(new long[] {adjNode, dist[(int) adjNode]});
                            } else if (wt + dis == dist[(int) adjNode]) {
                                ways[(int) adjNode] = (ways[(int) node] + ways[(int) adjNode]) % mod;
                            }
                        }
                    }
                }
                return (int) ways[n - 1];
            }

            public int countPaths(int n, int[][] roads) {
                return dijkstra(roads, n);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1976, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1976,\"name\":\"countPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7,[[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]],\"expected\":4},{\"inputs\":[2,[[1,0,10]]],\"expected\":1}]}";
}
