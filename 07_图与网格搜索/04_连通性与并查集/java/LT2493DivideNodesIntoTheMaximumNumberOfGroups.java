package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;
import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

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
 * LeetCode 2493 · 将节点分成尽可能多的组 / Divide Nodes Into the Maximum Number of Groups · Hard
 * 配套笔记  ../LT_2493_图与网格搜索_将节点分成尽可能多的组.md
 * 手算样例 1（参数列表 → 参考结果）  [6,[[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]] → 4
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1106
 * https://leetcode.cn/problems/divide-nodes-into-the-maximum-number-of-groups/
 * BFS + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2493.Divide%20Nodes%20Into%20the%20Maximum%20Number%20of%20Groups/README.md
 */
public class LT2493DivideNodesIntoTheMaximumNumberOfGroups {
    public int magnificentSets(int n, int[][] edges) {
        return new Method1.Solution().magnificentSets(n, edges);
    }

    /**
     * 解法 1 · BFS + 枚举
     * 分组要求相邻点组号差 $1$，故图必须是二分图，一组连通块的最大组数是其最大 BFS 深度。 $n ≤ 500$，对每个起点 BFS：距离差不为 $1$ 则不是二分图；用分量中最小编号作根，记录该分量见过的最大深度，最后对各分量求和。
     * 时间复杂度 O(n(n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2493.Divide%20Nodes%20Into%20the%20Maximum%20Number%20of%20Groups/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int magnificentSets(int n, int[][] edges) {
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var e : edges) {
                    int a = e[0] - 1, b = e[1] - 1;
                    g[a].add(b);
                    g[b].add(a);
                }
                int[] d = new int[n];
                int[] dist = new int[n];
                for (int i = 0; i < n; ++i) {
                    Deque<Integer> q = new ArrayDeque<>();
                    // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [1] → [2] → [3]。
                    q.offer(i);
                    Arrays.fill(dist, 0);
                    dist[i] = 1;
                    int mx = 1;
                    int root = i;
                    while (!q.isEmpty()) {
                        int a = q.poll();
                        // 2. root 是滚动维护的历史最小值。新候选 a 不能改进时保留原值。
                        root = Math.min(root, a);
                        for (int b : g[a]) {
                            if (dist[b] == 0) {
                                dist[b] = dist[a] + 1;
                                // 3. mx 是滚动维护的历史最大值。新候选 dist[b] 不能改进时保留原值。
                                mx = Math.max(mx, dist[b]);
                                q.offer(b);
                            } else if (Math.abs(dist[b] - dist[a]) != 1) {
                                return -1;
                            }
                        }
                    }
                    d[root] = Math.max(d[root], mx);
                }
                return Arrays.stream(d).sum();
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索
     * --- 题目所说的 $|y-x|=1$ 这个要求，其实就是 BFS 这张图，让同一层的节点分到同一个编号。 由于数据范围比较小，枚举每个点作为起点，跑 BFS，求出最大编号（最大深度）。 每个连通块的最大深度相加，即为答案。 进一步地，$|y-x|=1$ 这个要求，也可以看成是从某一点出发，通过两条不同路径到达另一个点时，这两条路径长度的奇偶性是相同的。
     * 时间复杂度：O(nm)，其中 m 为 edges 的长度。 空间复杂度：O(n+m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/322/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer>[] g;
            private final List<Integer> nodes = new ArrayList<>();
            private int[] time, color; // time 充当 vis 数组的作用（避免在 BFS 内部重复创建 vis 数组）
            private int clock;

            public int magnificentSets(int n, int[][] edges) {
                g = new ArrayList[n];
                Arrays.setAll(g, e -> new ArrayList<>());
                for (var e : edges) {
                    int x = e[0] - 1, y = e[1] - 1;
                    g[x].add(y);
                    g[y].add(x);
                }

                time = new int[n];
                color = new int[n];
                var ans = 0;
                for (var i = 0; i < n; i++) {
                    if (color[i] != 0) continue;
                    nodes.clear();
                    if (!isBipartite(i, 1)) return -1; // 如果不是二分图（有奇环），则无法分组
                    // 否则一定可以分组
                    var maxDepth = 0;
                    for (var x : nodes) // 枚举连通块的每个点，作为起点 BFS，求最大深度
                        // 1. maxDepth 是滚动维护的历史最大值。新候选 bfs(x) 不能改进时保留原值。
                        maxDepth = Math.max(maxDepth, bfs(x));
                    ans += maxDepth;
                }
                return ans;
            }

            // 二分图判定，原理见视频讲解
            private boolean isBipartite(int x, int c) {
                // 2. 样例 1 中，观察本行执行后 nodes 的变化（节选）  [0] → [0,1] → [0,1,5] → [0,1,5,3]。
                nodes.add(x);
                color[x] = c;
                for (var y : g[x])
                    if (color[y] == c || color[y] == 0 && !isBipartite(y, -c))
                        return false;
                return true;
            }

            // 返回从 start 出发的最大深度
            private int bfs(int start) {
                var depth = 0;
                time[start] = ++clock;
                var q = new ArrayList<Integer>();
                q.add(start);
                while (!q.isEmpty()) {
                    var tmp = q;
                    q = new ArrayList<>();
                    for (var x : tmp)
                        for (var y : g[x])
                            if (time[y] != clock) { // 没有在同一次 BFS 中访问过
                                time[y] = clock;
                                q.add(y);
                            }
                    ++depth;
                }
                return depth;
            }
        }
    }


    /**
     * 解法 3 · 层次、队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2493_divide_nodes_into_the_maximum_number_of_groups/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int magnificentSets(int n, int[][] edges) {
                List<List<Integer>> adj = new ArrayList<>();
                int[] visited = new int[n + 1];
                Arrays.fill(visited, -1);
                for (int i = 0; i <= n; i++) {
                    // 1. 样例 1 中，观察本行执行后 adj 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    adj.add(new ArrayList<>());
                }
                for (int[] edge : edges) {
                    adj.get(edge[0]).add(edge[1]);
                    adj.get(edge[1]).add(edge[0]);
                }
                int[] comp = new int[n + 1];
                int count = -1;
                int ans = 0;
                for (int i = 1; i <= n; i++) {
                    if (visited[i] == -1) {
                        count++;
                        comp[count] = bfs(i, adj, visited, count, n);
                        if (comp[count] == -1) {
                            return -1;
                        }
                    } else {
                        comp[visited[i]] = Math.max(comp[visited[i]], bfs(i, adj, visited, visited[i], n));
                    }
                }
                for (int group : comp) {
                    // 2. 本轮对 ans 的贡献是 group。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += group;
                }
                return ans;
            }

            private int bfs(int start, List<List<Integer>> adj, int[] visited, int count, int n) {
                Queue<Integer> q = new LinkedList<>();
                visited[start] = count;
                int ans = 1;
                int[] group = new int[n + 1];
                q.add(start);
                group[start] = 1;
                while (!q.isEmpty()) {
                    int node = q.remove();
                    for (int adjN : adj.get(node)) {
                        if (group[adjN] == 0) {
                            visited[adjN] = count;
                            group[adjN] = group[node] + 1;
                            q.add(adjN);
                            // 3. ans 是滚动维护的历史最大值。新候选 group[adjN] 不能改进时保留原值。
                            ans = Math.max(ans, group[adjN]);
                        } else if (Math.abs(group[adjN] - group[node]) != 1) {
                            return -1;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2493, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2493,\"name\":\"magnificentSets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[[1,2],[1,4],[1,5],[2,6],[2,3],[4,6]]],\"expected\":4},{\"inputs\":[3,[[1,2],[2,3],[3,1]]],\"expected\":-1}]}";
}
