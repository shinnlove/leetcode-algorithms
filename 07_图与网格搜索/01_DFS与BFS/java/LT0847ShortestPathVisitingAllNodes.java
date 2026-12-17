package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 847 · 访问所有节点的最短路径 / Shortest Path Visiting All Nodes · Hard
 * 配套笔记  ../LT_0847_图与网格搜索_访问所有节点的最短路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[0],[0],[0]]] → 4
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #762
 * https://leetcode.cn/problems/shortest-path-visiting-all-nodes/
 * 状态压缩 + BFS、BFS(A\* 算法)、BFS、动态规划、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-visiting-all-nodes.cpp
 */
public class LT0847ShortestPathVisitingAllNodes {
    public int shortestPathLength(int[][] graph) {
        return new Method1.Solution().shortestPathLength(graph);
    }

    public int shortestPathLengthV2(int[][] graph) {
        return new Method2.Solution().shortestPathLength(graph);
    }

    public int shortestPathLengthV3(int[][] graph) {
        return new Method3.Solution().shortestPathLength(graph);
    }

    /**
     * 解法 1 · 状态压缩 + BFS
     * 求访问所有结点的最短路，边可重复走。 $n≤ 12$，路径本身不能当状态，但「当前点 + 已访问集合」只有 $n· 2^n$ 个。 从每个点出发做状态压缩 BFS，状态 $(i,mask)$ 表示位于 $i$ 且访问集合为 $mask$。首次使 $mask$ 为全集的层数即最短长度。 我们注意到 $n$ 的范围不超过 $12$，因此，我们可以用一个 $12$ 位的二进制数来表示每个节点的访问情况，其中第 $i$ 位为 $1$ 表示第 $i$ 个节点已经被访问过，为 $0$ 表示该节点还没有被访问过。 我们初始化队列 $q$，其中每个元素是一个二元素 $(i, st)$，表示当前位于节点 $i$，且已经遍历过的节点的集合为 $st$。初始时，队列中只有 $n$ 个元素，即 $(i, 2^i)$，表示可以从任一节点出发开始遍历。另外，我们用一个哈希表或数组 $vis$ 记录每个状态是否已经被搜索过，防止无效的重复搜索。
     * 时间复杂度 O(n^2 2^n)，空间复杂度 O(n 2^n)。其中 n 是图中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shortestPathLength(int[][] graph) {
                // 求访问所有结点的最短路，边可重复走。 n\le 12，路径本身不能当状态，但「当前点 + 已访问集合」只有 n\cdot 2^n 个。 从每个点出发做状态压缩 BFS，状态 (i,mask) 表示位于 i 且访问集合为 mask。首次使 mask 为全集的层数即最短长度。
                int n = graph.length;
                Deque<int[]> q = new ArrayDeque<>();
                boolean[][] vis = new boolean[n][1 << n];
                for (int i = 0; i < n; ++i) {
                    q.offer(new int[] {i, 1 << i});
                    // 1. 记录已访问的位置 i, 1 << i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i][1 << i] = true;
                }
                for (int ans = 0;; ++ans) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        int[] p = q.poll();
                        int i = p[0], st = p[1];
                        if (st == (1 << n) - 1) {
                            return ans;
                        }
                        for (int j : graph[i]) {
                            // 2. 样例 1 中，观察本行执行后 nst 的变化（节选）  3 → 5 → 9 → 3。
                            int nst = st | 1 << j;
                            if (!vis[j][nst]) {
                                // 3. 记录已访问的位置 j, nst。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[j][nst] = true;
                                q.offer(new int[] {j, nst});
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · BFS(A\* 算法)
     * 普通 BFS 按层扩展，启发式可优先扩展「未访问点更少」的状态。以未访问点数为估计，用优先队列按 $dist+h$ 出队。 松弛条件仍是边权 $1$ 的最短路。启发可采纳，不会漏掉最优；在稠密访问后期往往更早碰到全集。 因为每条边权值一样，所以用 BFS 就能得出最短路径，过程中可以用状态压缩记录节点的访问情况。另外，同一个节点 u 以及对应的节点访问情况需要保证只被搜索过一次，因此可以用 `vis(u, state)` 表示是否已经被搜索过，防止无效的重复搜索。 本题也属于 BFS 最小步数模型，可以使用 A\* 算法优化搜索。
     * 时间复杂度 O(n^2 2^n)，空间复杂度 O(n 2^n)。其中 n 是图中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int n;

            public int shortestPathLength(int[][] graph) {
                // 普通 BFS 按层扩展，启发式可优先扩展「未访问点更少」的状态。以未访问点数为估计，用优先队列按 dist+h 出队。 松弛条件仍是边权 1 的最短路。启发可采纳，不会漏掉最优；在稠密访问后期往往更早碰到全集。
                n = graph.length;
                int[][] dist = new int[n][1 << n];
                for (int i = 0; i < n; ++i) {
                    Arrays.fill(dist[i], Integer.MAX_VALUE);
                }
                PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                for (int i = 0; i < n; ++i) {
                    q.offer(new int[] {f(1 << i), i, 1 << i});
                    dist[i][1 << i] = 0;
                }
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int u = p[1], state = p[2];
                    if (state == (1 << n) - 1) {
                        return dist[u][state];
                    }
                    for (int v : graph[u]) {
                        // 样例 1 中，观察本行执行后 nxt 的变化（节选）  3 → 5 → 9 → 9。
                        int nxt = state | (1 << v);
                        if (dist[v][nxt] > dist[u][state] + 1) {
                            dist[v][nxt] = dist[u][state] + 1;
                            q.offer(new int[] {dist[v][nxt] + f(nxt), v, nxt});
                        }
                    }
                }
                return 0;
            }

            private int f(int state) {
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (((state >> i) & 1) == 0) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · BFS、动态规划、位运算
     * 我们注意到 $n$ 的范围不超过 $12$，因此，我们可以用一个 $12$ 位的二进制数来表示每个节点的访问情况，其中第 $i$ 位为 $1$ 表示第 $i$ 个节点已经被访问过，为 $0$ 表示该节点还没有被访问过。 我们初始化队列 $q$，其中每个元素是一个二元素 $(i, st)$，表示当前位于节点 $i$，且已经遍历过的节点的集合为 $st$。初始时，队列中只有 $n$ 个元素，即 $(i, 2^i)$，表示可以从任一节点出发开始遍历。另外，我们用一个哈希表或数组 $vis$ 记录每个状态是否已经被搜索过，防止无效的重复搜索。 在 BFS 的过程中，我们每次取出队首元素 $(i, st)$，如果当前 $st$ 包含 $n$ 个 $1$，那么我们就找到了一条从起点出发的遍历路径，返回当前的步数即可。
     * 时间 O(n * 2^n)，空间 O(n * 2^n)；时间复杂度 O(n^2 2^n)，空间复杂度 O(n 2^n)。其中 n 是图中的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0847.Shortest%20Path%20Visiting%20All%20Nodes/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int shortestPathLength(int[][] graph) {
                int n = graph.length;
                Deque<int[]> q = new ArrayDeque<>();
                boolean[][] vis = new boolean[n][1 << n];
                for (int i = 0; i < n; ++i) {
                    q.offer(new int[] {i, 1 << i});
                    // 1. 记录已访问的位置 i, 1 << i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i][1 << i] = true;
                }
                for (int ans = 0;; ++ans) {
                    // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int k = q.size(); k > 0; --k) {
                        var p = q.poll();
                        int i = p[0], st = p[1];
                        if (st == (1 << n) - 1) {
                            return ans;
                        }
                        for (int j : graph[i]) {
                            // 3. 样例 1 中，观察本行执行后 nst 的变化（节选）  3 → 5 → 9 → 3。
                            int nst = st | 1 << j;
                            if (!vis[j][nst]) {
                                // 4. 记录已访问的位置 j, nst。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[j][nst] = true;
                                q.offer(new int[] {j, nst});
                            }
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(847, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":847,\"name\":\"shortestPathLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[0],[0],[0]]],\"expected\":4},{\"inputs\":[[[1],[0,2,4],[1,3,4],[2],[1,2]]],\"expected\":4}]}";
}
