package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.List;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 1928 · 规定时间内到达终点的最小花费 / Minimum Cost to Reach Destination in Time · Hard
 * 配套笔记  ../LT_1928_图与网格搜索_规定时间内到达终点的最小花费.md
 * 手算样例 1（参数列表 → 参考结果）  [30,[[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]],[5,1,2,20,20,3]] → 11
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #891
 * https://leetcode.cn/problems/minimum-cost-to-reach-destination-in-time/
 * 动态规划、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1928.Minimum%20Cost%20to%20Reach%20Destination%20in%20Time/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1928.%20Minimum%20Cost%20to%20Reach%20Destination%20in%20Time
 */
public class LT1928MinimumCostToReachDestinationInTime {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        return new Method1.Solution().minCost(maxTime, edges, passingFees);
    }

    public int minCostV2(int maxTime, int[][] edges, int[] passingFees) {
        return new Method2.Solution().minCost(maxTime, edges, passingFees);
    }

    /**
     * 解法 1 · 动态规划
     * 边权含时间与过路费两维，最短路若只优化费用会超时限，只优化时间则费用不是最小。 $maxTime≤ 1000$、 $n≤ 1000$，可用时间作为一层 DP。 令 $f[i][j]$ 为恰好用时 $i$ 到达城市 $j$ 的最小费用。按时间升序，对每条边做一次松弛，相当于在「时间—城市」图上的最短路。 终点在所有可行时间上取最小费用，不存在则返回 $-1$。 我们定义 $f[i][j]$ 表示经过 $i$ 分钟，从城市 $0$ 到达城市 $j$ 的最小花费。初始时 $f[0][0] = passingFees[0]$，其余的 $f[0][j] = +\infty$。 接下来，我们在 $[1, maxTime]$ 的时间范围内，遍历所有的边，对于每一条边 $(x, y, t)$，如果 $t ≤ i$，那么我们：
     * 时间复杂度 O(maxTime(m + n))，空间复杂度 O(maxTime n)。其中 m 和 n 分别是边的数量和城市的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1928.Minimum%20Cost%20to%20Reach%20Destination%20in%20Time/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCost(int maxTime, int[][] edges, int[] passingFees) {
                // 边权含时间与过路费两维，最短路若只优化费用会超时限，只优化时间则费用不是最小。 maxTime\le 1000、 n\le 1000，可用时间作为一层 DP。 令 f[i][j] 为恰好用时 i 到达城市 j 的最小费用。按时间升序，对每条边做一次松弛，相当于在「时间—城市」图上的最短路。 终点在所有可行时间上取最小费用，不存在则返回 -1。
                int m = maxTime, n = passingFees.length;
                int[][] f = new int[m + 1][n];
                final int inf = 1 << 30;
                for (int[] g : f) {
                    Arrays.fill(g, inf);
                }
                f[0][0] = passingFees[0];
                for (int i = 1; i <= m; ++i) {
                    for (int[] e : edges) {
                        int x = e[0], y = e[1], t = e[2];
                        if (t <= i) {
                            // 1. 写入 f[i][x] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][x] = Math.min(f[i][x], f[i - t][y] + passingFees[x]);
                            f[i][y] = Math.min(f[i][y], f[i - t][x] + passingFees[y]);
                        }
                    }
                }
                // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = inf;
                for (int i = 0; i <= m; ++i) {
                    // 3. ans 是滚动维护的历史最小值。新候选 f[i][n - 1] 不能改进时保留原值。
                    ans = Math.min(ans, f[i][n - 1]);
                }
                return ans == inf ? -1 : ans;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 时间 O((／V／ + ／E／)log ／V／)，空间 O(／E／ + ／V／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1928.%20Minimum%20Cost%20to%20Reach%20Destination%20in%20Time
     */
    public static class Method2 {
        public static class Solution {
          public int minCost(int maxTime, int[][] edges, int[] passingFees) {
            final int n = passingFees.length;
            List<Pair<Integer, Integer>>[] graph = new List[n];
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              final int t = edge[2];
              graph[u].add(new Pair<>(v, t));
              graph[v].add(new Pair<>(u, t));
            }

            return dijkstra(graph, 0, n - 1, maxTime, passingFees);
          }

          private int dijkstra(List<Pair<Integer, Integer>>[] graph, int src, int dst, int maxTime,
                               int[] passingFees) {
            int[] cost = new int[graph.length]; // cost[i] := the minimum cost to reach the i-th city
            int[] dist = new int[graph.length]; // dist[i] := the minimum distance to reach the i-th city
            Arrays.fill(cost, Integer.MAX_VALUE);
            Arrays.fill(dist, maxTime + 1);

            cost[0] = passingFees[0];
            dist[0] = 0;
            Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0])) {
              { offer(new int[] {cost[src], dist[src], src}); } // (cost[u], dist[u], u)
            };

            while (!minHeap.isEmpty()) {
              final int currCost = minHeap.peek()[0];
              final int d = minHeap.peek()[1];
              final int u = minHeap.poll()[2];
              if (u == dst)
                return cost[dst];
              if (d > dist[u] && currCost > cost[u])
                continue;
              for (Pair<Integer, Integer> pair : graph[u]) {
                final int v = pair.getKey();
                final int w = pair.getValue();
                if (d + w > maxTime)
                  continue;
                // Go from x -> y
                if (currCost + passingFees[v] < cost[v]) {
                  cost[v] = currCost + passingFees[v];
                  dist[v] = d + w;
                  minHeap.offer(new int[] {cost[v], dist[v], v});
                } else if (d + w < dist[v]) {
                  dist[v] = d + w;
                  minHeap.offer(new int[] {currCost + passingFees[v], dist[v], v});
                }
              }
            }

            return -1;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、哈希表、队列
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1901_2000/s1928_minimum_cost_to_reach_destination_in_time/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minCost(int maxTime, int[][] edges, int[] passingFees) {
                final PriorityQueue<Tuple> pq =
                        new PriorityQueue<>((a, b) -> a.cost == b.cost ? a.time - b.time : a.cost - b.cost);
                final int n = passingFees.length;
                final int[] minTime = new int[n];
                Arrays.fill(minTime, Integer.MAX_VALUE);
                final Graph graph = new Graph();
                for (final int[] edge : edges) {
                    graph.addEdge(edge[0], edge[1], edge[2]);
                }
                pq.offer(new Tuple(0, passingFees[0], 0));
                while (!pq.isEmpty()) {
                    final Tuple curr = pq.poll();
                    if (curr.time <= maxTime && curr.time < minTime[curr.node]) {
                        minTime[curr.node] = curr.time;
                        if (curr.node == n - 1) {
                            return curr.cost;
                        }
                        for (final Edge edge : graph.getEdges(curr.node)) {
                            final int time = curr.time + edge.weight;
                            if (time > maxTime || time >= minTime[edge.dst]) {
                                continue;
                            }
                            pq.offer(new Tuple(edge.dst, curr.cost + passingFees[edge.dst], time));
                        }
                    }
                }
                return -1;
            }

            private static class Graph {
                private final Map<Integer, List<Edge>> edges = new HashMap<>();

                private void addEdge(final int src, final int dst, final int weight) {
                    // 只有第一次遇到键 src 才创建并写入 edges，后续操作都复用同一份值。
                    this.edges.computeIfAbsent(src, k -> new ArrayList<>()).add(new Edge(dst, weight));
                    this.edges.computeIfAbsent(dst, k -> new ArrayList<>()).add(new Edge(src, weight));
                }

                private List<Edge> getEdges(final int node) {
                    return this.edges.getOrDefault(node, new ArrayList<>());
                }
            }

            private static final class Edge {
                private final int dst;
                private final int weight;

                private Edge(final int dst, final int weight) {
                    this.dst = dst;
                    this.weight = weight;
                }
            }

            private static class Tuple {
                private final int node;
                private final int cost;
                private final int time;

                private Tuple(final int node, final int cost, final int time) {
                    this.node = node;
                    this.cost = cost;
                    this.time = time;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1928, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1928,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[30,[[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]],[5,1,2,20,20,3]],\"expected\":11},{\"inputs\":[29,[[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]],[5,1,2,20,20,3]],\"expected\":48},{\"inputs\":[25,[[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]],[5,1,2,20,20,3]],\"expected\":-1}]}";
}
