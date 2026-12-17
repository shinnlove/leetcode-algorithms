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
 * LeetCode 785 · 判断二分图 / Is Graph Bipartite? · Medium
 * 配套笔记  ../LT_0785_图与网格搜索_判断二分图.md
 * 相邻节点必须不同色，遍历所有连通分量。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[0,2],[0,1,3],[0,2]]] → false
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #282
 * https://leetcode.cn/problems/is-graph-bipartite/
 * 染色法判定二分图、并查集、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0785.Is%20Graph%20Bipartite/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-graph-bipartite.md
 */
public class LT0785IsGraphBipartite {
    public boolean isBipartite(int[][] graph) {
        return new Method1.Solution().isBipartite(graph);
    }

    public boolean isBipartiteV2(int[][] graph) {
        return new Method2.Solution().isBipartite(graph);
    }

    public boolean isBipartiteV3(int[][] graph) {
        return new Method3.Solution().isBipartite(graph);
    }

    /**
     * 解法 1 · 染色法判定二分图
     * 以 dfs(i, 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 判断无向图是否二分。 $n≤ 100$，从每个未染色点用两种颜色 DFS，邻点必须异色；若已染色且同色则失败。 图可能不连通，要对每个连通块都染一遍。 遍历所有节点进行染色，比如初始为白色，DFS 对节点相邻的点染上另外一种颜色。如果要染色某节点时，要染的目标颜色和该节点的已经染过的颜色不同，则说明不能构成二分图。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0785.Is%20Graph%20Bipartite/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] color;
            private int[][] g;

            public boolean isBipartite(int[][] graph) {
                // 判断无向图是否二分。 n\le 100，从每个未染色点用两种颜色 DFS，邻点必须异色；若已染色且同色则失败。 图可能不连通，要对每个连通块都染一遍。
                int n = graph.length;
                color = new int[n];
                g = graph;
                for (int i = 0; i < n; ++i) {
                    if (color[i] == 0 && !dfs(i, 1)) {
                        return false;
                    }
                }
                return true;
            }

            private boolean dfs(int a, int c) {
                color[a] = c;
                for (int b : g[a]) {
                    if (color[b] == c || (color[b] == 0 && !dfs(b, -c))) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * 染色可用并查集改写：一个点的所有邻居应在同一部，且不与该点同部。 若某点与邻居已在同一集合则不是二分图；否则把该点的邻居互相合并。 对于本题，如果是二分图，那么图中每个顶点的所有邻接点都应该属于同一集合，且不与顶点处于同一集合，因此我们可以使用并查集。遍历图中每个顶点，如果发现存在当前顶点与对应的邻接点处于同一个集合，说明不是二分图。否则将当前节点的邻接点相互进行合并。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0785.Is%20Graph%20Bipartite/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] p;

            public boolean isBipartite(int[][] graph) {
                // 染色可用并查集改写：一个点的所有邻居应在同一部，且不与该点同部。 若某点与邻居已在同一集合则不是二分图；否则把该点的邻居互相合并。
                int n = graph.length;
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                for (int a = 0; a < n; ++a) {
                    for (int b : graph[a]) {
                        // 1. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 0 → 0 → 1。
                        int pa = find(a), pb = find(b);
                        if (pa == pb) {
                            return false;
                        }
                        // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                        p[pb] = find(graph[a][0]);
                    }
                }
                return true;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * BFS provides another way to check 2-colorability. Starting from an uncolored node, we assign it a color and add it to a queue. For each node we process, we check all neighbors: if a neighbor has the same color, the graph is not bipartite; if uncolored, we assign it the opposite color and enqueue it. BFS naturally explores the graph level by level, alternating colors between levels.
     * 时间: O(V + E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-graph-bipartite.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isBipartite(int[][] graph) {
                int n = graph.length;
                int[] color = new int[n]; // Map node i -> odd=1, even=-1

                for (int i = 0; i < n; i++) {
                    if (color[i] != 0) continue;
                    Queue<Integer> q = new LinkedList<>();
                    q.offer(i);
                    color[i] = -1;

                    while (!q.isEmpty()) {
                        int node = q.poll();
                        for (int nei : graph[node]) {
                            if (color[nei] == color[node]) {
                                return false;
                            } else if (color[nei] == 0) {
                                // 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,2] → [1,2,3]。
                                q.offer(nei);
                                color[nei] = -color[node];
                            }
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(785, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":785,\"name\":\"isBipartite\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[0,2],[0,1,3],[0,2]]],\"expected\":false},{\"inputs\":[[[1,3],[0,2],[1,3],[0,2]]],\"expected\":true}]}";
}
