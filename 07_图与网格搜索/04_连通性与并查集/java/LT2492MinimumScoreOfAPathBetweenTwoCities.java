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
 * LeetCode 2492 · 两个城市间路径的最小分数 / Minimum Score of a Path Between Two Cities · Medium
 * 配套笔记  ../LT_2492_图与网格搜索_两个城市间路径的最小分数.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[1,2,9],[2,3,6],[2,4,5],[1,4,7]]] → 5
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1255
 * https://leetcode.cn/problems/minimum-score-of-a-path-between-two-cities/
 * DFS、BFS、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
 */
public class LT2492MinimumScoreOfAPathBetweenTwoCities {
    public int minScore(int n, int[][] roads) {
        return new Method1.Solution().minScore(n, roads);
    }

    public int minScoreV2(int n, int[][] roads) {
        return new Method2.Solution().minScore(n, roads);
    }

    public int minScoreV3(int n, int[][] roads) {
        return new Method3.Solution().minScore(n, roads);
    }

    /**
     * 解法 1 · DFS
     * 边可重复走， $1$ 与 $n$ 连通，路径分数是所经边的最小权。任意 $1$– $n$ 路径都能走到同一连通块的每条边，故答案是该连通块的最小边权。 从 $1$ 做 DFS，经过每条边时更新最小值。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;
            private boolean[] vis;
            private List<int[]>[] g;

            public int minScore(int n, int[][] roads) {
                g = new ArrayList[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());

                for (int[] e : roads) {
                    int a = e[0], b = e[1], w = e[2];
                    g[a].add(new int[] {b, w});
                    g[b].add(new int[] {a, w});
                }

                ans = Integer.MAX_VALUE;
                vis = new boolean[n + 1];

                dfs(1);
                return ans;
            }

            private void dfs(int a) {
                // 1. 记录已访问的位置 a。若其他路径也能到达这里，需要判断标记的有效期。
                vis[a] = true;
                for (int[] nb : g[a]) {
                    int b = nb[0], w = nb[1];
                    // 2. ans 是滚动维护的历史最小值。新候选 w 不能改进时保留原值。
                    ans = Math.min(ans, w);
                    if (!vis[b]) {
                        dfs(b);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一用递归遍历 $1$ 所在连通块并维护最小边权。道路连成一条链时，调用深度等于结点数。同一访问集合也可以改成队列，按层扩展。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minScore(int n, int[][] roads) {
                List<int[]>[] g = new ArrayList[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());

                for (int[] e : roads) {
                    int a = e[0], b = e[1], w = e[2];
                    g[a].add(new int[] {b, w});
                    g[b].add(new int[] {a, w});
                }

                boolean[] vis = new boolean[n + 1];
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(1);
                // 1. 记录已访问的位置 1。若其他路径也能到达这里，需要判断标记的有效期。
                vis[1] = true;
                int ans = Integer.MAX_VALUE;

                while (!q.isEmpty()) {
                    // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int k = q.size(); k > 0; --k) {
                        int a = q.pollFirst();
                        for (int[] nb : g[a]) {
                            int b = nb[0], w = nb[1];
                            // 3. ans 是滚动维护的历史最小值。新候选 w 不能改进时保留原值。
                            ans = Math.min(ans, w);
                            if (!vis[b]) {
                                vis[b] = true;
                                // 4. 样例 1 中，观察本行执行后 q 的变化（节选）  [2] → [2,4] → [4,3]。
                                q.offer(b);
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 显式栈
     * 边可重复走， $1$ 与 $n$ 连通，路径分数是所经边的最小权。任意 $1$–$n$ 路径都能走到同一连通块的每条边，故答案是该连通块的最小边权。 $n ≤ 10^5$，从 $1$ 递归走进连通块，链上的调用深度就是 $n$，会超出递归栈。 显式栈从 $1$ 出发。弹出城市时若尚未访问，则用它的每条边更新最小值，并把未访问的邻居入栈。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minScore(int n, int[][] roads) {
                List<int[]>[] g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : roads) {
                    int a = e[0], b = e[1], w = e[2];
                    g[a].add(new int[] {b, w});
                    g[b].add(new int[] {a, w});
                }
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                boolean[] vis = new boolean[n + 1];
                Deque<Integer> stk = new ArrayDeque<>();
                stk.push(1);
                while (!stk.isEmpty()) {
                    int a = stk.pop();
                    if (vis[a]) {
                        continue;
                    }
                    // 2. 记录已访问的位置 a。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[a] = true;
                    for (int[] nb : g[a]) {
                        int b = nb[0], w = nb[1];
                        // 3. ans 是滚动维护的历史最小值。新候选 w 不能改进时保留原值。
                        ans = Math.min(ans, w);
                        if (!vis[b]) {
                            // 4. 样例 1 中，观察本行执行后 stk 的变化（节选）  [2] → [4,2] → [2,2] → [3,2]。
                            stk.push(b);
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2492, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2492,\"name\":\"minScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[1,2,9],[2,3,6],[2,4,5],[1,4,7]]],\"expected\":5},{\"inputs\":[4,[[1,2,2],[1,3,4],[3,4,7]]],\"expected\":2}]}";
}
