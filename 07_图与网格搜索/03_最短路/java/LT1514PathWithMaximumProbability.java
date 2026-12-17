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
 * LeetCode 1514 · 概率最大的路径 / Path with Maximum Probability · Medium
 * 配套笔记  ../LT_1514_图与网格搜索_概率最大的路径.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2],[0,2]],[0.5,0.5,0.2],0,2] → 0.25
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1009
 * https://leetcode.cn/problems/path-with-maximum-probability/
 * 堆优化 Dijkstra 算法、Dijkstra's Algorithm - I、Bellman Ford Algorithm
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1514.Path%20with%20Maximum%20Probability/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-probability.md
 */
public class LT1514PathWithMaximumProbability {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        return new Method1.Solution().maxProbability(n, edges, succProb, start_node, end_node);
    }

    public double maxProbabilityV2(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        return new Method2.Solution().maxProbability(n, edges, succProb, start_node, end_node);
    }

    public double maxProbabilityV3(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        return new Method3.Solution().maxProbability(n, edges, succProb, start_node, end_node);
    }

    /**
     * 解法 1 · 堆优化 Dijkstra 算法
     * 在无向带权图上求从起点到终点的最大成功概率，边权为乘法意义下的成功率。 $n≤ 10^4$、 $m≤ 2× 10^4$，枚举全部简单路径不可行。 若把边权看成代价的相反数，问题与最短路同构：概率沿路径相乘，且均在 $(0,1]$ 内，越长通常越小，满足最优子结构。用最大堆按当前概率松弛邻接边，即 Dijkstra 的最大化版本；堆中以相反数模拟大根堆，首次确定终点时即为答案。 我们可以使用 Dijkstra 算法求解最短路径，这里我们稍微修改一下，求解最大概率路径。 我们可以使用一个优先队列（大根堆） $pq$ 来存储从起点到各个节点的概率以及节点编号。初始时我们将起点的概率设为 $1$，其余节点的概率设为 $0$，然后将起点加入到 $pq$ 中。 在每一次的迭代中，我们取出 $pq$ 中概率最大的节点 $a$，以及 $a$ 的概率 $w$。如果节点 $a$ 的概率已经大于 $w$，那么我们就可以跳过这个节点。
     * 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为边的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1514.Path%20with%20Maximum%20Probability/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double maxProbability(
                int n, int[][] edges, double[] succProb, int start_node, int end_node) {
                // 在无向带权图上求从起点到终点的最大成功概率，边权为乘法意义下的成功率。 n\le 10^4、 m\le 2\times 10^4，枚举全部简单路径不可行。 若把边权看成代价的相反数，问题与最短路同构：概率沿路径相乘，且均在 (0,1] 内，越长通常越小，满足最优子结构。用最大堆按当前概率松弛邻接边，即 Dijkstra 的最大化版本；堆中以相反数模拟大根堆，首次确定终点时即为答案。
                List<Pair<Integer, Double>>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < edges.length; ++i) {
                    int[] e = edges[i];
                    int a = e[0], b = e[1];
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  0.5 → 0.5 → 0.2。
                    double p = succProb[i];
                    g[a].add(new Pair<>(b, p));
                    g[b].add(new Pair<>(a, p));
                }
                double[] dist = new double[n];
                dist[start_node] = 1;
                PriorityQueue<Pair<Integer, Double>> pq
                    = new PriorityQueue<>(Comparator.comparingDouble(p -> - p.getValue()));
                pq.offer(new Pair<>(start_node, 1.0));
                while (!pq.isEmpty()) {
                    Pair<Integer,Double> p = pq.poll();
                    int a = p.getKey();
                    double w = p.getValue();
                    // 2. 边界自测  令 dist[a] 恰好等于 w，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (dist[a] > w) {
                        continue;
                    }
                    for (Pair<Integer,Double> e : g[a]) {
                        int b = e.getKey();
                        double pab = e.getValue();
                        double wab = w * pab;
                        if (wab > dist[b]) {
                            dist[b] = wab;
                            pq.offer(new Pair<>(b, wab));
                        }
                    }
                }
                return dist[end_node];
            }
        }

        public static class Pair<K,V> {
            private final K key; private final V value;
            public Pair(K key,V value) { this.key=key;this.value=value; }
            public K getKey() { return key; }
            public V getValue() { return value; }
            public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
            public int hashCode() { return Objects.hash(key,value); }
        }
    }

    /**
     * 解法 2 · Dijkstra's Algorithm - I
     * This problem asks for the path with maximum probability, which is similar to finding the shortest path but with multiplication instead of addition. Since probabilities are between 0 and 1, multiplying them gives smaller values, so we want to maximize the product. Dijkstra's algorithm works here because we can negate probabilities (or use a max-heap) to always process the most promising path first. Once we reach the destinat…
     * 时间: O((V + E) log V) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-probability.md
     */
    public static class Method2 {
        public static class Solution {
            public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
                List<Pair>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

                for (int i = 0; i < edges.length; i++) {
                    // 样例 1 中，观察本行执行后 src 的变化（节选）  0 → 1 → 0。
                    int src = edges[i][0], dst = edges[i][1];
                    adj[src].add(new Pair(dst, succProb[i]));
                    adj[dst].add(new Pair(src, succProb[i]));
                }

                double[] maxProb = new double[n];
                maxProb[start_node] = 1.0;
                PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Double.compare(b.prob, a.prob));
                pq.offer(new Pair(start_node, 1.0));

                while (!pq.isEmpty()) {
                    Pair top = pq.poll();
                    int node = top.node;
                    double curr_prob = top.prob;

                    if (node == end_node) return curr_prob;
                    if (curr_prob < maxProb[node]) continue;

                    for (Pair nei : adj[node]) {
                        double new_prob = curr_prob * nei.prob;
                        if (new_prob > maxProb[nei.node]) {
                            maxProb[nei.node] = new_prob;
                            pq.offer(new Pair(nei.node, new_prob));
                        }
                    }
                }

                return 0.0;
            }

            static class Pair {
                int node;
                double prob;

                Pair(int node, double prob) {
                    this.node = node;
                    this.prob = prob;
                }
            }
        }
    }

    /**
     * 解法 3 · Bellman Ford Algorithm
     * The Bellman-Ford algorithm can find the best path by relaxing all edges repeatedly. For this problem, we relax edges to maximize probability instead of minimizing distance. Since the graph is undirected, we check both directions for each edge. The algorithm runs for at most `n` iterations, but we can stop early if no updates occur in a round, meaning we have found the optimal solution.
     * 时间: O(V * E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-probability.md
     */
    public static class Method3 {
        public static class Solution {
            public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
                double[] maxProb = new double[n];
                maxProb[start_node] = 1.0;

                for (int i = 0; i < n; i++) {
                    boolean updated = false;
                    for (int j = 0; j < edges.length; j++) {
                        // 样例 1 中，观察本行执行后 src 的变化（节选）  0 → 1 → 0 → 0。
                        int src = edges[j][0], dst = edges[j][1];

                        if (maxProb[src] * succProb[j] > maxProb[dst]) {
                            maxProb[dst] = maxProb[src] * succProb[j];
                            updated = true;
                        }

                        if (maxProb[dst] * succProb[j] > maxProb[src]) {
                            maxProb[src] = maxProb[dst] * succProb[j];
                            updated = true;
                        }
                    }
                    if (!updated) break;
                }

                return maxProb[end_node];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1514, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1514,\"name\":\"maxProbability\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[0,1],[1,2],[0,2]],[0.5,0.5,0.2],0,2],\"expected\":0.25},{\"inputs\":[3,[[0,1],[1,2],[0,2]],[0.5,0.5,0.3],0,2],\"expected\":0.3},{\"inputs\":[3,[[0,1]],[0.5],0,2],\"expected\":0.0}]}";
}
