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
 * LeetCode 463 · 岛屿的周长 / Island Perimeter · Easy
 * 配套笔记  ../LT_0463_图与网格搜索_岛屿的周长.md
 * 改为计算陆地与水或边界接触的边数。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]] → 16
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #558
 * https://leetcode.cn/problems/island-perimeter/
 * 题解实现、深度优先搜索、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0463.Island%20Perimeter/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/island-perimeter.md
 */
public class LT0463IslandPerimeter {
    public int islandPerimeter(int[][] grid) {
        return new Method1.Solution().islandPerimeter(grid);
    }

    public int islandPerimeterV2(int[][] grid) {
        return new Method2.Solution().islandPerimeter(grid);
    }

    public int islandPerimeterV3(int[][] grid) {
        return new Method3.Solution().islandPerimeter(grid);
    }

    /**
     * 解法 1 · 为暴露的网格边计数
     * 岛屿四连通，周长是陆地边减去与邻格共享的边。对每个陆地查四邻需要处理边界。 每块陆地先加 $4$；若下方或右方也是陆地，这条边被共享两次，减 $2$。只看下与右，每条内部边恰好统计一次。 不必建图或 DFS，一次网格扫描即得周长。
     * 每个格子进行常数次邻域检查或旋转映射。时间 O(mn)，直接比较时辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0463.Island%20Perimeter/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int islandPerimeter(int[][] grid) {
                int ans = 0;
                int m = grid.length;
                int n = grid[0].length;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        if (grid[i][j] == 1) {
                            // 1. 本轮对 ans 的贡献是 4。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += 4;
                            if (i < m - 1 && grid[i + 1][j] == 1) {
                                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 6 → 10。
                                ans -= 2;
                            }
                            if (j < n - 1 && grid[i][j + 1] == 1) {
                                ans -= 2;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * The perimeter of an island comes from the edges of land cells that touch either water or the grid boundary. Using DFS, we can traverse all connected land cells starting from any land cell. Each time we step outside the grid or hit water, we've found one edge of the perimeter. By recursively exploring in all four directions and counting these boundary crossings, we accumulate the total perimeter.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/island-perimeter.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] grid;
            private boolean[][] visited;
            private int rows, cols;

            public int islandPerimeter(int[][] grid) {
                this.grid = grid;
                this.rows = grid.length;
                this.cols = grid[0].length;
                this.visited = new boolean[rows][cols];

                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        if (grid[i][j] == 1) {
                            return dfs(i, j);
                        }
                    }
                }
                return 0;
            }

            private int dfs(int i, int j) {
                if (i < 0 || j < 0 || i >= rows ||
                    j >= cols || grid[i][j] == 0) {
                    return 1;
                }
                if (visited[i][j]) {
                    return 0;
                }

                // 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                visited[i][j] = true;
                return dfs(i, j + 1) + dfs(i + 1, j) +
                       dfs(i, j - 1) + dfs(i - 1, j);
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * BFS offers a level-by-level traversal of the island. Starting from any land cell, we explore its neighbors using a queue. The key observation remains the same: each neighbor that is water or out of bounds contributes one unit to the perimeter. By processing each land cell once and checking its four directions, we count all perimeter edges.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/island-perimeter.md
     */
    public static class Method3 {
        public static class Solution {
            public int islandPerimeter(int[][] grid) {
                int rows = grid.length, cols = grid[0].length;
                boolean[][] visited = new boolean[rows][cols];
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        if (grid[i][j] == 1) {
                            Queue<int[]> queue = new LinkedList<>();
                            queue.offer(new int[]{i, j});
                            // 2. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                            visited[i][j] = true;
                            int perimeter = 0;

                            while (!queue.isEmpty()) {
                                int[] cell = queue.poll();
                                int x = cell[0], y = cell[1];

                                for (int[] dir : directions) {
                                    // 3. 样例 1 中，观察本行执行后 nx 的变化（节选）  0 → 1 → 0 → -1。
                                    int nx = x + dir[0], ny = y + dir[1];
                                    if (nx < 0 || ny < 0 || nx >= rows ||
                                        ny >= cols || grid[nx][ny] == 0) {
                                        perimeter++;
                                    } else if (!visited[nx][ny]) {
                                        // 4. 记录已访问的位置 nx, ny。若其他路径也能到达这里，需要判断标记的有效期。
                                        visited[nx][ny] = true;
                                        queue.offer(new int[]{nx, ny});
                                    }
                                }
                            }
                            return perimeter;
                        }
                    }
                }
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(463, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":463,\"name\":\"islandPerimeter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]],\"expected\":16},{\"inputs\":[[[1]]],\"expected\":4},{\"inputs\":[[[1,0]]],\"expected\":4}]}";
}
