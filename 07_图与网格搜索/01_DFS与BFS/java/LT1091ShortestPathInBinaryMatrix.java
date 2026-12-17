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
 * LeetCode 1091 · 二进制矩阵中的最短路径 / Shortest Path in Binary Matrix · Medium
 * 配套笔记  ../LT_1091_图与网格搜索_二进制矩阵中的最短路径.md
 * 八方向最短路，距离包含起点终点。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #243
 * https://leetcode.cn/problems/shortest-path-in-binary-matrix/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1091.Shortest%20Path%20in%20Binary%20Matrix/README.md
 */
public class LT1091ShortestPathInBinaryMatrix {
    public int shortestPathBinaryMatrix(int[][] grid) {
        return new Method1.Solution().shortestPathBinaryMatrix(grid);
    }

    /**
     * 解法 1 · BFS
     * 八连通最短路，边权均为 $1$，广度优先按层即得最少步数。 $n≤ 100$，网格可以当访问标记。起点若为 $1$ 则无路。 把 $(0,0)$ 入队并改为 $1$，每层扩展八邻域中仍为 $0$ 的格子。到达 $(n-1,n-1)$ 时当前层号即为答案。 队列空仍未到达则返回 $-1$。 根据题目描述，一条畅通路径是从左上角单元格 $(0, 0)$ 到右下角单元格 $(n - 1, n - 1)$ 的路径，且路径上所有单元格的值都是 $0$。 因此，如果左上角单元格 $(0, 0)$ 的值为 $1$，则不存在满足要求的路径，直接返回 $-1$。 否则，我们创建一个队列 $q$，将左上角单元格 $(0, 0)$ 加入队列，并且将其标记为已访问，即把 $grid[0][0]$ 的值置为 $1$，然后开始广度优先搜索。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是给定的二进制矩阵的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1091.Shortest%20Path%20in%20Binary%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shortestPathBinaryMatrix(int[][] grid) {
                // 八连通最短路，边权均为 1，广度优先按层即得最少步数。 n\le 100，网格可以当访问标记。起点若为 1 则无路。 把 (0,0) 入队并改为 1，每层扩展八邻域中仍为 0 的格子。到达 (n-1,n-1) 时当前层号即为答案。 队列空仍未到达则返回 -1。
                if (grid[0][0] == 1) {
                    return -1;
                }
                int n = grid.length;
                grid[0][0] = 1;
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0});
                for (int ans = 1; !q.isEmpty(); ++ans) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int k = q.size(); k > 0; --k) {
                        int[] p = q.poll();
                        int i = p[0], j = p[1];
                        if (i == n - 1 && j == n - 1) {
                            return ans;
                        }
                        for (int x = i - 1; x <= i + 1; ++x) {
                            for (int y = j - 1; y <= j + 1; ++y) {
                                if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 0) {
                                    grid[x][y] = 1;
                                    q.offer(new int[] {x, y});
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
     * 解法 2 · 队列
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/19-Breadth-First-Search/1091-shortest-path-in-binary-matrix/src/Solution.java
     */
    public static class Method2 {
        public static class Solution {

            private int N;

            private static final int[][] DIRECTIONS = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};

            public int shortestPathBinaryMatrix(int[][] grid) {
                this.N = grid.length;
                if (grid[0][0] == 1) {
                    return -1;
                }
                if (N == 1) {
                    return N;
                }

                Queue<int[]> queue = new LinkedList<>();
                queue.add(new int[]{0, 0});
                boolean[][] visited = new boolean[N][N];
                // 1. 记录已访问的位置 0, 0。若其他路径也能到达这里，需要判断标记的有效期。
                visited[0][0] = true;
                int depth = 1;
                while (!queue.isEmpty()) {
                    int size = queue.size();
                    depth++;
                    for (int i = 0; i < size; i++) {
                        int[] top = queue.poll();
                        int curX = top[0];
                        int curY = top[1];

                        for (int[] direction : DIRECTIONS) {
                            // 2. 样例 1 中，观察本行执行后 newX 的变化（节选）  -1 → -1 → -1 → 0。
                            int newX = curX + direction[0];
                            int newY = curY + direction[1];

                            if (inArea(newX, newY) && !visited[newX][newY] && grid[newX][newY] == 0) {
                                if (newX == N - 1 && newY == N - 1) {
                                    return depth;
                                }

                                queue.add(new int[]{newX, newY});
                                // 3. 记录已访问的位置 newX, newY。若其他路径也能到达这里，需要判断标记的有效期。
                                visited[newX][newY] = true;
                            }
                        }
                    }
                }
                return -1;
            }

            private boolean inArea(int x, int y) {
                return x >= 0 && x < N && y >= 0 && y < N;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1091, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1091,\"name\":\"shortestPathBinaryMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,0]]],\"expected\":2},{\"inputs\":[[[0,0,0],[1,1,0],[1,1,0]]],\"expected\":4},{\"inputs\":[[[1,0,0],[1,1,0],[1,1,0]]],\"expected\":-1}]}";
}
