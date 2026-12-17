package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 3419 · 图的最大边权的最小值 / Minimize the Maximum Edge Weight of Graph · Medium
 * 配套笔记  ../LT_3419_二分查找_图的最大边权的最小值.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]],2] → 1
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1873
 * https://leetcode.cn/problems/minimize-the-maximum-edge-weight-of-graph/
 * 二分查找、哈希集合、双指针、二分答案 + DFS、Dijkstra
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3419.%20Minimize%20the%20Maximum%20Edge%20Weight%20of%20Graph
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
 */
public class LT3419MinimizeTheMaximumEdgeWeightOfGraph {
    public int minMaxWeight(int n, int[][] pairs, int threshold) {
        return new Method1.Solution().minMaxWeight(n, pairs, threshold);
    }

    public int minMaxWeightV2(int n, int[][] edges, int threshold) {
        return new Method2.Solution().minMaxWeight(n, edges, threshold);
    }

    public int minMaxWeightV3(int n, int[][] edges, int threshold) {
        return new Method3.Solution().minMaxWeight(n, edges, threshold);
    }

    /**
     * 解法 1 · 二分查找、哈希集合、双指针
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3419.%20Minimize%20the%20Maximum%20Edge%20Weight%20of%20Graph
     */
    public static class Method1 {
        public static class Solution {
          public int minMaxWeight(int n, int[][] pairs, int threshold) {
            final int MAX = 1_000_000;
            List<Pair<Integer, Integer>>[] reversedGraph = new List[n];

            for (int i = 0; i < n; i++)
              reversedGraph[i] = new ArrayList<>();

            for (int[] pair : pairs) {
              final int u = pair[0];
              final int v = pair[1];
              final int w = pair[2];
              reversedGraph[v].add(new Pair<>(u, w));
            }

            int l = 1;
            int r = MAX + 1;

            while (l < r) {
              final int m = (l + r) / 2;
              if (dfs(reversedGraph, 0, m, new boolean[n]) == n)
                r = m;
              else
                // 1. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l == (MAX + 1) ? -1 : l;
          }

          // Returns the number of nodes reachable from u with weight <= maxWeight.
          private int dfs(List<Pair<Integer, Integer>>[] reversedGraph, int u, int maxWeight,
                          boolean[] seen) {
            int res = 1;
            seen[u] = true;
            for (Pair<Integer, Integer> pair : reversedGraph[u]) {
              final int v = pair.getKey();
              final int w = pair.getValue();
              if (w > maxWeight || seen[v])
                continue;
              // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  2 → 3 → 2 → 5。
              res += dfs(reversedGraph, v, maxWeight, seen);
            }
            return res;
          }
        }
    }

    /**
     * 解法 2 · 二分答案 + DFS
     * 把图中的每条边反向，那么原问题等价于删边之后： - 从 $0$ 出发，必须能访问到所有点。 - 每个点的入度至多为 $threshold$。 在这种情况下，由于从 $0$ 出发，在不访问重复节点的情况下，DFS 过程是一棵树（叫做 DFS 树），每个节点都只有一个父节点（除了根节点 $0$ 没有父节点）。所以一定存在一种删边方案，使得每个点的入度恰好为 $1$（除了根节点 $0$ 没有入度），因此我们一定能满足 $threshold$ 的要求。 所以 $threshold$ 是多余的。 设最大边权为 $upper$。 由于 $upper$ 越大，越能够从 $0$ 出发，访问到所有点。据此，可以二分猜答案。 于是问题变成： - 从 $0$ 出发，只经过边权 $≤ upper$ 的边，能否访问到所有点。 DFS 即可，过程中统计访问到的节点个数（或者剩余未访问的节点个数）。 关于二分算法的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。
     * 时间复杂度：O(mlog U)，其中 m 是 edges 的长度，U 是所有边权的最大值。 空间复杂度：O(m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minMaxWeight(int n, int[][] edges, int threshold) {
                if (edges.length < n - 1) {
                    return -1;
                }

                List<int[]>[] g = new ArrayList[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                int maxW = 0;
                for (int[] e : edges) {
                    int x = e[0], y = e[1], w = e[2];
                    g[y].add(new int[]{x, w});
                    // 1. maxW 是滚动维护的历史最大值。新候选 w 不能改进时保留原值。
                    maxW = Math.max(maxW, w);
                }

                int[] vis = new int[n];
                int left = 0;
                int right = maxW + 1;
                while (left + 1 < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (dfs(0, mid, vis, g) == n) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right > maxW ? -1 : right;
            }

            private int dfs(int x, int upper, int[] vis, List<int[]>[] g) {
                vis[x] = upper; // 避免每次二分重新创建 vis 数组
                int cnt = 1;
                for (int[] e : g[x]) {
                    int y = e[0];
                    if (e[1] <= upper && vis[y] != upper) {
                        // 4. 样例 1 中，观察本行执行后 cnt 的变化（节选）  2 → 3 → 2 → 5。
                        cnt += dfs(y, upper, vis, g);
                    }
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 3 · Dijkstra
     * - 时间复杂度：$O(mlog U)$，其中 $m$ 是 $edges$ 的长度，$U$ 是所有边权的最大值。 - 空间复杂度：$O(m)$。 前置知识：Dijkstra 算法介绍。 也可以从 $0$ 出发，每次走当前能访问到的边中，边权最小的边，这类似 Dijkstra 求最短路。 本题是计算路径边权最大值，把 Dijkstra 算法中的 $+$ 改成 $max$ 即可。 最终答案为 $max(dis)$。 问：能否只用 DFS 做？每次优先访问边权小的边。
     * 时间复杂度：O(mlog m)，其中 m 是 edges 的长度。 空间复杂度：O(m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minMaxWeight(int n, int[][] edges, int threshold) {
                if (edges.length < n - 1) {
                    return -1;
                }

                List<int[]>[] g = new ArrayList[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    int x = e[0], y = e[1], w = e[2];
                    g[y].add(new int[]{x, w});
                }

                int[] dis = new int[n];
                Arrays.fill(dis, Integer.MAX_VALUE);
                dis[0] = 0;
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                pq.offer(new int[]{0, 0}); // (路径最大边权, 节点编号)
                int ans = 0;
                while (!pq.isEmpty()) {
                    int[] p = pq.poll();
                    int d = p[0], x = p[1];
                    // 1. 边界自测  令 d 恰好等于 dis[x]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d > dis[x]) {
                        continue;
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 1 → 1。
                    ans = d;
                    n--;
                    for (int[] e : g[x]) {
                        int y = e[0];
                        int newD = Math.max(d, e[1]);
                        if (newD < dis[y]) {
                            dis[y] = newD;
                            pq.offer(new int[]{newD, y});
                        }
                    }
                }

                return n > 0 ? -1 : ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3419, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3419,\"name\":\"minMaxWeight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]],2],\"expected\":1},{\"inputs\":[5,[[0,1,1],[0,2,2],[0,3,1],[0,4,1],[1,2,1],[1,4,1]],1],\"expected\":-1},{\"inputs\":[5,[[1,2,1],[1,3,3],[1,4,5],[2,3,2],[3,4,2],[4,0,1]],1],\"expected\":2},{\"inputs\":[5,[[1,2,1],[1,3,3],[1,4,5],[2,3,2],[4,0,1]],1],\"expected\":-1}]}";
}
