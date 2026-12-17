package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;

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
 * LeetCode 2858 · 可以到达每一个节点的最少边反转次数 / Minimum Edge Reversals So Every Node Is Reachable · Hard
 * 配套笔记  ../LT_2858_动态规划_可以到达每一个节点的最少边反转次数.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[2,0],[2,1],[1,3]]] → [1,1,0,2]
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #1654
 * https://leetcode.cn/problems/minimum-edge-reversals-so-every-node-is-reachable/
 * 树形 DP、换根 + 显式栈、DFS、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2858.%20Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable
 */
public class LT2858MinimumEdgeReversalsSoEveryNodeIsReachable {
    public int[] minEdgeReversals(int n, int[][] edges) {
        return new Method1.Solution().minEdgeReversals(n, edges);
    }

    public int[] minEdgeReversalsV2(int n, int[][] edges) {
        return new Method2.Solution().minEdgeReversals(n, edges);
    }

    public int[] minEdgeReversalsV3(int n, int[][] edges) {
        return new Method3.Solution().minEdgeReversals(n, edges);
    }

    /**
     * 解法 1 · 树形 DP
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 以每个结点为根，统计把整棵树定向为自己可达所需的最少翻边。先以 $0$ 为根 DFS，把逆边计入 $ans[0]$；换根时沿边走一步，答案增减 $1$ 或 $-1$，一次再 DFS 即可得到全部根的答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<int[]>[] g;
            private int[] ans;

            public int[] minEdgeReversals(int n, int[][] edges) {
                ans = new int[n];
                g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (var e : edges) {
                    int x = e[0], y = e[1];
                    g[x].add(new int[] {y, 1});
                    g[y].add(new int[] {x, -1});
                }
                dfs(0, -1);
                dfs2(0, -1);
                return ans;
            }

            private void dfs(int i, int fa) {
                for (var ne : g[i]) {
                    int j = ne[0], k = ne[1];
                    if (j != fa) {
                        ans[0] += k < 0 ? 1 : 0;
                        dfs(j, i);
                    }
                }
            }

            private void dfs2(int i, int fa) {
                for (var ne : g[i]) {
                    int j = ne[0], k = ne[1];
                    if (j != fa) {
                        ans[j] = ans[i] + k;
                        dfs2(j, i);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 换根 + 显式栈
     * 以每个结点为根，统计把整棵树定向为从该点可达所需的最少翻边。 $n ≤ 10^5$，对每个根各搜一次是 $O(n^2)$；从 $0$ 递归统计逆边，链上的调用深度就是 $n$，会超出递归栈。 先把有向边 $x \to y$ 记成从 $x$ 走向 $y$ 的权 $1$、从 $y$ 走回 $x$ 的权 $-1$。以 $0$ 为根时，走向孩子的权为负就说明这条边背离根，需要翻一次。换根走到孩子 $j$ 时，答案变成 $ans[i] + k$：权 $1$ 表示原来顺着走、换根后要翻，权 $-1$ 表示原来要翻、换根后不用再翻。 两次遍历都用显式栈，从父节点走向孩子。第一次只累加根 $0$ 的逆边，第二次按上面的增量写下每个新根。栈里保存 $(\text{节点}, \text{父节点})$，父节点的答案写好之后再处理孩子。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] minEdgeReversals(int n, int[][] edges) {
                List<int[]>[] g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (var e : edges) {
                    int x = e[0], y = e[1];
                    g[x].add(new int[] {y, 1});
                    g[y].add(new int[] {x, -1});
                }
                int[] ans = new int[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, -1});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], fa = cur[1];
                    for (var ne : g[i]) {
                        int j = ne[0], k = ne[1];
                        if (j != fa) {
                            ans[0] += k < 0 ? 1 : 0;
                            stk.push(new int[] {j, i});
                        }
                    }
                }
                stk.push(new int[] {0, -1});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], fa = cur[1];
                    for (var ne : g[i]) {
                        int j = ne[0], k = ne[1];
                        if (j != fa) {
                            ans[j] = ans[i] + k;
                            stk.push(new int[] {j, i});
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · DFS、记忆化、动态规划
     * 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2858.%20Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable
     */
    public static class Method3 {
        public static class Solution {
          public int[] minEdgeReversals(int n, int[][] edges) {
            int[] ans = new int[n];
            List<Pair<Integer, Boolean>>[] graph = new List[n];
            boolean[] seen = new boolean[n];

            for (int i = 0; i < n; i++)
              graph[i] = new ArrayList<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(new Pair<>(v, /*isForward=*/true));
              graph[v].add(new Pair<>(u, /*isForward=*/false));
            }

            Integer[] mem = new Integer[n];
            ans[0] = minEdgeReversals(graph, 0, seen, mem);
            seen = new boolean[n];
            dfs(graph, 0, seen, ans);
            return ans;
          }

          // Returns the minimum number of edge reversals so node u can reach every
          // node in its subtree.
          private int minEdgeReversals(List<Pair<Integer, Boolean>>[] graph, int u, boolean[] seen,
                                       Integer[] mem) {
            if (mem[u] != null)
              // 1. 需要交出的状态是 mem[u]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[u];
            int res = 0;
            seen[u] = true;
            for (Pair<Integer, Boolean> pair : graph[u]) {
              final int v = pair.getKey();
              final boolean isForward = pair.getValue();
              if (seen[v])
                continue;
              seen[v] = true;
              // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 0 → 1。
              res += minEdgeReversals(graph, v, seen, mem) + (isForward ? 0 : 1);
            }
            return mem[u] = res;
          }

          private void dfs(List<Pair<Integer, Boolean>>[] graph, int u, boolean[] seen, int[] ans) {
            seen[u] = true;
            for (Pair<Integer, Boolean> pair : graph[u]) {
              final int v = pair.getKey();
              final boolean isForward = pair.getValue();
              if (seen[v])
                continue;
              seen[v] = true;
              ans[v] = ans[u] + (isForward ? 1 : -1);
              dfs(graph, v, seen, ans);
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2858, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2858,\"name\":\"minEdgeReversals\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[2,0],[2,1],[1,3]]],\"expected\":[1,1,0,2]},{\"inputs\":[3,[[1,2],[2,0]]],\"expected\":[2,0,1]}]}";
}
