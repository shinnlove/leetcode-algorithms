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
 * LeetCode 1136 · 并行课程 / Parallel Courses · Medium
 * 配套笔记  ../LT_1136_图与网格搜索_并行课程.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[1,3],[2,3]]] → 2
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #684
 * https://leetcode.cn/problems/parallel-courses/
 * 拓扑排序、深度优先搜索: Check for Cycles + Find Longest Path、深度优先搜索: Combine
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1136.Parallel%20Courses/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses.md
 */
public class LT1136ParallelCourses {
    public int minimumSemesters(int n, int[][] relations) {
        return new Method1.Solution().minimumSemesters(n, relations);
    }

    public int minimumSemestersV2(int N, int[][] relations) {
        return new Method2.Solution().minimumSemesters(N, relations);
    }

    public int minimumSemestersV3(int N, int[][] relations) {
        return new Method3.Solution().minimumSemesters(N, relations);
    }

    /**
     * 解法 1 · 拓扑排序
     * 学期数是有向图中最长的先修链，且同一学期只能修当前入度为 $0$ 的课。按层做拓扑排序：每层同时修完队列中的课，层数即学期数。若结束后仍有课未修，则存在环，返回 $-1$。 我们可以先将课程之间的先修关系建立图 $g$，并统计每个课程的入度 $indeg$。 然后我们将入度为 $0$ 的课程入队，然后开始进行拓扑排序。每次从队列中取出一个课程，将其出队，并将其出度的课程的入度减 $1$，如果减 $1$ 后入度为 $0$，则将该课程入队。当队列为空时，如果还有课程没有修完，则说明无法修完所有课程，返回 $-1$。否则返回修完所有课程所需的学期数。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为课程数和先修关系数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1136.Parallel%20Courses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumSemesters(int n, int[][] relations) {
                // 学期数是有向图中最长的先修链，且同一学期只能修当前入度为 0 的课。按层做拓扑排序：每层同时修完队列中的课，层数即学期数。若结束后仍有课未修，则存在环，返回 -1。
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                int[] indeg = new int[n];
                for (int[] r : relations) {
                    // 1. 样例 1 中，观察本行执行后 prev 的变化（节选）  0 → 1。
                    int prev = r[0] - 1, nxt = r[1] - 1;
                    g[prev].add(nxt);
                    ++indeg[nxt];
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (indeg[i] == 0) {
                        q.offer(i);
                    }
                }
                int ans = 0;
                while (!q.isEmpty()) {
                    ++ans;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        int i = q.poll();
                        --n;
                        for (int j : g[i]) {
                            // 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                            if (--indeg[j] == 0) {
                                q.offer(j);
                            }
                        }
                    }
                }
                return n == 0 ? ans : -1;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索: Check for Cycles + Find Longest Path
     * The minimum number of semesters equals the length of the longest path in the prerequisite graph. This is because courses along the longest dependency chain must be taken sequentially, one per semester. This approach uses two DFS passes: first to detect cycles (making it impossible to finish), then to find the longest path from any starting node. We use memoization to avoid recomputing path lengths for nodes we have already …
     * 时间: O(N + E) 空间: O(N + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumSemesters(int N, int[][] relations) {
                List<List<Integer>> graph = new ArrayList<>(N + 1);
                for (int i = 0; i < N + 1; ++i) {
                    // 样例 1 中，观察本行执行后 graph 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    graph.add(new ArrayList<Integer>());
                }
                for (int[] relation : relations) {
                    graph.get(relation[0]).add(relation[1]);
                }
                // check if the graph contains a cycle
                int[] visited = new int[N + 1];
                for (int node = 1; node < N + 1; node++) {
                    // if has cycle, return -1
                    if (dfsCheckCycle(node, graph, visited) == -1) {
                        return -1;
                    }
                }

                // if no cycle, return the longest path
                int[] visitedLength = new int[N + 1];
                int maxLength = 1;
                for (int node = 1; node < N + 1; node++) {
                    int length = dfsMaxPath(node, graph, visitedLength);
                    maxLength = Math.max(length, maxLength);
                }
                return maxLength;
            }

            private int dfsCheckCycle(int node, List<List<Integer>> graph, int[] visited) {
                // return -1 if has a cycle
                // return 1 if does not have any cycle
                if (visited[node] != 0) {
                    return visited[node];
                } else {
                    // mark as visiting
                    visited[node] = -1;
                }
                for (int endNode : graph.get(node)) {
                    if (dfsCheckCycle(endNode, graph, visited) == -1) {
                        // we meet a cycle!
                        return -1;
                    }
                }
                // mark as visited
                visited[node] = 1;
                return 1;
            }

            private int dfsMaxPath(int node, List<List<Integer>> graph, int[] visitedLength) {
                // return the longest path (inclusive)
                if (visitedLength[node] != 0) {
                    return visitedLength[node];
                }
                int maxLength = 1;
                for (int endNode : graph.get(node)) {
                    int length = dfsMaxPath(endNode, graph, visitedLength);
                    maxLength = Math.max(length + 1, maxLength);
                }
                // store it
                visitedLength[node] = maxLength;
                return maxLength;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索: Combine
     * 以 dfs(node, graph, visited) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * We can combine cycle detection and longest path computation into a single DFS. The key insight is that a node in the "visiting" state during DFS indicates a cycle. We use -1 as a sentinel value to indicate both "currently visiting" and "cycle detected." When we finish processing a node, we store its longest path length. If we ever encounter -1 from a recursive call, we propagate that cycle indicator upward. This eliminates …
     * 时间: O(N + E) 空间: O(N + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumSemesters(int N, int[][] relations) {
                List<List<Integer>> graph = new ArrayList<>(N + 1);
                for (int i = 0; i < N + 1; ++i) {
                    // 样例 1 中，观察本行执行后 graph 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    graph.add(new ArrayList<Integer>());
                }
                for (int[] relation : relations) {
                    graph.get(relation[0]).add(relation[1]);
                }
                int[] visited = new int[N + 1];

                int maxLength = 1;
                for (int node = 1; node < N + 1; node++) {
                    int length = dfs(node, graph, visited);
                    // we meet a cycle!
                    if (length == -1) {
                        return -1;
                    }
                    maxLength = Math.max(length, maxLength);
                }
                return maxLength;
            }

            private int dfs(int node, List<List<Integer>> graph, int[] visited) {
                // return the longest path (inclusive)
                if (visited[node] != 0) {
                    return visited[node];
                } else {
                    // mark as visiting
                    visited[node] = -1;
                }
                int maxLength = 1;
                for (int endNode : graph.get(node)) {
                    int length = dfs(endNode, graph, visited);
                    // we meet a cycle!
                    if (length == -1) {
                        return -1;
                    }
                    maxLength = Math.max(length + 1, maxLength);
                }
                // mark as visited
                visited[node] = maxLength;
                return maxLength;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1136, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1136,\"name\":\"minimumSemesters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,3],[2,3]]],\"expected\":2},{\"inputs\":[3,[[1,2],[2,3],[3,1]]],\"expected\":-1}]}";
}
