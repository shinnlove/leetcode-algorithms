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
 * LeetCode 743 · 网络延迟时间 / Network Delay Time · Medium
 * 配套笔记  ../LT_0743_图与网格搜索_网络延迟时间.md
 * 非负边权 Dijkstra，丢弃过期堆条目。
 * 手算样例 1（参数列表 → 参考结果）  [[[2,1,1],[2,3,1],[3,4,1]],4,2] → 2
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #417
 * https://leetcode.cn/problems/network-delay-time/
 * 朴素 Dijkstra 算法、堆优化 Dijkstra 算法、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0743.Network%20Delay%20Time/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/network-delay-time.md
 */
public class LT0743NetworkDelayTime {
    public int networkDelayTime(int[][] times, int n, int k) {
        return new Method1.Solution().networkDelayTime(times, n, k);
    }

    public int networkDelayTimeV2(int[][] times, int n, int k) {
        return new Method2.Solution().networkDelayTime(times, n, k);
    }

    public int networkDelayTimeV3(int[][] times, int n, int k) {
        return new Method3.Solution().networkDelayTime(times, n, k);
    }

    /**
     * 解法 1 · 朴素 Dijkstra 算法
     * 有向带权图上从 $k$ 出发，使所有节点都收到信号的最短时间，即最长那条最短路。 $n≤ 100$，朴素 Dijkstra 的 $O(n^2)$ 可以通过。 每次在未访问点中取当前距离最小者并松弛其出边，与非负边权的最短路标准过程一致。用邻接矩阵存边，无边为 $+\infty$。 全部松弛后取 $dist$ 的最大值；若仍为无穷则有点不可达，返回 $-1$。 我们定义 $g[u][v]$ 表示节点 $u$ 到节点 $v$ 的边权，如果节点 $u$ 到节点 $v$ 之间没有边，则 $g[u][v] = +\infty$。 我们维护一个数组 $dist$，其中 $dist[i]$ 表示节点 $k$ 到节点 $i$ 的最短路径长度。初始时，我们将 $dist[i]$ 全部初始化为 $+\infty$，但 $dist[k - 1] = 0$。
     * 时间复杂度 O(n^2 + m)，空间复杂度 O(n^2)。其中 n 和 m 分别为节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0743.Network%20Delay%20Time/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int networkDelayTime(int[][] times, int n, int k) {
                // 有向带权图上从 k 出发，使所有节点都收到信号的最短时间，即最长那条最短路。 n\le 100，朴素 Dijkstra 的 O(n^2) 可以通过。 每次在未访问点中取当前距离最小者并松弛其出边，与非负边权的最短路标准过程一致。用邻接矩阵存边，无边为 +\infty。 全部松弛后取 dist 的最大值；若仍为无穷则有点不可达，返回 -1。
                int[][] g = new int[n][n];
                int[] dist = new int[n];
                final int inf = 1 << 29;
                Arrays.fill(dist, inf);
                for (int[] e : g) {
                    Arrays.fill(e, inf);
                }
                for (int[] e : times) {
                    g[e[0] - 1][e[1] - 1] = e[2];
                }
                dist[k - 1] = 0;
                boolean[] vis = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    int t = -1;
                    for (int j = 0; j < n; ++j) {
                        if (!vis[j] && (t == -1 || dist[t] > dist[j])) {
                            t = j;
                        }
                    }
                    // 1. 记录已访问的位置 t。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[t] = true;
                    for (int j = 0; j < n; ++j) {
                        dist[j] = Math.min(dist[j], dist[t] + g[t][j]);
                    }
                }
                int ans = 0;
                for (int x : dist) {
                    // 2. ans 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    ans = Math.max(ans, x);
                }
                return ans == inf ? -1 : ans;
            }
        }
    }

    /**
     * 解法 2 · 堆优化 Dijkstra 算法
     * 方法一每次线性扫点找最小距离，边稀疏时浪费。 $m$ 最多 $6000$，用堆按距离弹出可以降到 $O(m log m)$。 邻接表存边，优先队列弹出 $(d,u)$，若 $d$ 已不是当前最优则跳过，否则松弛邻居并入堆。答案同样取距离最大值。 我们可以使用优先队列（堆）来优化朴素 Dijkstra 算法。 我们定义 $g[u]$ 表示节点 $u$ 的所有邻接边，而 $dist[u]$ 表示节点 $k$ 到节点 $u$ 的最短路径长度。初始时，我们将 $dist[u]$ 全部初始化为 $+\infty$，但 $dist[k - 1] = 0$。 定义一个优先队列 $pq$，其中每个元素为 $(d, u)$，表示节点 $u$ 到节点 $k$ 的距离为 $d$。我们每次从 $pq$ 中取出距离最小的节点 $(d, u)$。如果 $d > dist[u]$，则跳过该节点。
     * 时间复杂度 O(m log m + n)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0743.Network%20Delay%20Time/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int networkDelayTime(int[][] times, int n, int k) {
                // 方法一每次线性扫点找最小距离，边稀疏时浪费。 m 最多 6000，用堆按距离弹出可以降到 O(m \log m)。 邻接表存边，优先队列弹出 (d,u)，若 d 已不是当前最优则跳过，否则松弛邻居并入堆。答案同样取距离最大值。
                final int inf = 1 << 29;
                List<int[]>[] g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : times) {
                    g[e[0] - 1].add(new int[] {e[1] - 1, e[2]});
                }
                int[] dist = new int[n];
                Arrays.fill(dist, inf);
                dist[k - 1] = 0;
                PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                pq.offer(new int[] {0, k - 1});
                while (!pq.isEmpty()) {
                    int[] p = pq.poll();
                    int d = p[0], u = p[1];
                    // 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d > dist[u]) {
                        continue;
                    }
                    for (int[] e : g[u]) {
                        int v = e[0], w = e[1];
                        if (dist[v] > dist[u] + w) {
                            dist[v] = dist[u] + w;
                            pq.offer(new int[] {dist[v], v});
                        }
                    }
                }
                int ans = Arrays.stream(dist).max().getAsInt();
                return ans == inf ? -1 : ans;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * 以 dfs(k, 0, adj, dist) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * We want to know how long it takes for a signal to reach all nodes starting from node `k`. Using DFS, we try all possible paths from `k` and keep track of the minimum time needed to reach each node. - If we reach a node with a better (smaller) time, we update it. - If the current path is already worse than a known path, we stop exploring it (pruning). After exploring all reachable paths: - The answer is the maximum time amon…
     * 时间: O(V * E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/network-delay-time.md
     */
    public static class Method3 {
        public static class Solution {
            public int networkDelayTime(int[][] times, int n, int k) {
                Map<Integer, List<int[]>> adj = new HashMap<>();
                for (int[] time : times) {
                    adj.computeIfAbsent(time[0],
                    x -> new ArrayList<>()).add(new int[]{time[1], time[2]});
                }

                Map<Integer, Integer> dist = new HashMap<>();
                for (int i = 1; i <= n; i++) dist.put(i, Integer.MAX_VALUE);

                dfs(k, 0, adj, dist);
                int res = Collections.max(dist.values());
                return res == Integer.MAX_VALUE ? -1 : res;
            }

            private void dfs(int node, int time,
                             Map<Integer, List<int[]>> adj,
                             Map<Integer, Integer> dist) {
                if (time >= dist.get(node)) return;
                dist.put(node, time);
                if (!adj.containsKey(node)) return;
                for (int[] edge : adj.get(node)) {
                    dfs(edge[0], time + edge[1], adj, dist);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(743, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":743,\"name\":\"networkDelayTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1,1],[2,3,1],[3,4,1]],4,2],\"expected\":2},{\"inputs\":[[[1,2,1]],2,1],\"expected\":1},{\"inputs\":[[[1,2,1]],2,2],\"expected\":-1}]}";
}
