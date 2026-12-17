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
 * LeetCode 2359 · 找到离给定两个节点最近的节点 / Find Closest Node to Given Two Nodes · Medium
 * 配套笔记  ../LT_2359_图与网格搜索_找到离给定两个节点最近的节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,3,-1],0,1] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1267
 * https://leetcode.cn/problems/find-closest-node-to-given-two-nodes/
 * BFS + 枚举公共点、深度优先搜索、迭代 深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2359.Find%20Closest%20Node%20to%20Given%20Two%20Nodes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-closest-node-to-given-two-nodes.md
 */
public class LT2359FindClosestNodeToGivenTwoNodes {
    public int closestMeetingNode(int[] edges, int node1, int node2) {
        return new Method1.Solution().closestMeetingNode(edges, node1, node2);
    }

    public int closestMeetingNodeV2(int[] edges, int node1, int node2) {
        return new Method2.Solution().closestMeetingNode(edges, node1, node2);
    }

    public int closestMeetingNodeV3(int[] edges, int node1, int node2) {
        return new Method3.Solution().closestMeetingNode(edges, node1, node2);
    }

    /**
     * 解法 1 · BFS + 枚举公共点
     * 每个点出度至多 $1$，从 $node1$、 $node2$ 出发的可达点构成两条链（或环上的一段）。 $n ≤ 10^5$，适合各做一次 BFS。 求出两份距离后枚举每个公共点，最小化 $max(d_1[i],d_2[i])$，并列取更小编号。不可达保持无穷大。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2359.Find%20Closest%20Node%20to%20Given%20Two%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private List<Integer>[] g;

            public int closestMeetingNode(int[] edges, int node1, int node2) {
                n = edges.length;
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    if (edges[i] != -1) {
                        g[i].add(edges[i]);
                    }
                }
                int[] d1 = f(node1);
                int[] d2 = f(node2);
                int d = 1 << 30;
                int ans = -1;
                for (int i = 0; i < n; ++i) {
                    int t = Math.max(d1[i], d2[i]);
                    // 1. 边界自测  令 t 恰好等于 d，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (t < d) {
                        d = t;
                        ans = i;
                    }
                }
                return ans;
            }

            private int[] f(int i) {
                int[] dist = new int[n];
                Arrays.fill(dist, 1 << 30);
                dist[i] = 0;
                Deque<Integer> q = new ArrayDeque<>();
                // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [1]。
                q.offer(i);
                while (!q.isEmpty()) {
                    i = q.poll();
                    for (int j : g[i]) {
                        if (dist[j] == 1 << 30) {
                            dist[j] = dist[i] + 1;
                            q.offer(j);
                        }
                    }
                }
                return dist;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * 以 dfs(node1, edges, node1Dist) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * DFS achieves the same goal as BFS here. Starting from each source node, we recursively follow edges and record distances. The graph structure (each node has at most one outgoing edge) means DFS naturally follows the single path from each source without branching.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-closest-node-to-given-two-nodes.md
     */
    public static class Method2 {
        public static class Solution {
            public int closestMeetingNode(int[] edges, int node1, int node2) {
                int n = edges.length;
                int[] node1Dist = new int[n];
                int[] node2Dist = new int[n];
                Arrays.fill(node1Dist, -1);
                Arrays.fill(node2Dist, -1);
                node1Dist[node1] = 0;
                node2Dist[node2] = 0;

                dfs(node1, edges, node1Dist);
                dfs(node2, edges, node2Dist);

                int res = -1, resDist = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (Math.min(node1Dist[i], node2Dist[i]) != -1) {
                        int dist = Math.max(node1Dist[i], node2Dist[i]);
                        if (dist < resDist) {
                            resDist = dist;
                            res = i;
                        }
                    }
                }
                return res;
            }

            private void dfs(int node, int[] edges, int[] dist) {
                // 样例 1 中，观察本行执行后 nei 的变化（节选）  2 → 3 → -1 → 2。
                int nei = edges[node];
                if (nei != -1 && dist[nei] == -1) {
                    dist[nei] = dist[node] + 1;
                    dfs(nei, edges, dist);
                }
            }
        }
    }

    /**
     * 解法 3 · 迭代 深度优先搜索
     * 以 dfs(node1, edges, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Since each node has exactly one outgoing edge, we can replace recursion with a simple while loop. Starting from each source, we follow edges iteratively until we reach `-1` or a visited node. This avoids recursion overhead while computing the same distances.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-closest-node-to-given-two-nodes.md
     */
    public static class Method3 {
        public static class Solution {
            public int closestMeetingNode(int[] edges, int node1, int node2) {
                int n = edges.length;
                int[] node1Dist = dfs(node1, edges, n);
                int[] node2Dist = dfs(node2, edges, n);

                int res = -1, resDist = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (Math.min(node1Dist[i], node2Dist[i]) != -1) {
                        int dist = Math.max(node1Dist[i], node2Dist[i]);
                        if (dist < resDist) {
                            resDist = dist;
                            res = i;
                        }
                    }
                }
                return res;
            }

            private int[] dfs(int node, int[] edges, int n) {
                int[] dist = new int[n];
                Arrays.fill(dist, -1);
                dist[node] = 0;
                while (edges[node] != -1 && dist[edges[node]] == -1) {
                    // 样例 1 中，观察本行执行后 nei 的变化（节选）  2 → 3 → 2 → 3。
                    int nei = edges[node];
                    dist[nei] = dist[node] + 1;
                    node = nei;
                }
                return dist;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2359, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2359,\"name\":\"closestMeetingNode\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,3,-1],0,1],\"expected\":2},{\"inputs\":[[1,2,-1],0,2],\"expected\":2}]}";
}
