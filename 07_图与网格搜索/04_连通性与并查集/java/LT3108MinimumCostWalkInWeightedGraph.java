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
 * LeetCode 3108 · 带权图里旅途的最小代价 / Minimum Cost Walk in Weighted Graph · Hard
 * 配套笔记  ../LT_3108_图与网格搜索_带权图里旅途的最小代价.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[0,1,7],[1,3,7],[1,2,1]],[[0,3],[3,4]]] → [1,-1]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1117
 * https://leetcode.cn/problems/minimum-cost-walk-in-weighted-graph/
 * 贪心 + 并查集、并查集、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3108.Minimum%20Cost%20Walk%20in%20Weighted%20Graph/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3108.%20Minimum%20Cost%20Walk%20in%20Weighted%20Graph
 */
public class LT3108MinimumCostWalkInWeightedGraph {
    public int[] minimumCost(int n, int[][] edges, int[][] query) {
        return new Method1.Solution().minimumCost(n, edges, query);
    }

    public int[] minimumCostV2(int n, int[][] edges, int[][] query) {
        return new Method2.Solution().minimumCost(n, edges, query);
    }

    /**
     * 解法 1 · 贪心 + 并查集
     * 路径代价是沿途边权的按位与，多次经过边只会让结果不增。若对每个查询单独搜最短（最小与）路， $q$ 较大时重复遍历同一连通块。 正整数反复按位与只会单调变小，同一连通分量内走遍所有边得到的与值即该分量能达到的最小代价。不同分量之间不存在路径。 因此用并查集合并所有边，再对每个分量把其边权全部与进根上的 $g[root]$。查询时若两端同根则返回该值，同点为 $0$，否则为 $-1$。
     * 时间复杂度 O((n + m + q) α(n))，空间复杂度 O(n)。其中 n, m 和 q 分别表示节点数、边数和查询数，而 α(n) 表示 Ackermann 函数的反函数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3108.Minimum%20Cost%20Walk%20in%20Weighted%20Graph/README.md
     */
    public static class Method1 {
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

            public int size(int x) {
                return size[find(x)];
            }
        }

        public static class Solution {
            private UnionFind uf;
            private int[] g;

            public int[] minimumCost(int n, int[][] edges, int[][] query) {
                uf = new UnionFind(n);
                for (var e : edges) {
                    uf.union(e[0], e[1]);
                }
                g = new int[n];
                Arrays.fill(g, -1);
                for (var e : edges) {
                    int root = uf.find(e[0]);
                    g[root] &= e[2];
                }
                int m = query.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int s = query[i][0], t = query[i][1];
                    ans[i] = f(s, t);
                }
                return ans;
            }

            private int f(int u, int v) {
                if (u == v) {
                    return 0;
                }
                int a = uf.find(u), b = uf.find(v);
                return a == b ? g[a] : -1;
            }
        }
    }

    /**
     * 解法 2 · 并查集、位运算
     * 时间 O(nlog^* n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3108.%20Minimum%20Cost%20Walk%20in%20Weighted%20Graph
     */
    public static class Method2 {
        public static class UnionFind {
          public UnionFind(int n) {
            id = new int[n];
            rank = new int[n];
            weight = new int[n];
            for (int i = 0; i < n; ++i)
              id[i] = i;
            // 2^17 - 1 is the minimum number in the form 2^x - 1 > 10^5.
            Arrays.fill(weight, (1 << 17) - 1);
          }

          public void unionByRank(int u, int v, int w) {
            final int i = find(u);
            final int j = find(v);
            final int newWeight = weight[i] & weight[j] & w;
            weight[i] = newWeight;
            weight[j] = newWeight;
            if (i == j)
              return;
            if (rank[i] < rank[j]) {
              id[i] = j;
            } else if (rank[i] > rank[j]) {
              id[j] = i;
            } else {
              id[i] = j;
              ++rank[j];
            }
          }

          public int getMinCost(int u, int v) {
            if (u == v)
              return 0;
            final int i = find(u);
            final int j = find(v);
            return i == j ? weight[i] : -1;
          }

          private int[] id;
          private int[] rank;
          private int[] weight;

          private int find(int u) {
            return id[u] == u ? u : (id[u] = find(id[u]));
          }
        }

        public static class Solution {
          public int[] minimumCost(int n, int[][] edges, int[][] query) {
            int[] ans = new int[query.length];
            UnionFind uf = new UnionFind(n);

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              final int w = edge[2];
              uf.unionByRank(u, v, w);
            }

            for (int i = 0; i < query.length; ++i) {
              final int u = query[i][0];
              final int v = query[i][1];
              ans[i] = uf.getMinCost(u, v);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 并查集
     * 与首解相比，省去不相交集。 先把关系映射到代表元，再对代表元做合并或比较。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3101_3200/s3108_minimum_cost_walk_in_weighted_graph/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] minimumCost(int n, int[][] edges, int[][] query) {
                int i;
                int[] parent = new int[n];
                int[] bitwise = new int[n];
                int[] size = new int[n];
                for (i = 0; i < n; i++) {
                    parent[i] = i;
                    size[i] = 1;
                    bitwise[i] = -1;
                }
                int len = edges.length;
                for (i = 0; i < len; i++) {
                    // 样例 1 中，观察本行执行后 node1 的变化（节选）  0 → 1 → 1。
                    int node1 = edges[i][0];
                    int node2 = edges[i][1];
                    int weight = edges[i][2];
                    int parent1 = findParent(node1, parent);
                    int parent2 = findParent(node2, parent);
                    if (parent1 == parent2) {
                        bitwise[parent1] &= weight;
                    } else {
                        int bitwiseVal;
                        boolean check1 = bitwise[parent1] == -1;
                        boolean check2 = bitwise[parent2] == -1;
                        if (check1 && check2) {
                            bitwiseVal = weight;
                        } else if (check1) {
                            bitwiseVal = weight & bitwise[parent2];
                        } else if (check2) {
                            bitwiseVal = weight & bitwise[parent1];
                        } else {
                            bitwiseVal = weight & bitwise[parent1] & bitwise[parent2];
                        }
                        if (size[parent1] >= size[parent2]) {
                            parent[parent2] = parent1;
                            size[parent1] += size[parent2];
                            bitwise[parent1] = bitwiseVal;
                        } else {
                            parent[parent1] = parent2;
                            size[parent2] += size[parent1];
                            bitwise[parent2] = bitwiseVal;
                        }
                    }
                }
                int queryLen = query.length;
                int[] result = new int[queryLen];
                for (i = 0; i < queryLen; i++) {
                    int start = query[i][0];
                    int end = query[i][1];
                    int parentStart = findParent(start, parent);
                    int parentEnd = findParent(end, parent);
                    if (start == end) {
                        result[i] = 0;
                    } else if (parentStart == parentEnd) {
                        result[i] = bitwise[parentStart];
                    } else {
                        result[i] = -1;
                    }
                }
                return result;
            }

            private int findParent(int node, int[] parent) {
                while (parent[node] != node) {
                    node = parent[node];
                }
                return node;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3108, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3108,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[0,1,7],[1,3,7],[1,2,1]],[[0,3],[3,4]]],\"expected\":[1,-1]},{\"inputs\":[3,[[0,2,7],[0,1,15],[1,2,6],[1,2,1]],[[1,2]]],\"expected\":[0]}]}";
}
