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
 * 配套笔记  ../LT_2497_图与网格搜索_图中最大星和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,10,-10,-20],[[0,1],[1,2],[1,3],[3,4],[3,5],[3,6]],2] → 16
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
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
                    Collections.sort(e, (a, b) -> b - a);
                }
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MIN_VALUE;
                for (int i = 0; i < n; ++i) {
                    int v = vals[i];
                    for (int j = 0; j < Math.min(g[i].size(), k); ++j) {
                        v += g[i].get(j);
                    }
                    // 2. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    ans = Math.max(ans, v);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 时间 O(／E／ + n· (alog a + k)), 其中 a is # of all the adjacent nodes of each node，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
     */
    public static class Method2 {
        public static class Solution {
          public int maxStarSum(int[] vals, int[][] edges, int k) {
            final int n = vals.length;
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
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
              // 2. 样例 1 中，观察本行执行后 starSum 的变化（节选）  1 → 2 → 3 → 4。
              int starSum = vals[i];
              for (int j = 0; j < k && !maxHeap.isEmpty(); ++j)
                starSum += maxHeap.poll();
              // 3. ans 是滚动维护的历史最大值。新候选 starSum 不能改进时保留原值。
              ans = Math.max(ans, starSum);
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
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
                    graphNodeIdToNodeValues[fromNode].poll();
                    graphNodeIdToNodeValues[fromNode].add(nodeValues[toNode]);
                }
            }

            private int calculateMaxStarSum(int[] nodeValues, int totalNodes) {
                // 1. 给 maxStarSum 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int maxStarSum = Integer.MIN_VALUE;
                for (int i = 0; i < totalNodes; ++i) {
                    // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 2 → 3 → 4。
                    int sum = nodeValues[i];
                    for (int value : graphNodeIdToNodeValues[i]) {
                        // 3. 本轮对 sum 的贡献是 value。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += value;
                    }
                    // 4. maxStarSum 是滚动维护的历史最大值。新候选 sum 不能改进时保留原值。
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
