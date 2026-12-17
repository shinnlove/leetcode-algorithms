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
 * LeetCode 1129 · 颜色交替的最短路径 / Shortest Path with Alternating Colors · Medium
 * 配套笔记  ../LT_1129_图与网格搜索_颜色交替的最短路径.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2]],[]] → [0,1,-1]
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1142
 * https://leetcode.cn/problems/shortest-path-with-alternating-colors/
 * BFS、广度优先搜索 - II、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1129.Shortest%20Path%20with%20Alternating%20Colors/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-path-with-alternating-colors.md
 */
public class LT1129ShortestPathWithAlternatingColors {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        return new Method1.Solution().shortestAlternatingPaths(n, redEdges, blueEdges);
    }

    public int[] shortestAlternatingPathsV2(int n, int[][] redEdges, int[][] blueEdges) {
        return new Method2.Solution().shortestAlternatingPaths(n, redEdges, blueEdges);
    }

    public int[] shortestAlternatingPathsV3(int n, int[][] redEdges, int[][] blueEdges) {
        return new Method3.Solution().shortestAlternatingPaths(n, redEdges, blueEdges);
    }

    /**
     * 解法 1 · BFS
     * 边有红蓝两种颜色，相邻边必须异色，同一结点可能因到达颜色不同而需要分别访问。把状态定为 $(\text{结点},\text{上一条边颜色})$，从 $0$ 分别以红、蓝虚边出发做 BFS，首次到达某结点的层数即最短路。 按颜色分存邻接表，扩展时翻转颜色，避免走同色边。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1129.Shortest%20Path%20with%20Alternating%20Colors/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
                List<Integer>[][] g = new List[2][n];
                for (var f : g) {
                    Arrays.setAll(f, k -> new ArrayList<>());
                }
                for (var e : redEdges) {
                    g[0][e[0]].add(e[1]);
                }
                for (var e : blueEdges) {
                    g[1][e[0]].add(e[1]);
                }
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0});
                q.offer(new int[] {0, 1});
                boolean[][] vis = new boolean[n][2];
                int[] ans = new int[n];
                Arrays.fill(ans, -1);
                int d = 0;
                while (!q.isEmpty()) {
                    // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int k = q.size(); k > 0; --k) {
                        var p = q.poll();
                        int i = p[0], c = p[1];
                        if (ans[i] == -1) {
                            ans[i] = d;
                        }
                        // 2. 记录已访问的位置 i, c。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[i][c] = true;
                        c ^= 1;
                        for (int j : g[c][i]) {
                            if (!vis[j][c]) {
                                q.offer(new int[] {j, c});
                            }
                        }
                    }
                    ++d;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索 - II
     * This approach uses a cleaner state representation. Instead of tracking the edge color explicitly, we use `0` for red and `1` for blue, and toggle between them using XOR (`color ^ 1`). We maintain a 2D distance array where `dist[node][color]` stores the shortest distance to reach `node` when the last edge used was `color`. Starting from node `0` with both colors as valid starting points, we relax edges only when we find a sh…
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-path-with-alternating-colors.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
                List<Integer>[][] adj = new ArrayList[2][n];
                adj[0] = buildGraph(n, redEdges);
                adj[1] = buildGraph(n, blueEdges);

                // 1. 给 INF 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int INF = Integer.MAX_VALUE;
                int[][] dist = new int[n][2];

                for (int i = 0; i < n; i++) Arrays.fill(dist[i], INF);
                dist[0][0] = dist[0][1] = 0;

                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[]{0, 0});
                q.offer(new int[]{0, 1});

                while (!q.isEmpty()) {
                    int[] cur = q.poll();
                    // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  0 → 0 → 1。
                    int node = cur[0], color = cur[1];

                    for (int nei : adj[color][node]) {
                        if (dist[nei][color ^ 1] > dist[node][color] + 1) {
                            dist[nei][color ^ 1] = dist[node][color] + 1;
                            q.offer(new int[]{nei, color ^ 1});
                        }
                    }
                }

                int[] answer = new int[n];
                for (int i = 0; i < n; i++) {
                    answer[i] = Math.min(dist[i][0], dist[i][1]);
                    if (answer[i] == INF) answer[i] = -1;
                }
                return answer;
            }

            private List<Integer>[] buildGraph(int n, int[][] edges) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                }
                return adj;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * 以 dfs(0, 0, adj, dist) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * While `BFS` is typically preferred for shortest path problems, `DFS` can also work here because we are tracking distances and only updating when we find a shorter path. The recursion naturally handles the alternating color constraint. We start `DFS` from node `0` twice: once beginning with red edges and once with blue. Whenever we find a shorter path to a node with a particular ending color, we update the distance and conti…
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-path-with-alternating-colors.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
                List<Integer>[][] adj = new ArrayList[2][n];
                adj[0] = buildGraph(n, redEdges);
                adj[1] = buildGraph(n, blueEdges);

                // 给 INF 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int INF = Integer.MAX_VALUE;
                int[][] dist = new int[n][2];
                for (int i = 0; i < n; i++) Arrays.fill(dist[i], INF);
                dist[0][0] = dist[0][1] = 0;

                dfs(0, 0, adj, dist);
                dfs(0, 1, adj, dist);

                int[] answer = new int[n];
                for (int i = 0; i < n; i++) {
                    answer[i] = Math.min(dist[i][0], dist[i][1]);
                    if (answer[i] == INF) answer[i] = -1;
                }
                return answer;
            }

            private void dfs(int node, int color, List<Integer>[][] adj, int[][] dist) {
                for (int nei : adj[color][node]) {
                    if (dist[nei][color ^ 1] > dist[node][color] + 1) {
                        dist[nei][color ^ 1] = dist[node][color] + 1;
                        dfs(nei, color ^ 1, adj, dist);
                    }
                }
            }

            private List<Integer>[] buildGraph(int n, int[][] edges) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                }
                return adj;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1129, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1129,\"name\":\"shortestAlternatingPaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1],[1,2]],[]],\"expected\":[0,1,-1]},{\"inputs\":[3,[[0,1]],[[2,1]]],\"expected\":[0,1,-1]}]}";
}
