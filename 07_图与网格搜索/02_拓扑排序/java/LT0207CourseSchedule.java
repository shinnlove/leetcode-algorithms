package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 207 · 课程表 / Course Schedule · Medium
 * 配套笔记  ../LT_0207_图与网格搜索_课程表.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[[1,0]]] → true
 * 自测  先修关系 [a,b] 表示先读 b 再读 a。没有依赖的课程也要计入总数。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #11
 * https://leetcode.cn/problems/course-schedule/
 * 拓扑排序、Cycle Detection (DFS)、Kosaraju 强连通分量判环
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0207.Course%20Schedule/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule.md
 * 本版依据题面独立实现
 */
public class LT0207CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        return new Method1.Solution().canFinish(numCourses, prerequisites);
    }

    public boolean canFinishV2(int numCourses, int[][] prerequisites) {
        return new Method2.Solution().canFinish(numCourses, prerequisites);
    }

    public boolean canFinishV3(int n,int[][] edges) {
        return new Method3.Solution().canFinish(n, edges);
    }

    /**
     * 解法 1 · 拓扑排序
     * 先修关系构成有向图，能修完所有课当且仅当图中无环。枚举排列检查约束在课程数较大时不可行。 拓扑排序不断取出入度为 $0$ 的课并减少其后继入度；若全部结点都能入队则无环，否则存在环。 对于本题，我们可以将课程看作图中的节点，先修课程看作图中的边，那么我们可以将本题转化为判断有向图中是否存在环。 具体地，我们可以使用拓扑排序的思想，对于每个入度为 $0$ 的节点，我们将其出度的节点的入度减 $1$，直到所有节点都被遍历到。 如果所有节点都被遍历到，说明图中不存在环，那么我们就可以完成所有课程的学习；否则，我们就无法完成所有课程的学习。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为课程数和先修课程数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0207.Course%20Schedule/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canFinish(int numCourses, int[][] prerequisites) {
                // 先修关系构成有向图，能修完所有课当且仅当图中无环。枚举排列检查约束在课程数较大时不可行。 拓扑排序不断取出入度为 0 的课并减少其后继入度；若全部结点都能入队则无环，否则存在环。
                List<Integer>[] g = new List[numCourses];
                Arrays.setAll(g, k -> new ArrayList<>());
                int[] indeg = new int[numCourses];
                for (int[] p : prerequisites) {
                    int a = p[0], b = p[1];
                    // 1. b 是先修课，完成它之后才能减少 a 尚需满足的条件数。
                    g[b].add(a);
                    ++indeg[a];
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < numCourses; ++i) {
                    // 2. 此时所有前置条件已满足，可以加入待修课程。
                    if (indeg[i] == 0) {
                        q.offer(i);
                    }
                }
                while (!q.isEmpty()) {
                    int i = q.poll();
                    --numCourses;
                    for (int j : g[i]) {
                        if (--indeg[j] == 0) {
                            q.offer(j);
                        }
                    }
                }
                // 3. 尚有未完成的课程说明依赖环使它们无法全部解锁。
                return numCourses == 0;
            }
        }
    }

    /**
     * 解法 2 · 三色 DFS 判环
     * 以 dfs(c) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Each course is a node, and each prerequisite is a directed edge. You can finish all courses only if there is no cycle in this directed graph. A cycle means: - Course A needs B - B needs C - C needs A So you’re stuck forever. We use DFS with cycle detection: - While doing DFS, keep track of courses in the current recursion path. - If we visit a course already in the current path → cycle found. - If a course has no prerequisi…
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule.md
     */
    public static class Method2 {
        public static class Solution {
            // Map each course to its prerequisites
            private Map<Integer, List<Integer>> preMap = new HashMap<>();
            // Store all courses along the current DFS path
            private Set<Integer> visiting = new HashSet<>();

            public boolean canFinish(int numCourses, int[][] prerequisites) {
                for (int i = 0; i < numCourses; i++) {
                    // 样例 1 中，观察本行执行后 preMap 的变化（节选）  {0:[]} → {0:[],1:[]}。
                    preMap.put(i, new ArrayList<>());
                }
                for (int[] prereq : prerequisites) {
                    preMap.get(prereq[0]).add(prereq[1]);
                }

                for (int c = 0; c < numCourses; c++) {
                    if (!dfs(c)) {
                        return false;
                    }
                }
                return true;
            }

            private boolean dfs(int crs) {
                if (visiting.contains(crs)) {
                    // Cycle detected
                    return false;
                }
                if (preMap.get(crs).isEmpty()) {
                    return true;
                }

                visiting.add(crs);
                for (int pre : preMap.get(crs)) {
                    if (!dfs(pre)) {
                        return false;
                    }
                }
                visiting.remove(crs);
                preMap.put(crs, new ArrayList<>());
                return true;
            }
        }
    }

    /**
     * 解法 3 · Kosaraju 强连通分量判环
     * 先按完成时刻保存节点，再沿反图按完成时刻降序收集强连通分量。含至少两个节点的分量或自环都会让课程无法完成。两趟都使用显式栈。
     * 时间 O(V+E)，辅助 O(V+E)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public boolean canFinish(int n,int[][] edges){
                List<List<Integer>> g=new ArrayList<>(),rev=new ArrayList<>();
                for(int i=0;i<n;i++){g.add(new ArrayList<>());rev.add(new ArrayList<>());}
                for(int[] e:edges){int u=e[1],v=e[0];if(u==v)return false;g.get(u).add(v);rev.get(v).add(u);}
                boolean[] seen=new boolean[n];List<Integer> order=new ArrayList<>();Deque<Integer> work=new ArrayDeque<>();
                for(int root=0;root<n;root++){if(seen[root])continue;work.push(root);
                    while(!work.isEmpty()){int u=work.pop();if(u<0){order.add(~u);continue;}
                        if(seen[u])continue;seen[u]=true;work.push(~u);
                        for(int v:g.get(u))if(!seen[v])work.push(v);}}
                Arrays.fill(seen,false);
                // 记录已访问的位置 u])continue;seen[u。若其他路径也能到达这里，需要判断标记的有效期。
                for(int i=n-1;i>=0;i--){int u=order.get(i);if(seen[u])continue;seen[u]=true;
                    for(int v:rev.get(u))if(!seen[v])return false;}
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(207, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":207,\"name\":\"canFinish\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[[1,0]]],\"expected\":true},{\"inputs\":[2,[[1,0],[0,1]]],\"expected\":false},{\"inputs\":[4,[[1,0],[3,2],[2,3]]],\"expected\":false},{\"inputs\":[5,[[1,0],[2,0],[3,1],[3,2],[4,3]]],\"expected\":true}]}";
}
