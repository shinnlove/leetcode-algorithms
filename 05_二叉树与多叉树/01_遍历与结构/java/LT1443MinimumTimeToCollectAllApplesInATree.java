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
 * LeetCode 1443 · 收集树上所有苹果的最少时间 / Minimum Time to Collect All Apples in a Tree · Medium
 * 配套笔记  ../LT_1443_二叉树与多叉树_收集树上所有苹果的最少时间.md
 * 手算样例 1（参数列表 → 参考结果）  [7,[[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]],[false,false,true,false,true,true,false]] → 8
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1150
 * https://leetcode.cn/problems/minimum-time-to-collect-all-apples-in-a-tree/
 * DFS、显式栈、Topological Sort (Kahn's Algorithm)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1443.Minimum%20Time%20to%20Collect%20All%20Apples%20in%20a%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-time-to-collect-all-apples-in-a-tree.md
 */
public class LT1443MinimumTimeToCollectAllApplesInATree {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        return new Method1.Solution().minTime(n, edges, hasApple);
    }

    public int minTimeV2(int n, int[][] edges, List<Boolean> hasApple) {
        return new Method2.Solution().minTime(n, edges, hasApple);
    }

    public int minTimeV3(int n, int[][] edges, List<Boolean> hasApple) {
        return new Method3.Solution().minTime(n, edges, hasApple);
    }

    /**
     * 解法 1 · DFS
     * 必须从 $0$ 出发收集全部苹果并返回，每条边走两次（去和回）。 $n≤ 10^5$，只能一遍 DFS。 子树内若既无苹果、子孙也不需继续走，则不必进入。对孩子递归得到的边权（进入该孩子记 $2$）求和，仅当本节点有苹果或子树代价非零时，才把进入边的代价加上返回。根的进入代价为 $0$。
     * n 个树节点，每条边常数次处理，时间 O(n)，辅助 O(n) 上界，递归 DFS 另有 O(树高) 栈。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1443.Minimum%20Time%20to%20Collect%20All%20Apples%20in%20a%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
                boolean[] vis = new boolean[n];
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int u = e[0], v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                return dfs(0, 0, g, hasApple, vis);
            }

            private int dfs(int u, int cost, List<Integer>[] g, List<Boolean> hasApple, boolean[] vis) {
                if (vis[u]) {
                    return 0;
                }
                // 1. 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
                vis[u] = true;
                int nxtCost = 0;
                for (int v : g[u]) {
                    // 2. 样例 1 中，观察本行执行后 nxtCost 的变化（节选）  0 → 0 → 2 → 0。
                    nxtCost += dfs(v, 2, g, hasApple, vis);
                }
                if (!hasApple.get(u) && nxtCost == 0) {
                    return 0;
                }
                return cost + nxtCost;
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 必须从 $0$ 出发收集全部苹果并返回，每条用到的边走两次。 $n ≤ 10^5$，从根递归统计每棵子树的往返代价，链上的调用深度就是 $n$，会超出递归栈。 一棵子树如果自己没有苹果、子孙也不需要再走，就不必进入。孩子都处理完以后，把各孩子的往返代价相加；当前点有苹果或这个和不为 $0$ 时，再加上进入当前点的代价，根是 $0$，其余点是 $2$。 显式栈按 $(\text{节点}, \text{父节点}, \text{状态})$ 做后序。进入时先压出栈标记再压孩子，离开时按上面的规则写入往返代价。根的代价就是答案。
     * n 个树节点，每条边常数次处理，时间 O(n)，辅助 O(n) 上界，递归 DFS 另有 O(树高) 栈。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1443.Minimum%20Time%20to%20Collect%20All%20Apples%20in%20a%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int u = e[0], v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                int[] cost = new int[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, -1, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int u = cur[0], fa = cur[1], state = cur[2];
                    if (state == 0) {
                        stk.push(new int[] {u, fa, 1});
                        for (int v : g[u]) {
                            if (v != fa) {
                                stk.push(new int[] {v, u, 0});
                            }
                        }
                    } else {
                        int nxt = 0;
                        for (int v : g[u]) {
                            if (v != fa) {
                                // 样例 1 中，观察本行执行后 nxt 的变化（节选）  0 → 0 → 2 → 4。
                                nxt += cost[v];
                            }
                        }
                        if (hasApple.get(u) || nxt > 0) {
                            cost[u] = u == 0 ? nxt : nxt + 2;
                        }
                    }
                }
                return cost[0];
            }
        }
    }

    /**
     * 解法 3 · Topological Sort (Kahn's Algorithm)
     * Instead of top-down DFS, we can process the tree from leaves to root. Starting from leaf nodes (nodes with only one connection, excluding the root), we propagate the time upward. If a leaf has an apple or already accumulated time from its subtree, we add `2` seconds to its parent. This bottom-up approach naturally handles the aggregation of times from multiple subtrees.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-time-to-collect-all-apples-in-a-tree.md
     */
    public static class Method3 {
        public static class Solution {
            public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) {
                    adj[i] = new ArrayList<>();
                }
                int[] indegree = new int[n];
                for (int[] edge : edges) {
                    adj[edge[0]].add(edge[1]);
                    adj[edge[1]].add(edge[0]);
                    indegree[edge[0]]++;
                    indegree[edge[1]]++;
                }

                Queue<Integer> queue = new LinkedList<>();
                for (int i = 1; i < n; i++) {
                    if (indegree[i] == 1) {
                        // 样例 1 中，观察本行执行后 queue 的变化（节选）  [3] → [3,4] → [3,4,5] → [3,4,5,6]。
                        queue.offer(i);
                        indegree[i] = 0;
                    }
                }

                int[] time = new int[n];
                while (!queue.isEmpty()) {
                    int node = queue.poll();
                    for (int neighbor : adj[node]) {
                        if (indegree[neighbor] <= 0) {
                            continue;
                        }

                        indegree[neighbor]--;
                        if (hasApple.get(node) || time[node] > 0) {
                            time[neighbor] += time[node] + 2;
                        }
                        if (indegree[neighbor] == 1 && neighbor != 0) {
                            queue.offer(neighbor);
                        }
                    }
                }

                return time[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1443, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1443,\"name\":\"minTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7,[[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]],[false,false,true,false,true,true,false]],\"expected\":8},{\"inputs\":[7,[[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]],[false,false,true,false,false,true,false]],\"expected\":6},{\"inputs\":[7,[[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]],[false,false,false,false,false,false,false]],\"expected\":0}]}";
}
