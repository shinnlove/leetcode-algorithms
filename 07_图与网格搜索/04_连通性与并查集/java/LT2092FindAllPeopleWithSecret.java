package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 2092 · 找出知晓秘密的所有专家 / Find All People With Secret · Hard
 * 配套笔记  ../LT_2092_图与网格搜索_找出知晓秘密的所有专家.md
 * 手算样例 1（参数列表 → 参考结果）  [6,[[1,2,5],[2,3,8],[1,5,10]],1] → [0,1,2,3,5]
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1836
 * https://leetcode.cn/problems/find-all-people-with-secret/
 * 模拟 + 图遍历、深度优先搜索、迭代 DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2092.Find%20All%20People%20With%20Secret/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-people-with-secret.md
 */
public class LT2092FindAllPeopleWithSecret {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        return new Method1.Solution().findAllPeople(n, meetings, firstPerson);
    }

    public List<Integer> findAllPeopleV2(int n, int[][] meetings, int firstPerson) {
        return new Method2.Solution().findAllPeople(n, meetings, firstPerson);
    }

    public List<Integer> findAllPeopleV3(int n, int[][] meetings, int firstPerson) {
        return new Method3.Solution().findAllPeople(n, meetings, firstPerson);
    }

    /**
     * 解法 1 · 模拟 + 图遍历
     * 秘密只在同一时刻的会议上沿连通块传播， $n$ 与会议数均为 $10^5$。按时间排序后，同一时刻的边构成一张临时图，只从已经知情的人 BFS。 不同时刻互不影响：本时刻传播结束才进入下一时刻。 $vis$ 一旦为真则永久知情。
     * 时间复杂度 O(m log m + n)，空间复杂度 O(n)。其中 m 和 n 分别是会议数量和专家数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2092.Find%20All%20People%20With%20Secret/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
                boolean[] vis = new boolean[n];
                // 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
                vis[0] = true;
                vis[firstPerson] = true;
                int m = meetings.length;
                Arrays.sort(meetings, Comparator.comparingInt(a -> a[2]));
                for (int i = 0; i < m;) {
                    int j = i;
                    for (; j + 1 < m && meetings[j + 1][2] == meetings[i][2];) {
                        ++j;
                    }
                    Map<Integer, List<Integer>> g = new HashMap<>();
                    Set<Integer> s = new HashSet<>();
                    for (int k = i; k <= j; ++k) {
                        int x = meetings[k][0], y = meetings[k][1];
                        // 2. 只有第一次遇到键 x 才创建并写入 g，后续操作都复用同一份值。
                        g.computeIfAbsent(x, key -> new ArrayList<>()).add(y);
                        g.computeIfAbsent(y, key -> new ArrayList<>()).add(x);
                        // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [2] → [1]。
                        s.add(x);
                        s.add(y);
                    }
                    Deque<Integer> q = new ArrayDeque<>();
                    for (int u : s) {
                        if (vis[u]) {
                            q.offer(u);
                        }
                    }
                    while (!q.isEmpty()) {
                        int u = q.poll();
                        for (int v : g.getOrDefault(u, List.of())) {
                            if (!vis[v]) {
                                // 4. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[v] = true;
                                q.offer(v);
                            }
                        }
                    }
                    i = j + 1;
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    if (vis[i]) {
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * 以 dfs(nei, adj) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * The secret spreads through meetings in chronological order. At each point in time, all meetings happening simultaneously form a graph where people can share secrets with each other. If anyone in a connected group already knows the secret, everyone in that group learns it by the end of that time slot. We process meetings time by time, using DFS to propagate the secret through connected components.
     * 时间: O(m log m + n) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-people-with-secret.md
     */
    public static class Method2 {
        public static class Solution {
            private Set<Integer> secrets, visit;

            public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
                secrets = new HashSet<>();
                visit = new HashSet<>();
                secrets.add(0);
                secrets.add(firstPerson);
                Map<Integer, Map<Integer, List<Integer>>> time_map = new HashMap<>();

                for (int[] meet : meetings) {
                    // 样例 1 中，观察本行执行后 src 的变化（节选）  1 → 2 → 1。
                    int src = meet[0], dst = meet[1], t = meet[2];
                    time_map.putIfAbsent(t, new HashMap<>());
                    time_map.get(t).putIfAbsent(src, new ArrayList<>());
                    time_map.get(t).putIfAbsent(dst, new ArrayList<>());
                    time_map.get(t).get(src).add(dst);
                    time_map.get(t).get(dst).add(src);
                }

                List<Integer> timeKeys = new ArrayList<>(time_map.keySet());
                Collections.sort(timeKeys);
                for (int t : timeKeys) {
                    visit = new HashSet<>();
                    for (int src : time_map.get(t).keySet()) {
                        if (secrets.contains(src)) {
                            dfs(src, time_map.get(t));
                        }
                    }
                }
                return new ArrayList<>(secrets);
            }

            private void dfs(int src, Map<Integer, List<Integer>> adj) {
                if (!visit.add(src)) return;
                secrets.add(src);
                for (int nei : adj.getOrDefault(src, new ArrayList<>())) {
                    dfs(nei, adj);
                }
            }
        }
    }

    /**
     * 解法 3 · 迭代 DFS
     * Instead of using recursion for DFS, we can use an explicit stack. This approach sorts all meetings by time first, then processes groups of meetings with the same timestamp together. For each group, we build an adjacency list and use a stack-based DFS starting from all current secret-holders.
     * 时间: O(m log m + n) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-people-with-secret.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
                Arrays.sort(meetings, Comparator.comparingInt(a -> a[2]));
                boolean[] secrets = new boolean[n];
                secrets[0] = secrets[firstPerson] = true;

                int i = 0, m = meetings.length;
                while (i < m) {
                    // 1. 样例 1 中，观察本行执行后 time 的变化（节选）  5 → 8 → 10。
                    int time = meetings[i][2];
                    Map<Integer, List<Integer>> adj = new HashMap<>();
                    Set<Integer> visited = new HashSet<>();

                    while (i < m && meetings[i][2] == time) {
                        int u = meetings[i][0], v = meetings[i][1];
                        // 2. 只有第一次遇到键 u 才创建并写入 adj，后续操作都复用同一份值。
                        adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
                        adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
                        if (secrets[u]) visited.add(u);
                        if (secrets[v]) visited.add(v);
                        i++;
                    }

                    Stack<Integer> stack = new Stack<>();
                    stack.addAll(visited);
                    while (!stack.isEmpty()) {
                        int node = stack.pop();
                        for (int nei : adj.getOrDefault(node, Collections.emptyList())) {
                            if (!visited.contains(nei)) {
                                visited.add(nei);
                                stack.push(nei);
                                secrets[nei] = true;
                            }
                        }
                    }
                }

                List<Integer> res = new ArrayList<>();
                for (int j = 0; j < n; j++) {
                    if (secrets[j]) res.add(j);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2092, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2092,\"name\":\"findAllPeople\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[[1,2,5],[2,3,8],[1,5,10]],1],\"expected\":[0,1,2,3,5]},{\"inputs\":[4,[[3,1,3],[1,2,2],[0,3,3]],3],\"expected\":[0,1,3]},{\"inputs\":[5,[[3,4,2],[1,2,1],[2,3,1]],1],\"expected\":[0,1,2,3,4]}]}";
}
