package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 2192 · 有向无环图中一个节点的所有祖先 / All Ancestors of a Node in a Directed Acyclic Graph · Medium
 * 配套笔记  ../LT_2192_图与网格搜索_有向无环图中一个节点的所有祖先.md
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #809
 * https://leetcode.cn/problems/all-ancestors-of-a-node-in-a-directed-acyclic-graph/
 * BFS、BFS、排序、哈希集合、DFS、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2192.All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
 */
public class LT2192AllAncestorsOfANodeInADirectedAcyclicGraph {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        return new Method1.Solution().getAncestors(n, edges);
    }

    public List<List<Integer>> getAncestorsV2(int n, int[][] edges) {
        return new Method2.Solution().getAncestors(n, edges);
    }

    public List<List<Integer>> getAncestorsV3(int n, int[][] edges) {
        return new Method3.Solution().getAncestors(n, edges);
    }

    /**
     * 解法 1 · BFS
     * DAG 中求每个点的全部祖先，并按编号升序。若对每个点反向 DFS，重复走入边较多时偏慢，且还要去重排序。 $n≤ 1000$，从每个点正向遍历子孙，把该点写入子孙的祖先列表， naturally 按起点编号有序。 先建邻接表，再对每个 $i$ 做 BFS，把 $i$ 追加到所有可达点。访问集合避免重复入队。 答案数组的每一行在插入时已按 $i$ 递增。 我们先根据二维数组 $edges$ 构建邻接表 $g$，其中 $g[i]$ 表示节点 $i$ 的所有后继节点。 然后我们从小到大枚举节点 $i$ 作为祖先节点，使用 BFS 搜索节点 $i$ 的所有后继节点，把节点 $i$ 加入这些后继节点的祖先列表中。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2192.All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private List<Integer>[] g;
            private List<List<Integer>> ans;

            public List<List<Integer>> getAncestors(int n, int[][] edges) {
                // DAG 中求每个点的全部祖先，并按编号升序。若对每个点反向 DFS，重复走入边较多时偏慢，且还要去重排序。 n\le 1000，从每个点正向遍历子孙，把该点写入子孙的祖先列表， naturally 按起点编号有序。 先建邻接表，再对每个 i 做 BFS，把 i 追加到所有可达点。访问集合避免重复入队。 答案数组的每一行在插入时已按 i 递增。
                g = new List[n];
                this.n = n;
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    g[e[0]].add(e[1]);
                }
                ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    ans.add(new ArrayList<>());
                }
                for (int i = 0; i < n; ++i) {
                    bfs(i);
                }
                return ans;
            }

            private void bfs(int s) {
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(s);
                boolean[] vis = new boolean[n];
                // 2. 记录已访问的位置 s。若其他路径也能到达这里，需要判断标记的有效期。
                vis[s] = true;
                while (!q.isEmpty()) {
                    int i = q.poll();
                    for (int j : g[i]) {
                        if (!vis[j]) {
                            // 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[j] = true;
                            q.offer(j);
                            ans.get(j).add(s);
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · BFS、排序、哈希集合
     * 时间 O(／edges／)，空间 O(／edges／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> getAncestors(int n, int[][] edges) {
            List<List<Integer>> ans = new ArrayList<>();
            List<Integer>[] graph = new List[n];
            TreeSet<Integer>[] ancestors = new TreeSet[n]; // {u: {ancestors}}
            int[] inDegrees = new int[n];

            for (int i = 0; i < n; ++i) {
              graph[i] = new ArrayList<>();
              ancestors[i] = new TreeSet<>();
            }

            // Build the graph.
            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(v);
              ++inDegrees[v];
            }

            // Perform topological sorting.
            Queue<Integer> q = IntStream.range(0, n)
                                   .filter(i -> inDegrees[i] == 0)
                                   .boxed()
                                   .collect(Collectors.toCollection(ArrayDeque::new));

            while (!q.isEmpty())
              // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
              for (int sz = q.size(); sz > 0; --sz) {
                final int u = q.poll();
                for (final int v : graph[u]) {
                  ancestors[v].add(u);
                  ancestors[v].addAll(ancestors[u]);
                  if (--inDegrees[v] == 0)
                    q.offer(v);
                }
              }

            for (TreeSet<Integer> nodes : ancestors)
              ans.add(new ArrayList<>(nodes));

            return ans;
          }
        }
    }

    /**
     * 解法 3 · DFS、哈希集合
     * 对每个顶点搜索可达祖先，时间保守上界 O(V(V+E)+V² log V)，保存可达关系与结果 O(V²+E)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
     */
    public static class Method3 {
        public static class Solution {
          public List<List<Integer>> getAncestors(int n, int[][] edges) {
            List<List<Integer>> ans = new ArrayList<>();
            List<Integer>[] graph = new List[n];

            for (int i = 0; i < n; ++i) {
              // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
              ans.add(new ArrayList<>());
              graph[i] = new ArrayList<>();
            }

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(v);
            }

            for (int i = 0; i < n; ++i)
              dfs(graph, i, i, new boolean[n], ans);

            return ans;
          }

          private void dfs(List<Integer>[] graph, int u, int ancestor, boolean[] seen,
                           List<List<Integer>> ans) {
            // 2. 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
            seen[u] = true;
            for (final int v : graph[u]) {
              if (seen[v])
                continue;
              ans.get(v).add(ancestor);
              dfs(graph, v, ancestor, seen, ans);
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2192, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2192,\"name\":\"getAncestors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[8,[[0,3],[0,4],[1,3],[2,4],[2,7],[3,5],[3,6],[3,7],[4,6]]],\"expected\":[[],[],[],[0,1],[0,2],[0,1,3],[0,1,2,3,4],[0,1,2,3]]},{\"inputs\":[5,[[0,1],[0,2],[0,3],[0,4],[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]],\"expected\":[[],[0],[0,1],[0,1,2],[0,1,2,3]]}]}";
}
