package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.PriorityQueue;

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
 * LeetCode 2497 · 图中最大星和 / Maximum Star Sum of a Graph · Medium
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1242
 * https://leetcode.cn/problems/maximum-star-sum-of-a-graph/
 * 排序 + 模拟、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2497.Maximum%20Star%20Sum%20of%20a%20Graph/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
 */
public class LT2497MaximumStarSumOfAGraph {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        return new Method1.Solution().maxStarSum(vals, edges, k);
    }

    public int maxStarSumV2(int[] vals, int[][] edges, int k) {
        return new Method2.Solution().maxStarSum(vals, edges, k);
    }

    /**
     * 解法 1 · 排序 + 模拟
     * 星图是中心加至多 $k$ 条边。负权邻居不必选。 $n ≤ 10^5$，把正权邻居按降序排序，每个中心取前 $k$ 个之和加自身，再在所有中心上取最大。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2497.Maximum%20Star%20Sum%20of%20a%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxStarSum(int[] vals, int[][] edges, int k) {
                int n = vals.length;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, key -> new ArrayList<>());
                for (var e : edges) {
                    int a = e[0], b = e[1];
                    if (vals[b] > 0) {
                        g[a].add(vals[b]);
                    }
                    if (vals[a] > 0) {
                        g[b].add(vals[a]);
                    }
                }
                for (var e : g) {
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    Collections.sort(e, (a, b) -> b - a);
                }
                int ans = Integer.MIN_VALUE;
                for (int i = 0; i < n; ++i) {
                    int v = vals[i];
                    for (int j = 0; j < Math.min(g[i].size(), k); ++j) {
                        v += g[i].get(j);
                    }
                    ans = Math.max(ans, v);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O(／E／ + n· (alog a + k)), 其中 a is # of all the adjacent nodes of each node，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
     */
    public static class Method2 {
        public static class Solution {
          public int maxStarSum(int[] vals, int[][] edges, int k) {
            final int n = vals.length;
            int ans = Integer.MIN_VALUE;
            List<Pair<Integer, Integer>>[] graph = new List[n];
            Arrays.setAll(graph, i -> new ArrayList<>());

            for (int[] edge : edges) {
              final int u = edge[0];
              final int v = edge[1];
              graph[u].add(new Pair<>(v, vals[v]));
              graph[v].add(new Pair<>(u, vals[u]));
            }

            for (int i = 0; i < n; ++i) {
              Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
              for (Pair<Integer, Integer> pair : graph[i]) {
                final int val = pair.getValue();
                if (val > 0)
                  maxHeap.offer(val);
              }
              int starSum = vals[i];
              for (int j = 0; j < k && !maxHeap.isEmpty(); ++j)
                starSum += maxHeap.poll();
              ans = Math.max(ans, starSum);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 代码使用优先队列、显式栈、递归调用。与首解相比，省去排序。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2497_maximum_star_sum_of_a_graph/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private PriorityQueue<Integer>[] graphNodeIdToNodeValues;

            public int maxStarSum(int[] nodeValues, int[][] edges, int maxNumberOfEdges) {
                final int totalNodes = nodeValues.length;
                graphNodeIdToNodeValues = new PriorityQueue[totalNodes];
                for (int i = 0; i < totalNodes; ++i) {
                    graphNodeIdToNodeValues[i] = new PriorityQueue<>();
                }
                for (int[] edge : edges) {
                    addEdgeEndingWithValueOfNode(nodeValues, edge[0], edge[1], maxNumberOfEdges);
                    addEdgeEndingWithValueOfNode(nodeValues, edge[1], edge[0], maxNumberOfEdges);
                }
                return calculateMaxStarSum(nodeValues, totalNodes);
            }

            private void addEdgeEndingWithValueOfNode(
                    int[] nodeValues, int fromNode, int toNode, int maxNumberOfEdges) {
                if (nodeValues[toNode] > 0 && graphNodeIdToNodeValues[fromNode].size() < maxNumberOfEdges) {
                    graphNodeIdToNodeValues[fromNode].add(nodeValues[toNode]);
                } else if (!graphNodeIdToNodeValues[fromNode].isEmpty()
                        && graphNodeIdToNodeValues[fromNode].peek() < nodeValues[toNode]) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    graphNodeIdToNodeValues[fromNode].poll();
                    graphNodeIdToNodeValues[fromNode].add(nodeValues[toNode]);
                }
            }

            private int calculateMaxStarSum(int[] nodeValues, int totalNodes) {
                int maxStarSum = Integer.MIN_VALUE;
                for (int i = 0; i < totalNodes; ++i) {
                    int sum = nodeValues[i];
                    for (int value : graphNodeIdToNodeValues[i]) {
                        sum += value;
                    }
                    maxStarSum = Math.max(maxStarSum, sum);
                }
                return maxStarSum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2497, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2497,\"name\":\"maxStarSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,10,-10,-20],[[0,1],[1,2],[1,3],[3,4],[3,5],[3,6]],2],\"expected\":16},{\"inputs\":[[-5],[],0],\"expected\":-5}]}";
}
