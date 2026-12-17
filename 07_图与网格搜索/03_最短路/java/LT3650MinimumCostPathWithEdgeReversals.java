package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.PriorityQueue;
import java.util.Arrays;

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
 * LeetCode 3650 · 边反转的最小路径总成本 / Minimum Cost Path with Edge Reversals · Medium
 * 配套笔记  ../LT_3650_图与网格搜索_边反转的最小路径总成本.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,3],[3,1,1],[2,3,4],[0,2,2]]] → 5
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #661
 * https://leetcode.cn/problems/minimum-cost-path-with-edge-reversals/
 * Dijkstra 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3650.Minimum%20Cost%20Path%20with%20Edge%20Reversals/README.md
 */
public class LT3650MinimumCostPathWithEdgeReversals {
    public int minCost(int n, int[][] edges) {
        return new Method1.Solution().minCost(n, edges);
    }

    /**
     * 解法 1 · Dijkstra 算法
     * 沿原方向走边权为 $w$，反向走代价为 $2w$。求 $0$ 到 $n-1$ 的最小代价。若对每条路径枚举翻转集合，边数会使方案爆炸。 把反向边显式建进图： $(u,v,w)$ 保留正向，并加 $(v,u,2w)$。问题化为普通非负权最短路。 堆优化 Dijkstra 从 $0$ 出发，首次弹出 $n-1$ 即为答案；堆空则不可达。每条原边对应两条有向边，复杂度与 $mlog m$ 同阶。 我们可以按照题目描述，构造一个有向图 $g$，其中每条边 $(u, v)$ 有两种走法： - 直接走，花费 $w$，对应边 $(u, v)$。 - 反转走，花费 $2w$，对应边 $(v, u)$。 然后我们可以使用 Dijkstra 算法在图 $G$ 上求解从节点 $0$ 到节点 $n-1$ 的最短路径，即为所求的最小总成本。 具体地，我们定义一个优先队列 $pq$，其中每个元素为一个二元组 $(d, u)$，表示当前到达节点 $u$ 的最小花费为 $d$。
     * 时间复杂度 O(n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3650.Minimum%20Cost%20Path%20with%20Edge%20Reversals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCost(int n, int[][] edges) {
                // 沿原方向走边权为 w，反向走代价为 2w。求 0 到 n-1 的最小代价。若对每条路径枚举翻转集合，边数会使方案爆炸。 把反向边显式建进图： (u,v,w) 保留正向，并加 (v,u,2w)。问题化为普通非负权最短路。 堆优化 Dijkstra 从 0 出发，首次弹出 n-1 即为答案；堆空则不可达。每条原边对应两条有向边，复杂度与 m\log m 同阶。
                List<int[]>[] g = new ArrayList[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int u = e[0], v = e[1], w = e[2];
                    g[u].add(new int[] {v, w});
                    g[v].add(new int[] {u, w * 2});
                }

                final int inf = Integer.MAX_VALUE / 2;
                int[] dist = new int[n];
                Arrays.fill(dist, inf);
                dist[0] = 0;

                PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                pq.offer(new int[] {0, 0});

                while (!pq.isEmpty()) {
                    int[] cur = pq.poll();
                    int d = cur[0], u = cur[1];
                    // 1. 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d > dist[u]) {
                        continue;
                    }
                    if (u == n - 1) {
                        return d;
                    }
                    for (int[] nei : g[u]) {
                        int v = nei[0], w = nei[1];
                        // 2. 样例 1 中，观察本行执行后 nd 的变化（节选）  3 → 2 → 6 → 6。
                        int nd = d + w;
                        if (nd < dist[v]) {
                            dist[v] = nd;
                            pq.offer(new int[] {nd, v});
                        }
                    }
                }
                return -1;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3650_minimum_cost_path_with_edge_reversals/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings({"java:S1210", "java:S2234"})
        public static class Solution {
            private static final int INF = Integer.MAX_VALUE / 2 - 1;
            private int cnt;
            private int[] head;
            private int[] next;
            private int[] to;
            private int[] weight;

            private static class Dist implements Comparable<Dist> {
                int u;
                int d;

                public Dist(int u, int d) {
                    this.u = u;
                    this.d = d;
                }

                @Override
                public int compareTo(Dist o) {
                    return Long.compare(d, o.d);
                }
            }

            private void init(int n, int m) {
                head = new int[n];
                Arrays.fill(head, -1);
                next = new int[m];
                to = new int[m];
                weight = new int[m];
            }

            private void add(int u, int v, int w) {
                to[cnt] = v;
                weight[cnt] = w;
                next[cnt] = head[u];
                head[u] = cnt++;
            }

            private int dist(int s, int t, int n) {
                PriorityQueue<Dist> queue = new PriorityQueue<>();
                int[] dist = new int[n];
                Arrays.fill(dist, INF);
                dist[s] = 0;
                queue.add(new Dist(s, dist[s]));
                while (!queue.isEmpty()) {
                    Dist d = queue.remove();
                    int u = d.u;
                    if (dist[u] < d.d) {
                        continue;
                    }
                    if (u == t) {
                        return dist[t];
                    }
                    for (int i = head[u]; i != -1; i = next[i]) {
                        int v = to[i];
                        int w = weight[i];
                        if (dist[v] > dist[u] + w) {
                            dist[v] = dist[u] + w;
                            queue.add(new Dist(v, dist[v]));
                        }
                    }
                }
                return INF;
            }

            public int minCost(int n, int[][] edges) {
                int m = edges.length;
                init(n, 2 * m);
                for (int[] edge : edges) {
                    int u = edge[0];
                    int v = edge[1];
                    // 样例 1 中，观察本行执行后 w 的变化（节选）  3 → 1 → 4 → 2。
                    int w = edge[2];
                    add(u, v, w);
                    add(v, u, 2 * w);
                }
                int ans = dist(0, n - 1, n);
                return ans == INF ? -1 : ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3650, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3650,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[0,1,3],[3,1,1],[2,3,4],[0,2,2]]],\"expected\":5},{\"inputs\":[4,[[0,2,1],[2,1,1],[1,3,1],[2,3,3]]],\"expected\":3}]}";
}
