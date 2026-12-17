package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.PriorityQueue;
import java.util.Objects;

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
 * LeetCode 407 · 接雨水 II / Trapping Rain Water II · Hard
 * 配套笔记  ../LT_0407_图与网格搜索_接雨水_II.md
 * 二维无法独立预处理两侧，最小堆维护外边界。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]] → 4
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #506
 * https://leetcode.cn/problems/trapping-rain-water-ii/
 * 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0407.Trapping%20Rain%20Water%20II/README.md
 */
public class LT0407TrappingRainWaterII {
    public int trapRainWater(int[][] heightMap) {
        return new Method1.Solution().trapRainWater(heightMap);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 一维接雨水可用左右最高柱，二维无法用两根指针。水从边界溢出，某格最终水位由「从边界进入的最低瓶颈」决定。 把边界高度放入小根堆并向内扩展：弹出当前最低围栏 $h$，邻格若更矮则积 $h-height$，再以 $max(h,height)$ 作为新围栏入堆。 小根堆保证先处理最矮瓶颈，水位单调不降，每个格子只入堆一次。 接雨水问题的变种，由于矩阵的边界上的高度是确定的，因此可以将矩阵的边界上的高度加入优先队列，然后从优先队列中取出最小的高度，然后将其四周的高度与其比较，如果四周的高度小于当前高度，则可以接雨水，接雨水的体积为当前高度减去四周的高度，然后将较大的高度加入优先队列，重复上述过程，直到优先队列为空。
     * 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0407.Trapping%20Rain%20Water%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int trapRainWater(int[][] heightMap) {
                // 一维接雨水可用左右最高柱，二维无法用两根指针。水从边界溢出，某格最终水位由「从边界进入的最低瓶颈」决定。 把边界高度放入小根堆并向内扩展：弹出当前最低围栏 h，邻格若更矮则积 h-height，再以 \max(h,height) 作为新围栏入堆。 小根堆保证先处理最矮瓶颈，水位单调不降，每个格子只入堆一次。
                int m = heightMap.length, n = heightMap[0].length;
                boolean[][] vis = new boolean[m][n];
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                            pq.offer(new int[] {heightMap[i][j], i, j});
                            // 1. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[i][j] = true;
                        }
                    }
                }
                int ans = 0;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!pq.isEmpty()) {
                    int[] p = pq.poll();
                    for (int k = 0; k < 4; ++k) {
                        int x = p[1] + dirs[k], y = p[2] + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                            ans += Math.max(0, p[0] - heightMap[x][y]);
                            // 3. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[x][y] = true;
                            pq.offer(new int[] {Math.max(p[0], heightMap[x][y]), x, y});
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 堆、哈希集合
     * 时间 O(mnlog mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/407.%20Trapping%20Rain%20Water%20II
     */
    public static class Method2 {
        public static class Solution {
          public int trapRainWater(int[][] heightMap) {
            // h := heightMap[i][j] or the height after filling water
            record T(int i, int j, int h) {}
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = heightMap.length;
            final int n = heightMap[0].length;
            int ans = 0;
            Queue<T> minHeap = new PriorityQueue<>(Comparator.comparingInt(T::h));
            boolean[][] seen = new boolean[m][n];

            for (int i = 0; i < m; ++i) {
              minHeap.offer(new T(i, 0, heightMap[i][0]));
              minHeap.offer(new T(i, n - 1, heightMap[i][n - 1]));
              // 1. 记录已访问的位置 i, 0。若其他路径也能到达这里，需要判断标记的有效期。
              seen[i][0] = true;
              seen[i][n - 1] = true;
            }

            for (int j = 1; j < n - 1; ++j) {
              minHeap.offer(new T(0, j, heightMap[0][j]));
              minHeap.offer(new T(m - 1, j, heightMap[m - 1][j]));
              // 2. 记录已访问的位置 0, j。若其他路径也能到达这里，需要判断标记的有效期。
              seen[0][j] = true;
              seen[m - 1][j] = true;
            }

            while (!minHeap.isEmpty()) {
              final int i = minHeap.peek().i;
              final int j = minHeap.peek().j;
              final int h = minHeap.poll().h;
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == m || y < 0 || y == n)
                  continue;
                if (seen[x][y])
                  continue;
                if (heightMap[x][y] < h) {
                  // 3. 本轮对 ans 的贡献是 h - heightMap[x][y]。手推时保留累加前后的两个值，检查是否多算了一次。
                  ans += h - heightMap[x][y];
                  minHeap.offer(new T(x, y, h)); // Fill water in grid[x][y].
                } else {
                  minHeap.offer(new T(x, y, heightMap[x][y]));
                }
                seen[x][y] = true;
              }
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * N 个格子按最低边界从堆中推进，O(N log N) 时间、O(N) 辅助。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0407_trapping_rain_water_ii/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static class Cell implements Comparable<Cell> {
                private int row;
                private int col;
                private int value;

                public Cell(int r, int c, int v) {
                    this.row = r;
                    this.col = c;
                    this.value = v;
                }

                @Override
                public int compareTo(Cell other) {
                    return Integer.compare(value, other.value);
                }

                @Override
                public boolean equals(Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null || getClass() != o.getClass()) {
                        return false;
                    }
                    Cell cell = (Cell) o;
                    return row == cell.row && col == cell.col && value == cell.value;
                }

                @Override
                public int hashCode() {
                    return Objects.hash(row, col, value);
                }
            }

            private int water;
            private boolean[][] visited1;

            public int trapRainWater(int[][] heightMap) {
                if (heightMap.length == 0) {
                    return 0;
                }
                PriorityQueue<Cell> walls = new PriorityQueue<>();
                water = 0;
                visited1 = new boolean[heightMap.length][heightMap[0].length];
                int rows = heightMap.length;
                int cols = heightMap[0].length;
                // build wall
                for (int c = 0; c < cols; c++) {
                    walls.add(new Cell(0, c, heightMap[0][c]));
                    walls.add(new Cell(rows - 1, c, heightMap[rows - 1][c]));
                    visited1[0][c] = true;
                    visited1[rows - 1][c] = true;
                }
                for (int r = 1; r < rows - 1; r++) {
                    walls.add(new Cell(r, 0, heightMap[r][0]));
                    walls.add(new Cell(r, cols - 1, heightMap[r][cols - 1]));
                    visited1[r][0] = true;
                    visited1[r][cols - 1] = true;
                }
                // end build wall
                while (!walls.isEmpty()) {
                    Cell min = walls.poll();
                    visit(heightMap, min, walls);
                }
                return water;
            }

            private void visit(int[][] height, Cell start, PriorityQueue<Cell> walls) {
                fill(height, start.row + 1, start.col, walls, start.value);
                fill(height, start.row - 1, start.col, walls, start.value);
                fill(height, start.row, start.col + 1, walls, start.value);
                fill(height, start.row, start.col - 1, walls, start.value);
            }

            private void fill(int[][] height, int row, int col, PriorityQueue<Cell> walls, int min) {
                if (((row >= 0 && col >= 0) && (row < height.length && col < height[0].length))
                        && !visited1[row][col]) {
                    if (height[row][col] >= min) {
                        walls.add(new Cell(row, col, height[row][col]));
                        visited1[row][col] = true;
                    } else {
                        // 样例 1 中，观察本行执行后 water 的变化（节选）  2 → 3 → 4。
                        water += min - height[row][col];
                        visited1[row][col] = true;
                        fill(height, row + 1, col, walls, min);
                        fill(height, row - 1, col, walls, min);
                        fill(height, row, col + 1, walls, min);
                        fill(height, row, col - 1, walls, min);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(407, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":407,\"name\":\"trapRainWater\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]],\"expected\":4},{\"inputs\":[[[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]],\"expected\":10}]}";
}
