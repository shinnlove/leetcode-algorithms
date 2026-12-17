package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 1557 · 可以到达所有点的最少点数目 / Minimum Number of Vertices to Reach All Nodes · Medium
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1279
 * https://leetcode.cn/problems/minimum-number-of-vertices-to-reach-all-nodes/
 * 统计入度为 0 的点、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1557.Minimum%20Number%20of%20Vertices%20to%20Reach%20All%20Nodes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-vertices-to-reach-all-nodes.md
 */
public class LT1557MinimumNumberOfVerticesToReachAllNodes {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        return new Method1.Solution().findSmallestSetOfVertices(n, edges);
    }

    public List<Integer> findSmallestSetOfVerticesV2(int n, int[][] edges) {
        return new Method2.Solution().findSmallestSetOfVertices(n, edges);
    }

    public List<Integer> findSmallestSetOfVerticesV3(int n, int[][] edges) {
        return new Method3.Solution().findSmallestSetOfVertices(n, edges);
    }

    /**
     * 解法 1 · 统计入度为 0 的点
     * 在有向无环图中选尽量少的点，使从它们出发能到达全部节点。 $n$ 与边数达 $10^5$，不能枚举点集。 入度为 $0$ 的点无法被其他点到达，必须选入。其余点都有入边，沿 DAG 一定能从某个零入度点走到。因此答案恰好是全部入度为 $0$ 的顶点。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1557.Minimum%20Number%20of%20Vertices%20to%20Reach%20All%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
                var cnt = new int[n];
                for (var e : edges) {
                    ++cnt[e.get(1)];
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    if (cnt[i] == 0) {
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * We want to find the smallest set of vertices from which all other vertices are reachable. A vertex must be in this set if no other vertex can reach it, meaning it has no incoming edges. Using `dfs`, we traverse from each unvisited `node` and mark all reachable nodes. Any `node` that gets reached from another `node` can be removed from our candidate set. The nodes that remain are those with no incoming edges.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-vertices-to-reach-all-nodes.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> findSmallestSetOfVertices(int n, int[][] edges) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                }

                Set<Integer> res = new HashSet<>();
                for (int i = 0; i < n; i++) {
                    res.add(i);
                }

                boolean[] visited = new boolean[n];
                for (int i = 0; i < n; i++) {
                    dfs(i, adj, visited, res);
                }
                return new ArrayList<>(res);
            }

            private void dfs(int node, List<Integer>[] adj, boolean[] visited, Set<Integer> res) {
                visited[node] = true;
                for (int nei : adj[node]) {
                    if (!visited[nei]) dfs(nei, adj, visited, res);
                    res.remove(nei);
                }
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * This is the same approach as recursive `dfs` but uses an explicit `stack` to avoid recursion. We process nodes iteratively, marking each visited `node` and removing any `node` that has an incoming edge from our candidate set.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-vertices-to-reach-all-nodes.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> findSmallestSetOfVertices(int n, int[][] edges) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                }

                boolean[] res = new boolean[n];
                Arrays.fill(res, true);
                boolean[] visited = new boolean[n];
                Stack<Integer> stack = new Stack<>();

                for (int i = 0; i < n; i++) {
                    if (!visited[i]) {
                        stack.push(i);
                        while (!stack.isEmpty()) {
                            int node = stack.pop();
                            if (visited[node]) continue;
                            visited[node] = true;
                            for (int nei : adj[node]) {
                                if (!visited[nei]) stack.push(nei);
                                res[nei] = false;
                            }
                        }
                    }
                }

                List<Integer> result = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    if (res[i]) result.add(i);
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1557, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1557,\"name\":\"findSmallestSetOfVertices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[[0,1],[0,2],[2,5],[3,4],[4,2]]],\"expected\":[0,3]},{\"inputs\":[5,[[0,1],[2,1],[3,1],[1,4],[2,4]]],\"expected\":[0,2,3]}]}";
}
