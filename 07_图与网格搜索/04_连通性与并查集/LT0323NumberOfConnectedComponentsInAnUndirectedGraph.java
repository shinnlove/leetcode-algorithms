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
 * LeetCode 323 · 无向图中连通分量的数目 / Number of Connected Components in an Undirected Graph · Medium
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #411
 * https://leetcode.cn/problems/number-of-connected-components-in-an-undirected-graph/
 * DFS、并查集、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0323.Number%20of%20Connected%20Components%20in%20an%20Undirected%20Graph/README.md
 */
public class LT0323NumberOfConnectedComponentsInAnUndirectedGraph {
    public int countComponents(int n, int[][] edges) {
        return new Method1.Solution().countComponents(n, edges);
    }

    public int countComponentsV2(int n, int[][] edges) {
        return new Method2.Solution().countComponents(n, edges);
    }

    public int countComponentsV3(int n, int[][] edges) {
        return new Method3.Solution().countComponents(n, edges);
    }

    /**
     * 解法 1 · DFS
     * 无向图的连通块个数。从每个未访问点出发走完其所在分量，每开始一次搜索计数加一。 $n,m$ 规模允许 $O(n+m)$。 建邻接表后 DFS：已访问返回 $0$，否则标记并递归邻居，返回 $1$。对全部点求和即块数。 我们先根据给定的边构建一个邻接表 $g$，其中 $g[i]$ 表示节点 $i$ 的所有邻居节点。 然后我们遍历所有节点，对于每个节点，我们使用 DFS 遍历所有与其相邻的节点，并将其标记为已访问，直到所有与其相邻的节点都被访问过，这样我们就找到了一个连通分量，答案加一。然后我们继续遍历下一个未访问的节点，直到所有节点都被访问过。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0323.Number%20of%20Connected%20Components%20in%20an%20Undirected%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private boolean[] vis;

            public int countComponents(int n, int[][] edges) {
                // 无向图的连通块个数。从每个未访问点出发走完其所在分量，每开始一次搜索计数加一。 n,m 规模允许 O(n+m)。 建邻接表后 DFS：已访问返回 0，否则标记并递归邻居，返回 1。对全部点求和即块数。
                g = new List[n];
                vis = new boolean[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    ans += dfs(i);
                }
                return ans;
            }

            private int dfs(int i) {
                if (vis[i]) {
                    return 0;
                }
                vis[i] = true;
                for (int j : g[i]) {
                    dfs(j);
                }
                return 1;
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * DFS 需要邻接表与递归栈。并查集按边合并：成功合并则块数减一，初始块数为 $n$。无需显式建图，近似线性。 我们可以使用并查集来维护图中的连通分量。 我们首先初始化一个并查集，然后遍历所有的边，对于每条边 $(a, b)$，我们将节点 $a$ 和节点 $b$ 合并到同一个连通分量中，如果连接成功，说明节点 $a$ 和节点 $b$ 之前不在同一个连通分量中，连通分量数目减一。 最后我们返回连通分量的数目。
     * 时间复杂度 O(n + m α(n))，空间复杂度 O(n)。其中 n 和 m 分别是节点数和边数，而 α(n) 是 Ackermann 函数的反函数，可以看作是一个很小的常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0323.Number%20of%20Connected%20Components%20in%20an%20Undirected%20Graph/README.md
     */
    public static class Method2 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                // DFS 需要邻接表与递归栈。并查集按边合并：成功合并则块数减一，初始块数为 n。无需显式建图，近似线性。
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public int countComponents(int n, int[][] edges) {
                UnionFind uf = new UnionFind(n);
                for (int[] e : edges) {
                    // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
                    n -= uf.union(e[0], e[1]) ? 1 : 0;
                }
                return n;
            }
        }
    }

    /**
     * 解法 3 · BFS
     * 方法一用递归按深度优先扩展连通块。若改用队列，则按广度优先扩展同一块，每开始一次搜索计数同样加一。时间仍为 $O(n + m)$。 我们也可以使用 BFS 来统计图中的连通分量。 与方法一类似，我们首先根据给定的边构建一个邻接表 $g$，然后遍历所有节点，对于每个节点，如果它没有被访问过，我们就从该节点开始进行 BFS 遍历，将所有与其相邻的节点都标记为已访问，直到所有与其相邻的节点都被访问过，这样我们就找到了一个连通分量，答案加一。 遍历所有节点后，我们就得到了图中连通分量的数目。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0323.Number%20of%20Connected%20Components%20in%20an%20Undirected%20Graph/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int countComponents(int n, int[][] edges) {
                // 方法一用递归按深度优先扩展连通块。若改用队列，则按广度优先扩展同一块，每开始一次搜索计数同样加一。时间仍为 O(n + m)。
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                int ans = 0;
                boolean[] vis = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    if (vis[i]) {
                        continue;
                    }
                    vis[i] = true;
                    ++ans;
                    Deque<Integer> q = new ArrayDeque<>();
                    q.offer(i);
                    while (!q.isEmpty()) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        int a = q.poll();
                        for (int b : g[a]) {
                            if (!vis[b]) {
                                vis[b] = true;
                                q.offer(b);
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(323, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":323,\"name\":\"countComponents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[0,1],[1,2],[3,4]]],\"expected\":2},{\"inputs\":[5,[[0,1],[1,2],[2,3],[3,4]]],\"expected\":1}]}";
}
