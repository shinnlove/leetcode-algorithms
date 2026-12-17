package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Queue;
import java.util.LinkedList;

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
 * LeetCode 286 · 墙与门 / Walls and Gates · Medium
 * 配套笔记  ../LT_0286_图与网格搜索_墙与门.md
 * 所有门同时入队，只更新未到达空房间。
 * 手算样例 2（参数列表 → 参考结果）  [[[-1]]] → [[-1]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #270
 * https://leetcode.cn/problems/walls-and-gates/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0286.Walls%20and%20Gates/README.md
 */
public class LT0286WallsAndGates {
    public void wallsAndGates(int[][] rooms) {
        new Method1.Solution().wallsAndGates(rooms);
    }

    /**
     * 解法 1 · 从全部门同时做 BFS
     * 每个空房间要到最近的门。从每个空房间单独 BFS 会重复访问。多源 BFS 从全部门同时出发，第一次到达即为最短距离。 把门入队后按层扩展，只填尚未赋值的空房间。
     * m×n 网格的每个状态最多扩展一次。时间 O(mn)，辅助队列或已访问表 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0286.Walls%20and%20Gates/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void wallsAndGates(int[][] rooms) {
                int m = rooms.length;
                int n = rooms[0].length;
                Deque<int[]> q = new LinkedList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (rooms[i][j] == 0) {
                            q.offer(new int[] {i, j});
                        }
                    }
                }
                int d = 0;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    ++d;
                    // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int i = q.size(); i > 0; --i) {
                        int[] p = q.poll();
                        for (int j = 0; j < 4; ++j) {
                            int x = p[0] + dirs[j];
                            int y = p[1] + dirs[j + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n && rooms[x][y] == Integer.MAX_VALUE) {
                                rooms[x][y] = d;
                                q.offer(new int[] {x, y});
                            }
                        }
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 层次
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_286.java
     */
    public static class Method2 {
        public static class Solution {

        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int[] dirs = new int[]{0, 1, 0, -1, 0};

        public void wallsAndGates(int[][] rooms) {
            if (rooms == null || rooms.length == 0 || rooms[0].length == 0) {
                return;
            }
            int m = rooms.length;
            int n = rooms[0].length;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (rooms[i][j] == 0) {
                        bfs(rooms, i, j, m, n);
                    }
                }
            }
        }

        void bfs(int[][] rooms, int i, int j, int m, int n) {
            for (int k = 0; k < 4; k++) {
                int x = dirs[k] + i;
                int y = dirs[k + 1] + j;
                if (x >= 0 && y >= 0 && x < m && y < n && rooms[x][y] > rooms[i][j] + 1) {
                    rooms[x][y] = rooms[i][j] + 1;
                    bfs(rooms, x, y, m, n);
                }
            }
        }

        }
    }


    /**
     * 解法 3 · 广度优先搜索
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/286.%20Walls%20and%20Gates
     */
    public static class Method3 {
        public static class Solution {
          public void wallsAndGates(int[][] rooms) {
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = rooms.length;
            final int n = rooms[0].length;
            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>();

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                if (rooms[i][j] == 0)
                  q.offer(new Pair<>(i, j));

            while (!q.isEmpty()) {
              final int i = q.peek().getKey();
              final int j = q.poll().getValue();
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == m || y < 0 || y == n)
                  continue;
                if (rooms[x][y] != Integer.MAX_VALUE)
                  continue;
                rooms[x][y] = rooms[i][j] + 1;
                q.offer(new Pair<>(x, y));
              }
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(286, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":286,\"name\":\"wallsAndGates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2147483647,-1,0,2147483647],[2147483647,2147483647,2147483647,-1],[2147483647,-1,2147483647,-1],[0,-1,2147483647,2147483647]]],\"expected\":[[3,-1,0,1],[2,2,1,-1],[1,-1,2,-1],[0,-1,3,4]]},{\"inputs\":[[[-1]]],\"expected\":[[-1]]},{\"inputs\":[[[2147483647]]],\"expected\":[[2147483647]]},{\"inputs\":[[[0]]],\"expected\":[[0]]}]}";
}
