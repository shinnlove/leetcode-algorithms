package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1203 · 项目管理 / Sort Items by Groups Respecting Dependencies · Hard
 * 配套笔记  ../LT_1203_图与网格搜索_项目管理.md
 * 手算样例 1（参数列表 → 参考结果）  [8,2,[-1,-1,1,0,0,1,0,-1],[[],[6],[5],[6],[3,6],[],[],[]]] → [6,3,4,1,5,2,0,7]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1247
 * https://leetcode.cn/problems/sort-items-by-groups-respecting-dependencies/
 * 拓扑排序、Topological Sort (DFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1203.Sort%20Items%20by%20Groups%20Respecting%20Dependencies/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-items-by-groups-respecting-dependencies.md
 */
public class LT1203SortItemsByGroupsRespectingDependencies {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        return new Method1.Solution().sortItems(n, m, group, beforeItems);
    }

    public int[] sortItemsV2(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        return new Method2.Solution().sortItems(n, m, group, beforeItems);
    }

    /**
     * 解法 1 · 拓扑排序
     * 仅对项目做一次拓扑排序会打散同一小组，无法保证组内项目相邻。 $n ≤ 3× 10^4$，需要线性级的构图与排序。 约束分两层：组与组之间有先后，组内项目之间另有先后。无组项目可各成一组，使每个项目都属于某个组。组间边来自跨组依赖，组内边来自同组依赖。 为此先对组图拓扑，再按组序对组内项目拓扑。任一层出现环则无解。两层图把「组必须成块」与「项目先后」拆开，各做一次 Kahn 算法即可。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是项目总数和小组总数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1203.Sort%20Items%20by%20Groups%20Respecting%20Dependencies/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
                int idx = m;
                List<Integer>[] groupItems = new List[n + m];
                int[] itemDegree = new int[n];
                int[] groupDegree = new int[n + m];
                List<Integer>[] itemGraph = new List[n];
                List<Integer>[] groupGraph = new List[n + m];
                Arrays.setAll(groupItems, k -> new ArrayList<>());
                Arrays.setAll(itemGraph, k -> new ArrayList<>());
                Arrays.setAll(groupGraph, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    if (group[i] == -1) {
                        group[i] = idx++;
                    }
                    groupItems[group[i]].add(i);
                }
                for (int i = 0; i < n; ++i) {
                    for (int j : beforeItems.get(i)) {
                        if (group[i] == group[j]) {
                            ++itemDegree[i];
                            itemGraph[j].add(i);
                        } else {
                            ++groupDegree[group[i]];
                            groupGraph[group[j]].add(group[i]);
                        }
                    }
                }
                List<Integer> items = new ArrayList<>();
                for (int i = 0; i < n + m; ++i) {
                    // 样例 1 中，观察本行执行后 items 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。
                    items.add(i);
                }
                var groupOrder = topoSort(groupDegree, groupGraph, items);
                if (groupOrder.isEmpty()) {
                    return new int[0];
                }
                List<Integer> ans = new ArrayList<>();
                for (int gi : groupOrder) {
                    items = groupItems[gi];
                    var itemOrder = topoSort(itemDegree, itemGraph, items);
                    if (itemOrder.size() != items.size()) {
                        return new int[0];
                    }
                    ans.addAll(itemOrder);
                }
                return ans.stream().mapToInt(Integer::intValue).toArray();
            }

            private List<Integer> topoSort(int[] degree, List<Integer>[] graph, List<Integer> items) {
                Deque<Integer> q = new ArrayDeque<>();
                for (int i : items) {
                    if (degree[i] == 0) {
                        q.offer(i);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                while (!q.isEmpty()) {
                    int i = q.poll();
                    ans.add(i);
                    for (int j : graph[i]) {
                        if (--degree[j] == 0) {
                            q.offer(j);
                        }
                    }
                }
                return ans.size() == items.size() ? ans : List.of();
            }
        }
    }

    /**
     * 解法 2 · Topological Sort (DFS)
     * This problem requires ordering items while respecting two types of constraints: dependencies between items and group membership. Items in the same group must appear consecutively. The key insight is to perform two separate topological sorts: one for items within their groups, and one for the groups themselves. If item A depends on item B from a different group, then B's group must come before A's group.
     * 时间: O(V + E) 空间: O(V + E)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-items-by-groups-respecting-dependencies.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
                for (int i = 0; i < n; i++) {
                    if (group[i] == -1) {
                        group[i] = m++;
                    }
                }

                List<Integer>[] itemAdj = new ArrayList[n];
                List<Integer>[] groupAdj = new ArrayList[m];
                for (int i = 0; i < n; i++) {
                    itemAdj[i] = new ArrayList<>();
                }
                for (int i = 0; i < m; i++) {
                    groupAdj[i] = new ArrayList<>();
                }

                for (int i = 0; i < n; i++) {
                    for (int parent : beforeItems.get(i)) {
                        itemAdj[parent].add(i);
                        if (group[i] != group[parent]) {
                            groupAdj[group[parent]].add(group[i]);
                        }
                    }
                }

                List<Integer> itm = topoSort(itemAdj, n);
                if (itm.isEmpty()) return new int[]{};
                List<Integer> grp = topoSort(groupAdj, m);
                if (grp.isEmpty()) return new int[]{};

                List<Integer>[] grouping = new ArrayList[m];
                for (int i = 0; i < m; i++) {
                    grouping[i] = new ArrayList<>();
                }
                for (int i : itm) {
                    grouping[group[i]].add(i);
                }

                List<Integer> res = new ArrayList<>();
                for (int g : grp) {
                    res.addAll(grouping[g]);
                }

                return res.stream().mapToInt(Integer::intValue).toArray();
            }

            private List<Integer> topoSort(List<Integer>[] adj, int N) {
                int[] visited = new int[N];
                List<Integer> topo = new ArrayList<>();

                for (int i = 0; i < N; i++) {
                    if (visited[i] == 0) {
                        if (dfs(i, adj, visited, topo)) {
                            return new ArrayList<>();
                        }
                    }
                }

                Collections.reverse(topo);
                return topo;
            }

            private boolean dfs(int node, List<Integer>[] adj, int[] visited, List<Integer> topo) {
                if (visited[node] == 1) return true;
                if (visited[node] == 2) return false;
                // 1. 记录已访问的位置 node。若其他路径也能到达这里，需要判断标记的有效期。
                visited[node] = 1;
                for (int neighbor : adj[node]) {
                    if (dfs(neighbor, adj, visited, topo)) {
                        return true;
                    }
                }
                // 2. 样例 1 中，观察本行执行后 topo 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,4]。
                topo.add(node);
                visited[node] = 2;
                return false;
            }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1201_1300/s1203_sort_items_by_groups_respecting_dependencies/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S1149")
        public static class Solution {

            private static int[] topoSort(int temp, ArrayList<ArrayList<Integer>> adj) {
                int[] indegree = new int[temp];
                for (ArrayList<Integer> edges : adj) {
                    for (Integer edge : edges) {
                        indegree[edge]++;
                    }
                }
                Stack<Integer> q = new Stack<>();
                for (int i = 0; i < temp; ++i) {
                    if (indegree[i] == 0) {
                        q.push(i);
                    }
                }
                if (q.isEmpty()) {
                    return new int[0];
                }
                ArrayList<Integer> topo = new ArrayList<>();
                while (!q.isEmpty()) {
                    int v = q.pop();
                    topo.add(v);
                    ArrayList<Integer> edges = adj.get(v);
                    for (int nbr : edges) {
                        // 1. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        indegree[nbr]--;
                        if (indegree[nbr] == 0) {
                            q.push(nbr);
                        }
                    }
                }
                if (topo.size() != temp) {
                    return new int[0];
                } else {
                    int[] ans = new int[topo.size()];
                    for (int i = 0; i < topo.size(); ++i) {
                        ans[i] = topo.get(i);
                    }
                    return ans;
                }
            }

            public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
                ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
                int nodes = n + 2 * m;
                for (int i = 0; i < nodes; ++i) {
                    // 2. 样例 1 中，观察本行执行后 graph 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    graph.add(new ArrayList<>());
                }
                for (int i = 0; i < n; ++i) {
                    List<Integer> before = beforeItems.get(i);
                    if (group[i] == -1 && before.isEmpty()) {
                        // continue
                    } else if (before.isEmpty()) {
                        int groupStart = n + group[i] * 2;
                        int ge = n + group[i] * 2 + 1;
                        graph.get(groupStart).add(i);
                        graph.get(i).add(ge);
                    } else if (group[i] == -1) {
                        for (int temp : before) {
                            if (group[temp] == -1) {
                                graph.get(temp).add(i);
                            } else {
                                int ge = n + group[temp] * 2 + 1;
                                graph.get(ge).add(i);
                            }
                        }
                    } else {
                        int groupStart = n + group[i] * 2;
                        int groupEnd = n + group[i] * 2 + 1;
                        graph.get(groupStart).add(i);
                        graph.get(i).add(groupEnd);
                        for (int temp : before) {
                            if (group[temp] == -1) {
                                graph.get(temp).add(groupStart);
                            } else {
                                if (group[temp] == group[i]) {
                                    graph.get(temp).add(i);
                                } else {
                                    groupEnd = n + group[temp] * 2 + 1;
                                    graph.get(groupEnd).add(groupStart);
                                }
                            }
                        }
                    }
                }
                int[] temp = topoSort(nodes, graph);
                if (temp.length == 0) {
                    return temp;
                }
                int[] ans = new int[n];
                int j = 0;
                for (int k : temp) {
                    if (k < n) {
                        ans[j++] = k;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1203, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1203,\"name\":\"sortItems\",\"systemdesign\":false,\"examples\":[{\"inputs\":[8,2,[-1,-1,1,0,0,1,0,-1],[[],[6],[5],[6],[3,6],[],[],[]]],\"expected\":[6,3,4,1,5,2,0,7]},{\"inputs\":[8,2,[-1,-1,1,0,0,1,0,-1],[[],[6],[5],[6],[3],[],[4],[]]],\"expected\":[]}]}";
}
