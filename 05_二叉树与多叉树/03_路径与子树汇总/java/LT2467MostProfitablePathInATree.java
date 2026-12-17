package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 2467 · 树上最大得分和路径 / Most Profitable Path in a Tree · Medium
 * 配套笔记  ../LT_2467_二叉树与多叉树_树上最大得分和路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,2],[1,3],[3,4]],3,[-2,4,2,-4,6]] → 6
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1170
 * https://leetcode.cn/problems/most-profitable-path-in-a-tree/
 * 两次 DFS、两次显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2467.Most%20Profitable%20Path%20in%20a%20Tree/README.md
 */
public class LT2467MostProfitablePathInATree {
    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        return new Method1.Solution().mostProfitablePath(edges, bob, amount);
    }

    public int mostProfitablePathV2(int[][] edges, int bob, int[] amount) {
        return new Method2.Solution().mostProfitablePath(edges, bob, amount);
    }

    /**
     * 解法 1 · 两次 DFS
     * Bob 的路线固定为 $bob\to 0$，Alice 从 $0$ 走向某一叶子。 $n ≤ 10^5$，先 DFS 记下 Bob 到达各点的时间 $ts$。 再从 $0$ 出发 DFS：到达时刻等于 $ts[i]$ 则平分收益，更早则独得，更晚则门已空。在叶子更新最大得分。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2467.Most%20Profitable%20Path%20in%20a%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int[] amount;
            private int[] ts;
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int ans = Integer.MIN_VALUE;

            public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
                int n = edges.length + 1;
                g = new List[n];
                ts = new int[n];
                this.amount = amount;
                Arrays.setAll(g, k -> new ArrayList<>());
                Arrays.fill(ts, n);
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                dfs1(bob, -1, 0);
                ts[bob] = 0;
                dfs2(0, -1, 0, 0);
                return ans;
            }

            private boolean dfs1(int i, int fa, int t) {
                if (i == 0) {
                    ts[i] = Math.min(ts[i], t);
                    return true;
                }
                for (int j : g[i]) {
                    if (j != fa && dfs1(j, i, t + 1)) {
                        ts[j] = Math.min(ts[j], t + 1);
                        return true;
                    }
                }
                return false;
            }

            private void dfs2(int i, int fa, int t, int v) {
                if (t == ts[i]) {
                    v += amount[i] >> 1;
                } else if (t < ts[i]) {
                    v += amount[i];
                }
                if (g[i].size() == 1 && g[i].get(0) == fa) {
                    // 2. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    ans = Math.max(ans, v);
                    return;
                }
                for (int j : g[i]) {
                    if (j != fa) {
                        dfs2(j, i, t + 1, v);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 两次显式栈
     * Bob 的路线是树上从 $bob$ 到根 $0$ 的唯一路径，Alice 从 $0$ 走向某个叶子，答案取她的最大净收入。 $n≤ 10^5$，沿一条链递归时调用深度等于节点数，链长达到 $1000$ 就会超出 Python 的递归上限。路径唯一，不必在搜索中层层返回：先用栈从 $0$ 记下父亲，再顺着父亲把 Bob 的到达时间写入 $ts$，其余节点保持哨兵 $n$。Alice 在节点 $i$ 的得分只取决于她的时刻 $t$ 与 $ts[i]$ 的先后，第二遍用栈做前序。弹出时按同时、更早、更晚累加收益，仅当该点只与父亲相邻时才把它当作叶子并更新答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2467.Most%20Profitable%20Path%20in%20a%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
                int n = edges.length + 1;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                int[] parent = new int[n];
                Arrays.fill(parent, -1);
                boolean[] seen = new boolean[n];
                // 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
                seen[0] = true;
                Deque<Integer> stk = new ArrayDeque<>();
                stk.push(0);
                while (!stk.isEmpty()) {
                    int i = stk.pop();
                    for (int j : g[i]) {
                        if (!seen[j]) {
                            // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                            seen[j] = true;
                            parent[j] = i;
                            // 3. 样例 1 中，观察本行执行后 stk 的变化（节选）  [1] → [2] → [3,2] → [4,2]。
                            stk.push(j);
                        }
                    }
                }
                int[] ts = new int[n];
                Arrays.fill(ts, n);
                for (int x = bob, t = 0; x != -1; x = parent[x], ++t) {
                    ts[x] = t;
                }
                // 4. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MIN_VALUE;
                Deque<int[]> walk = new ArrayDeque<>();
                walk.push(new int[] {0, -1, 0, 0});
                while (!walk.isEmpty()) {
                    int[] f = walk.pop();
                    int i = f[0], fa = f[1], t = f[2], v = f[3];
                    if (t == ts[i]) {
                        v += amount[i] >> 1;
                    } else if (t < ts[i]) {
                        v += amount[i];
                    }
                    if (g[i].size() == 1 && g[i].get(0) == fa) {
                        ans = Math.max(ans, v);
                        continue;
                    }
                    for (int j : g[i]) {
                        if (j != fa) {
                            walk.push(new int[] {j, i, t + 1, v});
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2467.%20Most%20Profitable%20Path%20in%20a%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
            final int n = amount.length;
            List<Integer>[] tree = new List[n];
            int[] parent = new int[n];
            int[] aliceDist = new int[n];
            Arrays.fill(aliceDist, -1);

            for (int i = 0; i < n; ++i)
              tree[i] = new ArrayList<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              tree[u].add(v);
              tree[v].add(u);
            }

            dfs(tree, 0, -1, 0, parent, aliceDist);

            // Modify the amount along the path from node Bob to node 0.
            // For each node,
            //   1. If Bob reaches earlier than Alice does, change the amount to 0.
            //   2. If Bob and Alice reach simultaneously, devide the amount by 2.
            for (int u = bob, bobDist = 0; u != 0; u = parent[u], ++bobDist)
              if (bobDist < aliceDist[u])
                amount[u] = 0;
              else if (bobDist == aliceDist[u])
                amount[u] /= 2;

            return getMoney(tree, 0, -1, amount);
          }

          // Fills `parent` and `dist`.
          private void dfs(List<Integer>[] tree, int u, int prev, int d, int[] parent, int[] dist) {
            parent[u] = prev;
            dist[u] = d;
            for (final int v : tree[u]) {
              if (dist[v] == -1)
                dfs(tree, v, u, d + 1, parent, dist);
            }
          }

          private int getMoney(List<Integer>[] tree, int u, int prev, int[] amount) {
            // a leaf node
            if (tree[u].size() == 1 && tree[u].get(0) == prev)
              return amount[u];

            // 1. 给 maxPath 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int maxPath = Integer.MIN_VALUE;
            for (final int v : tree[u])
              if (v != prev)
                // 2. maxPath 是滚动维护的历史最大值。新候选 getMoney(tree, v, u, amount) 不能改进时保留原值。
                maxPath = Math.max(maxPath, getMoney(tree, v, u, amount));

            return amount[u] + maxPath;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2467, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2467,\"name\":\"mostProfitablePath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,2],[1,3],[3,4]],3,[-2,4,2,-4,6]],\"expected\":6},{\"inputs\":[[[0,1]],1,[-7280,2350]],\"expected\":-7280}]}";
}
