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
 * LeetCode 2050 · 并行课程 III / Parallel Courses III · Hard
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #886
 * https://leetcode.cn/problems/parallel-courses-iii/
 * 拓扑排序 + 动态规划、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2050.Parallel%20Courses%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md
 */
public class LT2050ParallelCoursesIII {
    public int minimumTime(int n, int[][] relations, int[] time) {
        return new Method1.Solution().minimumTime(n, relations, time);
    }

    public int minimumTimeV2(int n, int[][] relations, int[] time) {
        return new Method2.Solution().minimumTime(n, relations, time);
    }

    public int minimumTimeV3(int n, int[][] relations, int[] time) {
        return new Method3.Solution().minimumTime(n, relations, time);
    }

    /**
     * 解法 1 · 拓扑排序 + 动态规划
     * 课程带先修关系与学时，完成时间为最长依赖链上的学时和。 $n ≤ 5 × 10^4$，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时。 拓扑序下， $f[j] = max(f[j], f[i]+time[j])$，即所有先修都结束后再学 $j$。答案为所有 $f$ 的最大。 队列处理入度，保证每个点在先修齐全后更新一次。 我们首先根据给定的先修课程关系，构建出一个有向无环图，对该图进行拓扑排序，然后根据拓扑排序的结果，使用动态规划求出完成所有课程所需要的最少时间。
     * 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 是数组 relations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2050.Parallel%20Courses%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumTime(int n, int[][] relations, int[] time) {
                // 课程带先修关系与学时，完成时间为最长依赖链上的学时和。 n \le 5 \times 10^4，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时。 拓扑序下， f[j] = \max(f[j], f[i]+time[j])，即所有先修都结束后再学 j。答案为所有 f 的最大。 队列处理入度，保证每个点在先修齐全后更新一次。
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                int[] indeg = new int[n];
                for (int[] e : relations) {
                    int a = e[0] - 1, b = e[1] - 1;
                    g[a].add(b);
                    ++indeg[b];
                }
                Deque<Integer> q = new ArrayDeque<>();
                int[] f = new int[n];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int v = indeg[i], t = time[i];
                    if (v == 0) {
                        q.offer(i);
                        f[i] = t;
                        ans = Math.max(ans, t);
                    }
                }
                while (!q.isEmpty()) {
                    int i = q.pollFirst();
                    for (int j : g[i]) {
                        f[j] = Math.max(f[j], f[i] + time[j]);
                        ans = Math.max(ans, f[j]);
                        if (--indeg[j] == 0) {
                            q.offer(j);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * Each course has a duration, and we can take courses in parallel as long as prerequisites are satisfied. The minimum time to finish all courses equals the longest path in the dependency graph, where path length is the sum of course durations along that path. For each course, we need to find the maximum time required to complete it and all its dependent courses. Using DFS with memoization, we compute the total time starting f…
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md
     */
    public static class Method2 {
        public static class Solution {
            private Map<Integer, Integer> maxTime;
            private List<Integer>[] adj;
            private int[] time;

            public int minimumTime(int n, int[][] relations, int[] time) {
                this.time = time;
                this.maxTime = new HashMap<>();
                this.adj = new ArrayList[n + 1];

                for (int i = 1; i <= n; i++) {
                    adj[i] = new ArrayList<>();
                }
                for (int[] relation : relations) {
                    adj[relation[0]].add(relation[1]);
                }

                for (int i = 1; i <= n; i++) {
                    dfs(i);
                }

                return Collections.max(maxTime.values());
            }

            private int dfs(int src) {
                if (maxTime.containsKey(src)) {
                    return maxTime.get(src);
                }

                int res = time[src - 1];
                for (int nei : adj[src]) {
                    res = Math.max(res, time[src - 1] + dfs(nei));
                }
                maxTime.put(src, res);
                return res;
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * The recursive DFS can be converted to an iterative version using an explicit stack. This avoids potential stack overflow for deep recursion and gives more control over the traversal order. We use a two-phase approach: first push a node onto the stack, then when we pop it again after processing its children, we compute its final value. A "processed" flag distinguishes between these two phases.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumTime(int n, int[][] relations, int[] time) {
                List<Integer>[] adj = new ArrayList[n];
                for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
                for (int[] rel : relations) {
                    adj[rel[0] - 1].add(rel[1] - 1);
                }

                int[] maxTime = new int[n];
                Arrays.fill(maxTime, -1);
                boolean[] processed = new boolean[n];

                for (int i = 0; i < n; i++) {
                    if (maxTime[i] == -1) {
                        Stack<Integer> stack = new Stack<>();
                        stack.push(i);
                        while (!stack.isEmpty()) {
                            int node = stack.pop();
                            if (processed[node]) {
                                int best = 0;
                                for (int nei : adj[node]) {
                                    best = Math.max(best, maxTime[nei]);
                                }
                                maxTime[node] = time[node] + best;
                            } else {
                                processed[node] = true;
                                stack.push(node);
                                for (int nei : adj[node]) {
                                    if (maxTime[nei] == -1) {
                                        stack.push(nei);
                                    }
                                }
                            }
                        }
                    }
                }
                return Arrays.stream(maxTime).max().getAsInt();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2050, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2050,\"name\":\"minimumTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,3],[2,3]],[3,2,5]],\"expected\":8},{\"inputs\":[5,[[1,5],[2,5],[3,5],[3,4],[4,5]],[1,2,3,4,5]],\"expected\":12}]}";
}
