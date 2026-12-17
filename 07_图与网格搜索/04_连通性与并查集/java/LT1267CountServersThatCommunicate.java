package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1267 · 统计参与通信的服务器 / Count Servers that Communicate · Medium
 * 配套笔记  ../LT_1267_图与网格搜索_统计参与通信的服务器.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,1]]] → 0
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #741
 * https://leetcode.cn/problems/count-servers-that-communicate/
 * 计数、Iteration (空间压缩)、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1267.Count%20Servers%20that%20Communicate/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-servers-that-communicate.md
 */
public class LT1267CountServersThatCommunicate {
    public int countServers(int[][] grid) {
        return new Method1.Solution().countServers(grid);
    }

    public int countServersV2(int[][] grid) {
        return new Method2.Solution().countServers(grid);
    }

    public int countServersV3(int[][] grid) {
        return new Method3.Solution().countServers(grid);
    }

    /**
     * 解法 1 · 计数
     * 能通信当且仅当同行或同列还有另一台服务器。 $m,n ≤ 250$，先统计每行每列台数，再扫每个服务器：所在行或列计数大于 $1$ 则计入。两次遍历，额外 $O(m+n)$。 我们可以统计每一行、每一列的服务器数量，然后遍历每个服务器，若当前服务器所在的行或者列的服务器数量超过 $1$，说明当前服务器满足条件，结果加 $1$。 遍历结束后，返回结果即可。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1267.Count%20Servers%20that%20Communicate/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countServers(int[][] grid) {
                // 能通信当且仅当同行或同列还有另一台服务器。 m,n \le 250，先统计每行每列台数，再扫每个服务器：所在行或列计数大于 1 则计入。两次遍历，额外 O(m+n)。
                int m = grid.length, n = grid[0].length;
                int[] row = new int[m];
                int[] col = new int[n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        row[i] += grid[i][j];
                        col[j] += grid[i][j];
                    }
                }
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1 && (row[i] > 1 || col[j] > 1)) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 迭代推进 (空间压缩)
     * We can avoid using extra arrays by processing rows and columns separately and using the grid itself to mark processed servers. First, we process all rows with multiple servers and mark those servers. Then, we process columns and only count unmarked servers in columns with multiple servers. The marking prevents double counting servers that belong to both a communicating row and column.
     * 时间: O(m * n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-servers-that-communicate.md
     */
    public static class Method2 {
        public static class Solution {
            public int countServers(int[][] grid) {
                int res = 0;
                int ROWS = grid.length, COLS = grid[0].length;

                // Rows
                for (int r = 0; r < ROWS; r++) {
                    int rowSum = 0;
                    for (int c = 0; c < COLS; c++) {
                        // 1. 样例 1 中，观察本行执行后 rowSum 的变化（节选）  1 → 1 → 0 → 1。
                        rowSum += grid[r][c];
                    }
                    if (rowSum <= 1) continue;
                    // 2. 本轮对 res 的贡献是 rowSum。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += rowSum;
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] == 1) grid[r][c] = -1; // Mark
                    }
                }

                // Cols
                for (int c = 0; c < COLS; c++) {
                    int colSum = 0, unmarked = 0;
                    for (int r = 0; r < ROWS; r++) {
                        colSum += Math.abs(grid[r][c]);
                        if (grid[r][c] > 0) unmarked++;
                        else if (grid[r][c] < 0) grid[r][c] = 1; // Unmark
                    }
                    if (colSum >= 2) res += unmarked;
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * A server can communicate if there is at least one other server in the same row or column. For each server, we can directly check its entire row and column to see if any other server exists. If we find at least one, this server counts toward our result.
     * 时间: O(m * n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-servers-that-communicate.md
     */
    public static class Method3 {
        public static class Solution {
            public int countServers(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                int res = 0;

                for (int r = 0; r < m; r++) {
                    for (int c = 0; c < n; c++) {
                        if (grid[r][c] == 0) continue;

                        boolean found = false;
                        for (int col = 0; col < n; col++) {
                            if (col != c && grid[r][col] == 1) {
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            for (int row = 0; row < m; row++) {
                                if (row != r && grid[row][c] == 1) {
                                    found = true;
                                    break;
                                }
                            }
                        }

                        if (found) res++;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1267, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1267,\"name\":\"countServers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0],[0,1]]],\"expected\":0},{\"inputs\":[[[1,0],[1,1]]],\"expected\":3},{\"inputs\":[[[1,1,0,0],[0,0,1,0],[0,0,1,0],[0,0,0,1]]],\"expected\":4}]}";
}
