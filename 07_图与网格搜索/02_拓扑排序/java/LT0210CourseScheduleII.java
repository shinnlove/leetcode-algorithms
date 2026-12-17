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
 * LeetCode 210 · 课程表 II / Course Schedule II · Medium
 * 配套笔记  ../LT_0210_图与网格搜索_课程表_II.md
 * 在无环判断基础上输出一种拓扑序。
 * 手算样例 1（参数列表 → 参考结果）  [2,[[1,0]]] → [0,1]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #81
 * https://leetcode.cn/problems/course-schedule-ii/
 * 拓扑排序、Cycle Detection (DFS)、Topological Sort (DFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0210.Course%20Schedule%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-ii.md
 */
public class LT0210CourseScheduleII {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        return new Method1.Solution().findOrder(numCourses, prerequisites);
    }

    public int[] findOrderV2(int numCourses, int[][] prerequisites) {
        return new Method2.Solution().findOrder(numCourses, prerequisites);
    }

    public int[] findOrderV3(int numCourses, int[][] prerequisites) {
        return new Method3.Solution().findOrder(numCourses, prerequisites);
    }

    /**
     * 解法 1 · 拓扑排序
     * 与“能否修完”相同，先修关系给出有向图，还需要一种合法顺序。拓扑排序的出队次序即为一种修课序列。 若入队课程数不足 $numCourses$，则存在环，返回空数组。 我们创建一个邻接表 $g$，用于存储每个节点的后继节点，同时还需要一个数组 $indeg$ 存储每个节点的入度。在构建邻接表的同时，我们也统计每个节点的入度。当入度为 $0$ 的节点代表没有任何前置课程，可以直接学习，我们将其加入队列 $q$ 中。 当队列 $q$ 不为空的时候，我们取出队首的节点 $i$： - 我们将 $i$ 放入答案中； - 接下来，我们将 $i$ 的所有后继节点的入度减少 $1$。如果发现某个后继节点 $j$ 的入度变为 $0$，则将 $j$ 放入队列 $q$ 中。 在广度优先搜索的结束时，如果答案中包含了这 $n$ 个节点，那么我们就找到了一种拓扑排序，否则说明图中存在环，也就不存在拓扑排序了。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0210.Course%20Schedule%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findOrder(int numCourses, int[][] prerequisites) {
                // 与“能否修完”相同，先修关系给出有向图，还需要一种合法顺序。拓扑排序的出队次序即为一种修课序列。 若入队课程数不足 numCourses，则存在环，返回空数组。
                List<Integer>[] g = new List[numCourses];
                Arrays.setAll(g, k -> new ArrayList<>());
                int[] indeg = new int[numCourses];
                for (int[] p : prerequisites) {
                    int a = p[0], b = p[1];
                    g[b].add(a);
                    ++indeg[a];
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < numCourses; ++i) {
                    if (indeg[i] == 0) {
                        q.offer(i);
                    }
                }
                int[] ans = new int[numCourses];
                int cnt = 0;
                while (!q.isEmpty()) {
                    int i = q.poll();
                    ans[cnt++] = i;
                    for (int j : g[i]) {
                        // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        if (--indeg[j] == 0) {
                            q.offer(j);
                        }
                    }
                }
                return cnt == numCourses ? ans : new int[0];
            }
        }
    }

    /**
     * 解法 2 · 三色 DFS 判环
     * Each course is a node, and each prerequisite is a directed edge. We want an order of courses such that all prerequisites of a course are taken before it. Using DFS, we: - Detect cycles (which make it impossible to finish all courses) - Add a course to the result after all its prerequisites are processed (this naturally gives a valid topological order)
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findOrder(int numCourses, int[][] prerequisites) {
                Map<Integer, List<Integer>> prereq = new HashMap<>();
                for (int[] pair : prerequisites) {
                    prereq.computeIfAbsent(pair[0],
                        k -> new ArrayList<>()).add(pair[1]);
                }

                List<Integer> output = new ArrayList<>();
                Set<Integer> visit = new HashSet<>();
                Set<Integer> cycle = new HashSet<>();

                for (int course = 0; course < numCourses; course++) {
                    if (!dfs(course, prereq, visit, cycle, output)) {
                        return new int[0];
                    }
                }

                int[] result = new int[numCourses];
                for (int i = 0; i < numCourses; i++) {
                    result[i] = output.get(i);
                }
                return result;
            }

            private boolean dfs(int course, Map<Integer, List<Integer>> prereq,
                                Set<Integer> visit, Set<Integer> cycle,
                                List<Integer> output) {

                if (cycle.contains(course)) {
                    return false;
                }
                if (visit.contains(course)) {
                    return true;
                }

                // 样例 1 中，观察本行执行后 cycle 的变化（节选）  [0] → [1]。
                cycle.add(course);
                for (int pre : prereq.getOrDefault(course, Collections.emptyList())) {
                    if (!dfs(pre, prereq, visit, cycle, output)) {
                        return false;
                    }
                }
                cycle.remove(course);
                visit.add(course);
                output.add(course);
                return true;
            }
        }
    }

    /**
     * 解法 3 · Topological Sort (DFS)
     * We want an order of courses such that every course appears after its prerequisites. This approach mixes Topological Sorting with DFS-style traversal. The idea is: - Start from courses that have no prerequisites (`indegree = 0`) - Once we take a course, we "remove" it by decreasing the `indegree` of courses that depend on it - When a dependent course's `indegree` becomes `0`, it is now safe to take, so we continue DFS from i…
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Integer> output = new ArrayList<>();
            private int[] indegree;
            private List<List<Integer>> adj;

            private void dfs(int node) {
                output.add(node);
                // 1. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                indegree[node]--;
                for (int nei : adj.get(node)) {
                    indegree[nei]--;
                    if (indegree[nei] == 0) {
                        dfs(nei);
                    }
                }
            }

            public int[] findOrder(int numCourses, int[][] prerequisites) {
                adj = new ArrayList<>();
                for (int i = 0; i < numCourses; i++) {
                    // 2. 样例 1 中，观察本行执行后 adj 的变化（节选）  [[]] → [[],[]]。
                    adj.add(new ArrayList<>());
                }
                indegree = new int[numCourses];
                for (int[] pre : prerequisites) {
                    indegree[pre[0]]++;
                    adj.get(pre[1]).add(pre[0]);
                }

                for (int i = 0; i < numCourses; i++) {
                    if (indegree[i] == 0) {
                        dfs(i);
                    }
                }

                if (output.size() != numCourses) return new int[0];
                int[] res = new int[output.size()];
                for (int i = 0; i < output.size(); i++) {
                    res[i] = output.get(i);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(210, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":210,\"name\":\"findOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[[1,0]]],\"expected\":[0,1]},{\"inputs\":[4,[[1,0],[2,0],[3,1],[3,2]]],\"expected\":[0,2,1,3]},{\"inputs\":[1,[]],\"expected\":[0]}]}";
}
