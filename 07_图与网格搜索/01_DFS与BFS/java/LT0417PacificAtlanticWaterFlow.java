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
 * LeetCode 417 · 太平洋大西洋水流问题 / Pacific Atlantic Water Flow · Medium
 * 配套笔记  ../LT_0417_图与网格搜索_太平洋大西洋水流问题.md
 * 从两片海岸反向走向不低的格子，取两次可达集合的交集。
 * 手算样例 2（参数列表 → 参考结果）  [[[1]]] → [[0,0]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #240
 * https://leetcode.cn/problems/pacific-atlantic-water-flow/
 * BFS、深度优先搜索、枚举所有候选 (回溯) (Time Limit Exceeded)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0417.Pacific%20Atlantic%20Water%20Flow/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
 */
public class LT0417PacificAtlanticWaterFlow {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        return new Method1.Solution().pacificAtlantic(heights);
    }

    public List<List<Integer>> pacificAtlanticV2(int[][] heights) {
        return new Method2.Solution().pacificAtlantic(heights);
    }

    public List<List<Integer>> pacificAtlanticV3(int[][] heights) {
        return new Method3.Solution().pacificAtlantic(heights);
    }

    /**
     * 解法 1 · BFS
     * 从每个格子沿下降路径流向海洋，同一格子会被反复搜索。 $m,n≤ 200$，正向搜索重复过多。 水往低处流的逆过程，是从海洋向「高度不低于当前」的格子爬。从太平洋、大西洋的边界分别 BFS，两份访问集合的交即为答案。 逆流时邻格高度需 $≥$ 当前高度；从边界出发保证到达的格子一定能流回对应海洋。 我们可以从太平洋和大西洋的边界出发，分别进行广度优先搜索（BFS），找到所有能够流向太平洋和大西洋的单元格。最后，我们取两个结果的交集，即为既能流向太平洋又能流向大西洋的单元格。 具体地，我们定义一个队列 $q_1$ 来存储所有与太平洋相邻的单元格，并定义一个布尔矩阵 $vis_1$ 来记录哪些单元格能够流向太平洋。类似地，我们定义队列 $q_2$ 和布尔矩阵 $vis_2$ 来处理大西洋。初始时，我们将所有与太平洋相邻的单元格加入队列 $q_1$，并将它们在 $vis_1$ 中标记为已访问。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0417.Pacific%20Atlantic%20Water%20Flow/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> pacificAtlantic(int[][] heights) {
                // 从每个格子沿下降路径流向海洋，同一格子会被反复搜索。 m,n\le 200，正向搜索重复过多。 水往低处流的逆过程，是从海洋向「高度不低于当前」的格子爬。从太平洋、大西洋的边界分别 BFS，两份访问集合的交即为答案。 逆流时邻格高度需 \ge 当前高度；从边界出发保证到达的格子一定能流回对应海洋。
                int m = heights.length, n = heights[0].length;
                boolean[][] vis1 = new boolean[m][n];
                boolean[][] vis2 = new boolean[m][n];
                Deque<int[]> q1 = new ArrayDeque<>();
                Deque<int[]> q2 = new ArrayDeque<>();
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};

                for (int i = 0; i < m; ++i) {
                    q1.offer(new int[] {i, 0});
                    vis1[i][0] = true;
                    q2.offer(new int[] {i, n - 1});
                    vis2[i][n - 1] = true;
                }
                for (int j = 0; j < n; ++j) {
                    q1.offer(new int[] {0, j});
                    vis1[0][j] = true;
                    q2.offer(new int[] {m - 1, j});
                    vis2[m - 1][j] = true;
                }

                BiConsumer<Deque<int[]>, boolean[][]> bfs = (q, vis) -> {
                    while (!q.isEmpty()) {
                        int[] cell = q.poll();
                        int x = cell[0], y = cell[1];
                        for (int k = 0; k < 4; ++k) {
                            // 2. 样例 1 中，观察本行执行后 nx 的变化（节选）  -1 → 0 → 1 → 0。
                            int nx = x + dirs[k], ny = y + dirs[k + 1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n && !vis[nx][ny]
                                && heights[nx][ny] >= heights[x][y]) {
                                // 3. 记录已访问的位置 nx, ny。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[nx][ny] = true;
                                q.offer(new int[] {nx, ny});
                            }
                        }
                    }
                };

                bfs.accept(q1, vis1);
                bfs.accept(q2, vis2);

                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (vis1[i][j] && vis2[i][j]) {
                            ans.add(Arrays.asList(i, j));
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 深度优先搜索
     * Instead of starting DFS from every cell (slow), we reverse the thinking: A cell can reach an ocean if water can flow from that cell to the ocean (downhill/flat). Reverse it: start from the ocean borders and move uphill/flat (to neighbors with height >= current). If you can climb from the ocean to a cell, then that cell can flow down to that ocean. So we do 2 DFS runs: - From all Pacific border cells (top row + left column) …
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
     */
    public static class Method2 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private int[][] directions = {{1, 0}, {-1, 0},
                                          {0, 1}, {0, -1}};
            public List<List<Integer>> pacificAtlantic(int[][] heights) {
                int ROWS = heights.length, COLS = heights[0].length;
                boolean[][] pac = new boolean[ROWS][COLS];
                boolean[][] atl = new boolean[ROWS][COLS];

                for (int c = 0; c < COLS; c++) {
                    dfs(0, c, pac, heights);
                    dfs(ROWS - 1, c, atl, heights);
                }
                for (int r = 0; r < ROWS; r++) {
                    dfs(r, 0, pac, heights);
                    dfs(r, COLS - 1, atl, heights);
                }

                List<List<Integer>> res = new ArrayList<>();
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (pac[r][c] && atl[r][c]) {
                            res.add(Arrays.asList(r, c));
                        }
                    }
                }
                return res;
            }

            private void dfs(int r, int c, boolean[][] ocean, int[][] heights) {
                ocean[r][c] = true;
                for (int[] d : directions) {
                    // 2. 样例 1 中，观察本行执行后 nr 的变化（节选）  1 → 2 → 0 → 1。
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < heights.length &&
                        nc >= 0 && nc < heights[0].length &&
                        !ocean[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                        dfs(nr, nc, ocean, heights);
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选 (回溯) (Time Limit Exceeded)
     * For each cell, we try to see where water can flow if it starts there. Rule: water can flow from a cell to a neighbor only if the neighbor’s height is <= current height (downhill or flat). So for every (r, c): - Run DFS exploring all paths that keep going to same or lower heights. - If during DFS we ever step out of the grid: - Out of top/left boundary ⇒ it can reach the Pacific. - Out of bottom/right boundary ⇒ it can reach…
     * 时间: O(m * n * 4 ^ {m * n}) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
     */
    public static class Method3 {
        public static class Solution {
            int ROWS, COLS;
            boolean pacific, atlantic;
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

            public List<List<Integer>> pacificAtlantic(int[][] heights) {
                ROWS = heights.length;
                COLS = heights[0].length;
                List<List<Integer>> res = new ArrayList<>();

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        pacific = false;
                        atlantic = false;
                        dfs(heights, r, c, Integer.MAX_VALUE);
                        if (pacific && atlantic) {
                            // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [[0,4]] → [[0,4],[1,3]] → [[0,4],[1,3],[1,4]] → [[0,4],[1,3],[1,4],[2,2]]。
                            res.add(Arrays.asList(r, c));
                        }
                    }
                }
                return res;
            }

            private void dfs(int[][] heights, int r, int c, int prevVal) {
                if (r < 0 || c < 0) {
                    pacific = true;
                    return;
                }
                if (r >= ROWS || c >= COLS) {
                    atlantic = true;
                    return;
                }
                if (heights[r][c] > prevVal) {
                    return;
                }

                int tmp = heights[r][c];
                heights[r][c] = Integer.MAX_VALUE;
                for (int[] dir : directions) {
                    dfs(heights, r + dir[0], c + dir[1], tmp);
                    if (pacific && atlantic) {
                        break;
                    }
                }
                heights[r][c] = tmp;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(417, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":417,\"name\":\"pacificAtlantic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]],\"expected\":[[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]},{\"inputs\":[[[1]]],\"expected\":[[0,0]]}]}";
}
