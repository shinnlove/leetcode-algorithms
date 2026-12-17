package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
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
 * LeetCode 3559 · 给边赋权值的方案数 II / Number of Ways to Assign Edge Weights II · Hard
 * 配套笔记  ../LT_3559_二叉树与多叉树_给边赋权值的方案数_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2]],[[1,1],[1,2]]] → [0,1]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1454
 * https://leetcode.cn/problems/number-of-ways-to-assign-edge-weights-ii/
 * LCA + 数学、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3559.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3559.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II
 */
public class LT3559NumberOfWaysToAssignEdgeWeightsIi {
    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        return new Method1.Solution().assignEdgeWeights(edges, queries);
    }

    public int[] assignEdgeWeightsV2(int[][] edges, int[][] queries) {
        return new Method2.Solution().assignEdgeWeights(edges, queries);
    }

    /**
     * 解法 1 · LCA + 数学
     * 上一题只有一条根到最深叶的路径；此处每次询问一条 $u$– $v$ 路径，条数 $d = depth[u]+depth[v]-2·depth[lca]$。 方案数仍为 $2^{d-1}$。BFS 加倍增预处理 LCA，并预处理 $2$ 的幂，每个询问 $O(log n)$。
     * 时间复杂度 O((n + q) log n)，空间复杂度 O(n log n)。其中 n 是节点数， q 是询问数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3559.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
                int n = edges.length + 1;
                int m = 32 - Integer.numberOfLeadingZeros(n);
                List<Integer>[] g = new List[n + 1];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (var e : edges) {
                    int u = e[0], v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                int[][] f = new int[n + 1][m];
                int[] p = new int[n + 1];
                int[] depth = new int[n + 1];
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(1);
                while (!q.isEmpty()) {
                    int i = q.poll();
                    f[i][0] = p[i];
                    for (int j = 1; j < m; ++j) {
                        f[i][j] = f[f[i][j - 1]][j - 1];
                    }
                    for (int j : g[i]) {
                        if (j != p[i]) {
                            p[j] = i;
                            depth[j] = depth[i] + 1;
                            q.offer(j);
                        }
                    }
                }
                final int mod = (int) 1e9 + 7;
                int[] pow2 = new int[n];
                pow2[0] = 1;
                for (int i = 1; i < n; ++i) {
                    pow2[i] = (int) (pow2[i - 1] * 2L % mod);
                }
                int[] ans = new int[queries.length];
                for (int i = 0; i < queries.length; ++i) {
                    int u = queries[i][0], v = queries[i][1];
                    int x = u, y = v;
                    if (depth[x] < depth[y]) {
                        int t = x;
                        x = y;
                        y = t;
                    }
                    for (int j = m - 1; j >= 0; --j) {
                        if (depth[x] - depth[y] >= (1 << j)) {
                            x = f[x][j];
                        }
                    }
                    for (int j = m - 1; j >= 0; --j) {
                        if (f[x][j] != f[y][j]) {
                            x = f[x][j];
                            y = f[y][j];
                        }
                    }
                    if (x != y) {
                        x = p[x];
                    }
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  0 → 1。
                    int d = depth[u] + depth[v] - 2 * depth[x];
                    ans[i] = d == 0 ? 0 : pow2[d - 1];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 时间 O(nlog n + qlog n)，空间 O(n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3559.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20II
     */
    public static class Method2 {
        public static class Solution {
          public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
            final int n = edges.length + 1;
            int[] ans = new int[queries.length];
            final int[] depth = new int[n + 1];
            final int[][] parent = new int[LOG][n + 1];
            List<Integer>[] graph = new List[n + 1];
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(v);
              graph[v].add(u);
            }

            dfs(1, -1, graph, parent, depth);

            for (int k = 1; k < LOG; ++k)
              for (int v = 1; v <= n; ++v)
                if (parent[k - 1][v] != -1)
                  parent[k][v] = parent[k - 1][parent[k - 1][v]];

            for (int i = 0; i < queries.length; ++i) {
              final int u = queries[i][0];
              final int v = queries[i][1];
              if (u == v) {
                ans[i] = 0;
              } else {
                final int a = lca(u, v, parent, depth);
                final int d = depth[u] + depth[v] - 2 * depth[a];
                ans[i] = modPow(2, d - 1);
              }
            }

            return ans;
          }

          private static final int MOD = 1_000_000_007;
          private static final int LOG = 17; // since 2^17 > 1e5

          private void dfs(int u, int p, java.util.List<Integer>[] graph, int[][] parent, int[] depth) {
            parent[0][u] = p;
            for (int v : graph[u]) {
              if (v != p) {
                depth[v] = depth[u] + 1;
                dfs(v, u, graph, parent, depth);
              }
            }
          }

          private int lca(int u, int v, int[][] parent, int[] depth) {
            if (depth[u] < depth[v]) {
              final int temp = u;
              u = v;
              v = temp;
            }

            for (int k = LOG - 1; k >= 0; --k)
              if (parent[k][u] != -1 && depth[parent[k][u]] >= depth[v])
                u = parent[k][u];

            if (u == v)
              return u;

            for (int k = LOG - 1; k >= 0; --k)
              if (parent[k][u] != -1 && parent[k][u] != parent[k][v]) {
                u = parent[k][u];
                v = parent[k][v];
              }

            return parent[0][u];
          }

          private int modPow(long x, long n) {
            if (n == 0)
              return 1;
            if (n % 2 == 1)
              return (int) (x * modPow(x % MOD, (n - 1)) % MOD);
            return modPow(x * x % MOD, (n / 2)) % MOD;
          }
        }
    }


    /**
     * 解法 3 · 位异或
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3559_number_of_ways_to_assign_edge_weights_ii/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = 1000000007;
            private List<List<Integer>> adj;
            private int[] level;
            private int[][] jumps;

            private void mark(int node, int par) {
                for (int neigh : adj.get(node)) {
                    if (neigh == par) {
                        continue;
                    }
                    level[neigh] = level[node] + 1;
                    jumps[neigh][0] = node;
                    mark(neigh, node);
                }
            }

            public int lift(int u, int diff) {
                // 1. 边界自测  令 diff 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (diff > 0) {
                    int rightmost = diff ^ (diff & (diff - 1));
                    int jump = (int) (Math.log(rightmost) / Math.log(2));
                    u = jumps[u][jump];
                    diff -= rightmost;
                }
                return u;
            }

            private int findLca(int u, int v) {
                if (level[u] > level[v]) {
                    int temp = u;
                    u = v;
                    v = temp;
                }
                v = lift(v, level[v] - level[u]);
                if (u == v) {
                    return u;
                }
                for (int i = jumps[0].length - 1; i >= 0; i--) {
                    if (jumps[u][i] != jumps[v][i]) {
                        u = jumps[u][i];
                        v = jumps[v][i];
                    }
                }
                return jumps[u][0];
            }

            private int findDist(int a, int b) {

                return level[a] + level[b] - 2 * level[findLca(a, b)];
            }

            public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
                int n = edges.length + 1;
                adj = new ArrayList<>();
                level = new int[n];
                for (int i = 0; i < n; i++) {
                    // 2. 样例 1 中，观察本行执行后 adj 的变化（节选）  [[]] → [[],[]]。
                    adj.add(new ArrayList<>());
                }
                for (int[] i : edges) {
                    adj.get(i[0] - 1).add(i[1] - 1);
                    adj.get(i[1] - 1).add(i[0] - 1);
                }
                int m = (int) (Math.ceil(Math.log(n - 1.0) / Math.log(2))) + 1;
                jumps = new int[n][m];
                mark(0, -1);
                for (int j = 1; j < m; j++) {
                    for (int i = 0; i < n; i++) {
                        int p = jumps[i][j - 1];
                        jumps[i][j] = jumps[p][j - 1];
                    }
                }
                int[] pow = new int[n + 1];
                pow[0] = 1;
                for (int i = 1; i <= n; i++) {
                    pow[i] = (pow[i - 1] * 2) % MOD;
                }
                int q = queries.length;
                int[] ans = new int[q];
                for (int i = 0; i < q; i++) {
                    int d = findDist(queries[i][0] - 1, queries[i][1] - 1);
                    ans[i] = d > 0 ? pow[d - 1] : 0;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3559, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3559,\"name\":\"assignEdgeWeights\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2]],[[1,1],[1,2]]],\"expected\":[0,1]},{\"inputs\":[[[1,2],[1,3],[3,4],[3,5]],[[1,4],[3,4],[2,5]]],\"expected\":[2,1,4]}]}";
}
