package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 2608 · 图中的最短环 / Shortest Cycle in a Graph · Hard
 * 配套笔记  ../LT_2608_图与网格搜索_图中的最短环.md
 * 手算样例 1（参数列表 → 参考结果）  [7,[[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]] → 3
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1618
 * https://leetcode.cn/problems/shortest-cycle-in-a-graph/
 * 枚举删除的边 + BFS、枚举点 + BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
 */
public class LT2608ShortestCycleInAGraph {
    public int findShortestCycle(int n, int[][] edges) {
        return new Method1.Solution().findShortestCycle(n, edges);
    }

    public int findShortestCycleV2(int n, int[][] edges) {
        return new Method2.Solution().findShortestCycle(n, edges);
    }

    /**
     * 解法 1 · 枚举删除的边 + BFS
     * 无向图最短环可对每条边「删边后求两端最短路」。 $n ≤ 1000$、 $m ≤ 1000$，每次 BFS 为 $O(n+m)$，总时间 $O(m(n+m))$ 可接受。 环必然包含某条边 $(u,v)$，删去它后 $u$ 到 $v$ 的最短路长度加 $1$ 即含该边的最短环。对全部边取最小；若均不连通则无环。
     * 时间复杂度 O(m^2)，空间复杂度 O(m + n)。其中 m 和 n 分别为数组 edges 的长度以及顶点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private final int inf = 1 << 30;

            public int findShortestCycle(int n, int[][] edges) {
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int u = e[0], v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = inf;
                for (var e : edges) {
                    int u = e[0], v = e[1];
                    // 2. ans 是滚动维护的历史最小值。新候选 bfs(u, v) 不能改进时保留原值。
                    ans = Math.min(ans, bfs(u, v));
                }
                return ans < inf ? ans : -1;
            }

            private int bfs(int u, int v) {
                int[] dist = new int[g.length];
                Arrays.fill(dist, inf);
                dist[u] = 0;
                Deque<Integer> q = new ArrayDeque<>();
                // 3. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [1] → [2] → [3]。
                q.offer(u);
                while (!q.isEmpty()) {
                    int i = q.poll();
                    for (int j : g[i]) {
                        if ((i == u && j == v) || (i == v && j == u) || dist[j] != inf) {
                            continue;
                        }
                        dist[j] = dist[i] + 1;
                        q.offer(j);
                    }
                }
                return dist[v] + 1;
            }
        }
    }

    /**
     * 解法 2 · 枚举点 + BFS
     * 方法一对每条边各做一次 BFS。改为以每个顶点为源做一次 BFS：首次遇到非父节点的已访问邻居，即闭合一条环，长度为两边距离之和加 $1$。 边数较大时源点次数更少，复杂度变为 $O(n(n+m))$，实现上无需反复删边。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为数组 edges 的长度以及顶点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer>[] g;
            private final int inf = 1 << 30;

            public int findShortestCycle(int n, int[][] edges) {
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int u = e[0], v = e[1];
                    g[u].add(v);
                    g[v].add(u);
                }
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = inf;
                for (int i = 0; i < n; ++i) {
                    // 2. ans 是滚动维护的历史最小值。新候选 bfs(i) 不能改进时保留原值。
                    ans = Math.min(ans, bfs(i));
                }
                return ans < inf ? ans : -1;
            }

            private int bfs(int u) {
                int[] dist = new int[g.length];
                Arrays.fill(dist, -1);
                dist[u] = 0;
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {u, -1});
                int ans = inf;
                while (!q.isEmpty()) {
                    var p = q.poll();
                    u = p[0];
                    // 3. 样例 1 中，观察本行执行后 fa 的变化（节选）  -1 → 0 → 0 → -1。
                    int fa = p[1];
                    for (int v : g[u]) {
                        if (dist[v] < 0) {
                            dist[v] = dist[u] + 1;
                            q.offer(new int[] {v, u});
                        } else if (v != fa) {
                            // 4. ans 是滚动维护的历史最小值。新候选 dist[u] + dist[v] + 1 不能改进时保留原值。
                            ans = Math.min(ans, dist[u] + dist[v] + 1);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2601_2700/s2608_shortest_cycle_in_a_graph/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private int output = 1001;

            public int findShortestCycle(int n, int[][] edges) {
                List<Integer>[] nexts = new ArrayList[n];
                int[] ranks = new int[n];
                for (int i = 0; i < n; i++) {
                    nexts[i] = new ArrayList<>();
                }
                for (int[] edge : edges) {
                    for (int i = 0; i < 2; i++) {
                        nexts[edge[i]].add(edge[1 - i]);
                    }
                }
                for (int i = 0; i < n; i++) {
                    if (ranks[i] == 0) {
                        findShortestCycle(nexts, i, -1, -1001, ranks);
                    }
                }
                return output == 1001 ? -1 : output;
            }

            private void findShortestCycle(List<Integer>[] nexts, int c, int p, int r, int[] ranks) {
                ranks[c] = r;
                for (int n : nexts[c]) {
                    if (n != p) {
                        if (ranks[n] > r + 1) {
                            findShortestCycle(nexts, n, c, r + 1, ranks);
                        } else if (ranks[c] > ranks[n]) {
                            // output 是滚动维护的历史最小值。新候选 ranks[c] - ranks[n] + 1 不能改进时保留原值。
                            output = Math.min(output, ranks[c] - ranks[n] + 1);
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2608, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2608,\"name\":\"findShortestCycle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7,[[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]],\"expected\":3},{\"inputs\":[4,[[0,1],[0,2]]],\"expected\":-1}]}";
}
