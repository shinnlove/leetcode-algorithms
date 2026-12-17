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
 * LeetCode 2685 · 统计完全连通分量的数量 / Count the Number of Complete Components · Medium
 * 配套笔记  ../LT_2685_图与网格搜索_统计完全连通分量的数量.md
 * 手算样例 1（参数列表 → 参考结果）  [6,[[0,1],[0,2],[1,2],[3,4]]] → 3
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1056
 * https://leetcode.cn/problems/count-the-number-of-complete-components/
 * DFS、并查集、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2685.Count%20the%20Number%20of%20Complete%20Components/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2685.%20Count%20the%20Number%20of%20Complete%20Components
 */
public class LT2685CountTheNumberOfCompleteComponents {
    public int countCompleteComponents(int n, int[][] edges) {
        return new Method1.Solution().countCompleteComponents(n, edges);
    }

    public int countCompleteComponentsV2(int n, int[][] edges) {
        return new Method2.Solution().countCompleteComponents(n, edges);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 完全连通分量要求块内任意两点都有边。枚举块后再两两检查边， $n ≤ 50$ 尚可，但一遍 DFS 已能同时得到点数与边数。 无向图中边被两端各计一次，故完全图满足 $x(x-1)=y$。对每个未访问点 DFS 累加 $(x,y)$ 并检验该等式。 我们先根据题目给定的边建立一个邻接表 $g$，其中 $g[i]$ 表示顶点 $i$ 的邻接点集合。 然后我们从 $0$ 开始遍历所有顶点，如果当前顶点没有被访问过，我们就从当前顶点开始进行深度优先搜索，统计当前连通分量的顶点数 $x$ 和边数 $y$。如果 $\frac{x(x-1)}{2} = y$，那么当前连通分量就是完全连通分量，我们将答案加一。 最后我们返回答案即可。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是顶点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2685.Count%20the%20Number%20of%20Complete%20Components/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private boolean[] vis;

            public int countCompleteComponents(int n, int[][] edges) {
                // 完全连通分量要求块内任意两点都有边。枚举块后再两两检查边， n \le 50 尚可，但一遍 DFS 已能同时得到点数与边数。 无向图中边被两端各计一次，故完全图满足 x(x-1)=y。对每个未访问点 DFS 累加 (x,y) 并检验该等式。
                g = new List[n];
                vis = new boolean[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (!vis[i]) {
                        int[] t = dfs(i);
                        if (t[0] * (t[0] - 1) == t[1]) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }

            private int[] dfs(int i) {
                // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i] = true;
                int x = 1, y = g[i].size();
                for (int j : g[i]) {
                    if (!vis[j]) {
                        int[] t = dfs(j);
                        x += t[0];
                        y += t[1];
                    }
                }
                return new int[] {x, y};
            }
        }
    }

    /**
     * 解法 2 · 并查集、哈希集合
     * 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2685.%20Count%20the%20Number%20of%20Complete%20Components
     */
    public static class Method2 {
        public static class UnionFind {
          public UnionFind(int n) {
            id = new int[n];
            rank = new int[n];
            nodeCount = new int[n];
            edgeCount = new int[n];
            for (int i = 0; i < n; ++i) {
              id[i] = i;
              nodeCount[i] = 1;
            }
          }

          public void unionByRank(int u, int v) {
            final int i = find(u);
            final int j = find(v);
            ++edgeCount[i];
            if (i == j)
              return;
            if (rank[i] < rank[j]) {
              id[i] = j;
              edgeCount[j] += edgeCount[i];
              nodeCount[j] += nodeCount[i];
            } else if (rank[i] > rank[j]) {
              id[j] = i;
              edgeCount[i] += edgeCount[j];
              nodeCount[i] += nodeCount[j];
            } else {
              id[i] = j;
              edgeCount[j] += edgeCount[i];
              nodeCount[j] += nodeCount[i];
              ++rank[j];
            }
          }

          public int find(int u) {
            return id[u] == u ? u : (id[u] = find(id[u]));
          }

          public boolean isComplete(int u) {
            return nodeCount[u] * (nodeCount[u] - 1) / 2 == edgeCount[u];
          }

          private int[] id;
          private int[] rank;
          private int[] nodeCount;
          private int[] edgeCount;
        }

        public static class Solution {
          public int countCompleteComponents(int n, int[][] edges) {
            int ans = 0;
            UnionFind uf = new UnionFind(n);
            Set<Integer> parents = new HashSet<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              uf.unionByRank(u, v);
            }

            for (int i = 0; i < n; ++i) {
              final int parent = uf.find(i);
              if (parents.add(parent) && uf.isComplete(parent))
                ++ans;
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 并查集
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2601_2700/s2685_count_the_number_of_complete_components/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static class DSU {
                int[] roots;
                int[] sizes;

                DSU(int n) {
                    roots = new int[n];
                    sizes = new int[n];
                    for (int i = 0; i < n; i++) {
                        sizes[i] = 1;
                        roots[i] = i;
                    }
                }

                public int find(int v) {
                    if (roots[v] != v) {
                        roots[v] = find(roots[v]);
                    }
                    return roots[v];
                }

                public void union(int a, int b) {
                    // 样例 1 中，观察本行执行后 rootA 的变化（节选）  0 → 0 → 0 → 3。
                    int rootA = find(a);
                    int rootB = find(b);
                    if (rootA == rootB) {
                        return;
                    }
                    roots[rootB] = rootA;
                    sizes[rootA] += sizes[rootB];
                }
            }

            public int countCompleteComponents(int n, int[][] edges) {
                DSU dsu = new DSU(n);
                int[] indegree = new int[n];
                for (int[] e : edges) {
                    dsu.union(e[0], e[1]);
                    indegree[e[0]]++;
                    indegree[e[1]]++;
                }
                int[] gcount = new int[n];
                int res = 0;
                for (int i = 0; i < n; i++) {
                    int root = dsu.find(i);
                    if (dsu.sizes[root] == (indegree[i] + 1)) {
                        gcount[root]++;
                    }
                    if (gcount[root] == dsu.sizes[root]) {
                        res++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2685, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2685,\"name\":\"countCompleteComponents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[[0,1],[0,2],[1,2],[3,4]]],\"expected\":3},{\"inputs\":[6,[[0,1],[0,2],[1,2],[3,4],[3,5]]],\"expected\":1}]}";
}
