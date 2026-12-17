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
 * LeetCode 2322 · 从树中删除边的最小分数 / Minimum Score After Removals on a Tree · Hard
 * 配套笔记  ../LT_2322_二叉树与多叉树_从树中删除边的最小分数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,5,4,11],[[0,1],[1,2],[1,3],[3,4]]] → 9
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1266
 * https://leetcode.cn/problems/minimum-score-after-removals-on-a-tree/
 * DFS + 子树异或和、显式栈 + 子树异或和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
 */
public class LT2322MinimumScoreAfterRemovalsOnATree {
    public int minimumScore(int[] nums, int[][] edges) {
        return new Method1.Solution().minimumScore(nums, edges);
    }

    public int minimumScoreV2(int[] nums, int[][] edges) {
        return new Method2.Solution().minimumScore(nums, edges);
    }

    /**
     * 解法 1 · DFS + 子树异或和
     * 删两条边得到三块，分数为三块异或和的极差。 $n ≤ 1000$，枚举边对再各算一遍异或过于笨重。整树异或 $s$ 固定，一块的异或等于其子树异或。 先指定一条被删边，得到含根块异或 $s_1$。再在该块内 DFS，每个子树异或 $s_2$ 对应第二条删除。三块即为 $s\oplus s_1$、 $s_2$、 $s_1\oplus s_2$。枚举根与邻边覆盖所有无序边对。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private List<Integer>[] g;
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            private int ans = Integer.MAX_VALUE;
            private int s;
            private int s1;

            public int minimumScore(int[] nums, int[][] edges) {
                int n = nums.length;
                this.nums = nums;
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                for (int x : nums) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 4 → 1 → 5。
                    s ^= x;
                }
                for (int i = 0; i < n; ++i) {
                    for (int j : g[i]) {
                        s1 = dfs(i, j);
                        dfs2(i, j);
                    }
                }
                return ans;
            }

            private int dfs(int i, int fa) {
                int res = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        res ^= dfs(j, i);
                    }
                }
                return res;
            }

            private int dfs2(int i, int fa) {
                int res = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        int s2 = dfs2(j, i);
                        res ^= s2;
                        int mx = Math.max(Math.max(s ^ s1, s2), s1 ^ s2);
                        int mn = Math.min(Math.min(s ^ s1, s2), s1 ^ s2);
                        // 3. ans 是滚动维护的历史最小值。新候选 mx - mn 不能改进时保留原值。
                        ans = Math.min(ans, mx - mn);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 显式栈 + 子树异或和
     * 删去两条边会得到三个连通块，分数是这三块异或和的极差。 $n ≤ 1000$，若对每对边都重新遍历整棵树，常数会偏大。整树异或 $s$ 是定值，删去一条边后，一侧连通块的异或等于按该边定向后的子树异或。先枚举第一条被删边，求出含当前根的那一块异或 $s_1$，再把该块里每个子树异或 $s_2$ 当作第二条删除，三块就是 $s \oplus s_1$、 $s_2$ 和 $s_1 \oplus s_2$。沿一条链递归计算这些子树异或时，调用深度等于节点数，在 $n = 1000$ 时会超出 Python 的递归上限。因此栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子树异或就绪后写回当前节点。第一次栈求出 $s_1$，第二次栈对每个子树 $s_2$ 更新极差。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumScore(int[] nums, int[][] edges) {
                int n = nums.length;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                int s = 0;
                for (int x : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 4 → 1 → 5。
                    s ^= x;
                }
                // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                for (int i = 0; i < n; ++i) {
                    for (int j : g[i]) {
                        int s1 = componentXor(nums, g, i, j);
                        // 3. ans 是滚动维护的历史最小值。新候选 collect(nums, g, i, j, s, s1) 不能改进时保留原值。
                        ans = Math.min(ans, collect(nums, g, i, j, s, s1));
                    }
                }
                return ans;
            }

            private int componentXor(int[] nums, List<Integer>[] g, int root, int ban) {
                int n = nums.length;
                int[] sub = new int[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {root, ban, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], fa = cur[1], state = cur[2];
                    if (state == 0) {
                        stk.push(new int[] {i, fa, 1});
                        for (int j : g[i]) {
                            if (j != fa) {
                                stk.push(new int[] {j, i, 0});
                            }
                        }
                    } else {
                        int res = nums[i];
                        for (int j : g[i]) {
                            if (j != fa) {
                                res ^= sub[j];
                            }
                        }
                        sub[i] = res;
                    }
                }
                return sub[root];
            }

            private int collect(int[] nums, List<Integer>[] g, int root, int ban, int s, int s1) {
                int n = nums.length;
                int ans = Integer.MAX_VALUE;
                int[] sub = new int[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {root, ban, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], fa = cur[1], state = cur[2];
                    if (state == 0) {
                        stk.push(new int[] {i, fa, 1});
                        for (int j : g[i]) {
                            if (j != fa) {
                                stk.push(new int[] {j, i, 0});
                            }
                        }
                    } else {
                        int res = nums[i];
                        for (int j : g[i]) {
                            if (j != fa) {
                                int s2 = sub[j];
                                res ^= s2;
                                int mx = Math.max(Math.max(s ^ s1, s2), s1 ^ s2);
                                int mn = Math.min(Math.min(s ^ s1, s2), s1 ^ s2);
                                // 4. ans 是滚动维护的历史最小值。新候选 mx - mn 不能改进时保留原值。
                                ans = Math.min(ans, mx - mn);
                            }
                        }
                        sub[i] = res;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(n^2)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2322.%20Minimum%20Score%20After%20Removals%20on%20a%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public int minimumScore(int[] nums, int[][] edges) {
            final int n = nums.length;
            final int xors = getXors(nums);
            int[] subXors = nums.clone();
            List<Integer>[] tree = new List[n];
            Set<Integer>[] children = new Set[n];

            for (int i = 0; i < n; ++i)
              tree[i] = new ArrayList<>();

            for (int i = 0; i < n; ++i)
              children[i] = new HashSet<>(Arrays.asList(i));

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              tree[u].add(v);
              tree[v].add(u);
            }

            dfs(tree, 0, -1, subXors, children);

            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;

            for (int i = 0; i < edges.length; ++i) {
              int a = edges[i][0];
              int b = edges[i][1];
              if (children[a].contains(b)) {
                final int temp = a;
                a = b;
                b = a;
              }
              for (int j = 0; j < i; ++j) {
                int c = edges[j][0];
                // 2. 样例 1 中，观察本行执行后 d 的变化（节选）  1 → 1 → 2 → 1。
                int d = edges[j][1];
                if (children[c].contains(d)) {
                  final int temp = c;
                  c = d;
                  d = temp;
                }
                int[] cands;
                if (a != c && children[a].contains(c))
                  cands = new int[] {subXors[c], subXors[a] ^ subXors[c], xors ^ subXors[a]};
                else if (a != c && children[c].contains(a))
                  cands = new int[] {subXors[a], subXors[c] ^ subXors[a], xors ^ subXors[c]};
                else
                  cands = new int[] {subXors[a], subXors[c], xors ^ subXors[a] ^ subXors[c]};
                ans = Math.min(ans, Arrays.stream(cands).max().getAsInt() -
                                        Arrays.stream(cands).min().getAsInt());
              }
            }

            return ans;
          }

          private Pair<Integer, Set<Integer>> dfs(List<Integer>[] tree, int u, int prev, int[] subXors,
                                                  Set<Integer>[] children) {
            for (final int v : tree[u]) {
              if (v == prev)
                continue;
              final Pair<Integer, Set<Integer>> pair = dfs(tree, v, u, subXors, children);
              final int vXor = pair.getKey();
              final Set<Integer> vChildren = pair.getValue();
              subXors[u] ^= vXor;
              for (final int child : vChildren)
                children[u].add(child);
            }
            return new Pair<>(subXors[u], children[u]);
          }

          private int getXors(int[] nums) {
            int xors = 0;
            for (final int num : nums)
              xors ^= num;
            return xors;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2322, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2322,\"name\":\"minimumScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,5,4,11],[[0,1],[1,2],[1,3],[3,4]]],\"expected\":9},{\"inputs\":[[5,5,2,4,4,2],[[0,1],[1,2],[5,2],[4,3],[1,3]]],\"expected\":0}]}";
}
