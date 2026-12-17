package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 2097 · 合法重新排列数对 / Valid Arrangement of Pairs · Hard
 * 配套笔记  ../LT_2097_图与网格搜索_合法重新排列数对.md
 * 手算样例 1（参数列表 → 参考结果）  [[[5,1],[4,5],[11,9],[9,4]]] → [[11,9],[9,4],[4,5],[5,1]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1830
 * https://leetcode.cn/problems/valid-arrangement-of-pairs/
 * 欧拉路径、哈希计数、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2097.Valid%20Arrangement%20of%20Pairs/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2097.%20Valid%20Arrangement%20of%20Pairs
 */
public class LT2097ValidArrangementOfPairs {
    public int[][] validArrangement(int[][] pairs) {
        return new Method1.Solution().validArrangement(pairs);
    }

    public int[][] validArrangementV2(int[][] pairs) {
        return new Method2.Solution().validArrangement(pairs);
    }

    /**
     * 解法 1 · 欧拉路径
     * $m$ 达到 $10^5$，把数对全排列再检查首尾相接无法通过。 合法排列要求每条有向边恰好用一次，开销在寻找这条顺序。 每个数对 $[u,v]$ 是从 $u$ 到 $v$ 的边，题目保证存在欧拉路径。出度比入度多 $1$ 的点是唯一起点。若所有点出入度相等，从任意有出边的点出发都可以，代码取 $pairs[0][0]$。 因此用邻接表保存尚未使用的出边。Hierholzer 先弹出一条边并递归走完，返回后再把这条边记入答案，最后整体反转。后序记录是因为死胡同必须先写入，回到分叉点再走剩下的边。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是 pairs 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2097.Valid%20Arrangement%20of%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            Map<Integer, List<Integer>> g = new HashMap<>();
            List<int[]> ans = new ArrayList<>();

            public int[][] validArrangement(int[][] pairs) {
                Map<Integer, Integer> indeg = new HashMap<>();
                for (int[] p : pairs) {
                    g.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
                    // 1. indeg 用 p[1] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    indeg.merge(p[1], 1, Integer::sum);
                }

                int start = pairs[0][0];
                for (int u : g.keySet()) {
                    // 2. 查 indeg 时，键 u 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if (g.get(u).size() == indeg.getOrDefault(u, 0) + 1) {
                        start = u;
                        break;
                    }
                }

                dfs(start);
                Collections.reverse(ans);
                return ans.toArray(new int[ans.size()][]);
            }

            private void dfs(int u) {
                List<Integer> vs = g.get(u);
                while (vs != null && !vs.isEmpty()) {
                    int v = vs.remove(vs.size() - 1);
                    dfs(v);
                    ans.add(new int[] {u, v});
                }
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、栈
     * 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2097.%20Valid%20Arrangement%20of%20Pairs
     */
    public static class Method2 {
        public static class Solution {
          public int[][] validArrangement(int[][] pairs) {
            List<int[]> ans = new ArrayList<>();
            Map<Integer, Deque<Integer>> graph = new HashMap<>();
            Map<Integer, Integer> outDegree = new HashMap<>();
            Map<Integer, Integer> inDegrees = new HashMap<>();

            for (int[] pair : pairs) {
              final int start = pair[0];
              final int end = pair[1];
              graph.putIfAbsent(start, new ArrayDeque<>());
              graph.get(start).push(end);
              // 1. outDegree 用 start 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              outDegree.merge(start, 1, Integer::sum);
              inDegrees.merge(end, 1, Integer::sum);
            }

            final int startNode = getStartNode(graph, outDegree, inDegrees, pairs);
            euler(graph, startNode, ans);
            Collections.reverse(ans);
            return ans.stream().toArray(int[][] ::new);
          }

          private int getStartNode(Map<Integer, Deque<Integer>> graph, Map<Integer, Integer> outDegree,
                                   Map<Integer, Integer> inDegrees, int[][] pairs) {
            for (final int u : graph.keySet())
              // 2. 查 outDegree 时，键 u 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              if (outDegree.getOrDefault(u, 0) - inDegrees.getOrDefault(u, 0) == 1)
                return u;
            return pairs[0][0]; // Arbitrarily choose a node.
          }

          private void euler(Map<Integer, Deque<Integer>> graph, int u, List<int[]> ans) {
            Deque<Integer> stack = graph.get(u);
            while (stack != null && !stack.isEmpty()) {
              final int v = stack.pop();
              euler(graph, v, ans);
              ans.add(new int[] {u, v});
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2097, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2097,\"name\":\"validArrangement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[5,1],[4,5],[11,9],[9,4]]],\"expected\":[[11,9],[9,4],[4,5],[5,1]]},{\"inputs\":[[[1,3],[3,2],[2,1]]],\"expected\":[[1,3],[3,2],[2,1]]},{\"inputs\":[[[1,2],[1,3],[2,1]]],\"expected\":[[1,2],[2,1],[1,3]]}]}";
}
