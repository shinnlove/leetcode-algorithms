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
 * LeetCode 1584 · 连接所有点的最小费用 / Min Cost to Connect All Points · Medium
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #365
 * https://leetcode.cn/problems/min-cost-to-connect-all-points/
 * 朴素 Prim 算法、Kruskal 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
 */
public class LT1584MinCostToConnectAllPoints {
    public int minCostConnectPoints(int[][] points) {
        return new Method1.Solution().minCostConnectPoints(points);
    }

    public int minCostConnectPointsV2(int[][] points) {
        return new Method2.Solution().minCostConnectPoints(points);
    }

    /**
     * 解法 1 · 朴素 Prim 算法
     * 用曼哈顿距离连接全部点，求最小生成树。点数 $n≤ 1000$，完全图有 $O(n^2)$ 条边，适合稠密图算法。 朴素 Prim：维护每个点到当前树的距离，每次选未访问的最近顶点加入，并用它更新其余点。 $n$ 轮、每轮扫 $n$ 个点，时间为 $O(n^2)$。 我们定义一个数组 $dist$，其中 $dist[i]$ 表示点 $i$ 到当前生成树的距离，初始时 $dist[0] = 0$，其余均为 $+\infty$，定义一个数组 $vis$，其中 $vis[i]$ 表示点 $i$ 是否在生成树中，初始时所有点均不在生成树中，定义一个二维数组 $g$，其中 $g[i][j]$ 表示点 $i$ 到点 $j$ 的距离，那么我们的目标是将所有点都加入到生成树中，且总费用最小。 我们每次从不在生成树中的点中选取一个距离最小的点 $i$，将点 $i$ 加入到生成树中，并将 $i$ 到其它点的距离更新到 $dist$ 数组中，直到所有点都在生成树中为止。
     * 该算法适用于稠密图，时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCostConnectPoints(int[][] points) {
                // 用曼哈顿距离连接全部点，求最小生成树。点数 n\le 1000，完全图有 O(n^2) 条边，适合稠密图算法。 朴素 Prim：维护每个点到当前树的距离，每次选未访问的最近顶点加入，并用它更新其余点。 n 轮、每轮扫 n 个点，时间为 O(n^2)。
                final int inf = 1 << 30;
                int n = points.length;
                int[][] g = new int[n][n];
                for (int i = 0; i < n; ++i) {
                    int x1 = points[i][0], y1 = points[i][1];
                    for (int j = i + 1; j < n; ++j) {
                        int x2 = points[j][0], y2 = points[j][1];
                        int t = Math.abs(x1 - x2) + Math.abs(y1 - y2);
                        g[i][j] = t;
                        g[j][i] = t;
                    }
                }
                int[] dist = new int[n];
                boolean[] vis = new boolean[n];
                Arrays.fill(dist, inf);
                dist[0] = 0;
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int j = -1;
                    for (int k = 0; k < n; ++k) {
                        if (!vis[k] && (j == -1 || dist[k] < dist[j])) {
                            j = k;
                        }
                    }
                    vis[j] = true;
                    ans += dist[j];
                    for (int k = 0; k < n; ++k) {
                        if (!vis[k]) {
                            dist[k] = Math.min(dist[k], g[j][k]);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Kruskal 算法
     * Prim 始终维护切边，实现依赖邻接矩阵。Kruskal 则把全部边按权排序，用并查集按序加边，连通时即停。边数为 $O(n^2)$，排序占主导，适合希望按边处理的写法。 我们先将所有边按照长度由小到大进行排序，循环遍历每条边，逐个加入到图中，当所有点达到一个连通状态时，退出循环，返回此时的总费用即可。
     * 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为边的数量，本题中 m = n^2。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] p;

            public int minCostConnectPoints(int[][] points) {
                // Prim 始终维护切边，实现依赖邻接矩阵。Kruskal 则把全部边按权排序，用并查集按序加边，连通时即停。边数为 O(n^2)，排序占主导，适合希望按边处理的写法。
                int n = points.length;
                List<int[]> g = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    int x1 = points[i][0], y1 = points[i][1];
                    for (int j = i + 1; j < n; ++j) {
                        int x2 = points[j][0], y2 = points[j][1];
                        g.add(new int[] {Math.abs(x1 - x2) + Math.abs(y1 - y2), i, j});
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                g.sort(Comparator.comparingInt(a -> a[0]));
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                int ans = 0;
                for (int[] e : g) {
                    int cost = e[0], i = e[1], j = e[2];
                    if (find(i) == find(j)) {
                        continue;
                    }
                    p[find(i)] = find(j);
                    ans += cost;
                    if (--n == 1) {
                        return ans;
                    }
                }
                return 0;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1584.%20Min%20Cost%20to%20Connect%20All%20Points
     */
    public static class Method3 {
        public static class Solution {
          public int minCostConnectPoints(int[][] points) {
            // dist[i] := the minimum distance to connect the points[i]
            int[] dist = new int[points.length];
            Arrays.fill(dist, Integer.MAX_VALUE);
            int ans = 0;

            for (int i = 0; i < points.length - 1; ++i) {
              for (int j = i + 1; j < points.length; ++j) {
                // Try to connect the points[i] with the points[j].
                dist[j] = Math.min(dist[j], Math.abs(points[i][0] - points[j][0]) +
                                                Math.abs(points[i][1] - points[j][1]));
                // Swap the points[j] (the point with the minimum distance) with the
                // points[i + 1].
                if (dist[j] < dist[i + 1]) {
                  final int[] tempPoint = points[j];
                  points[j] = points[i + 1];
                  points[i + 1] = tempPoint;
                  final int tempDist = dist[j];
                  dist[j] = dist[i + 1];
                  dist[i + 1] = tempDist;
                }
              }
              ans += dist[i + 1];
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1584, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1584,\"name\":\"minCostConnectPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0],[2,2],[3,10],[5,2],[7,0]]],\"expected\":20},{\"inputs\":[[[3,12],[-2,5],[-4,1]]],\"expected\":18}]}";
}
