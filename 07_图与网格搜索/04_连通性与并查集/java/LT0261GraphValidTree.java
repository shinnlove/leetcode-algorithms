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
 * LeetCode 261 · 以图判树 / Graph Valid Tree · Medium
 * 配套笔记  ../LT_0261_图与网格搜索_以图判树.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[0,1],[0,2],[0,3],[1,4]]] → true
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #784
 * https://leetcode.cn/problems/graph-valid-tree/
 * 并查集、DFS、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-tree.md
 */
public class LT0261GraphValidTree {
    public boolean validTree(int n, int[][] edges) {
        return new Method1.Solution().validTree(n, edges);
    }

    public boolean validTreeV2(int n, int[][] edges) {
        return new Method2.Solution().validTree(n, edges);
    }

    public boolean validTreeV3(int n, int[][] edges) {
        return new Method3.Solution().validTree(n, edges);
    }

    /**
     * 解法 1 · 并查集
     * 无向图是树当且仅当连通且无环，边数必为 $n-1$。并查集在加边时若两端已同属一个集合则成环。 每合并一次连通分量减一，全部边处理完后分量应为 $1$。 判断是否是树，需要满足以下两个条件： 1. 边的数量等于节点数减一； 2. 不存在环。 我们可以使用并查集来判断是否存在环。遍历边，如果两个节点已经在同一个集合中，说明存在环。否则，我们将两个节点合并到同一个集合中。然后将连通分量的数量减一，最后判断连通分量的数量是否为 $1$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public boolean validTree(int n, int[][] edges) {
                // 无向图是树当且仅当连通且无环，边数必为 n-1。并查集在加边时若两端已同属一个集合则成环。 每合并一次连通分量减一，全部边处理完后分量应为 1。
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                for (int[] e : edges) {
                    // 1. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 1 → 2 → 3。
                    int pa = find(e[0]), pb = find(e[1]);
                    if (pa == pb) {
                        return false;
                    }
                    p[pa] = pb;
                    --n;
                }
                return n == 1;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 并查集按边检测环。也可先要求边数为 $n-1$，再从 $0$ 做 DFS，访问结点数等于 $n$ 则连通且无额外边。 我们也可以使用深度优先搜索来判断是否存在环。我们可以使用一个数组 $vis$ 来记录访问过的节点，搜索时，我们先将节点标记为已访问，然后遍历与该节点相邻的节点，如果相邻节点已经访问过，则跳过，否则递归访问相邻节点。最后，我们判断是否所有节点都被访问过，如果有未访问过的节点，说明无法构成树，返回 `false`。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer>[] g;
            private Set<Integer> vis = new HashSet<>();

            public boolean validTree(int n, int[][] edges) {
                // 并查集按边检测环。也可先要求边数为 n-1，再从 0 做 DFS，访问结点数等于 n 则连通且无额外边。
                if (edges.length != n - 1) {
                    return false;
                }
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                dfs(0);
                return vis.size() == n;
            }

            private void dfs(int i) {
                // 样例 1 中，观察本行执行后 vis 的变化（节选）  [0] → [0,1] → [0,1,4] → [0,1,2,4]。
                vis.add(i);
                for (int j : g[i]) {
                    if (!vis.contains(j)) {
                        dfs(j);
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * A graph is a valid tree if: 1. It has no cycles 2. It is fully connected Using BFS, we traverse the graph level by level. - If we ever reach a node that was already visited (and is not the parent) → a cycle exists. - After BFS, if all nodes are visited, the graph is connected. Also, a tree with `n` nodes can have at most `n - 1` edges.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-tree.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean validTree(int n, int[][] edges) {
                if (edges.length > n - 1) {
                    return false;
                }

                List<List<Integer>> adj = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 adj 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    adj.add(new ArrayList<>());
                }

                for (int[] edge : edges) {
                    adj.get(edge[0]).add(edge[1]);
                    adj.get(edge[1]).add(edge[0]);
                }

                Set<Integer> visit = new HashSet<>();
                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[]{0, -1});  // {current node, parent node}
                visit.add(0);

                while (!q.isEmpty()) {
                    int[] pair = q.poll();
                    int node = pair[0], parent = pair[1];
                    for (int nei : adj.get(node)) {
                        if (nei == parent) {
                            continue;
                        }
                        if (visit.contains(nei)) {
                            return false;
                        }
                        visit.add(nei);
                        q.offer(new int[]{nei, node});
                    }
                }

                return visit.size() == n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(261, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":261,\"name\":\"validTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[0,1],[0,2],[0,3],[1,4]]],\"expected\":true},{\"inputs\":[5,[[0,1],[1,2],[2,3],[1,3],[1,4]]],\"expected\":false}]}";
}
