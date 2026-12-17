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
 * LeetCode 130 · 被围绕的区域 / Surrounded Regions · Medium
 * 配套笔记  ../LT_0130_图与网格搜索_被围绕的区域.md
 * 从边界保留未被包围的区域。
 * 手算样例 2（参数列表 → 参考结果）  [[["X"]]] → [["X"]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #125
 * https://leetcode.cn/problems/surrounded-regions/
 * DFS、并查集、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0130.Surrounded%20Regions/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/surrounded-regions.md
 */
public class LT0130SurroundedRegions {
    public void solve(char[][] board) {
        new Method1.Solution().solve(board);
    }

    public void solveV2(char[][] board) {
        new Method2.Solution().solve(board);
    }

    public void solveV3(char[][] board) {
        new Method3.Solution().solve(board);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(i, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 被包围的 `'O'` 要改成 `'X'`，与边界连通的 `'O'` 必须保留。 $m,n≤ 200$。从内部出发判断「是否被围住」要处理整片连通块，且边界情况容易漏。 与其找被围住的，不如标记与边界相连的：从四条边上的 `'O'` 做 DFS，能走到的都先改成占位，其余 `'O'` 一律变成 `'X'`，占位再改回 `'O'`。 我们可以从矩阵的边界开始，将矩阵边界上的每个 `O` 作为起始点，开始进行深度优先搜索。将搜索到的 `O` 全部替换成 `.`。 然后我们再遍历这个矩阵，对于每个位置： - 如果是 `.`，则替换成 `O`； - 否则如果是 `O`，则替换成 `X`。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0130.Surrounded%20Regions/README.md
     */
    public static class Method1 {
        public static class Solution {
            // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private char[][] board;
            private int m;
            private int n;

            public void solve(char[][] board) {
                // 被包围的 'O' 要改成 'X'，与边界连通的 'O' 必须保留。 m,n\le 200。从内部出发判断「是否被围住」要处理整片连通块，且边界情况容易漏。 与其找被围住的，不如标记与边界相连的：从四条边上的 'O' 做 DFS，能走到的都先改成占位，其余 'O' 一律变成 'X'，占位再改回 'O'。
                m = board.length;
                n = board[0].length;
                this.board = board;
                for (int i = 0; i < m; ++i) {
                    dfs(i, 0);
                    dfs(i, n - 1);
                }
                for (int j = 0; j < n; ++j) {
                    dfs(0, j);
                    dfs(m - 1, j);
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (board[i][j] == '.') {
                            board[i][j] = 'O';
                        } else if (board[i][j] == 'O') {
                            board[i][j] = 'X';
                        }
                    }
                }
            }

            private void dfs(int i, int j) {
                if (i < 0 || i >= m || j < 0 || j >= n || board[i][j] != 'O') {
                    return;
                }
                board[i][j] = '.';
                for (int k = 0; k < 4; ++k) {
                    dfs(i + dirs[k], j + dirs[k + 1]);
                }
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * 方法一用 DFS 染色区分「与边界连通」。并查集把相邻 `'O'` 连成块，并另设一个超级节点连上所有边界 `'O'`。最后不与超级节点同根的 `'O'` 即被包围。避免递归栈，连通关系更直观。 我们也可以使用并查集，将矩阵边界上的每个 `O` 与一个超级节点 $m × n$ 相连，将矩阵中的每个 `O` 与其上下左右的 `O` 相连。 然后我们遍历这个矩阵，对于每个位置，如果是 `O`，并且其与超级节点不相连，则将其替换成 `X`。
     * 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数， α 是阿克曼函数的反函数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0130.Surrounded%20Regions/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] p;

            public void solve(char[][] board) {
                // 方法一用 DFS 染色区分「与边界连通」。并查集把相邻 'O' 连成块，并另设一个超级节点连上所有边界 'O'。最后不与超级节点同根的 'O' 即被包围。避免递归栈，连通关系更直观。
                int m = board.length;
                int n = board[0].length;
                p = new int[m * n + 1];
                for (int i = 0; i < p.length; ++i) {
                    p[i] = i;
                }
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (board[i][j] == 'O') {
                            if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                                p[find(i * n + j)] = find(m * n);
                            } else {
                                for (int k = 0; k < 4; ++k) {
                                    int x = i + dirs[k];
                                    int y = j + dirs[k + 1];
                                    if (board[x][y] == 'O') {
                                        p[find(x * n + y)] = find(i * n + j);
                                    }
                                }
                            }
                        }
                    }
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (board[i][j] == 'O' && find(i * n + j) != find(m * n)) {
                            board[i][j] = 'X';
                        }
                    }
                }
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 3 · 广度优先搜索
     * Same idea as DFS, but we use BFS with a queue. - Any `'O'` that is connected to the border can "escape", so it should NOT be flipped. - Start BFS from all border `'O'` cells and mark every reachable `'O'` as temporary `'T'` (safe). - After that: - leftover `'O'` cells are fully surrounded → flip to `'X'` - `'T'` cells are safe → change back to `'O'`
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/surrounded-regions.md
     */
    public static class Method3 {
        public static class Solution {
            private int ROWS, COLS;
            private int[][] directions = new int[][]{
                {1, 0}, {-1, 0}, {0, 1}, {0, -1}
            };

            public void solve(char[][] board) {
                ROWS = board.length;
                COLS = board[0].length;

                capture(board);

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (board[r][c] == 'O') {
                            board[r][c] = 'X';
                        } else if (board[r][c] == 'T') {
                            board[r][c] = 'O';
                        }
                    }
                }
            }

            private void capture(char[][] board) {
                Queue<int[]> q = new LinkedList<>();
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if ((r == 0 || r == ROWS - 1 ||
                            c == 0 || c == COLS - 1) &&
                            board[r][c] == 'O') {
                            q.offer(new int[]{r, c});
                        }
                    }
                }
                while (!q.isEmpty()) {
                    int[] cell = q.poll();
                    // 样例 1 中，观察本行执行后 r 的变化（节选）  3 → 2 → 3 → 3。
                    int r = cell[0], c = cell[1];
                    if (board[r][c] == 'O') {
                        board[r][c] = 'T';
                        for (int[] direction : directions) {
                            int nr = r + direction[0], nc = c + direction[1];
                            if (nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS) {
                                q.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(130, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":130,\"name\":\"solve\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"X\",\"X\",\"X\",\"X\"],[\"X\",\"O\",\"O\",\"X\"],[\"X\",\"X\",\"O\",\"X\"],[\"X\",\"O\",\"X\",\"X\"]]],\"expected\":[[\"X\",\"X\",\"X\",\"X\"],[\"X\",\"X\",\"X\",\"X\"],[\"X\",\"X\",\"X\",\"X\"],[\"X\",\"O\",\"X\",\"X\"]]},{\"inputs\":[[[\"X\"]]],\"expected\":[[\"X\"]]}]}";
}
