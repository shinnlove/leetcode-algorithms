package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 1786 · 从第一个节点出发到最后一个节点的受限路径数 / Number of Restricted Paths From First to Last Node · Medium
 * 配套笔记  ../LT_1786_图与网格搜索_从第一个节点出发到最后一个节点的受限路径数.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]] → 3
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1643
 * https://leetcode.cn/problems/number-of-restricted-paths-from-first-to-last-node/
 * 堆优化 Dijkstra + 记忆化搜索、堆优化 Dijkstra + 动态规划、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1786.%20Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node
 */
public class LT1786NumberOfRestrictedPathsFromFirstToLastNode {
    public int countRestrictedPaths(int n, int[][] edges) {
        return new Method1.Solution().countRestrictedPaths(n, edges);
    }

    public int countRestrictedPathsV2(int n, int[][] edges) {
        return new Method2.Solution().countRestrictedPaths(n, edges);
    }

    public int countRestrictedPathsV3(int n, int[][] edges) {
        return new Method3.Solution().countRestrictedPaths(n, edges);
    }

    /**
     * 解法 1 · 堆优化 Dijkstra + 记忆化搜索
     * 限制路径要求沿途到 $n$ 的最短路严格下降。先要求出每个点到 $n$ 的距离，再在这张「距离递减」的 DAG 上计数。 从 $n$ 做堆优化 Dijkstra 得到 $dist$。记忆化 $dfs(i)$：走向 $dist$ 更小的邻居，到达 $n$ 计 $1$，对 $10^9+7$ 取模。
     * V 个点、E 条边。堆 Dijkstra 与按距离做递推或记忆化，时间 O((V+E)log(V+E))，辅助 O(V+E)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 1. 给 INF 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private static final int INF = Integer.MAX_VALUE;
            private static final int MOD = (int) 1e9 + 7;
            private List<int[]>[] g;
            private int[] dist;
            private int[] f;
            private int n;

            public int countRestrictedPaths(int n, int[][] edges) {
                this.n = n;
                g = new List[n + 1];
                for (int i = 0; i < g.length; ++i) {
                    g[i] = new ArrayList<>();
                }
                for (int[] e : edges) {
                    int u = e[0], v = e[1], w = e[2];
                    g[u].add(new int[] {v, w});
                    g[v].add(new int[] {u, w});
                }
                PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                q.offer(new int[] {0, n});
                dist = new int[n + 1];
                f = new int[n + 1];
                Arrays.fill(dist, INF);
                Arrays.fill(f, -1);
                dist[n] = 0;
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int u = p[1];
                    for (int[] ne : g[u]) {
                        int v = ne[0], w = ne[1];
                        if (dist[v] > dist[u] + w) {
                            dist[v] = dist[u] + w;
                            q.offer(new int[] {dist[v], v});
                        }
                    }
                }
                return dfs(1);
            }

            private int dfs(int i) {
                if (f[i] != -1) {
                    return f[i];
                }
                if (i == n) {
                    return 1;
                }
                int ans = 0;
                for (int[] ne : g[i]) {
                    int j = ne[0];
                    if (dist[i] > dist[j]) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 1 → 2 → 2。
                        ans = (ans + dfs(j)) % MOD;
                    }
                }
                f[i] = ans;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆优化 Dijkstra + 动态规划
     * 限制路径要求沿途到 $n$ 的最短路严格下降。若对每个点记忆化搜索，只走向距离更小的邻居，一条 $n$ 个点的链会把调用栈拉到 $2× 10^4$，超出递归上限。 瓶颈在这条下降链本身：每一步都进入尚未算完的更近点，搜索深度与 $n$ 同阶。 这些下降边构成有向无环图，点 $i$ 的方案数只依赖距离严格更小的邻居。 因此先从 $n$ 做堆优化 Dijkstra 得到 $dist$，再把节点按 $dist$ 升序处理。令 $f[n]=1$，对其余点把已算完的 $f[j]$ 加进来，并对 $10^9+7$ 取模。距离更小的点排在前面，依赖在累加时已经就绪。
     * V 个点、E 条边。堆 Dijkstra 与按距离做递推或记忆化，时间 O((V+E)log(V+E))，辅助 O(V+E)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
     */
    public static class Method2 {
        public static class Solution {
            // 给 INF 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private static final int INF = Integer.MAX_VALUE;
            private static final int MOD = (int) 1e9 + 7;

            public int countRestrictedPaths(int n, int[][] edges) {
                List<int[]>[] g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int u = e[0], v = e[1], w = e[2];
                    g[u].add(new int[] {v, w});
                    g[v].add(new int[] {u, w});
                }
                PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                q.offer(new int[] {0, n});
                int[] dist = new int[n + 1];
                Arrays.fill(dist, INF);
                dist[n] = 0;
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int u = p[1];
                    for (int[] ne : g[u]) {
                        int v = ne[0], w = ne[1];
                        if (dist[v] > dist[u] + w) {
                            dist[v] = dist[u] + w;
                            q.offer(new int[] {dist[v], v});
                        }
                    }
                }
                int[] f = new int[n + 1];
                f[n] = 1;
                Integer[] arr = new Integer[n];
                for (int i = 0; i < n; ++i) {
                    arr[i] = i + 1;
                }
                Arrays.sort(arr, (i, j) -> dist[i] - dist[j]);
                for (int i : arr) {
                    for (int[] ne : g[i]) {
                        int j = ne[0];
                        if (dist[i] > dist[j]) {
                            f[i] = (f[i] + f[j]) % MOD;
                        }
                    }
                }
                return f[1];
            }
        }
    }

    /**
     * 解法 3 · 堆
     * 时间 O((／V／ + ／E／)log ／V／)，空间 O(／E／ + ／V／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1786.%20Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node
     */
    public static class Method3 {
        public static class Solution {
          public int countRestrictedPaths(int n, int[][] edges) {
            List<Pair<Integer, Integer>>[] graph = new List[n];
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] edge : edges) {
              final int u = edge[0] - 1;
              final int v = edge[1] - 1;
              final int w = edge[2];
              graph[u].add(new Pair<>(v, w));
              graph[v].add(new Pair<>(u, w));
            }

            return dijkstra(graph, 0, n - 1);
          }

          private int dijkstra(List<Pair<Integer, Integer>>[] graph, int src, int dst) {
            final int MOD = 1_000_000_007;
            // ways[i] := the number of restricted path from i to n
            long[] ways = new long[graph.length];
            // dist[i] := the distance to the last node of i
            long[] dist = new long[graph.length];
            Arrays.fill(dist, Long.MAX_VALUE);

            ways[dst] = 1;
            dist[dst] = 0;
            // (d, u)
            Queue<Pair<Long, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingLong(Pair::getKey));
            minHeap.offer(new Pair<>(dist[dst], dst));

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
                if (dist[v] < dist[u]) {
                  ways[u] += ways[v];
                  ways[u] %= MOD;
                }
              }
            }

            return (int) ways[src];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1786, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1786,\"name\":\"countRestrictedPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]],\"expected\":3},{\"inputs\":[7,[[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]],\"expected\":1}]}";
}
