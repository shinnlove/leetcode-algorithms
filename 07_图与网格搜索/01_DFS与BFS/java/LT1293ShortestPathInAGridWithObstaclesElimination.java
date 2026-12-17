package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 1293 · 网格中的最短路径 / Shortest Path in a Grid with Obstacles Elimination · Hard
 * 配套笔记  ../LT_1293_图与网格搜索_网格中的最短路径.md
 * 状态还要记录剩余消障碍额度，单纯坐标去重不够。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0,0],[1,1,0],[0,0,0],[0,1,1],[0,0,0]],1] → 6
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #352
 * https://leetcode.cn/problems/shortest-path-in-a-grid-with-obstacles-elimination/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1293.Shortest%20Path%20in%20a%20Grid%20with%20Obstacles%20Elimination/README.md
 */
public class LT1293ShortestPathInAGridWithObstaclesElimination {
    public int shortestPath(int[][] grid, int k) {
        return new Method1.Solution().shortestPath(grid, k);
    }

    /**
     * 解法 1 · 携带剩余额度的网格 BFS
     * 网格最短路但可消除至多 $k$ 个障碍。 $m,n ≤ 40$，状态需带剩余消除次数。普通 BFS 的层数即步数；若 $k$ 已足够走曼哈顿捷径则直接返回。 队列存 $(i,j,\text{剩余}k)$，空格沿用 $k$，障碍则 $k-1$。同一格子不同剩余次数视为不同状态。BFS 保证首次到达终点为最短。
     * m×n 网格和 k 次消除额度最多产生 mn(k+1) 个状态。时间与辅助空间均可用 O(mn(k+1)) 作上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1293.Shortest%20Path%20in%20a%20Grid%20with%20Obstacles%20Elimination/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shortestPath(int[][] grid, int k) {
                int m = grid.length;
                int n = grid[0].length;
                if (k >= m + n - 3) {
                    return m + n - 2;
                }
                Deque<int[]> q = new ArrayDeque<>();
                q.offer(new int[] {0, 0, k});
                boolean[][][] vis = new boolean[m][n][k + 1];
                // 1. 记录已访问的位置 0, 0, k。若其他路径也能到达这里，需要判断标记的有效期。
                vis[0][0][k] = true;
                int ans = 0;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    ++ans;
                    // 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                    for (int i = q.size(); i > 0; --i) {
                        int[] p = q.poll();
                        k = p[2];
                        for (int j = 0; j < 4; ++j) {
                            int x = p[0] + dirs[j];
                            int y = p[1] + dirs[j + 1];
                            if (x >= 0 && x < m && y >= 0 && y < n) {
                                if (x == m - 1 && y == n - 1) {
                                    return ans;
                                }
                                if (grid[x][y] == 0 && !vis[x][y][k]) {
                                    q.offer(new int[] {x, y, k});
                                    vis[x][y][k] = true;
                                } else if (grid[x][y] == 1 && k > 0 && !vis[x][y][k - 1]) {
                                    q.offer(new int[] {x, y, k - 1});
                                    vis[x][y][k - 1] = true;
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
     * 解法 2 · 广度优先搜索
     * 时间 O(mnk)，空间 O(mnk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1293.%20Shortest%20Path%20in%20a%20Grid%20with%20Obstacles%20Elimination
     */
    public static class Method2 {
        public static class Solution {
          public int shortestPath(int[][] grid, int k) {
            record T(int i, int j, int eliminate) {}
            final int m = grid.length;
            final int n = grid[0].length;
            if (m == 1 && n == 1)
              return 0;

            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            Queue<T> q = new ArrayDeque<>(List.of(new T(0, 0, k)));
            boolean[][][] seen = new boolean[m][n][k + 1];
            // 1. 记录已访问的位置 0, 0, k。若其他路径也能到达这里，需要判断标记的有效期。
            seen[0][0][k] = true;

            for (int step = 1; !q.isEmpty(); ++step)
              for (int sz = q.size(); sz > 0; --sz) {
                final int i = q.peek().i;
                final int j = q.peek().j;
                final int eliminate = q.poll().eliminate;
                for (int l = 0; l < 4; ++l) {
                  final int x = i + DIRS[l][0];
                  final int y = j + DIRS[l][1];
                  if (x < 0 || x == m || y < 0 || y == n)
                    continue;
                  if (x == m - 1 && y == n - 1)
                    return step;
                  if (grid[x][y] == 1 && eliminate == 0)
                    continue;
                  final int newEliminate = eliminate - grid[x][y];
                  if (seen[x][y][newEliminate])
                    continue;
                  q.offer(new T(x, y, newEliminate));
                  // 2. 记录已访问的位置 x, y, newEliminate。若其他路径也能到达这里，需要判断标记的有效期。
                  seen[x][y][newEliminate] = true;
                }
              }

            return -1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1293, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1293,\"name\":\"shortestPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,0],[1,1,0],[0,0,0],[0,1,1],[0,0,0]],1],\"expected\":6},{\"inputs\":[[[0,1,1],[1,1,1],[1,0,0]],1],\"expected\":-1}]}";
}
