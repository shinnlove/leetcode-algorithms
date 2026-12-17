package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;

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
 * LeetCode 1334 · 阈值距离内邻居最少的城市 / Find the City With the Smallest Number of Neighbors at a Threshold Distance · Medium
 * 配套笔记  ../LT_1334_图与网格搜索_阈值距离内邻居最少的城市.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,3],[1,2,1],[1,3,4],[2,3,1]],4] → 3
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1202
 * https://leetcode.cn/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/
 * Dijkstra 算法、Floyd 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1334.Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance/README.md
 */
public class LT1334FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDistance {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        return new Method1.Solution().findTheCity(n, edges, distanceThreshold);
    }

    public int findTheCityV2(int n, int[][] edges, int distanceThreshold) {
        return new Method2.Solution().findTheCity(n, edges, distanceThreshold);
    }

    /**
     * 解法 1 · Dijkstra 算法
     * 对每个城市统计阈值内可达城市数，取个数最少且编号最大者。 $n ≤ 100$，可对每个起点做最短路。建邻接矩阵后，从编号大到小跑 Dijkstra，统计 $dist[j] ≤ distanceThreshold$ 的个数，遇到更小计数就更新答案，从而在并列时保留较大编号。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为城市个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1334.Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[][] g;
            private int[] dist;
            private boolean[] vis;
            private final int inf = 1 << 30;
            private int distanceThreshold;

            public int findTheCity(int n, int[][] edges, int distanceThreshold) {
                this.n = n;
                this.distanceThreshold = distanceThreshold;
                g = new int[n][n];
                dist = new int[n];
                vis = new boolean[n];
                for (var e : g) {
                    Arrays.fill(e, inf);
                }
                for (var e : edges) {
                    // 1. 样例 1 中，观察本行执行后 f 的变化（节选）  0 → 1 → 1 → 2。
                    int f = e[0], t = e[1], w = e[2];
                    g[f][t] = w;
                    g[t][f] = w;
                }
                int ans = n, cnt = inf;
                for (int i = n - 1; i >= 0; --i) {
                    int t = dijkstra(i);
                    if (t < cnt) {
                        cnt = t;
                        ans = i;
                    }
                }
                return ans;
            }

            private int dijkstra(int u) {
                Arrays.fill(dist, inf);
                Arrays.fill(vis, false);
                dist[u] = 0;
                for (int i = 0; i < n; ++i) {
                    int k = -1;
                    for (int j = 0; j < n; ++j) {
                        if (!vis[j] && (k == -1 || dist[k] > dist[j])) {
                            k = j;
                        }
                    }
                    // 2. 记录已访问的位置 k。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[k] = true;
                    for (int j = 0; j < n; ++j) {
                        dist[j] = Math.min(dist[j], dist[k] + g[k][j]);
                    }
                }
                int cnt = 0;
                for (int d : dist) {
                    if (d <= distanceThreshold) {
                        ++cnt;
                    }
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 2 · Floyd 算法
     * 逐源 Dijkstra 要跑 $n$ 遍。Floyd 一次求出全源最短路，之后对每行统计不超过阈值的个数即可，实现更直，渐近仍为 $O(n^3)$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为城市个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1334.Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findTheCity(int n, int[][] edges, int distanceThreshold) {
                final int inf = 1 << 29;
                int[][] g = new int[n][n];
                for (var e : g) {
                    Arrays.fill(e, inf);
                }
                for (var e : edges) {
                    // 1. 样例 1 中，观察本行执行后 f 的变化（节选）  0 → 1 → 1 → 2。
                    int f = e[0], t = e[1], w = e[2];
                    g[f][t] = w;
                    g[t][f] = w;
                }
                for (int k = 0; k < n; ++k) {
                    g[k][k] = 0;
                    for (int i = 0; i < n; ++i) {
                        for (int j = 0; j < n; ++j) {
                            g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                        }
                    }
                }
                int ans = n, cnt = inf;
                for (int i = n - 1; i >= 0; --i) {
                    int t = 0;
                    for (int d : g[i]) {
                        // 2. 边界自测  令 d 恰好等于 distanceThreshold，仍会进入这一分支。若改变比较符号，最小反例是什么？
                        if (d <= distanceThreshold) {
                            ++t;
                        }
                    }
                    if (t < cnt) {
                        cnt = t;
                        ans = i;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1334.%20Find%20the%20City%20With%20the%20Smallest%20Number%20of%20Neighbors%20at%20a%20Threshold%20Distance
     */
    public static class Method3 {
        public static class Solution {
          public int findTheCity(int n, int[][] edges, int distanceThreshold) {
            int ans = -1;
            int minCitiesCount = n;
            int[][] dist = floydWarshall(n, edges, distanceThreshold);

            for (int i = 0; i < n; ++i) {
              int citiesCount = 0;
              for (int j = 0; j < n; ++j)
                if (dist[i][j] <= distanceThreshold)
                  ++citiesCount;
              // 边界自测  令 citiesCount 恰好等于 minCitiesCount，仍会进入这一分支。若改变比较符号，最小反例是什么？
              if (citiesCount <= minCitiesCount) {
                ans = i;
                minCitiesCount = citiesCount;
              }
            }

            return ans;
          }

          private int[][] floydWarshall(int n, int[][] edges, int distanceThreshold) {
            int[][] dist = new int[n][n];
            Arrays.stream(dist).forEach(A -> Arrays.fill(A, distanceThreshold + 1));

            for (int i = 0; i < n; ++i)
              dist[i][i] = 0;

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              final int w = edge[2];
              dist[u][v] = w;
              dist[v][u] = w;
            }

            for (int k = 0; k < n; ++k)
              for (int i = 0; i < n; ++i)
                for (int j = 0; j < n; ++j)
                  dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

            return dist;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1334, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1334,\"name\":\"findTheCity\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[0,1,3],[1,2,1],[1,3,4],[2,3,1]],4],\"expected\":3},{\"inputs\":[5,[[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]],2],\"expected\":0}]}";
}
