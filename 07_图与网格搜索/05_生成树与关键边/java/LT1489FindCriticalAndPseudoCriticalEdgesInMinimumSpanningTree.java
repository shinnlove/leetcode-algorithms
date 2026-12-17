package com.shinnlove.springall.algorithm.leetcode.graph_07.mst;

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
 * LeetCode 1489 · 找到最小生成树里的关键边和伪关键边 / Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree · Hard
 * 配套笔记  ../LT_1489_图与网格搜索_找到最小生成树里的关键边和伪关键边.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[0,1,1],[1,2,1],[2,3,2],[0,3,2],[0,4,3],[3,4,3],[1,4,6]]] → [[0,1],[2,3,4,5]]
 * 自测  有多条等权边时，换用其中另一条边后，先检查是否仍然连通，再比较总权重。
 * 07_图与网格搜索 / 05_生成树与关键边 · 全局 #1073
 * https://leetcode.cn/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/
 * Kruskal 算法、Dijkstra's Algorithm、Kruskal's Algorithm + DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1489.Find%20Critical%20and%20Pseudo-Critical%20Edges%20in%20Minimum%20Spanning%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree.md
 */
public class LT1489FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        return new Method1.Solution().findCriticalAndPseudoCriticalEdges(n, edges);
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdgesV2(int n, int[][] edges) {
        return new Method2.Solution().findCriticalAndPseudoCriticalEdges(n, edges);
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdgesV3(int n, int[][] edges) {
        return new Method3.Solution().findCriticalAndPseudoCriticalEdges(n, edges);
    }

    /**
     * 解法 1 · Kruskal 算法
     * $n≤ 100$、边至多 $200$，可多次求 MST。先 Kruskal 得到最小生成树权值 $v$。 一条边是关键边，当且仅当删去后无法连通或权值大于 $v$；否则若强制加入后仍能得到权值 $v$，则为伪关键边。对每条边各做一次带删除与带强制加入的 Kruskal。
     * n 个点、m 条边。排序后对每条边重新测试 Kruskal 的保守上界 O(m²α(n)+m log m)，空间 O(n+m)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1489.Find%20Critical%20and%20Pseudo-Critical%20Edges%20in%20Minimum%20Spanning%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
                for (int i = 0; i < edges.length; ++i) {
                    int[] e = edges[i];
                    int[] t = new int[4];
                    System.arraycopy(e, 0, t, 0, 3);
                    t[3] = i;
                    edges[i] = t;
                }
                Arrays.sort(edges, Comparator.comparingInt(a -> a[2]));
                int v = 0;
                UnionFind uf = new UnionFind(n);
                for (int[] e : edges) {
                    // 1. 样例 1 中，观察本行执行后 f 的变化（节选）  0 → 1 → 2 → 0。
                    int f = e[0], t = e[1], w = e[2];
                    if (uf.union(f, t)) {
                        v += w;
                    }
                }
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < 2; ++i) {
                    ans.add(new ArrayList<>());
                }
                for (int[] e : edges) {
                    int f = e[0], t = e[1], w = e[2], i = e[3];
                    uf = new UnionFind(n);
                    int k = 0;
                    for (int[] ne : edges) {
                        int x = ne[0], y = ne[1], z = ne[2], j = ne[3];
                        if (j != i && uf.union(x, y)) {
                            k += z;
                        }
                    }
                    if (uf.getN() > 1 || (uf.getN() == 1 && k > v)) {
                        ans.get(0).add(i);
                        continue;
                    }
                    uf = new UnionFind(n);
                    uf.union(f, t);
                    k = w;
                    for (int[] ne : edges) {
                        int x = ne[0], y = ne[1], z = ne[2], j = ne[3];
                        if (j != i && uf.union(x, y)) {
                            k += z;
                        }
                    }
                    if (k == v) {
                        ans.get(1).add(i);
                    }
                }
                return ans;
            }
        }

        public static class UnionFind {
            private int[] p;
            private int n;

            public UnionFind(int n) {
                p = new int[n];
                this.n = n;
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
            }

            public int getN() {
                return n;
            }

            public boolean union(int a, int b) {
                if (find(a) == find(b)) {
                    return false;
                }
                p[find(a)] = find(b);
                --n;
                return true;
            }

            public int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · Dijkstra's Algorithm
     * For each edge connecting nodes `u` and `v` with weight `w`, we ask: is there an alternate path from `u` to `v` using only edges with weight at most `w`? We use a modified Dijkstra that finds the minimax path (minimizing the maximum edge weight along the path). If the edge's weight is strictly less than the minimax without it, the edge is critical. If equal to the minimax, it is pseudo-critical.
     * 时间: O(E ^ 2 log V) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree.md
     */
    public static class Method2 {
        public static class Solution {
            private List<int[]>[] adj;

            public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
                for (int i = 0; i < edges.length; i++) {
                    edges[i] = Arrays.copyOf(edges[i], edges[i].length + 1);
                    edges[i][3] = i;
                }

                adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    adj[edge[0]].add(new int[]{edge[1], edge[2], edge[3]});
                    adj[edge[1]].add(new int[]{edge[0], edge[2], edge[3]});
                }


                List<Integer> critical = new ArrayList<>();
                List<Integer> pseudo = new ArrayList<>();

                for (int[] edge : edges) {
                    int u = edge[0], v = edge[1], w = edge[2], idx = edge[3];
                    if (w < minimax(n, u, v, idx)) {
                        critical.add(idx);
                    } else if (w == minimax(n, u, v, -1)) {
                        pseudo.add(idx);
                    }
                }

                return Arrays.asList(critical, pseudo);
            }

            public int minimax(int n, int src, int dst, int excludeIdx) {
                int[] dist = new int[n];
                Arrays.fill(dist, Integer.MAX_VALUE);
                dist[src] = 0;

                PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                pq.offer(new int[]{0, src});

                while (!pq.isEmpty()) {
                    int[] curr = pq.poll();
                    // 1. 样例 1 中，观察本行执行后 maxW 的变化（节选）  0 → 2 → 2 → 2。
                    int maxW = curr[0], u = curr[1];
                    if (u == dst) return maxW;

                    for (int[] neighbor : adj[u]) {
                        int v = neighbor[0], weight = neighbor[1], edgeIdx = neighbor[2];
                        if (edgeIdx == excludeIdx) continue;
                        int newW = Math.max(maxW, weight);
                        // 2. 边界自测  令 newW 恰好等于 dist[v]，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (newW < dist[v]) {
                            dist[v] = newW;
                            pq.offer(new int[]{newW, v});
                        }
                    }
                }
                return Integer.MAX_VALUE;
            }
        }
    }

    /**
     * 解法 3 · Kruskal's Algorithm + DFS
     * After building one MST, edges not in the MST create cycles when added. We use `DFS` to find the path in the MST between the endpoints of each non-MST edge. If any edge on this path has the same weight as the non-MST edge, both edges are pseudo-critical (they can be swapped). MST edges not identified as pseudo-critical are critical.
     * 时间: O(E ^ 2) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree.md
     */
    public static class Method3 {
        public static class UnionFind {
            private int[] parent;
            private int[] size;

            public UnionFind(int n) {
                parent = new int[n];
                size = new int[n];
                for (int i = 0; i < n; i++) {
                    parent[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int node) {
                if (parent[node] != node) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    parent[node] = find(parent[node]);
                }
                return parent[node];
            }

            public boolean union(int u, int v) {
                int pu = find(u);
                int pv = find(v);
                if (pu == pv) {
                    return false;
                }
                if (size[pu] < size[pv]) {
                    int temp = pu;
                    pu = pv;
                    pv = temp;
                }
                size[pu] += size[pv];
                parent[pv] = pu;
                return true;
            }
        }

        public static class Solution {
            private List<List<Integer>> mst;
            private Set<Integer> mstEdges;
            private Set<Integer> pseudoCriticalEdges;
            private int destination;
            private List<Integer> path;

            public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
                mst = new ArrayList<>();
                mstEdges = new HashSet<>();
                pseudoCriticalEdges = new HashSet<>();

                for (int i = 0; i < n; i++) {
                    // 2. 样例 1 中，观察本行执行后 mst 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    mst.add(new ArrayList<>());
                }

                List<int[]> edgeList = new ArrayList<>();
                for (int i = 0; i < edges.length; i++) {
                    edgeList.add(new int[]{edges[i][2], edges[i][0], edges[i][1], i});
                }
                edgeList.sort(Comparator.comparingInt(a -> a[0]));

                UnionFind uf = new UnionFind(n);
                for (int[] edge : edgeList) {
                    int weight = edge[0], u = edge[1], v = edge[2], index = edge[3];
                    if (uf.union(u, v)) {
                        mst.get(u).add(index);
                        mst.get(v).add(index);
                        mstEdges.add(index);
                    }
                }

                for (int i = 0; i < edges.length; i++) {
                    if (mstEdges.contains(i)) {
                        continue;
                    }
                    path = new ArrayList<>();
                    destination = edges[i][1];
                    if (dfs(edges[i][0], -1, edges)) {
                        for (int p : path) {
                            if (edges[p][2] == edges[i][2]) {
                                pseudoCriticalEdges.add(i);
                                pseudoCriticalEdges.add(p);
                            }
                        }
                    }
                }

                List<Integer> critical = new ArrayList<>();
                for (int edge : mstEdges) {
                    if (!pseudoCriticalEdges.contains(edge)) {
                        critical.add(edge);
                    }
                }

                return Arrays.asList(critical, new ArrayList<>(pseudoCriticalEdges));
            }

            private boolean dfs(int node, int parent, int[][] edges) {
                if (node == destination) {
                    return true;
                }
                for (int edgeIndex : mst.get(node)) {
                    if (edgeIndex == parent) {
                        continue;
                    }
                    path.add(edgeIndex);
                    int nextNode = edges[edgeIndex][0] == node ? edges[edgeIndex][1] : edges[edgeIndex][0];
                    if (dfs(nextNode, edgeIndex, edges)) {
                        return true;
                    }
                    path.remove(path.size() - 1);
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1489, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1489,\"name\":\"findCriticalAndPseudoCriticalEdges\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[0,1,1],[1,2,1],[2,3,2],[0,3,2],[0,4,3],[3,4,3],[1,4,6]]],\"expected\":[[0,1],[2,3,4,5]]},{\"inputs\":[4,[[0,1,1],[1,2,1],[2,3,1],[0,3,1]]],\"expected\":[[],[0,1,2,3]]}]}";
}
