package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1219 · 黄金矿工 / Path with Maximum Gold · Medium
 * 配套笔记  ../LT_1219_回溯_黄金矿工.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,6,0],[5,8,7],[0,9,0]]] → 24
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1384
 * https://leetcode.cn/problems/path-with-maximum-gold/
 * DFS、回溯 (BFS)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1219.Path%20with%20Maximum%20Gold/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-gold.md
 */
public class LT1219PathWithMaximumGold {
    public int getMaximumGold(int[][] grid) {
        return new Method1.Solution().getMaximumGold(grid);
    }

    public int getMaximumGoldV2(int[][] grid) {
        return new Method2.Solution().getMaximumGold(grid);
    }

    /**
     * 解法 1 · DFS
     * 网格至多 $15× 15$，含金格子不超过 $25$，穷举所有不重复路径可行。路径不能回头，且须从任意含金格出发取最大和。 DFS 进入格子时把金币置零表示占用，向四邻递归并累加，回溯时恢复。从每个格子启动一次，取全局最大。现场修改兼作访问标记，避免额外集合。
     * 时间复杂度 O(mn 3^k)，空间复杂度 O(mn)。其中 k 是每条路径的最大长度。由于每个格子最多只能被访问一次，因此时间复杂度不会超过 O(mn 3^k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1219.Path%20with%20Maximum%20Gold/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private int[][] grid;
            private int m;
            private int n;

            public int getMaximumGold(int[][] grid) {
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 2. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                        ans = Math.max(ans, dfs(i, j));
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == 0) {
                    return 0;
                }
                int v = grid[i][j];
                grid[i][j] = 0;
                int ans = 0;
                for (int k = 0; k < 4; ++k) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  6 → 6 → 8 → 7。
                    ans = Math.max(ans, v + dfs(i + dirs[k], j + dirs[k + 1]));
                }
                grid[i][j] = v;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 回溯 (BFS)
     * We can also solve this problem using BFS with bitmask state tracking. Each cell containing gold is assigned a unique index, and we use a bitmask to track which cells have been visited along the current path. This allows us to explore all possible paths level by level while ensuring we do not revisit any cell within the same path.
     * 时间: O(N * 3 ^ N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-gold.md
     */
    public static class Method2 {
        public static class Solution {
            public int getMaximumGold(int[][] grid) {
                int ROWS = grid.length, COLS = grid[0].length;
                int[][] index = new int[ROWS][COLS];
                int idx = 0;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] directions = {1, 0, -1, 0, 1};

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] != 0) {
                            index[r][c] = idx++;
                        }
                    }
                }

                int res = 0;
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (grid[r][c] > 0) {
                            Queue<int[]> q = new LinkedList<>();
                            q.offer(new int[]{r, c, grid[r][c], 1 << index[r][c]});

                            while (!q.isEmpty()) {
                                int[] cur = q.poll();
                                int row = cur[0], col = cur[1], gold = cur[2], mask = cur[3];
                                // 2. res 是滚动维护的历史最大值。新候选 gold 不能改进时保留原值。
                                res = Math.max(res, gold);

                                for (int i = 0; i < 4; i++) {
                                    // 3. 样例 1 中，观察本行执行后 nr 的变化（节选）  1 → 0 → -1 → 0。
                                    int nr = row + directions[i], nc = col + directions[i + 1];
                                    if (nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS && grid[nr][nc] > 0) {
                                        int newIdx = index[nr][nc];
                                        if ((mask & (1 << newIdx)) == 0) {
                                            q.offer(new int[]{nr, nc, gold + grid[nr][nc], mask | (1 << newIdx)});
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1201_1300/s1219_path_with_maximum_gold/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int maxGold = 0;

            public int getMaximumGold(int[][] grid) {
                for (int i = 0; i < grid.length; i++) {
                    for (int j = 0; j < grid[0].length; j++) {
                        if (grid[i][j] != 0) {
                            // 1. 样例 1 中，观察本行执行后 g 的变化（节选）  6 → 5 → 8 → 7。
                            int g = grid[i][j];
                            grid[i][j] = 0;
                            gold(grid, i, j, g);
                            grid[i][j] = g;
                        }
                    }
                }
                return maxGold;
            }

            private void gold(int[][] grid, int row, int col, int gold) {
                // 2. 边界自测  令 gold 恰好等于 maxGold，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (gold > maxGold) {
                    maxGold = gold;
                }
                if (row > 0 && grid[row - 1][col] != 0) {
                    int currGold = grid[row - 1][col];
                    grid[row - 1][col] = 0;
                    gold(grid, row - 1, col, gold + currGold);
                    grid[row - 1][col] = currGold;
                }
                if (col > 0 && grid[row][col - 1] != 0) {
                    int currGold = grid[row][col - 1];
                    grid[row][col - 1] = 0;
                    gold(grid, row, col - 1, gold + currGold);
                    grid[row][col - 1] = currGold;
                }
                if (row < grid.length - 1 && grid[row + 1][col] != 0) {
                    // flag=false;
                    int currGold = grid[row + 1][col];
                    grid[row + 1][col] = 0;
                    gold(grid, row + 1, col, gold + currGold);
                    grid[row + 1][col] = currGold;
                }
                if (col < grid[0].length - 1 && grid[row][col + 1] != 0) {
                    int currGold = grid[row][col + 1];
                    grid[row][col + 1] = 0;
                    gold(grid, row, col + 1, gold + currGold);
                    grid[row][col + 1] = currGold;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1219, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1219,\"name\":\"getMaximumGold\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,6,0],[5,8,7],[0,9,0]]],\"expected\":24},{\"inputs\":[[[1,0,7],[2,0,6],[3,4,5],[0,3,0],[9,0,20]]],\"expected\":28}]}";
}
