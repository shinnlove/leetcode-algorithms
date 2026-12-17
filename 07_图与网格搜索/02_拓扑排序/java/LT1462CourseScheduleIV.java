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
 * LeetCode 1462 · 课程表 IV / Course Schedule IV · Medium
 * 配套笔记  ../LT_1462_图与网格搜索_课程表_IV.md
 * 查询间接依赖，需要传递可达关系。
 * 手算样例 1（参数列表 → 参考结果）  [2,[[1,0]],[[0,1],[1,0]]] → [false,true]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #464
 * https://leetcode.cn/problems/course-schedule-iv/
 * Floyd 算法、拓扑排序、深度优先搜索 (哈希集合)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1462.Course%20Schedule%20IV/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-iv.md
 */
public class LT1462CourseScheduleIV {
    public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
        return new Method1.Solution().checkIfPrerequisite(n, prerequisites, queries);
    }

    public List<Boolean> checkIfPrerequisiteV2(int n, int[][] prerequisites, int[][] queries) {
        return new Method2.Solution().checkIfPrerequisite(n, prerequisites, queries);
    }

    public List<Boolean> checkIfPrerequisiteV3(int numCourses, int[][] prerequisites, int[][] queries) {
        return new Method3.Solution().checkIfPrerequisite(numCourses, prerequisites, queries);
    }

    /**
     * 解法 1 · Floyd 算法
     * 查询多组「 $a$ 是否为 $b$ 的先修」，即有向图可达性。课程数通常不大，用布尔邻接矩阵跑 Floyd，枚举中转点闭包全部可达对，查询 $O(1)$。 我们创建一个二维数组 $f$，其中 $f[i][j]$ 表示节点 $i$ 到节点 $j$ 是否可达。 接下来，我们遍历先修课程数组 $prerequisites$，对于其中的每一项 $[a, b]$，我们将 $f[a][b]$ 设为 $true$。 然后，我们使用 Floyd 算法计算出所有节点对之间的可达性。 具体地，我们使用三重循环，首先枚举中间点 $k$，接下来枚举起点 $i$，最后枚举终点 $j$。对于每一次循环，如果节点 $i$ 到节点 $k$ 可达，且节点 $k$ 到节点 $j$ 可达，那么节点 $i$ 到节点 $j$ 也是可达的，我们将 $f[i][j]$ 设为 $true$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1462.Course%20Schedule%20IV/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
                // 查询多组「 a 是否为 b 的先修」，即有向图可达性。课程数通常不大，用布尔邻接矩阵跑 Floyd，枚举中转点闭包全部可达对，查询 O(1)。
                boolean[][] f = new boolean[n][n];
                for (int[] p : prerequisites) {
                    f[p[0]][p[1]] = true;
                }
                for (int k = 0; k < n; ++k) {
                    for (int i = 0; i < n; ++i) {
                        for (int j = 0; j < n; ++j) {
                            f[i][j] |= f[i][k] && f[k][j];
                        }
                    }
                }
                List<Boolean> ans = new ArrayList<>();
                for (int[] q : queries) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [false] → [false,true]。
                    ans.add(f[q[0]][q[1]]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 拓扑排序
     * 方法一是 $O(n^3)$ 的全源闭包。按拓扑序把祖先的可达集合并到后继，同样得到 $f[i][j]$，更贴合 DAG 的依赖方向，常数通常更好。 与方法一类似，我们创建一个二维数组 $f$，其中 $f[i][j]$ 表示节点 $i$ 到节点 $j$ 是否可达。另外，我们创建一个邻接表 $g$，其中 $g[i]$ 表示节点 $i$ 的所有后继节点；创建一个数组 $indeg$，其中 $indeg[i]$ 表示节点 $i$ 的入度。 接下来，我们遍历先修课程数组 $prerequisites$，对于其中的每一项 $[a, b]$，我们更新邻接表 $g$ 和入度数组 $indeg$。 然后，我们使用拓扑排序计算出所有节点对之间的可达性。 定义一个队列 $q$，初始时将所有入度为 $0$ 的节点加入队列中。随后不断进行以下操作：取出队首节点 $i$，然后遍历 $g[i]$ 中的所有节点 $j$，将 $f[i][j]$ 设为 $true$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1462.Course%20Schedule%20IV/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
                // 方法一是 O(n^3) 的全源闭包。按拓扑序把祖先的可达集合并到后继，同样得到 f[i][j]，更贴合 DAG 的依赖方向，常数通常更好。
                boolean[][] f = new boolean[n][n];
                List<Integer>[] g = new List[n];
                int[] indeg = new int[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] p : prerequisites) {
                    g[p[0]].add(p[1]);
                    ++indeg[p[1]];
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (indeg[i] == 0) {
                        q.offer(i);
                    }
                }
                while (!q.isEmpty()) {
                    int i = q.poll();
                    for (int j : g[i]) {
                        f[i][j] = true;
                        for (int h = 0; h < n; ++h) {
                            f[h][j] |= f[h][i];
                        }
                        // 1. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        if (--indeg[j] == 0) {
                            q.offer(j);
                        }
                    }
                }
                List<Boolean> ans = new ArrayList<>();
                for (int[] qry : queries) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [false] → [false,true]。
                    ans.add(f[qry[0]][qry[1]]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索 (哈希集合)
     * 以 dfs(crs) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Instead of running DFS for every query, we can precompute all prerequisites for each course. For each course, we use DFS to find all courses that are prerequisites (directly or indirectly) and store them in a set. Then answering any query becomes a simple set lookup.
     * 时间: O(V * (V + E) + m) 空间: O(V ^ 2 + E + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-iv.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Integer>[] adj;
            private Map<Integer, Set<Integer>> prereqMap;

            public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
                adj = new ArrayList[numCourses];
                prereqMap = new HashMap<>();
                for (int i = 0; i < numCourses; i++) adj[i] = new ArrayList<>();
                for (int[] pre : prerequisites) adj[pre[1]].add(pre[0]);

                for (int crs = 0; crs < numCourses; crs++) dfs(crs);

                List<Boolean> res = new ArrayList<>();
                for (int[] query : queries) {
                    res.add(prereqMap.get(query[1]).contains(query[0]));
                }
                return res;
            }

            private Set<Integer> dfs(int crs) {
                if (prereqMap.containsKey(crs)) return prereqMap.get(crs);
                Set<Integer> prereqs = new HashSet<>();
                for (int pre : adj[crs]) {
                    prereqs.addAll(dfs(pre));
                }
                // 样例 1 中，观察本行执行后 prereqs 的变化（节选）  [1] → [0,1]。
                prereqs.add(crs);
                prereqMap.put(crs, prereqs);
                return prereqs;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1462, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1462,\"name\":\"checkIfPrerequisite\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[[1,0]],[[0,1],[1,0]]],\"expected\":[false,true]},{\"inputs\":[2,[],[[1,0],[0,1]]],\"expected\":[false,false]},{\"inputs\":[3,[[1,2],[1,0],[2,0]],[[1,0],[1,2]]],\"expected\":[true,true]}]}";
}
