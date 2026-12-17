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
 * LeetCode 2603 · 收集树中金币 / Collect Coins in a Tree · Hard
 * 配套笔记  ../LT_2603_图与网格搜索_收集树中金币.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,0,0,0,1],[[0,1],[1,2],[2,3],[3,4],[4,5]]] → 2
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1137
 * https://leetcode.cn/problems/collect-coins-in-a-tree/
 * 拓扑排序、BFS、哈希集合、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2603.Collect%20Coins%20in%20a%20Tree/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2603.%20Collect%20Coins%20in%20a%20Tree
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/338/d/README.md
 */
public class LT2603CollectCoinsInATree {
    public int collectTheCoins(int[] coins, int[][] edges) {
        return new Method1.Solution().collectTheCoins(coins, edges);
    }

    public int collectTheCoinsV2(int[] coins, int[][] edges) {
        return new Method2.Solution().collectTheCoins(coins, edges);
    }

    public int collectTheCoinsV3(int[] coins, int[][] edges) {
        return new Method3.Solution().collectTheCoins(coins, edges);
    }

    /**
     * 解法 1 · 拓扑排序
     * 收集全部金币后须回到起点，每条边至多走两次。若对整棵树做欧拉遍历，会把远离金币的枝条和「站在距金币 $2$ 步处即可收取」的叶子一并计入。 $n ≤ 10^5$，需要线性剥层。 无金币的叶子永远不必访问，可反复删去直至剩下的叶子都带金币。题目允许距离 $2$ 内收取，故再剥两层叶子后，剩余连通块才是必须往返的骨架。 用队列做拓扑式删叶：先清掉无金币叶子，再删两轮当前叶子，最后统计仍两端都在骨架上的边数并乘 $2$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2603.Collect%20Coins%20in%20a%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int collectTheCoins(int[] coins, int[][] edges) {
                int n = coins.length;
                Set<Integer>[] g = new Set[n];
                Arrays.setAll(g, k -> new HashSet<>());
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (coins[i] == 0 && g[i].size() == 1) {
                        q.offer(i);
                    }
                }
                while (!q.isEmpty()) {
                    int i = q.poll();
                    for (int j : g[i]) {
                        g[j].remove(i);
                        if (coins[j] == 0 && g[j].size() == 1) {
                            q.offer(j);
                        }
                    }
                    g[i].clear();
                }
                q.clear();
                for (int k = 0; k < 2; ++k) {
                    for (int i = 0; i < n; ++i) {
                        if (g[i].size() == 1) {
                            // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,5] → [0,5,1] → [0,5,1,4]。
                            q.offer(i);
                        }
                    }
                    for (int i : q) {
                        for (int j : g[i]) {
                            g[j].remove(i);
                        }
                        g[i].clear();
                    }
                }
                int ans = 0;
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    if (g[a].size() > 0 && g[b].size() > 0) {
                        // 2. 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += 2;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS、哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2603.%20Collect%20Coins%20in%20a%20Tree
     */
    public static class Method2 {
        public static class Solution {
          public int collectTheCoins(int[] coins, int[][] edges) {
            final int n = coins.length;
            Set<Integer>[] tree = new Set[n];
            Deque<Integer> leavesToBeRemoved = new ArrayDeque<>();

            for (int i = 0; i < n; ++i)
              tree[i] = new HashSet<>();

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              tree[u].add(v);
              tree[v].add(u);
            }

            for (int i = 0; i < n; ++i) {
              int u = i;
              // Remove the leaves that don't have coins.
              while (tree[u].size() == 1 && coins[u] == 0) {
                final int v = tree[u].iterator().next();
                tree[u].clear();
                tree[v].remove(u);
                u = v; // Walk up to its parent.
              }
              // After trimming leaves without coins, leaves with coins may satisfy
              // `leavesToBeRemoved`.
              if (tree[u].size() == 1)
                leavesToBeRemoved.offer(u);
            }

            // Remove each remaining leaf node and its parent. The remaining nodes are
            // the ones that must be visited.
            for (int i = 0; i < 2; ++i)
              for (int sz = leavesToBeRemoved.size(); sz > 0; --sz) {
                final int u = leavesToBeRemoved.poll();
                if (!tree[u].isEmpty()) {
                  final int v = tree[u].iterator().next();
                  tree[u].clear();
                  tree[v].remove(u);
                  if (tree[v].size() == 1)
                    leavesToBeRemoved.offer(v);
                }
              }

            return Arrays.stream(tree).mapToInt(children -> children.size()).sum();
          }
        }
    }

    /**
     * 解法 3 · BFS
     * 定义一个点的度数为其邻居个数。如果一个点的度数为 $1$，那么这个点叫做叶子节点，例如示例 2 的 $3,4,6,7$ 都是叶子节点。 如果叶子节点没有金币，我们有必要移动到叶子节点吗？没有必要。 那么可以先把这些没有金币的叶子节点去掉。如果去掉后又产生了新的没有金币的叶子节点，就继续去掉。 怎么实现？拓扑排序。一开始，把没有金币的叶子节点都加到队列中。然后不断循环直到队列为空。每次循环，弹出队首的节点 $x$，并删除 $x$ 及其邻居之间的边。我们并不需要实际删除边，只需要把邻居的度数减少 $1$。如果一个邻居的度数减少为 $1$ 且没有金币，就加到队列中，继续拓扑排序。 看示例 2，在去掉节点 $6$ 之后，现在每个叶子节点上都有金币。 由于可以「收集距离当前节点距离为 $2$ 以内的所有金币」，我们没有必要移动到叶子节点再收集，而是移动到叶子节点的父节点的父节点，就能收集到叶子节点上的金币。
     * 时间复杂度：O(n)，其中 n 为 coins 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/338/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int collectTheCoins(int[] coins, int[][] edges) {
                int n = coins.length;
                List<Integer>[] g = new ArrayList[n];
                Arrays.setAll(g, e -> new ArrayList<>());
                int[] deg = new int[n];
                for (int[] e : edges) {
                    int x = e[0], y = e[1];
                    g[x].add(y);
                    g[y].add(x); // 建图
                    deg[x]++;
                    deg[y]++; // 统计每个节点的度数（邻居个数）
                }

                int leftEdges = n - 1; // 剩余边数
                // 拓扑排序，去掉没有金币的子树
                Queue<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; i++) {
                    if (deg[i] == 1 && coins[i] == 0) { // 没有金币的叶子
                        q.add(i);
                    }
                }
                while (!q.isEmpty()) {
                    leftEdges--; // 删除节点到其父节点的边
                    for (int y : g[q.poll()]) {
                        if (--deg[y] == 1 && coins[y] == 0) { // 没有金币的叶子
                            q.add(y);
                        }
                    }
                }

                // 再次拓扑排序
                for (int i = 0; i < n; i++) {
                    if (deg[i] == 1 && coins[i] == 1) { // 有金币的叶子（判断 coins[i] 是避免把没有金币的叶子也算进来）
                        q.add(i);
                    }
                }
                leftEdges -= q.size(); // 删除所有叶子（到其父节点的边）
                for (int x : q) { // 遍历所有叶子
                    for (int y : g[x]) {
                        if (--deg[y] == 1) { // y 现在是叶子了
                            leftEdges--; // 删除 y（到其父节点的边）
                        }
                    }
                }
                return Math.max(leftEdges * 2, 0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2603, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2603,\"name\":\"collectTheCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,0,0,0,1],[[0,1],[1,2],[2,3],[3,4],[4,5]]],\"expected\":2},{\"inputs\":[[0,0,0,1,1,0,0,1],[[0,1],[0,2],[1,3],[1,4],[2,5],[5,6],[5,7]]],\"expected\":2}]}";
}
