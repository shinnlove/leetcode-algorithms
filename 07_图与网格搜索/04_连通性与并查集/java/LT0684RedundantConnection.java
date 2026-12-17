package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 684 · 冗余连接 / Redundant Connection · Medium
 * 配套笔记  ../LT_0684_图与网格搜索_冗余连接.md
 * 并查集合并失败的边构成环。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[1,3],[2,3]]] → [2,3]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #415
 * https://leetcode.cn/problems/redundant-connection/
 * 并查集、并查集（模板做法）、Cycle Detection (DFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0684.Redundant%20Connection/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/redundant-connection.md
 */
public class LT0684RedundantConnection {
    public int[] findRedundantConnection(int[][] edges) {
        return new Method1.Solution().findRedundantConnection(edges);
    }

    public int[] findRedundantConnectionV2(int[][] edges) {
        return new Method2.Solution().findRedundantConnection(edges);
    }

    public int[] findRedundantConnectionV3(int[][] edges) {
        return new Method3.Solution().findRedundantConnection(edges);
    }

    /**
     * 解法 1 · 并查集
     * 无向图由树加一条边而成，要删掉使图重新成树的那条（输入中最后出现的）。DFS 找环再比边序偏繁。 按输入顺序并查集连边：两端已连通则这条边在环上，即为答案；否则合并。第一次冲突就是最后那条多余边。 根据题意，我们需要找到一条可以删去的边，删除后剩余部分是一个有着 $n$ 个节点的树。我们可以遍历每一条边，判断这条边是否在同一个连通分量中。如果在同一个连通分量中，则说明这条边是多余的，可以删除，直接返回这条边即可。否则，我们将这条边所连接的两个节点合并到同一个连通分量中。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为边的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0684.Redundant%20Connection/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int[] findRedundantConnection(int[][] edges) {
                // 无向图由树加一条边而成，要删掉使图重新成树的那条（输入中最后出现的）。DFS 找环再比边序偏繁。 按输入顺序并查集连边：两端已连通则这条边在环上，即为答案；否则合并。第一次冲突就是最后那条多余边。
                int n = edges.length;
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                for (int i = 0;; ++i) {
                    // 1. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 1 → 2。
                    int pa = find(edges[i][0] - 1);
                    int pb = find(edges[i][1] - 1);
                    if (pa == pb) {
                        return edges[i];
                    }
                    p[pa] = pb;
                }
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 并查集（模板做法）
     * 方法一内嵌 `find`。抽出带按秩合并的 `UnionFind`，`union` 返回是否成功，主循环只判断失败即返回，逻辑相同、常数更好。 这里给出一个并查集的模板做法，供大家参考。
     * 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为边的数量，而 α(n) 是阿克曼函数的反函数，可以认为是一个很小的常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0684.Redundant%20Connection/README.md
     */
    public static class Method2 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // 方法一内嵌 find。抽出带按秩合并的 UnionFind，union 返回是否成功，主循环只判断失败即返回，逻辑相同、常数更好。
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 1 → 1。
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public int[] findRedundantConnection(int[][] edges) {
                UnionFind uf = new UnionFind(edges.length);
                for (int i = 0;; ++i) {
                    if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                        return edges[i];
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 三色 DFS 判环
     * 以 dfs(u, -1, adj, visit) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * A tree cannot contain a cycle. While adding edges one by one, the first edge that creates a cycle is the redundant connection. For each new edge `(u, v)`: - Temporarily add it to the graph - Run `dfs` to check if a cycle exists - If `dfs` revisits a node (not coming from its parent), a cycle is formed → that edge is the answer
     * 时间: O(E * (V + E)) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/redundant-connection.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] findRedundantConnection(int[][] edges) {
                int n = edges.length;
                List<List<Integer>> adj = new ArrayList<>();
                for (int i = 0; i <= n; i++) {
                    // 样例 1 中，观察本行执行后 adj 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    adj.add(new ArrayList<>());
                }

                for (int[] edge : edges) {
                    int u = edge[0], v = edge[1];
                    adj.get(u).add(v);
                    adj.get(v).add(u);
                    boolean[] visit = new boolean[n + 1];

                    if (dfs(u, -1, adj, visit)) {
                        return edge;
                    }
                }
                return new int[0];
            }

            private boolean dfs(int node, int parent,
                                List<List<Integer>> adj, boolean[] visit) {
                if (visit[node]) {
                    return true;
                }

                visit[node] = true;
                for (int nei : adj.get(node)) {
                    if (nei == parent) {
                        continue;
                    }
                    if (dfs(nei, node, adj, visit)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(684, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":684,\"name\":\"findRedundantConnection\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[1,3],[2,3]]],\"expected\":[2,3]},{\"inputs\":[[[1,2],[2,3],[3,4],[1,4],[1,5]]],\"expected\":[1,4]}]}";
}
