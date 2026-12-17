package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.List;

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
 * LeetCode 2976 · 转换字符串的最小成本 I / Minimum Cost to Convert String I · Medium
 * 配套笔记  ../LT_2976_图与网格搜索_转换字符串的最小成本_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd","acbe",["a","b","c","c","e","d"],["b","c","b","e","b","e"],[2,5,5,1,2,20]] → 28
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1696
 * https://leetcode.cn/problems/minimum-cost-to-convert-string-i/
 * Floyd 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2976.Minimum%20Cost%20to%20Convert%20String%20I/README.md
 */
public class LT2976MinimumCostToConvertStringI {
    public long minimumCost(String source, String target, char[] original, char[] changed, int[] cost) {
        return new Method1.Solution().minimumCost(source, target, original, changed, cost);
    }

    /**
     * 解法 1 · Floyd 算法
     * 每次把一个字母改成另一个，有代价，求 $source$ 到 $target$ 的最小总价。字母仅 $26$ 个，改写可串联，故需任意字母对的最短路。Floyd 在 $26^3$ 内求出 $g[x][y]$。 逐位累加；若某对不可达则整体无解。重边取最小代价。串长 $10^5$，预处理与扫描分离。
     * 时间复杂度 O(m + n + ／\Sigma／^3)，空间复杂度 O(／\Sigma／^2)。其中 m 和 n 分别是数组 original 和 source 的长度；而 ／\Sigma／ 是字母表的大小，即 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2976.Minimum%20Cost%20to%20Convert%20String%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minimumCost(
                String source, String target, char[] original, char[] changed, int[] cost) {
                final int inf = 1 << 29;
                int[][] g = new int[26][26];
                for (int i = 0; i < 26; ++i) {
                    Arrays.fill(g[i], inf);
                    g[i][i] = 0;
                }
                for (int i = 0; i < original.length; ++i) {
                    int x = original[i] - 'a';
                    int y = changed[i] - 'a';
                    // 1. 样例 1 中，观察本行执行后 z 的变化（节选）  2 → 5 → 5 → 1。
                    int z = cost[i];
                    g[x][y] = Math.min(g[x][y], z);
                }
                for (int k = 0; k < 26; ++k) {
                    for (int i = 0; i < 26; ++i) {
                        for (int j = 0; j < 26; ++j) {
                            g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                        }
                    }
                }
                long ans = 0;
                int n = source.length();
                for (int i = 0; i < n; ++i) {
                    int x = source.charAt(i) - 'a';
                    int y = target.charAt(i) - 'a';
                    if (x != y) {
                        if (g[x][y] >= inf) {
                            return -1;
                        }
                        // 2. 本轮对 ans 的贡献是 g[x][y]。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += g[x][y];
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(／original／ + 26^3 + ／source／)，空间 O(26^2 + ／source／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2976.%20Minimum%20Cost%20to%20Convert%20String%20I
     */
    public static class Method2 {
        public static class Solution {
          public long minimumCost(String source, String target, char[] original, char[] changed,
                                  int[] cost) {
            long ans = 0;
            // dist[u][v] := the minimum distance to change ('a' + u) to ('a' + v)
            long[][] dist = new long[26][26];
            Arrays.stream(dist).forEach(A -> Arrays.fill(A, Long.MAX_VALUE));

            for (int i = 0; i < cost.length; ++i) {
              final int u = original[i] - 'a';
              final int v = changed[i] - 'a';
              dist[u][v] = Math.min(dist[u][v], cost[i]);
            }

            for (int k = 0; k < 26; ++k)
              for (int i = 0; i < 26; ++i)
                if (dist[i][k] < Long.MAX_VALUE)
                  for (int j = 0; j < 26; ++j)
                    if (dist[k][j] < Long.MAX_VALUE)
                      dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

            for (int i = 0; i < source.length(); ++i) {
              if (source.charAt(i) == target.charAt(i))
                continue;
              final int u = source.charAt(i) - 'a';
              final int v = target.charAt(i) - 'a';
              if (dist[u][v] == Long.MAX_VALUE)
                return -1;
              // 本轮对 ans 的贡献是 dist[u][v]。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += dist[u][v];
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 哈希表、队列
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2976.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * My completely original solution to use Dijkstra's algorithm.
         * Dijkstra's algorithm is the way to go for finding
         * the shortest path in a weighted (non-negative) graph.
         */
        public long minimumCost(
                String source, String target, char[] original, char[] changed, int[] cost) {
            int alphabetSize = 26;
            List<int[]>[] graph = new ArrayList[alphabetSize];
            for (int i = 0; i < alphabetSize; i++) {
                graph[i] = new ArrayList<>();
            }
            for (int i = 0; i < original.length; i++) {
                graph[original[i] - 'a'].add(new int[] {changed[i] - 'a', cost[i]});
            }
            long minCost = 0L;
            Map<String, Long> cache = new HashMap<>();
            for (int i = 0; i < source.length(); i++) {
                long thisCost =
                        dijkstra(source.charAt(i) - 'a', target.charAt(i) - 'a', graph, cache);
                if (thisCost != -1) {
                    minCost += thisCost;
                } else {
                    return -1;
                }
            }
            return minCost;
        }

        private long dijkstra(
                int source, int target, List<int[]>[] graph, Map<String, Long> cache) {
            if (cache.containsKey(source + "->" + target)) {
                return cache.get(source + "->" + target);
            }
            int[] minCosts = new int[26];
            Arrays.fill(minCosts, Integer.MAX_VALUE);
            minCosts[source] = 0;
            Queue<int[]> q = new LinkedList<>();
            q.offer(new int[] {source, 0});
            while (!q.isEmpty()) {
                int[] curr = q.poll();
                // 1. 样例 1 中，观察本行执行后 currNode 的变化（节选）  0 → 1 → 2 → 4。
                int currNode = curr[0];
                int currCost = curr[1];
                // 2. 边界自测  令 currCost 恰好等于 minCosts[currNode]，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (currCost > minCosts[currNode]) {
                    continue;
                }
                for (int[] neighbor : graph[currNode]) {
                    int neighborNode = neighbor[0];
                    int neighborCost = neighbor[1];
                    if (currCost + neighborCost < minCosts[neighborNode]) {
                        minCosts[neighborNode] = currCost + neighborCost;
                        q.offer(new int[] {neighborNode, minCosts[neighborNode]});
                    }
                }
            }
            if (minCosts[target] == Integer.MAX_VALUE) {
                minCosts[target] = -1;
            }
            cache.put(source + "->" + target, (long) minCosts[target]);
            return cache.getOrDefault(source + "->" + target, -1L);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2976, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2976,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",\"acbe\",[\"a\",\"b\",\"c\",\"c\",\"e\",\"d\"],[\"b\",\"c\",\"b\",\"e\",\"b\",\"e\"],[2,5,5,1,2,20]],\"expected\":28},{\"inputs\":[\"aaaa\",\"bbbb\",[\"a\",\"c\"],[\"c\",\"b\"],[1,2]],\"expected\":12},{\"inputs\":[\"abcd\",\"abce\",[\"a\"],[\"e\"],[10000]],\"expected\":-1}]}";
}
