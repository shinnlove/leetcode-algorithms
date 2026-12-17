package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Arrays;
import java.util.Set;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.HashSet;
import java.util.List;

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
 * LeetCode 815 · 公交路线 / Bus Routes · Hard
 * 配套笔记  ../LT_0815_图与网格搜索_公交路线.md
 * 按公交线路扩展，距离表示换乘次数。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,7],[3,6,7]],1,6] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #335
 * https://leetcode.cn/problems/bus-routes/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0815.Bus%20Routes/README.md
 */
public class LT0815BusRoutes {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        return new Method1.Solution().numBusesToDestination(routes, source, target);
    }

    /**
     * 解法 1 · BFS
     * 每次乘坐一辆公交可到达该线路上的任意站点，求最少乘坐次数。按站点逐步走边会把同一辆车重复展开；站点与线路规模较大，应把「换乘」作为 BFS 的一层。 先建站点到线路的倒排。队列中存站点与已乘车次数，每条线路只展开一次，把它的全部未访问站点入队。这样每辆车至多处理一遍。 我们首先判断 $source$ 和 $target$ 是否相同，如果相同则直接返回 $0$。 然后我们使用一个哈希表 $g$ 来构建站点到公交线路的映射。对于每一条公交线路，我们遍历其经过的所有站点，将每个站点映射到该公交线路，即 $g[stop]$ 为经过站点 $stop$ 的所有公交线路。 接着我们判断 $source$ 和 $target$ 是否在站点映射中，如果不在则返回 $-1$。 我们使用一个队列 $q$ 来进行广度优先搜索，队列中的每个元素为一个二元组 $(stop, busCount)$，表示当前站点 $stop$ 和到达当前站点所需的公交次数 $busCount$。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有公交线路上的站点总数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0815.Bus%20Routes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numBusesToDestination(int[][] routes, int source, int target) {
                // 每次乘坐一辆公交可到达该线路上的任意站点，求最少乘坐次数。按站点逐步走边会把同一辆车重复展开；站点与线路规模较大，应把「换乘」作为 BFS 的一层。 先建站点到线路的倒排。队列中存站点与已乘车次数，每条线路只展开一次，把它的全部未访问站点入队。这样每辆车至多处理一遍。
                if (source == target) {
                    return 0;
                }

                Map<Integer, List<Integer>> g = new HashMap<>();
                for (int i = 0; i < routes.length; i++) {
                    for (int stop : routes[i]) {
                        // 1. 只有第一次遇到键 stop 才创建并写入 g，后续操作都复用同一份值。
                        g.computeIfAbsent(stop, k -> new ArrayList<>()).add(i);
                    }
                }

                if (!g.containsKey(source) || !g.containsKey(target)) {
                    return -1;
                }

                Deque<int[]> q = new ArrayDeque<>();
                Set<Integer> visBus = new HashSet<>();
                Set<Integer> visStop = new HashSet<>();
                q.offer(new int[] {source, 0});
                visStop.add(source);

                while (!q.isEmpty()) {
                    int[] current = q.poll();
                    // 2. 样例 1 中，观察本行执行后 stop 的变化（节选）  1 → 2 → 7 → 3。
                    int stop = current[0], busCount = current[1];

                    if (stop == target) {
                        return busCount;
                    }
                    for (int bus : g.get(stop)) {
                        if (visBus.add(bus)) {
                            for (int nextStop : routes[bus]) {
                                if (visStop.add(nextStop)) {
                                    q.offer(new int[] {nextStop, busCount + 1});
                                }
                            }
                        }
                    }
                }

                return -1;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、哈希集合、排序、队列
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0815_bus_routes/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            public int numBusesToDestination(int[][] routes, int source, int target) {
                if (source == target) {
                    return 0;
                }
                Set<Integer> targetRoutes = new HashSet<>();
                Queue<Integer> queue = new ArrayDeque<>();
                boolean[] taken = new boolean[routes.length];
                List<Integer>[] graph = buildGraph(routes, source, target, queue, targetRoutes, taken);
                if (targetRoutes.isEmpty()) {
                    return -1;
                }
                int bus = 1;
                while (!queue.isEmpty()) {
                    int size = queue.size();
                    for (int i = 0; i < size; i++) {
                        int route = queue.poll();
                        if (targetRoutes.contains(route)) {
                            return bus;
                        }
                        for (int nextRoute : graph[route]) {
                            if (!taken[nextRoute]) {
                                queue.offer(nextRoute);
                                taken[nextRoute] = true;
                            }
                        }
                    }
                    bus++;
                }
                return -1;
            }

            private List<Integer>[] buildGraph(
                    int[][] routes,
                    int source,
                    int target,
                    Queue<Integer> queue,
                    Set<Integer> targetRoutes,
                    boolean[] taken) {
                int len = routes.length;
                ArrayList[] graph = new ArrayList[len];
                for (int i = 0; i < len; i++) {
                    Arrays.sort(routes[i]);
                    graph[i] = new ArrayList<Integer>();
                    // 1. 样例 1 中，观察本行执行后 id 的变化（节选）  0 → -1。
                    int id = Arrays.binarySearch(routes[i], source);
                    if (id >= 0) {
                        queue.offer(i);
                        taken[i] = true;
                    }
                    id = Arrays.binarySearch(routes[i], target);
                    if (id >= 0) {
                        targetRoutes.add(i);
                    }
                }
                for (int i = 0; i < len; i++) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < len; j++) {
                        if (commonStop(routes[i], routes[j])) {
                            graph[i].add(j);
                            graph[j].add(i);
                        }
                    }
                }
                return graph;
            }

            private boolean commonStop(int[] routeA, int[] routeB) {
                int idA = 0;
                int idB = 0;
                while (idA < routeA.length && idB < routeB.length) {
                    if (routeA[idA] == routeB[idB]) {
                        return true;
                    } else if (routeA[idA] < routeB[idB]) {
                        idA++;
                    } else {
                        idB++;
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 广度优先搜索 (Routes as Nodes)
     * Instead of treating stops as nodes, we can treat bus routes as nodes. Two routes are connected if they share at least one common stop (you can transfer between them). This transforms the problem into finding the shortest path between any route containing the source stop and any route containing the target stop. This approach can be more efficient when there are many stops but fewer routes, as we traverse through routes rath…
     * 时间: O(n ^ 2 + n * m) 空间: O(n ^ 2 + n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/bus-routes.md
     */
    public static class Method3 {
        public static class Solution {
            public int numBusesToDestination(int[][] routes, int source, int target) {
                if (source == target) return 0;

                int n = routes.length;
                List<List<Integer>> adjList = new ArrayList<>();
                for (int i = 0; i < n; i++) adjList.add(new ArrayList<>());
                Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();

                for (int bus = 0; bus < n; bus++) {
                    for (int stop : routes[bus]) {
                        // 1. 只有第一次遇到键 stop 才创建并写入 stopToRoutes，后续操作都复用同一份值。
                        stopToRoutes.computeIfAbsent(stop, k -> new ArrayList<>()).add(bus);
                    }
                }

                if (!stopToRoutes.containsKey(source) || !stopToRoutes.containsKey(target)) {
                    return -1;
                }

                boolean[][] hasEdge = new boolean[n][n];
                for (List<Integer> buses : stopToRoutes.values()) {
                    for (int i = 0; i < buses.size(); i++) {
                        // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                        for (int j = i + 1; j < buses.size(); j++) {
                            int b1 = buses.get(i), b2 = buses.get(j);
                            if (!hasEdge[b1][b2]) {
                                hasEdge[b1][b2] = true;
                                hasEdge[b2][b1] = true;
                                adjList.get(b1).add(b2);
                                adjList.get(b2).add(b1);
                            }
                        }
                    }
                }

                Queue<Integer> q = new LinkedList<>();
                for (int bus : stopToRoutes.get(source)) q.add(bus);

                int res = 1;
                while (!q.isEmpty()) {
                    for (int k = q.size(); k >= 1; k--) {
                        int node = q.poll();
                        if (stopToRoutes.get(target).contains(node)) return res;
                        while (!adjList.get(node).isEmpty()) {
                            int nxtBus = adjList.get(node).remove(adjList.get(node).size() - 1);
                            if (!adjList.get(nxtBus).isEmpty()) {
                                q.add(nxtBus);
                            }
                        }
                    }
                    res++;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(815, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":815,\"name\":\"numBusesToDestination\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,7],[3,6,7]],1,6],\"expected\":2},{\"inputs\":[[[7,12],[4,5,15],[6],[15,19],[9,12,13]],15,12],\"expected\":-1}]}";
}
