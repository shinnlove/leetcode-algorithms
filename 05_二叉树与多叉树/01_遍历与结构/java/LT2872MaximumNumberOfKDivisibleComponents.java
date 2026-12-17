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
 * LeetCode 2872 · 可以被 K 整除连通块的最大数目 / Maximum Number of K-Divisible Components · Hard
 * 配套笔记  ../LT_2872_二叉树与多叉树_可以被_K_整除连通块的最大数目.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[0,2],[1,2],[1,3],[2,4]],[1,8,1,4,4],6] → 2
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1622
 * https://leetcode.cn/problems/maximum-number-of-k-divisible-components/
 * DFS、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
 */
public class LT2872MaximumNumberOfKDivisibleComponents {
    public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
        return new Method1.Solution().maxKDivisibleComponents(n, edges, values, k);
    }

    public int maxKDivisibleComponentsV2(int n, int[][] edges, int[] values, int k) {
        return new Method2.Solution().maxKDivisibleComponents(n, edges, values, k);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 整棵树的权和已被 $k$ 整除，删去一棵权和也被 $k$ 整除的子树后，剩余各连通块仍然合法。自底向上 DFS 累计子树和，每遇到一个能被 $k$ 整除的子树便计一份连通块。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;
            private List<Integer>[] g;
            private int[] values;
            private int k;

            public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
                g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                this.values = values;
                this.k = k;
                dfs(0, -1);
                return ans;
            }

            private long dfs(int i, int fa) {
                // 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 1 → 8 → 4。
                long s = values[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        s += dfs(j, i);
                    }
                }
                ans += s % k == 0 ? 1 : 0;
                return s;
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 整棵树的权和已被 $k$ 整除，删去一棵权和也被 $k$ 整除的子树后，剩余各连通块仍然合法。 $n ≤ 3 × 10^4$，自底向上累计子树和即可。 从根递归进入孩子，链上的调用深度就是 $n$，会超出递归栈。子树和与兄弟的访问顺序无关。 因此用显式栈按 $(\text{节点}, \text{父节点}, \text{状态})$ 做后序。进入时先压出栈标记再压孩子，离开时把子女的子树和加上自己的点权；和能被 $k$ 整除就计一份连通块。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                long[] sub = new long[n];
                int ans = 0;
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
                        // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  4 → 4 → 8 → 1。
                        long s = values[i];
                        for (int j : g[i]) {
                            if (j != fa) {
                                // 2. 本轮对 s 的贡献是 sub[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                                s += sub[j];
                            }
                        }
                        if (s % k == 0) {
                            ++ans;
                        }
                        sub[i] = s;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2872, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2872,\"name\":\"maxKDivisibleComponents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[0,2],[1,2],[1,3],[2,4]],[1,8,1,4,4],6],\"expected\":2},{\"inputs\":[7,[[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]],[3,0,6,1,5,2,1],3],\"expected\":3}]}";
}
