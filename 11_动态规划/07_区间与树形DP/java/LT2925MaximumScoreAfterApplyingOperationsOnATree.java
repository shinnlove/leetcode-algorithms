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
 * LeetCode 2925 · 在树上执行操作以后得到的最大分数 / Maximum Score After Applying Operations on a Tree · Medium
 * 配套笔记  ../LT_2925_动态规划_在树上执行操作以后得到的最大分数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3],[2,4],[4,5]],[5,2,5,2,1,1]] → 11
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #1802
 * https://leetcode.cn/problems/maximum-score-after-applying-operations-on-a-tree/
 * 树形 DP、树形 DP + 显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
 */
public class LT2925MaximumScoreAfterApplyingOperationsOnATree {
    public long maximumScoreAfterOperations(int[][] edges, int[] values) {
        return new Method1.Solution().maximumScoreAfterOperations(edges, values);
    }

    public long maximumScoreAfterOperationsV2(int[][] edges, int[] values) {
        return new Method2.Solution().maximumScoreAfterOperations(edges, values);
    }

    /**
     * 解法 1 · 树形 DP
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 树上每条根到叶的路径必须留下至少一个未选节点，其余节点值可计入得分。若直接枚举每个点选或不选，需保证所有路径约束，状态过多。树形 DP 把约束收束到子树：要么不选根，则子树可全选；要么选根，则每个子树内部仍须各自留下一个未选点。 $dfs$ 返回子树总和以及「满足路径约束的最大选取」。叶子只能不选自身才能留下未选点，故第二维为 $0$。非叶取 $max(values[i]+b, a)$，其中 $a$ 为子树全和、 $b$ 为子树均已合法。答案是根的第二维。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int[] values;

            public long maximumScoreAfterOperations(int[][] edges, int[] values) {
                int n = values.length;
                g = new List[n];
                this.values = values;
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                return dfs(0, -1)[1];
            }

            private long[] dfs(int i, int fa) {
                long a = 0, b = 0;
                boolean leaf = true;
                for (int j : g[i]) {
                    if (j != fa) {
                        leaf = false;
                        var t = dfs(j, i);
                        a += t[0];
                        b += t[1];
                    }
                }
                if (leaf) {
                    return new long[] {values[i], 0};
                }
                return new long[] {values[i] + a, Math.max(values[i] + b, a)};
            }
        }
    }

    /**
     * 解法 2 · 树形 DP + 显式栈
     * 每条从根到叶子的路径都必须留下至少一个未选节点，其余节点的值可以计入得分。若对每个节点分别枚举选或不选，还要同时满足全部路径约束，状态规模随路径数增长，在 $n ≤ 2 × 10^4$ 时无法承受。把决策收束到子树之后，当前节点不选则各子树可以整棵取走，当前节点选中则每个子树内部仍须各自合法；这两种选择只依赖子树全和与合法得分，与子节点的处理顺序无关。沿一条链递归填写这对数值时，调用深度等于节点数，会超出 Python 的递归上限。因此栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子结果就绪后写入当前节点。叶子的第二维为 $0$，非叶取 $max(values[i]+b, a)$，答案是根的第二维。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long maximumScoreAfterOperations(int[][] edges, int[] values) {
                int n = values.length;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                long[] sum = new long[n];
                long[] best = new long[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, -1, 0});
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
                        long a = 0, b = 0;
                        boolean leaf = true;
                        for (int j : g[i]) {
                            if (j != fa) {
                                leaf = false;
                                a += sum[j];
                                b += best[j];
                            }
                        }
                        if (leaf) {
                            sum[i] = values[i];
                            best[i] = 0;
                        } else {
                            sum[i] = values[i] + a;
                            best[i] = Math.max(values[i] + b, a);
                        }
                    }
                }
                // 需要交出的状态是 best[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return best[0];
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 以 dfs(tree, v, u, values) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2925.%20Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree
     */
    public static class Method3 {
        public static class Solution {
          public long maximumScoreAfterOperations(int[][] edges, int[] values) {
            List<Integer>[] tree = new ArrayList[values.length];

            for (int i = 0; i < values.length; ++i)
              tree[i] = new ArrayList<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              tree[u].add(v);
              tree[v].add(u);
            }

            return Arrays.stream(values).sum() - dfs(tree, 0, /*prev=*/-1, values);
          }

          private long dfs(List<Integer>[] tree, int u, int prev, int[] values) {
            if (u > 0 && tree[u].size() == 1)
              // 需要交出的状态是 values[u]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return values[u];
            long childrenSum = 0;
            for (final int v : tree[u])
              if (v != prev)
                childrenSum += dfs(tree, v, u, values);
            return Math.min(childrenSum, 1L * values[u]);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2925, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2925,\"name\":\"maximumScoreAfterOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[0,2],[0,3],[2,4],[4,5]],[5,2,5,2,1,1]],\"expected\":11},{\"inputs\":[[[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]],[20,10,9,7,4,3,5]],\"expected\":40}]}";
}
