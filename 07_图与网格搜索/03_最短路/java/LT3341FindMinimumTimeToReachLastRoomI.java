package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;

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
 * LeetCode 3341 · 到达最后一个房间的最少时间 I / Find Minimum Time to Reach Last Room I · Medium
 * 配套笔记  ../LT_3341_图与网格搜索_到达最后一个房间的最少时间_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,4],[4,4]]] → 6
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1285
 * https://leetcode.cn/problems/find-minimum-time-to-reach-last-room-i/
 * Dijkstra 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3341.Find%20Minimum%20Time%20to%20Reach%20Last%20Room%20I/README.md
 */
public class LT3341FindMinimumTimeToReachLastRoomI {
    public int minTimeToReach(int[][] moveTime) {
        return new Method1.Solution().minTimeToReach(moveTime);
    }

    /**
     * 解法 1 · Dijkstra 算法
     * 进入格子 $(x,y)$ 不得早于 $moveTime[x][y]$，且每步耗时 $1$。边权非负但依赖到达时间，BFS 不再正确。 $n,m ≤ 50$，以时间为关键字的 Dijkstra 足够。松弛式为 $t=max(moveTime[x][y],dist[i][j])+1$。 优先队列弹出终点时即为最短时间。
     * 时间复杂度 O(nm log (nm))，空间复杂度 O(nm)。其中 n 和 m 分别是地图的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3341.Find%20Minimum%20Time%20to%20Reach%20Last%20Room%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minTimeToReach(int[][] moveTime) {
                int n = moveTime.length;
                int m = moveTime[0].length;
                int[][] dist = new int[n][m];
                for (var row : dist) {
                    Arrays.fill(row, Integer.MAX_VALUE);
                }
                dist[0][0] = 0;

                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                pq.offer(new int[] {0, 0, 0});
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (true) {
                    int[] p = pq.poll();
                    // 2. 样例 1 中，观察本行执行后 d 的变化（节选）  0 → 5 → 5 → 6。
                    int d = p[0], i = p[1], j = p[2];

                    if (i == n - 1 && j == m - 1) {
                        return d;
                    }
                    if (d > dist[i][j]) {
                        continue;
                    }

                    for (int k = 0; k < 4; k++) {
                        int x = i + dirs[k];
                        int y = j + dirs[k + 1];
                        if (x >= 0 && x < n && y >= 0 && y < m) {
                            int t = Math.max(moveTime[x][y], dist[i][j]) + 1;
                            if (dist[x][y] > t) {
                                dist[x][y] = t;
                                pq.offer(new int[] {t, x, y});
                            }
                        }
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 堆
     * 时间 O(mnlog mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3341.%20Find%20Minimum%20Time%20to%20Reach%20Last%20Room%20I
     */
    public static class Method2 {
        public static class Solution {
          public int minTimeToReach(int[][] moveTime) {
            return dijkstra(moveTime, new Pair<>(0, 0),
                            new Pair<>(moveTime.length - 1, moveTime[0].length - 1));
          }

          private int dijkstra(int[][] moveTime, Pair<Integer, Integer> src, Pair<Integer, Integer> dst) {
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = moveTime.length;
            final int n = moveTime[0].length;
            int[][] dist = new int[m][n];
            Arrays.stream(dist).forEach(A -> Arrays.fill(A, Integer.MAX_VALUE));

            dist[0][0] = 0;
            Queue<Pair<Integer, Pair<Integer, Integer>>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Pair::getKey)) {
                  { offer(new Pair<>(dist[0][0], src)); } // (d, u)
                };

            while (!minHeap.isEmpty()) {
              final int d = minHeap.peek().getKey();
              final Pair<Integer, Integer> u = minHeap.poll().getValue();
              if (u.equals(dst))
                return d;
              final int i = u.getKey();
              final int j = u.getValue();
              if (d > dist[i][j])
                continue;
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == m || y < 0 || y == n)
                  continue;
                final int newDist = Math.max(moveTime[x][y], d) + 1;
                if (newDist < dist[x][y]) {
                  dist[x][y] = newDist;
                  minHeap.offer(new Pair<>(newDist, new Pair<>(x, y)));
                }
              }
            }

            return -1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3341, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3341,\"name\":\"minTimeToReach\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,4],[4,4]]],\"expected\":6},{\"inputs\":[[[0,0,0],[0,0,0]]],\"expected\":3},{\"inputs\":[[[0,1],[1,2]]],\"expected\":3}]}";
}
