package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;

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
 * LeetCode 980 · 不同路径 III / Unique Paths III · Hard
 * 配套笔记  ../LT_0980_回溯_不同路径_III.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,0,0],[0,0,0,0],[0,0,2,-1]]] → 2
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #671
 * https://leetcode.cn/problems/unique-paths-iii/
 * 回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0980.Unique%20Paths%20III/README.md
 */
public class LT0980UniquePathsIII {
    public int uniquePathsIII(int[][] grid) {
        return new Method1.Solution().uniquePathsIII(grid);
    }

    /**
     * 解法 1 · 回溯
     * 从起点走到终点且途经每一个无障碍格恰好一次。格子至多 $20$，可回溯。先统计空格并定位起点，DFS 四向扩展，用访问集合避免重复；落到终点时仅当步数等于空格数加一才计一条路径。 我们可以先遍历整个网格，找出起点 $(x, y)$，并且统计空白格的数量 $cnt$。 接下来，我们可以从起点开始搜索，得到所有的路径数。我们设计一个函数 $dfs(i, j, k)$ 表示从 $(i, j)$ 出发，且当前已经走过的单元格数量为 $k$ 的路径数。 在函数中，我们首先判断当前单元格是否为终点，如果是，则判断 $k$ 是否等于 $cnt + 1$，如果是，则说明当前路径是一条有效路径，返回 $1$，否则返回 $0$。 如果当前单元格不是终点，则我们枚举当前单元格的上下左右四个邻接单元格，如果邻接单元格未被访问过，则我们将该邻接单元格标记为已访问，然后继续搜索从该邻接单元格出发的路径数，搜索完成后，我们再将该邻接单元格标记为未访问。
     * 时间复杂度 O(3^{mn})，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0980.Unique%20Paths%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int cnt;
            private int[][] grid;
            private boolean[][] vis;

            public int uniquePathsIII(int[][] grid) {
                // 从起点走到终点且途经每一个无障碍格恰好一次。格子至多 20，可回溯。先统计空格并定位起点，DFS 四向扩展，用访问集合避免重复；落到终点时仅当步数等于空格数加一才计一条路径。
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                int x = 0, y = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 0) {
                            ++cnt;
                        } else if (grid[i][j] == 1) {
                            x = i;
                            y = j;
                        }
                    }
                }
                vis = new boolean[m][n];
                // 1. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                vis[x][y] = true;
                return dfs(x, y, 0);
            }

            private int dfs(int i, int j, int k) {
                if (grid[i][j] == 2) {
                    return k == cnt + 1 ? 1 : 0;
                }
                int ans = 0;
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int h = 0; h < 4; ++h) {
                    int x = i + dirs[h], y = j + dirs[h + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] && grid[x][y] != -1) {
                        vis[x][y] = true;
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 0 → 0。
                        ans += dfs(x, y, k + 1);
                        vis[x][y] = false;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 回溯
     * N 个可用格。无缓存回溯可用 O(4^N) 时间、O(N) 路径空间作上界；缓存已访问掩码最多 O(N·2^N) 状态。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0980_unique_paths_iii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private final int[] row = {0, 0, 1, -1};
            private final int[] col = {1, -1, 0, 0};

            private int isSafe(int[][] grid, int rows, int cols, int i, int j) {
                if (i < 0 || j < 0 || i >= rows || j >= cols || grid[i][j] == -1) {
                    return 0;
                }
                if (grid[i][j] == 2) {
                    for (int l = 0; l < rows; l++) {
                        for (int m = 0; m < cols; m++) {
                            if (grid[l][m] == 0) {
                                /* Return 0 if all zeros in the path are not covered */
                                return 0;
                            }
                        }
                    }
                    /* Return 1, as we covered all zeros in the path */
                    return 1;
                }
                /* mark as visited */
                grid[i][j] = -1;
                int result = 0;
                for (int k = 0; k < 4; k++) {
                    /* travel in all four directions (up,down,right,left) */
                    result = result + isSafe(grid, rows, cols, (i + row[k]), (j + col[k]));
                }
                /* Mark unvisited again to backtrack */
                grid[i][j] = 0;
                return result;
            }

            public int uniquePathsIII(int[][] grid) {
                int rows = grid.length;
                int cols = grid[0].length;
                int result = 0;
                for (int k = 0; k < rows; k++) {
                    for (int m = 0; m < cols; m++) {
                        if (grid[k][m] == 1) {
                            /* find indexes where 1 is located and start covering paths */
                            result = isSafe(grid, rows, cols, k, m);
                            break;
                        }
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(980, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":980,\"name\":\"uniquePathsIII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,0,0],[0,0,0,0],[0,0,2,-1]]],\"expected\":2},{\"inputs\":[[[1,0,0,0],[0,0,0,0],[0,0,0,2]]],\"expected\":4},{\"inputs\":[[[0,1],[2,0]]],\"expected\":0}]}";
}
