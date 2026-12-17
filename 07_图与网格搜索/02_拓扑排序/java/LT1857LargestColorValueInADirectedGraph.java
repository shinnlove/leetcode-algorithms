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
 * LeetCode 1857 · 有向图中最大颜色值 / Largest Color Value in a Directed Graph · Hard
 * 配套笔记  ../LT_1857_图与网格搜索_有向图中最大颜色值.md
 * 手算样例 1（参数列表 → 参考结果）  ["abaca",[[0,1],[0,2],[2,3],[3,4]]] → 3
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #952
 * https://leetcode.cn/problems/largest-color-value-in-a-directed-graph/
 * 拓扑排序 + 动态规划、深度优先搜索、Topological Sort (Kahn's Algorithm)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1857.Largest%20Color%20Value%20in%20a%20Directed%20Graph/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-color-value-in-a-directed-graph.md
 */
public class LT1857LargestColorValueInADirectedGraph {
    public int largestPathValue(String colors, int[][] edges) {
        return new Method1.Solution().largestPathValue(colors, edges);
    }

    public int largestPathValueV2(String colors, int[][] edges) {
        return new Method2.Solution().largestPathValue(colors, edges);
    }

    public int largestPathValueV3(String colors, int[][] edges) {
        return new Method3.Solution().largestPathValue(colors, edges);
    }

    /**
     * 解法 1 · 拓扑排序 + 动态规划
     * 有向图路径上某种颜色出现次数的最大值，若存在环则无解。路径条数指数级， $n,m≤ 10^5$，不能枚举路径。 拓扑序保证每个点在其前驱之后处理。 $dp[i][c]$ 表示到达 $i$ 时颜色 $c$ 的最大次数，沿出边把 $26$ 维取 $max$ 并加上终点自身颜色。若出队点数不足 $n$ 则有环。 求出每个点的入度，进行拓扑排序。 定义一个二维数组 $dp$，其中 $dp[i][j]$ 表示从起点到 $i$ 点，颜色为 $j$ 的节点数目。 从 $i$ 点出发，遍历所有出边 $i \to j$，更新 $dp[j][k] = max(dp[j][k], dp[i][k] + (c = k))$，其中 $c$ 是 $j$ 点的颜色。 答案为数组 $dp$ 中的最大值。 如果图中有环，则无法遍历完所有点，返回 $-1$。
     * 时间复杂度 O((n + m)／\Sigma／)，空间复杂度 O(m + n／\Sigma／)。其中 ／\Sigma／ 是字母表大小，这里为 26，而且 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1857.Largest%20Color%20Value%20in%20a%20Directed%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestPathValue(String colors, int[][] edges) {
                // 有向图路径上某种颜色出现次数的最大值，若存在环则无解。路径条数指数级， n,m\le 10^5，不能枚举路径。 拓扑序保证每个点在其前驱之后处理。 dp[i][c] 表示到达 i 时颜色 c 的最大次数，沿出边把 26 维取 \max 并加上终点自身颜色。若出队点数不足 n 则有环。
                int n = colors.length();
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                int[] indeg = new int[n];
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    ++indeg[b];
                }
                Deque<Integer> q = new ArrayDeque<>();
                int[][] dp = new int[n][26];
                for (int i = 0; i < n; ++i) {
                    if (indeg[i] == 0) {
                        q.offer(i);
                        int c = colors.charAt(i) - 'a';
                        ++dp[i][c];
                    }
                }
                int cnt = 0;
                int ans = 1;
                while (!q.isEmpty()) {
                    int i = q.pollFirst();
                    ++cnt;
                    for (int j : g[i]) {
                        // 1. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        if (--indeg[j] == 0) {
                            q.offer(j);
                        }
                        int c = colors.charAt(j) - 'a';
                        for (int k = 0; k < 26; ++k) {
                            // 2. 写入 dp[j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            dp[j][k] = Math.max(dp[j][k], dp[i][k] + (c == k ? 1 : 0));
                            ans = Math.max(ans, dp[j][k]);
                        }
                    }
                }
                return cnt == n ? ans : -1;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * Instead of checking one color at a time, we can track all 26 color counts simultaneously for each node. Using memoization, once we compute the maximum color counts reachable from a node, we store and reuse that result. We use two sets: one for globally visited nodes (already fully processed) and one for the current DFS path (to detect cycles).
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-color-value-in-a-directed-graph.md
     */
    public static class Method2 {
        public static class Solution {
            private int n;
            private List<Integer>[] adj;
            private boolean[] visit, path;
            private int[][] count;

            public int largestPathValue(String colors, int[][] edges) {
                this.n = colors.length();
                this.adj = new ArrayList[n];
                this.visit = new boolean[n];
                this.path = new boolean[n];
                this.count = new int[n][26];

                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                }

                int res = 0;
                for (int i = 0; i < n; i++) {
                    if (dfs(i, colors) == Integer.MAX_VALUE) return -1;
                    for (int c = 0; c < 26; c++) {
                        // 1. res 是滚动维护的历史最大值。新候选 count[i][c] 不能改进时保留原值。
                        res = Math.max(res, count[i][c]);
                    }
                }
                return res;
            }

            private int dfs(int node, String colors) {
                if (path[node]) return Integer.MAX_VALUE;
                if (visit[node]) return 0;

                visit[node] = true;
                path[node] = true;
                // 2. 样例 1 中，观察本行执行后 colorIndex 的变化（节选）  0 → 1 → 0 → 2。
                int colorIndex = colors.charAt(node) - 'a';
                count[node][colorIndex] = 1;

                for (int nei : adj[node]) {
                    if (dfs(nei, colors) == Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }
                    for (int c = 0; c < 26; c++) {
                        count[node][c] = Math.max(
                            count[node][c],
                            (c == colorIndex ? 1 : 0) + count[nei][c]
                        );
                    }
                }

                path[node] = false;
                return 0;
            }
        }
    }

    /**
     * 解法 3 · Topological Sort (Kahn's Algorithm)
     * Since we need valid paths in a directed graph, topological sorting naturally fits. We process nodes in topological order using Kahn's algorithm (BFS with indegree tracking). For each node, we propagate color counts to its neighbors before they are processed. If we cannot process all nodes, a cycle exists. This approach avoids recursion and handles cycle detection elegantly.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-color-value-in-a-directed-graph.md
     */
    public static class Method3 {
        public static class Solution {
            public int largestPathValue(String colors, int[][] edges) {
                int n = colors.length();
                List<Integer>[] adj = new ArrayList[n];
                int[] indegree = new int[n];
                int[][] count = new int[n][26];

                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }

                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                    indegree[edge[1]]++;
                }

                Queue<Integer> q = new LinkedList<>();
                for (int i = 0; i < n; i++) {
                    if (indegree[i] == 0) {
                        q.add(i);
                    }
                }

                int visit = 0, res = 0;
                while (!q.isEmpty()) {
                    int node = q.poll();
                    // 1. 样例 1 中，观察本行执行后 visit 的变化（节选）  1 → 2 → 3 → 4。
                    visit++;
                    int colorIndex = colors.charAt(node) - 'a';
                    count[node][colorIndex]++;
                    // 2. res 是滚动维护的历史最大值。新候选 count[node][colorIndex] 不能改进时保留原值。
                    res = Math.max(res, count[node][colorIndex]);

                    for (int nei : adj[node]) {
                        for (int c = 0; c < 26; c++) {
                            count[nei][c] = Math.max(count[nei][c], count[node][c]);
                        }
                        // 3. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        if (--indegree[nei] == 0) {
                            q.add(nei);
                        }
                    }
                }

                return visit == n ? res : -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1857, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1857,\"name\":\"largestPathValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abaca\",[[0,1],[0,2],[2,3],[3,4]]],\"expected\":3},{\"inputs\":[\"a\",[[0,0]]],\"expected\":-1}]}";
}
