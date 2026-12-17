package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Queue;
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
 * LeetCode 2290 · 到达角落需要移除障碍物的最小数目 / Minimum Obstacle Removal to Reach Corner · Hard
 * 配套笔记  ../LT_2290_图与网格搜索_到达角落需要移除障碍物的最小数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,1],[1,1,0],[1,1,0]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1314
 * https://leetcode.cn/problems/minimum-obstacle-removal-to-reach-corner/
 * 双端队列 BFS、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2290.Minimum%20Obstacle%20Removal%20to%20Reach%20Corner/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2290.%20Minimum%20Obstacle%20Removal%20to%20Reach%20Corner
 */
public class LT2290MinimumObstacleRemovalToReachCorner {
    public int minimumObstacles(int[][] grid) {
        return new Method1.Solution().minimumObstacles(grid);
    }

    public int minimumObstaclesV2(int[][] grid) {
        return new Method2.Solution().minimumObstacles(grid);
    }

    /**
     * 解法 1 · 双端队列 BFS
     * 从左上走到右下，进入障碍格算一次移除，求最少移除次数。 $mn ≤ 10^5$，不能按障碍子集搜索。空地边权为 $0$、障碍边权为 $1$，这是 $0$-$1$ 最短路，可用双端队列 BFS。 走到空地时把新点放队首（代价不变），走到障碍时放队尾（代价加一）。首次到达终点即为最少移除。格子至多入队常数次。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2290.Minimum%20Obstacle%20Removal%20to%20Reach%20Corner/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumObstacles(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0, 0});
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                boolean[][] vis = new boolean[m][n];
                while (true) {
                    var p = q.poll();
                    int i = p[0], j = p[1], k = p[2];
                    if (i == m - 1 && j == n - 1) {
                        return k;
                    }
                    if (vis[i][j]) {
                        continue;
                    }
                    // 2. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i][j] = true;
                    for (int h = 0; h < 4; ++h) {
                        int x = i + dirs[h], y = j + dirs[h + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n) {
                            if (grid[x][y] == 0) {
                                q.offerFirst(new int[] {x, y, k});
                            } else {
                                q.offerLast(new int[] {x, y, k + 1});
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
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2290.%20Minimum%20Obstacle%20Removal%20to%20Reach%20Corner
     */
    public static class Method2 {
        public static class Solution {
          public int minimumObstacles(int[][] grid) {
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = grid.length;
            final int n = grid[0].length;
            Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0])) {
              { offer(new int[] {grid[0][0], 0, 0}); } // (d, i, j)
            };
            int[][] dist = new int[m][n];
            Arrays.stream(dist).forEach(A -> Arrays.fill(A, Integer.MAX_VALUE));
            dist[0][0] = grid[0][0];

            while (!minHeap.isEmpty()) {
              final int d = minHeap.peek()[0];
              final int i = minHeap.peek()[1];
              final int j = minHeap.poll()[2];
              if (i == m - 1 && j == n - 1)
                return d;
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == m || y < 0 || y == n)
                  continue;
                final int newDist = d + grid[i][j];
                if (newDist < dist[x][y]) {
                  dist[x][y] = newDist;
                  minHeap.offer(new int[] {newDist, x, y});
                }
              }
            }

            return dist[m - 1][n - 1];
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2290_minimum_obstacle_removal_to_reach_corner/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minimumObstacles(int[][] grid) {
                int n = grid.length;
                int m = grid[0].length;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] dirs = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
                Queue<State> q = new PriorityQueue<>((a, b) -> Integer.compare(a.removed, b.removed));
                q.add(new State(0, 0, 0));
                boolean[][] visited = new boolean[n][m];
                // 2. 记录已访问的位置 0, 0。若其他路径也能到达这里，需要判断标记的有效期。
                visited[0][0] = true;
                while (!q.isEmpty()) {
                    State state = q.poll();
                    if (state.r == n - 1 && state.c == m - 1) {
                        return state.removed;
                    }
                    for (int[] d : dirs) {
                        // 3. 样例 1 中，观察本行执行后 nr 的变化（节选）  0 → 1 → 0 → -1。
                        int nr = state.r + d[0];
                        int nc = state.c + d[1];
                        if (nr < 0 || nc < 0 || nr == n || nc == m || visited[nr][nc]) {
                            continue;
                        }
                        // 4. 记录已访问的位置 nr, nc。若其他路径也能到达这里，需要判断标记的有效期。
                        visited[nr][nc] = true;
                        State next = new State(nr, nc, state.removed);
                        if (grid[nr][nc] == 1) {
                            next.removed++;
                        }
                        q.add(next);
                    }
                }
                return -1;
            }

            private static class State {
                int r;
                int c;
                int removed;

                State(int r, int c, int removed) {
                    this.r = r;
                    this.c = c;
                    this.removed = removed;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2290, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2290,\"name\":\"minimumObstacles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,1],[1,1,0],[1,1,0]]],\"expected\":2},{\"inputs\":[[[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]]],\"expected\":0}]}";
}
