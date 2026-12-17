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
 * LeetCode 787 · K 站中转内最便宜的航班 / Cheapest Flights Within K Stops · Medium
 * 配套笔记  ../LT_0787_图与网格搜索_K_站中转内最便宜的航班.md
 * 最多 K 次中转使步数成为状态，不能只保存一个距离。
 * 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],0,3,1] → 700
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #208
 * https://leetcode.cn/problems/cheapest-flights-within-k-stops/
 * Bellman Ford 算法、DFS + 记忆化搜索、Dijkstra's Algorithm
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cheapest-flight-path.md
 */
public class LT0787CheapestFlightsWithinKStops {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        return new Method1.Solution().findCheapestPrice(n, flights, src, dst, k);
    }

    public int findCheapestPriceV2(int n, int[][] flights, int src, int dst, int k) {
        return new Method2.Solution().findCheapestPrice(n, flights, src, dst, k);
    }

    public int findCheapestPriceV3(int n, int[][] flights, int src, int dst, int k) {
        return new Method3.Solution().findCheapestPrice(n, flights, src, dst, k);
    }

    /**
     * 解法 1 · Bellman Ford 算法
     * 最多 $k$ 次中转的最便宜机票，边权非负但中转限制使普通 Dijkstra 要带上剩余步数。 $n≤ 100$，限制松弛轮次的 Bellman-Ford 更直接。 最多 $k$ 次中转即最多 $k+1$ 条边。每轮用上一轮的距离备份松弛，避免同一轮内走多条边。 $k+1$ 轮后 $dist[dst]$ 若仍为无穷则无解。 每轮只使用上一轮距离备份，保证增加至多一条航线；中转 k 次最多乘 k+1 段。直接原地用本轮更新值继续松弛会越过步数限制。
     * 时间 O((k+1)(E+n))，空间 O(n)；每轮备份 n 个距离后松弛全部 E 条航线。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int INF = 0x3f3f3f3f;

            public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
                // 最多 k 次中转的最便宜机票，边权非负但中转限制使普通 Dijkstra 要带上剩余步数。 n\le 100，限制松弛轮次的 Bellman-Ford 更直接。 最多 k 次中转即最多 k+1 条边。每轮用上一轮的距离备份松弛，避免同一轮内走多条边。 k+1 轮后 dist[dst] 若仍为无穷则无解。
                int[] dist = new int[n];
                int[] backup = new int[n];
                Arrays.fill(dist, INF);
                dist[src] = 0;
                for (int i = 0; i < k + 1; ++i) {
                    System.arraycopy(dist, 0, backup, 0, n);
                    for (int[] e : flights) {
                        // 样例 1 中，观察本行执行后 f 的变化（节选）  0 → 1 → 2 → 1。
                        int f = e[0], t = e[1], p = e[2];
                        dist[t] = Math.min(dist[t], backup[f] + p);
                    }
                }
                return dist[dst] == INF ? -1 : dist[dst];
            }
        }
    }

    /**
     * 解法 2 · DFS + 记忆化搜索
     * 以 dfs(src, k + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Bellman-Ford 枚举全部边。从 $src$ 出发、还剩 $k$ 条边时的最小花费也可记忆化搜索：到达 $dst$ 为 $0$，边用尽为无穷。 $dfs(u,k)$ 枚举出边。边数仍是 $k+1$（含出发）。状态 $O(nk)$。 dfs(u,remaining) 表示从 u 出发、最多再走 remaining 条航线的最低成本。记忆化键必须同时含城市与剩余步数；走到终点返回零，额度耗尽且未到终点返回不可达。
     * 时间 O((k+1)n²)，空间 O(n²)，邻接矩阵与记忆化数组均为平方规模。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] memo;
            private int[][] g;
            private int dst;
            private static final int INF = (int) 1e6;

            public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
                // Bellman-Ford 枚举全部边。从 src 出发、还剩 k 条边时的最小花费也可记忆化搜索：到达 dst 为 0，边用尽为无穷。 dfs(u,k) 枚举出边。边数仍是 k+1（含出发）。状态 O(nk)。
                n += 10;
                memo = new int[n][n];
                for (int i = 0; i < n; ++i) {
                    Arrays.fill(memo[i], -1);
                }
                g = new int[n][n];
                for (int[] e : flights) {
                    g[e[0]][e[1]] = e[2];
                }
                this.dst = dst;
                int ans = dfs(src, k + 1);
                return ans >= INF ? -1 : ans;
            }

            private int dfs(int u, int k) {
                if (memo[u][k] != -1) {
                    return memo[u][k];
                }
                if (u == dst) {
                    return 0;
                }
                if (k <= 0) {
                    return INF;
                }
                int ans = INF;
                for (int v = 0; v < g[u].length; ++v) {
                    if (g[u][v] > 0) {
                        // ans 是滚动维护的历史最小值。新候选 dfs(v, k - 1) + g[u][v] 不能改进时保留原值。
                        ans = Math.min(ans, dfs(v, k - 1) + g[u][v]);
                    }
                }
                memo[u][k] = ans;
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Dijkstra's Algorithm
     * We want the cheapest cost to go from `src` to `dst`, but we can take at most `k` stops (so at most `k+1` flights/edges). Normal Dijkstra finds the cheapest path, but it ignores stop limits. So we treat a "state" as: (current city, how many stops used). That way, reaching the same city with different stop counts is considered different, and we can enforce the limit. We always expand the currently cheapest state first using a…
     * 时间: O(n · K + m · K · log(m · K)), commonly written as O(m · k · log(m · k)) 空间: O(m + n · K + m · K)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cheapest-flight-path.md
     */
    public static class Method3 {
        public static class Solution {
            public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
                // 1. 给 INF 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int INF = Integer.MAX_VALUE;
                List<int[]>[] adj = new ArrayList[n];
                int[][] dist = new int[n][k + 5];
                for (int i = 0; i < n; i++) Arrays.fill(dist[i], INF);

                for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
                for (int[] flight : flights) {
                    adj[flight[0]].add(new int[]{flight[1], flight[2]});
                }

                dist[src][0] = 0;
                PriorityQueue<int[]> minHeap = new PriorityQueue<>(
                    Comparator.comparingInt(a -> a[0])
                );
                minHeap.offer(new int[]{0, src, -1});

                while (!minHeap.isEmpty()) {
                    int[] top = minHeap.poll();
                    // 2. 样例 1 中，观察本行执行后 cst 的变化（节选）  0 → 100 → 200 → 700。
                    int cst = top[0], node = top[1], stops = top[2];
                    if (node == dst) return cst;
                    if (stops == k || dist[node][stops + 1] < cst) continue;
                    for (int[] neighbor : adj[node]) {
                        int nei = neighbor[0], w = neighbor[1];
                        int nextCst = cst + w;
                        int nextStops = stops + 1;
                        if (dist[nei][nextStops + 1] > nextCst) {
                            dist[nei][nextStops + 1] = nextCst;
                            minHeap.offer(new int[]{nextCst, nei, nextStops});
                        }
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(787, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":787,\"name\":\"findCheapestPrice\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],0,3,1],\"expected\":700},{\"inputs\":[3,[[0,1,100],[1,2,100],[0,2,500]],0,2,1],\"expected\":200},{\"inputs\":[3,[[0,1,100],[1,2,100],[0,2,500]],0,2,0],\"expected\":500}]}";
}
