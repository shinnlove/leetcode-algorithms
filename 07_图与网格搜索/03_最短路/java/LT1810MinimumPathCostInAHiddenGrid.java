package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;
import java.util.HashMap;
import java.util.Map;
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
 * LeetCode 1810 · 隐藏网格下的最小消耗路径 / Minimum Path Cost in a Hidden Grid · Medium
 * 配套笔记  ../LT_1810_图与网格搜索_隐藏网格下的最小消耗路径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,3],[1,1]],0,1,1,0] → 2
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1072
 * https://leetcode.cn/problems/minimum-path-cost-in-a-hidden-grid/
 * DFS 建图 + 堆优化版 Dijkstra 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1810.Minimum%20Path%20Cost%20in%20a%20Hidden%20Grid/README.md
 */
public class LT1810MinimumPathCostInAHiddenGrid {
    /**
     * 解法 1 · DFS 建图 + 堆优化版 Dijkstra 算法
     * 网格不可见，只能通过 $canMove$、 $move$ 与 $isTarget$ 探路，且移动具有花费。在未知图上直接边走边求最短路，无法保证回退与重复访问的代价被正确计入。 网格不超过 $100× 100$，把起点放在 $(100,100)$，用 DFS 配合反向移动完整建图，记录每条边进入格子的花费，并记下终点。图已知后，边权非负，再用堆优化 Dijkstra 从起点计算到终点的最小花费；若 DFS 未发现终点则返回 $-1$。
     * 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1810.Minimum%20Path%20Cost%20in%20a%20Hidden%20Grid/README.md
     */
    public static class Method1 {
        /**
         * // This is the GridMaster's API interface.
         * // You should not implement it, or speculate about its implementation
         * class GridMaster {
         *     boolean canMove(char direction);
         *     int move(char direction);
         *     boolean isTarget();
         * }
         */

        public static class Solution {
            private final int m = 200;
            private final int n = 200;
            private final int inf = Integer.MAX_VALUE / 2;
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private final char[] s = {'U', 'R', 'D', 'L'};
            private int[][] g;
            private int sx = 100, sy = 100;
            private int tx = -1, ty = -1;
            private GridMaster master;

            public int findShortestPath(GridMaster master) {
                this.master = master;
                g = new int[m][n];
                for (var gg : g) {
                    Arrays.fill(gg, -1);
                }
                dfs(sx, sy);
                if (tx == -1 && ty == -1) {
                    return -1;
                }
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                pq.offer(new int[] {0, sx, sy});
                int[][] dist = new int[m][n];
                for (var gg : dist) {
                    Arrays.fill(gg, inf);
                }
                dist[sx][sy] = 0;
                while (!pq.isEmpty()) {
                    var p = pq.poll();
                    int w = p[0], x = p[1], y = p[2];
                    if (x == tx && y == ty) {
                        return w;
                    }
                    if (w > dist[x][y]) {
                        continue;
                    }
                    for (int k = 0; k < 4; ++k) {
                        int nx = x + dirs[k], ny = y + dirs[k + 1];
                        if (nx >= 0 && nx < m && ny >= 0 && ny < n && g[nx][ny] != -1
                            && w + g[nx][ny] < dist[nx][ny]) {
                            dist[nx][ny] = w + g[nx][ny];
                            pq.offer(new int[] {dist[nx][ny], nx, ny});
                        }
                    }
                }
                return -1;
            }

            private void dfs(int x, int y) {
                if (master.isTarget()) {
                    tx = x;
                    ty = y;
                }
                for (int k = 0; k < 4; ++k) {
                    // 2. 样例 1 中，观察本行执行后 dx 的变化（节选）  -1 → 0 → 1 → -1。
                    int dx = dirs[k], dy = dirs[k + 1];
                    int nx = x + dx, ny = y + dy;
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n && g[nx][ny] == -1 && master.canMove(s[k])) {
                        g[nx][ny] = master.move(s[k]);
                        dfs(nx, ny);
                        master.move(s[(k + 2) % 4]);
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希表、队列
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1810.java
     */
    public static class Method2 {
        public static class Solution {
        Map<String, Integer> grid = new HashMap<>();
        char[] directions = new char[]{'U', 'D', 'L', 'R'};
        Map<Character, Character> oppositeDirections = new HashMap<>();
        private final Map<Character, int[]> moveOffsets = new HashMap<>();
        String target;

        public int findShortestPath(GridMaster master) {
            oppositeDirections.put('U', 'D');
            oppositeDirections.put('D', 'U');
            oppositeDirections.put('R', 'L');
            oppositeDirections.put('L', 'R');

            moveOffsets.put('U', new int[]{-1, 0});
            moveOffsets.put('D', new int[]{1, 0});
            moveOffsets.put('L', new int[]{0, -1});
            moveOffsets.put('R', new int[]{0, 1});

            //map out the grid
            grid.put("0,0", 0);
            preorderDfs(master, 0, 0);

            //Dijkstra's algorithm
            return runDijkstra();
        }

        private int runDijkstra() {
            // PriorityQueue stores: [row, col, cumulative_cost] sorted by lowest cost
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
            Map<String, Integer> minCosts = new HashMap<>();

            // Start at origin (0,0) with cost 0
            pq.offer(new int[]{0, 0, 0});
            minCosts.put("0,0", 0);

            while (!pq.isEmpty()) {
                int[] curr = pq.poll();
                int r = curr[0];
                int c = curr[1];
                int currentCost = curr[2];
                String currKey = r + "," + c;

                if (currentCost > minCosts.getOrDefault(currKey, Integer.MAX_VALUE)) {
                    continue;
                }

                // Successfully reached the target cell with minimum cost
                if (currKey.equals(target)) {
                    return currentCost;
                }

                // Check all 4 neighbor directions from our mapped grid
                for (int[] offset : moveOffsets.values()) {
                    int nr = r + offset[0];
                    int nc = c + offset[1];
                    String nextKey = nr + "," + nc;

                    if (grid.containsKey(nextKey)) {
                        int nextCost = currentCost + grid.get(nextKey);

                        if (nextCost < minCosts.getOrDefault(nextKey, Integer.MAX_VALUE)) {
                            minCosts.put(nextKey, nextCost);
                            pq.offer(new int[]{nr, nc, nextCost});
                        }
                    }
                }
            }

            return -1;
        }

        private void preorderDfs(GridMaster master, int i, int j) {
            if (master.isTarget()) {
                target = i + "," + j;
            }
            for (char direction : directions) {
                int x = i + moveOffsets.get(direction)[0];
                int y = j + moveOffsets.get(direction)[1];
                // 样例 1 中，观察本行执行后 nextKey 的变化（节选）  "-1,0" → "1,0" → "0,0" → "2,0"。
                String nextKey = x + "," + y;
                if (master.canMove(direction) && !grid.containsKey(nextKey)) {
                    int cost = master.move(direction);
                    grid.put(nextKey, cost);

                    preorderDfs(master, x, y);

                    //backtrack
                    master.move(oppositeDirections.get(direction));
                }
            }
        }


        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1810, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1810,\"name\":\"findShortestPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,3],[1,1]],0,1,1,0],\"expected\":2},{\"inputs\":[[[0,3,1],[3,4,2],[1,2,0]],2,0,0,2],\"expected\":9},{\"inputs\":[[[1,0],[0,1]],0,0,1,1],\"expected\":-1}]}";
}
