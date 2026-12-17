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
 * LeetCode 317 · 离建筑物最近的距离 / Shortest Distance from All Buildings · Hard
 * 配套笔记  ../LT_0317_图与网格搜索_离建筑物最近的距离.md
 * 从每栋建筑分别 BFS，要求累计可达次数等于建筑数。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,2,0,1],[0,0,0,0,0],[0,0,1,0,0]]] → 7
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #484
 * https://leetcode.cn/problems/shortest-distance-from-all-buildings/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0317.Shortest%20Distance%20from%20All%20Buildings/README.md
 */
public class LT0317ShortestDistanceFromAllBuildings {
    public int shortestDistance(int[][] grid) {
        return new Method1.Solution().shortestDistance(grid);
    }

    /**
     * 解法 1 · 从每栋楼累计可达距离
     * 空地到所有房屋的距离之和最小，且路径不能穿过房屋或障碍。若对每个空地做一次多源搜索，房屋多时空地次数过多。 改为从每座房屋 BFS，把到达每个空地的距离累加到 $dist$，并把访问次数记入 $cnt$。最终只在 $cnt$ 等于房屋总数的空地上取 $dist$ 最小者；若无一格被全部房屋触及则返回 $-1$。
     * b 栋建筑，m×n 网格。每栋建筑做一次搜索，时间 O(bmn)，累计距离和队列 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0317.Shortest%20Distance%20from%20All%20Buildings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shortestDistance(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                Deque<int[]> q = new LinkedList<>();
                int total = 0;
                int[][] cnt = new int[m][n];
                int[][] dist = new int[m][n];
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            ++total;
                            q.offer(new int[] {i, j});
                            int d = 0;
                            boolean[][] vis = new boolean[m][n];
                            while (!q.isEmpty()) {
                                ++d;
                                for (int k = q.size(); k > 0; --k) {
                                    int[] p = q.poll();
                                    for (int l = 0; l < 4; ++l) {
                                        int x = p[0] + dirs[l];
                                        int y = p[1] + dirs[l + 1];
                                        if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 0
                                            && !vis[x][y]) {
                                            ++cnt[x][y];
                                            dist[x][y] += d;
                                            q.offer(new int[] {x, y});
                                            // 2. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                                            vis[x][y] = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                // 3. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 0 && cnt[i][j] == total) {
                            // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  9 → 9 → 9 → 8。
                            ans = Math.min(ans, dist[i][j]);
                        }
                    }
                }
                return ans == Integer.MAX_VALUE ? -1 : ans;
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索 from Empty Land to All Houses
     * For each empty land cell, we want to know the sum of distances to all houses. BFS from each empty cell finds the shortest path to each house. If an empty cell cannot reach all houses, we mark it as blocked to avoid checking it again in future iterations. This approach works well when there are many houses but few empty cells.
     * 时间: O(N^2 · M^2) 空间: O(N · M)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-distance-from-all-buildings.md
     */
    public static class Method2 {
        public static class Solution {
            private int bfs(int[][] grid, int row, int col, int totalHouses) {
                // Next four directions.
                int dirs[][] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

                int rows = grid.length;
                int cols = grid[0].length;
                int distanceSum = 0;
                int housesReached = 0;

                // Queue to do a bfs, starting from (row, col) cell.
                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[]{ row, col });

                // Keep track of visited cells.
                boolean[][] vis = new boolean[rows][cols];
                // 1. 记录已访问的位置 row, col。若其他路径也能到达这里，需要判断标记的有效期。
                vis[row][col] = true;

                int steps = 0;
                while (!q.isEmpty() && housesReached != totalHouses) {
                    for (int i = q.size(); i > 0; --i) {
                        int[] curr = q.poll();
                        row = curr[0];
                        col = curr[1];

                        // If this cell is a house, then add the distance from source to this cell
                        // and we go past from this cell.
                        if (grid[row][col] == 1) {
                            distanceSum += steps;
                            housesReached++;
                            continue;
                        }

                        // This cell was empty cell, hence traverse the next cells which is not a blockage.
                        for (int[] dir : dirs) {
                            int nextRow = row + dir[0];
                            int nextCol = col + dir[1];
                            if (nextRow >= 0 && nextCol >= 0 && nextRow < rows && nextCol < cols) {
                                if (!vis[nextRow][nextCol] && grid[nextRow][nextCol] != 2) {
                                    // 2. 记录已访问的位置 nextRow, nextCol。若其他路径也能到达这里，需要判断标记的有效期。
                                    vis[nextRow][nextCol] = true;
                                    q.offer(new int[]{ nextRow, nextCol });
                                }
                            }
                        }
                    }

                    // After traversing one level of cells, increment the steps by 1 to reach to next level.
                    steps++;
                }

                // If we did not reach all houses, then any cell visited also cannot reach all houses.
                // Set all cells visted to 2 so we do not check them again and return MAX_VALUE.
                if (housesReached != totalHouses) {
                    for (row = 0; row < rows; row++) {
                        for (col = 0; col < cols; col++) {
                            if (grid[row][col] == 0 && vis[row][col]) {
                                grid[row][col] = 2;
                            }
                        }
                    }
                    return Integer.MAX_VALUE;
                }

                // If we have reached all houses then return the total distance calculated.
                return distanceSum;
            }

            public int shortestDistance(int[][] grid) {
                // 3. 给 minDistance 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int minDistance = Integer.MAX_VALUE;
                int rows = grid.length;
                int cols = grid[0].length;
                int totalHouses = 0;

                for (int row = 0; row < rows; ++row) {
                    for (int col = 0; col < cols; ++col) {
                        if (grid[row][col] == 1) {
                            // 4. 样例 1 中，观察本行执行后 totalHouses 的变化（节选）  1 → 2 → 3。
                            totalHouses++;
                        }
                    }
                }

                // Find the min distance sum for each empty cell.
                for (int row = 0; row < rows; ++row) {
                    for (int col = 0; col < cols; ++col) {
                        if (grid[row][col] == 0) {
                            minDistance = Math.min(minDistance, bfs(grid, row, col, totalHouses));
                        }
                    }
                }

                // If it is impossible to reach all houses from any empty cell, then return -1.
                if (minDistance == Integer.MAX_VALUE) {
                    return -1;
                }

                return minDistance;
            }
        };
    }


    /**
     * 解法 3 · 广度优先搜索
     * 时间 O(m^2n^2)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/317.%20Shortest%20Distance%20from%20All%20Buildings
     */
    public static class Method3 {
        public static class Solution {
          public int shortestDistance(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            final int nBuildings = getBuildingsCount(grid);
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;
            // dist[i][j] := the total distance of grid[i][j] (0) to reach all the
            // buildings (1)
            int[][] dist = new int[m][n];
            // reachCount[i][j] := the number of buildings (1) grid[i][j] (0) can reach
            int[][] reachCount = new int[m][n];

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                if (grid[i][j] == 1) // BFS from this building.
                  if (!bfs(grid, i, j, dist, reachCount, nBuildings))
                    return -1;

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                if (reachCount[i][j] == nBuildings)
                  // 2. ans 是滚动维护的历史最小值。新候选 dist[i][j] 不能改进时保留原值。
                  ans = Math.min(ans, dist[i][j]);

            return ans == Integer.MAX_VALUE ? -1 : ans;
          }

          private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

          private boolean bfs(int[][] grid, int row, int col, int[][] dist, int[][] reachCount,
                              int nBuildings) {
            final int m = grid.length;
            final int n = grid[0].length;
            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>(List.of(new Pair<>(row, col)));
            boolean[][] seen = new boolean[m][n];
            // 3. 记录已访问的位置 row, col。若其他路径也能到达这里，需要判断标记的有效期。
            seen[row][col] = true;
            int seenBuildings = 1;

            for (int step = 1; !q.isEmpty(); ++step)
              for (int sz = q.size(); sz > 0; --sz) {
                final int i = q.peek().getKey();
                final int j = q.poll().getValue();
                for (int[] dir : DIRS) {
                  final int x = i + dir[0];
                  final int y = j + dir[1];
                  if (x < 0 || x == m || y < 0 || y == n)
                    continue;
                  if (seen[x][y])
                    continue;
                  seen[x][y] = true;
                  if (grid[x][y] == 0) {
                    dist[x][y] += step;
                    ++reachCount[x][y];
                    q.offer(new Pair<>(x, y));
                  } else if (grid[x][y] == 1) {
                    ++seenBuildings;
                  }
                }
              }

            return seenBuildings == nBuildings;
          }

          private int getBuildingsCount(int[][] grid) {
            int buildingCount = 0;
            for (int[] row : grid)
              for (final int cell : row)
                if (cell == 1)
                  ++buildingCount;
            return buildingCount;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(317, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":317,\"name\":\"shortestDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,2,0,1],[0,0,0,0,0],[0,0,1,0,0]]],\"expected\":7},{\"inputs\":[[[1,0]]],\"expected\":1},{\"inputs\":[[[1]]],\"expected\":-1}]}";
}
