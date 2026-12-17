package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1059 · 从起点到终点的所有路径 / All Paths from Source Lead to Destination · Medium
 * 配套笔记  ../LT_1059_图与网格搜索_从起点到终点的所有路径.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2]],0,2] → false
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1736
 * https://leetcode.cn/problems/all-paths-from-source-lead-to-destination/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1059.All%20Paths%20from%20Source%20Lead%20to%20Destination/README.md
 */
public class LT1059AllPathsFromSourceLeadToDestination {
    public boolean leadsToDestination(int n, int[][] edges, int source, int destination) {
        return new Method1.Solution().leadsToDestination(n, edges, source, destination);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(source) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 要确认从 $source$ 出发的每条路径都停在 $destination$ 且图中无环通向别处。 $n,m≤ 10^4$，应对每个点记忆「正在访问 / 已确认可达终点」，以免重复搜索。 终点若仍有出边则不能作为终止。DFS 遇状态 $1$ 为环；无出边则必须等于终点；否则先标 $1$ 再要求所有后继成功，最后标 $2$。 从 $source$ 出发的搜索结果即为答案。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1059.All%20Paths%20from%20Source%20Lead%20to%20Destination/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int[] st;
            private int destination;

            public boolean leadsToDestination(int n, int[][] edges, int source, int destination) {
                this.destination = destination;
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    g[e[0]].add(e[1]);
                }
                if (!g[destination].isEmpty()) {
                    return false;
                }
                st = new int[n];
                return dfs(source);
            }

            private boolean dfs(int i) {
                if (st[i] != 0) {
                    return st[i] == 2;
                }
                if (g[i].isEmpty()) {
                    return i == destination;
                }
                st[i] = 1;
                for (int j : g[i]) {
                    if (!dfs(j)) {
                        return false;
                    }
                }
                st[i] = 2;
                return true;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 遍历每个顶点、每条边常数次，含构图 O(V+E) 时间与 O(V+E) 空间；复制邻居列表与输出也在此界内。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1059.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * Credit: https://leetcode.com/problems/all-paths-from-source-lead-to-destination/editorial/
         * A very powerful algorithm, three colors to DFS a tree/graph.
         */
        public static enum Color {
            WHITE,
            GRAY,
            BLACK
        }

        public boolean leadsToDestination(int n, int[][] edges, int source, int destination) {
            List<Integer>[] graph = buildGraph(n, edges);
            Color[] colors = new Color[n];
            for (int i = 0; i < n; i++) {
                colors[i] = Color.WHITE;
            }
            return leadsToDest(graph, colors, source, destination);
        }

        private boolean leadsToDest(
                List<Integer>[] graph, Color[] colors, int node, int destination) {
            // if it's not WHITE, then it should be BLACK, otherwise, there's a circle
            if (colors[node] != Color.WHITE) {
                return colors[node] == Color.BLACK;
            }
            // if this is a leaf node, then it should be destination, otherwise, it's a dead end and
            // we return false
            if (graph[node].size() == 0) {
                return node == destination;
            }

            // now, we start processing this node and mark it as GRAY
            colors[node] = Color.GRAY;
            for (int neighbor : graph[node]) {
                if (!leadsToDest(graph, colors, neighbor, destination)) {
                    return false;
                }
            }
            // recursive processing is done, we mark it as BLACK
            colors[node] = Color.BLACK;
            return true;
        }

        private static List<Integer>[] buildGraph(int n, int[][] edges) {
            List<Integer>[] graph = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                graph[i] = new ArrayList<>();
            }
            for (int[] edge : edges) {
                graph[edge[0]].add(edge[1]);
            }
            return graph;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1059, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1059,\"name\":\"leadsToDestination\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1],[0,2]],0,2],\"expected\":false},{\"inputs\":[4,[[0,1],[0,3],[1,2],[2,1]],0,3],\"expected\":false},{\"inputs\":[4,[[0,1],[0,2],[1,3],[2,3]],0,3],\"expected\":true}]}";
}
