package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 3558 · 给边赋权值的方案数 I / Number of Ways to Assign Edge Weights I · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1482
 * https://leetcode.cn/problems/number-of-ways-to-assign-edge-weights-i/
 * DFS + 数学、显式栈 + 数学、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3558.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I
 */
public class LT3558NumberOfWaysToAssignEdgeWeightsI {
    public int assignEdgeWeights(int[][] edges) {
        return new Method1.Solution().assignEdgeWeights(edges);
    }

    public int assignEdgeWeightsV2(int[][] edges) {
        return new Method2.Solution().assignEdgeWeights(edges);
    }

    public int assignEdgeWeightsV3(int[][] edges) {
        return new Method3.Solution().assignEdgeWeights(edges);
    }

    /**
     * 解法 1 · DFS + 数学
     * 从 $1$ 到最深叶子的路径有 $d$ 条边，每条赋 $1$ 或 $2$，代价为奇数当且仅当有奇数条 $1$。其余边任意。 从 $d$ 条中选奇数条的方案数为 $2^{d-1}$（ $d=0$ 时为 $0$）。DFS 求深度后快速幂即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;

            public int assignEdgeWeights(int[][] edges) {
                int n = edges.length + 1;
                g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());

                for (var e : edges) {
                    int u = e[0];
                    int v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }

                return (int) pow(2, dfs(1, 0) - 1, 1_000_000_007);
            }

            private int dfs(int i, int fa) {
                int res = 0;
                for (int j : g[i]) {
                    if (j != fa) {
                        res = Math.max(res, dfs(j, i) + 1);
                    }
                }
                return res;
            }

            private long pow(long a, int n, int mod) {
                long res = 1;
                while (n > 0) {
                    if ((n & 1) != 0) {
                        res = res * a % mod;
                    }
                    a = a * a % mod;
                    n >>= 1;
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 显式栈 + 数学
     * 从 $1$ 到最深叶子的路径有 $d$ 条边，每条赋 $1$ 或 $2$，代价为奇数当且仅当有奇数条 $1$。其余边任意。从 $d$ 条中选奇数条的方案数为 $2^{d-1}$（ $d = 0$ 时为 $0$）。 $n ≤ 10^5$。从根递归进入孩子，链上的调用深度就是 $n$，会超出递归栈。这条深度只是根到某点的边数，兄弟的访问顺序不影响最大值。 因此用显式栈保存 $(\text{节点}, \text{父节点}, \text{深度})$。弹出时更新最大深度，并把父节点以外的邻居以深度加一压入。得到 $d$ 后再对 $2^{d-1}$ 做快速幂。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int assignEdgeWeights(int[][] edges) {
                int n = edges.length + 1;
                List<Integer>[] g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int u = e[0];
                    int v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                int d = 0;
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {1, 0, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], fa = cur[1], dep = cur[2];
                    d = Math.max(d, dep);
                    for (int j : g[i]) {
                        if (j != fa) {
                            stk.push(new int[] {j, i, dep + 1});
                        }
                    }
                }
                return (int) pow(2, d - 1, 1_000_000_007);
            }

            private long pow(long a, int n, int mod) {
                long res = 1;
                while (n > 0) {
                    if ((n & 1) != 0) {
                        res = res * a % mod;
                    }
                    a = a * a % mod;
                    n >>= 1;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · BFS
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3558.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I
     */
    public static class Method3 {
        public static class Solution {
          public int assignEdgeWeights(int[][] edges) {
            final int n = edges.length + 1;
            List<Integer>[] graph = new List[n + 1];
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(v);
              graph[v].add(u);
            }

            Queue<Integer> q = new ArrayDeque<>(List.of(1));
            boolean[] seen = new boolean[n + 1];
            seen[1] = true;

            int step = 0;
            for (step = 0; !q.isEmpty(); ++step)
              for (int sz = q.size(); sz > 0; --sz) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                final int u = q.poll();
                for (final int v : graph[u])
                  if (!seen[v]) {
                    q.offer(v);
                    seen[v] = true;
                  }
              }

            return step > 0 ? modPow(2, step - 2) : 0;
          }

          private static final int MOD = 1_000_000_007;

          private int modPow(long x, long n) {
            if (n == 0)
              return 1;
            if (n % 2 == 1)
              return (int) (x * modPow(x % MOD, (n - 1)) % MOD);
            return modPow(x * x % MOD, (n / 2)) % MOD;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3558, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3558,\"name\":\"assignEdgeWeights\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2]]],\"expected\":1},{\"inputs\":[[[1,2],[1,3],[3,4],[3,5]]],\"expected\":2}]}";
}
