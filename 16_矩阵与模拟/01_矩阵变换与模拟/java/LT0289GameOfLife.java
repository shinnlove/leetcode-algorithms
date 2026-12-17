package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 289 · 生命游戏 / Game of Life · Medium
 * 配套笔记  ../LT_0289_矩阵与模拟_生命游戏.md
 * 同时更新需在单个整数中保留旧态与新态。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,0],[0,0,1],[1,1,1],[0,0,0]]] → [[0,0,0],[1,0,1],[0,1,1],[0,1,0]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #229
 * https://leetcode.cn/problems/game-of-life/
 * 原地标记、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0289.Game%20of%20Life/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/289.%20Game%20of%20Life
 */
public class LT0289GameOfLife {
    public void gameOfLife(int[][] board) {
        new Method1.Solution().gameOfLife(board);
    }

    public void gameOfLifeV2(int[][] board) {
        new Method2.Solution().gameOfLife(board);
    }

    /**
     * 解法 1 · 原地标记
     * 下一状态依赖当前八邻，若当场改写会污染尚未处理的格子。可用中间状态：活变死记 $2$，死变活记 $-1$，统计邻居时仍把正数视为活。 扫完后再把 $2$ 落成 $0$、 $-1$ 落成 $1$，从而原地完成。 我们不妨定义两个新的状态，其中状态 $2$ 表示活细胞在下一个状态转为死细胞，状态 $-1$ 表示死细胞在下一个状态转为活细胞。那么，对于当前遍历到的格子，如果格子大于 $0$，就表示当前格子是活细胞，否则就是死细胞。 因此，我们可以遍历整个面板，对于每个格子，统计其周围的活细胞数目，用变量 $live$ 表示。如果当前格子是活细胞，那么当 $live \lt 2$ 或者 $live \gt 3$ 时，当前格子的下一个状态是死细胞，即状态 $2$；如果当前格子是死细胞，那么当 $live = 3$ 时，当前格子的下一个状态是活细胞，即状态 $-1$。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是面板的行数和列数。我们需要遍历整个面板。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0289.Game%20of%20Life/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void gameOfLife(int[][] board) {
                // 下一状态依赖当前八邻，若当场改写会污染尚未处理的格子。可用中间状态：活变死记 2，死变活记 -1，统计邻居时仍把正数视为活。 扫完后再把 2 落成 0、 -1 落成 1，从而原地完成。
                int m = board.length, n = board[0].length;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 样例 1 中，观察本行执行后 live 的变化（节选）  0 → -1 → 0 → 0。
                        int live = -board[i][j];
                        for (int x = i - 1; x <= i + 1; ++x) {
                            for (int y = j - 1; y <= j + 1; ++y) {
                                if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] > 0) {
                                    ++live;
                                }
                            }
                        }
                        if (board[i][j] == 1 && (live < 2 || live > 3)) {
                            board[i][j] = 2;
                        }
                        if (board[i][j] == 0 && live == 3) {
                            board[i][j] = -1;
                        }
                    }
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (board[i][j] == 2) {
                            board[i][j] = 0;
                        } else if (board[i][j] == -1) {
                            board[i][j] = 1;
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 最低位保留上一代状态，邻居计数只读最低位。将下一代写进高一位，全盘处理后统一右移一位提交。
     * 时间 O(mn)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/289.%20Game%20of%20Life
     */
    public static class Method2 {
        public static class Solution {
          public void gameOfLife(int[][] board) {
            final int m = board.length;
            final int n = board[0].length;

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j) {
                int ones = 0;
                for (int x = Math.max(0, i - 1); x < Math.min(m, i + 2); ++x)
                  for (int y = Math.max(0, j - 1); y < Math.min(n, j + 2); ++y)
                    ones += board[x][y] & 1;
                // Any live cell with two or three live neighbors lives on to the next
                // generation.
                if (board[i][j] == 1 && (ones == 3 || ones == 4))
                  board[i][j] |= 0b10;
                // Any dead cell with exactly three live neighbors becomes a live cell,
                // as if by reproduction.
                if (board[i][j] == 0 && ones == 3)
                  board[i][j] |= 0b10;
              }

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                board[i][j] >>= 1;
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0201_0300/s0289_game_of_life/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public void gameOfLife(int[][] board) {
                int m = board.length;
                int n = board[0].length;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        int lives = lives(board, i, j, m, n);
                        if (board[i][j] == 0 && lives == 3) {
                            board[i][j] = 2;
                        } else if (board[i][j] == 1 && (lives == 2 || lives == 3)) {
                            board[i][j] = 3;
                        }
                    }
                }
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        board[i][j] >>= 1;
                    }
                }
            }

            private int lives(int[][] board, int i, int j, int m, int n) {
                int lives = 0;
                for (int r = Math.max(0, i - 1); r <= Math.min(m - 1, i + 1); r++) {
                    for (int c = Math.max(0, j - 1); c <= Math.min(n - 1, j + 1); c++) {
                        // 样例 1 中，观察本行执行后 lives 的变化（节选）  0 → 1 → 1 → 1。
                        lives += board[r][c] & 1;
                    }
                }
                lives -= board[i][j] & 1;
                return lives;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(289, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":289,\"name\":\"gameOfLife\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,0],[0,0,1],[1,1,1],[0,0,0]]],\"expected\":[[0,0,0],[1,0,1],[0,1,1],[0,1,0]]},{\"inputs\":[[[1,1],[1,0]]],\"expected\":[[1,1],[1,1]]}]}";
}
