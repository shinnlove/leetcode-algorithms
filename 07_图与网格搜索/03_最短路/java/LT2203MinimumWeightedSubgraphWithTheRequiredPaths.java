package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.List;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.ArrayList;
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
 * LeetCode 2203 · 包含要求路径的最小带权子图 / Minimum Weighted Subgraph With the Required Paths · Hard
 * 配套笔记  ../LT_2203_图与网格搜索_包含要求路径的最小带权子图.md
 * 手算样例 1（参数列表 → 参考结果）  [6,[[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]],0,1,5] → 9
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1290
 * https://leetcode.cn/problems/minimum-weighted-subgraph-with-the-required-paths/
 * 堆
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2203.%20Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths
 */
public class LT2203MinimumWeightedSubgraphWithTheRequiredPaths {
    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
        return new Method1.Solution().minimumWeight(n, edges, src1, src2, dest);
    }

    /**
     * 解法 1 · 堆
     * 时间 O(／V／log ／E／)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2203.%20Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths
     */
    public static class Method1 {
        public static class Solution {
          public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
            List<Pair<Integer, Integer>>[] graph = new List[n];
            List<Pair<Integer, Integer>>[] reversedGraph = new List[n];

            for (int i = 0; i < n; ++i) {
              graph[i] = new ArrayList<>();
              reversedGraph[i] = new ArrayList<>();
            }

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              final int w = edge[2];
              graph[u].add(new Pair<>(v, w));
              reversedGraph[v].add(new Pair<>(u, w));
            }

            long[] fromSrc1 = dijkstra(graph, src1);
            long[] fromSrc2 = dijkstra(graph, src2);
            long[] fromDest = dijkstra(reversedGraph, dest);
            long ans = MAX;

            for (int i = 0; i < n; ++i) {
              if (fromSrc1[i] == MAX || fromSrc2[i] == MAX || fromDest[i] == MAX)
                continue;
              ans = Math.min(ans, fromSrc1[i] + fromSrc2[i] + fromDest[i]);
            }

            return ans == MAX ? -1 : ans;
          }

          private static long MAX = (long) 1e10;

          private long[] dijkstra(List<Pair<Integer, Integer>>[] graph, int src) {
            long[] dist = new long[graph.length];
            Arrays.fill(dist, MAX);

            dist[src] = 0;
            Queue<Pair<Long, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingLong(Pair::getKey)) {
                  {
                    offer(new Pair<>(dist[src], src)); // (d, u)
                  }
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
                  minHeap.offer(new Pair<>(dist[v], v));
                }
              }
            }

            return dist;
          }
        }
    }


    /**
     * 解法 2 · 枚举三条最短路的交汇点
     * 需要一张同时包含 $src_1 \to dest$ 与 $src_2 \to dest$ 的子图，且权和最小。分别取两条最短路再并起来，会在交汇之前重复计权，也不保证全局最优。 $n, m ≤ 10^5$，不能枚举子图。 两条路径最终都到达 $dest$，因此必有某个交汇点 $p$（可以就是 $dest$）。最优子图由三条最短路拼成： $src_1 \to p$、 $src_2 \to p$ 以及 $p \to dest$。 为此在原图上从 $src_1$、 $src_2$ 各跑一次 Dijkstra，再把边反向后从 $dest$ 跑一次，得到 $d_1$、 $d_2$、 $d_3$。枚举每个点作为 $p$，取 $d_1[p]+d_2[p]+d_3[p]$ 的最小值；若仍为无穷则不存在。
     * 时间复杂度 O(m log n)。其中 m 表示数组 edges 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2203.Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final Long INF = Long.MAX_VALUE;

            public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
                List<Pair<Integer, Long>>[] g = new List[n];
                List<Pair<Integer, Long>>[] rg = new List[n];
                for (int i = 0; i < n; ++i) {
                    g[i] = new ArrayList<>();
                    rg[i] = new ArrayList<>();
                }
                for (int[] e : edges) {
                    // 1. 样例 1 中，观察本行执行后 f 的变化（节选）  0 → 0 → 1 → 1。
                    int f = e[0], t = e[1];
                    long w = e[2];
                    g[f].add(new Pair<>(t, w));
                    rg[t].add(new Pair<>(f, w));
                }
                long[] d1 = dijkstra(g, src1);
                long[] d2 = dijkstra(g, src2);
                long[] d3 = dijkstra(rg, dest);
                long ans = -1;
                for (int i = 0; i < n; ++i) {
                    if (d1[i] == INF || d2[i] == INF || d3[i] == INF) {
                        continue;
                    }
                    long t = d1[i] + d2[i] + d3[i];
                    if (ans == -1 || ans > t) {
                        ans = t;
                    }
                }
                return ans;
            }

            private long[] dijkstra(List<Pair<Integer, Long>>[] g, int u) {
                int n = g.length;
                long[] dist = new long[n];
                Arrays.fill(dist, INF);
                dist[u] = 0;
                PriorityQueue<Pair<Long, Integer>> q
                    = new PriorityQueue<>(Comparator.comparingLong(Pair::getKey));
                q.offer(new Pair<>(0L, u));
                while (!q.isEmpty()) {
                    Pair<Long, Integer> p = q.poll();
                    long d = p.getKey();
                    u = p.getValue();
                    // 2. 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d > dist[u]) {
                        continue;
                    }
                    for (Pair<Integer, Long> e : g[u]) {
                        int v = e.getKey();
                        long w = e.getValue();
                        if (dist[v] > dist[u] + w) {
                            dist[v] = dist[u] + w;
                            q.offer(new Pair<>(dist[v], v));
                        }
                    }
                }
                return dist;
            }
        }
    }


    /**
     * 解法 3 · 优先队列、位异或、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2203_minimum_weighted_subgraph_with_the_required_paths/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
                List<int[]>[] graph = new List[n];
                long[][] weight = new long[3][n];
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < 3; j++) {
                        weight[j][i] = Long.MAX_VALUE;
                    }
                    graph[i] = new ArrayList<>();
                }
                for (int[] e : edges) {
                    graph[e[0]].add(new int[] {e[1], e[2]});
                }
                Queue<Node> queue = new PriorityQueue<>(Comparator.comparingLong(node -> node.weight));
                queue.offer(new Node(0, src1, 0));
                weight[0][src1] = 0;
                queue.offer(new Node(1, src2, 0));
                weight[1][src2] = 0;
                while (!queue.isEmpty()) {
                    Node curr = queue.poll();
                    if (curr.vertex == dest && curr.index == 2) {
                        return curr.weight;
                    }
                    for (int[] next : graph[curr.vertex]) {
                        if (curr.index == 2 && weight[curr.index][next[0]] > curr.weight + next[1]) {
                            weight[curr.index][next[0]] = curr.weight + next[1];
                            queue.offer(new Node(curr.index, next[0], weight[curr.index][next[0]]));
                        } else if (weight[curr.index][next[0]] > curr.weight + next[1]) {
                            weight[curr.index][next[0]] = curr.weight + next[1];
                            queue.offer(new Node(curr.index, next[0], weight[curr.index][next[0]]));
                            if (weight[curr.index ^ 1][next[0]] != Long.MAX_VALUE
                                    && weight[curr.index][next[0]] + weight[curr.index ^ 1][next[0]]
                                            < weight[2][next[0]]) {
                                weight[2][next[0]] =
                                        weight[curr.index][next[0]] + weight[curr.index ^ 1][next[0]];
                                queue.offer(new Node(2, next[0], weight[2][next[0]]));
                            }
                        }
                    }
                }
                return -1;
            }

            private static class Node {
                int index;
                int vertex;
                long weight;

                Node(int index, int vertex, long weight) {
                    this.index = index;
                    this.vertex = vertex;
                    this.weight = weight;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2203, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2203,\"name\":\"minimumWeight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]],0,1,5],\"expected\":9},{\"inputs\":[3,[[0,1,1],[2,1,1]],0,1,2],\"expected\":-1}]}";
}
