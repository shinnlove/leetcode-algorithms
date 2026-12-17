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
 * LeetCode 310 · 最小高度树 / Minimum Height Trees · Medium
 * 配套笔记  ../LT_0310_图与网格搜索_最小高度树.md
 * 无向树从叶子逐层剥离寻找中心。
 * 手算样例 1（参数列表 → 参考结果）  [4,[[1,0],[1,2],[1,3]]] → [1]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #463
 * https://leetcode.cn/problems/minimum-height-trees/
 * 拓扑排序、动态规划 On Trees (Rerooting)、Find Centroids of the Tree (DFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0310.Minimum%20Height%20Trees/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-height-trees.md
 */
public class LT0310MinimumHeightTrees {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        return new Method1.Solution().findMinHeightTrees(n, edges);
    }

    public List<Integer> findMinHeightTreesV2(int n, int[][] edges) {
        return new Method2.Solution().findMinHeightTrees(n, edges);
    }

    public List<Integer> findMinHeightTreesV3(int n, int[][] edges) {
        return new Method3.Solution().findMinHeightTrees(n, edges);
    }

    /**
     * 解法 1 · 拓扑排序
     * 高度是根到最远叶的距离。若对每个点当根做一次 BFS，总代价为 $O(n^2)$。树的直径中心至多两个，它们恰为最小高度的根。 叶子度数为 $1$。从全部叶子同时向内剥层，相当于拓扑排序：每剥一层，邻点度数减一，新叶子入队。最后一层剩下的 $1$ 或 $2$ 个结点即中心。单结点特判直接返回。 如果这棵树只有一个节点，那么这个节点就是最小高度树的根节点，直接返回这个节点即可。 如果这棵树有多个节点，那么一定存在叶子节点。叶子节点是只有一个相邻节点的节点。我们可以利用拓扑排序，从外向内剥离叶子节点，当我们到达最后一层的时候，剩下的节点就是最小高度树的根节点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0310.Minimum%20Height%20Trees/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findMinHeightTrees(int n, int[][] edges) {
                // 高度是根到最远叶的距离。若对每个点当根做一次 BFS，总代价为 O(n^2)。树的直径中心至多两个，它们恰为最小高度的根。 叶子度数为 1。从全部叶子同时向内剥层，相当于拓扑排序：每剥一层，邻点度数减一，新叶子入队。最后一层剩下的 1 或 2 个结点即中心。单结点特判直接返回。
                if (n == 1) {
                    return Arrays.asList(0);
                }
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                int[] degree = new int[n];
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                    ++degree[a];
                    ++degree[b];
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (degree[i] == 1) {
                        // 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,2] → [0,2,3]。
                        q.offer(i);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                while (!q.isEmpty()) {
                    ans.clear();
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int i = q.size(); i > 0; --i) {
                        int a = q.poll();
                        ans.add(a);
                        for (int b : g[a]) {
                            if (--degree[b] == 1) {
                                q.offer(b);
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 On Trees (Rerooting)
     * Rather than recomputing everything for each root, we can reuse information. The tree height from any node depends on the longest path in two directions: down into its subtree and up through its parent to the rest of the tree. We run two `dfs` passes. The first computes the two longest downward paths for each node (we need two in case the longest path goes through the child we came from). The second pass propagates informati…
     * 时间: O(V + E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-height-trees.md
     */
    public static class Method2 {
        public static class Solution {
            private List<List<Integer>> adj;
            private int[][] dp;

            public List<Integer> findMinHeightTrees(int n, int[][] edges) {
                adj = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 adj 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    adj.add(new ArrayList<>());
                }
                for (int[] edge : edges) {
                    adj.get(edge[0]).add(edge[1]);
                    adj.get(edge[1]).add(edge[0]);
                }

                dp = new int[n][2]; // top two heights for each node
                dfs(0, -1);
                dfs1(0, -1, 0);

                int minHgt = n;
                List<Integer> res = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    // 2. minHgt 是滚动维护的历史最小值。新候选 dp[i][0] 不能改进时保留原值。
                    minHgt = Math.min(minHgt, dp[i][0]);
                }
                for (int i = 0; i < n; i++) {
                    if (minHgt == dp[i][0]) {
                        res.add(i);
                    }
                }
                return res;
            }

            private void dfs(int node, int parent) {
                for (int nei : adj.get(node)) {
                    if (nei == parent) continue;
                    dfs(nei, node);
                    int curHgt = 1 + dp[nei][0];
                    if (curHgt > dp[node][0]) {
                        dp[node][1] = dp[node][0];
                        dp[node][0] = curHgt;
                    } else if (curHgt > dp[node][1]) {
                        dp[node][1] = curHgt;
                    }
                }
            }

            private void dfs1(int node, int parent, int topHgt) {
                if (topHgt > dp[node][0]) {
                    dp[node][1] = dp[node][0];
                    dp[node][0] = topHgt;
                } else if (topHgt > dp[node][1]) {
                    dp[node][1] = topHgt;
                }

                for (int nei : adj.get(node)) {
                    if (nei == parent) continue;
                    int toChild = 1 + ((dp[node][0] == 1 + dp[nei][0]) ? dp[node][1] : dp[node][0]);
                    dfs1(nei, node, toChild);
                }
            }
        }
    }

    /**
     * 解法 3 · Find Centroids of the Tree (DFS)
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * The minimum height trees are rooted at the centroid(s) of the tree. These centroids lie at the middle of the longest path (diameter) in the tree. If the diameter has odd length, there are two centroids; if even, there's exactly one. We find the diameter using two `bfs`/`dfs` passes: first find the farthest node from any starting point, then find the farthest node from that. The path between these two endpoints is the diamet…
     * 时间: O(V + E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-height-trees.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Integer>[] adj;
            private List<Integer> centroids;
            private int nodeB;

            public List<Integer> findMinHeightTrees(int n, int[][] edges) {
                if (n == 1)
                    return Collections.singletonList(0);

                adj = new ArrayList[n];
                for (int i = 0; i < n; ++i)
                    adj[i] = new ArrayList<>();

                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                    adj[edge[1]].add(edge[0]);
                }

                int nodeA = dfs(0, -1)[0];
                nodeB = dfs(nodeA, -1)[0];
                centroids = new ArrayList<>();
                findCentroids(nodeA, -1);

                int L = centroids.size();
                if (dfs(nodeA, -1)[1] % 2 == 0) {
                    return Collections.singletonList(centroids.get(L / 2));
                } else {
                    return Arrays.asList(centroids.get(L / 2 - 1), centroids.get(L / 2));
                }
            }

            private int[] dfs(int node, int parent) {
                // 样例 1 中，观察本行执行后 farthestNode 的变化（节选）  0 → 1 → 2 → 3。
                int farthestNode = node, maxDistance = 0;
                for (int neighbor : adj[node]) {
                    if (neighbor != parent) {
                        int[] res = dfs(neighbor, node);
                        if (res[1] + 1 > maxDistance) {
                            maxDistance = res[1] + 1;
                            farthestNode = res[0];
                        }
                    }
                }
                return new int[] { farthestNode, maxDistance };
            }

            private boolean findCentroids(int node, int parent) {
                if (node == nodeB) {
                    centroids.add(node);
                    return true;
                }
                for (int neighbor : adj[node]) {
                    if (neighbor != parent) {
                        if (findCentroids(neighbor, node)) {
                            centroids.add(node);
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(310, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":310,\"name\":\"findMinHeightTrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[1,0],[1,2],[1,3]]],\"expected\":[1]},{\"inputs\":[6,[[3,0],[3,1],[3,2],[3,4],[5,4]]],\"expected\":[3,4]}]}";
}
