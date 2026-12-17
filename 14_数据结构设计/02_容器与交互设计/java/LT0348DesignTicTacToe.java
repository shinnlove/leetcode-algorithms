package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 348 · 设计井字棋 / Design Tic-Tac-Toe · Medium
 * 配套笔记  ../LT_0348_数据结构设计_设计井字棋.md
 * 每次只更新所在行列和两条对角线计数。
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #303
 * https://leetcode.cn/problems/design-tic-tac-toe/
 * 计数、Optimized Approach、Optimized 枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0348.Design%20Tic-Tac-Toe/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-tic-tac-toe.md
 */
public class LT0348DesignTicTacToe {
    /**
     * 解法 1 · 计数
     * 每次落子后判断胜负。扫全盘为 $O(n^2)$。一行、一列或一对角集齐 $n$ 子即胜，只需这些计数。 每位玩家维护各行、各列、两对角的棋子数。落子时对应计数加一，任一达到 $n$ 则获胜。单步 $O(1)$。 我们可以使用一个长度为 $n × 2 + 2$ 的数组来记录每个玩家在每一行、每一列、两条对角线上的棋子数。我们需要两个这样的数组，分别记录两个玩家的棋子数。 当一个玩家在某一行、某一列、某一对角线上的棋子数等于 $n$ 时，该玩家获胜。
     * 时间复杂度方面，每次落子的时间复杂度为 O(1)。空间复杂度为 O(n)，其中 n 为棋盘的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0348.Design%20Tic-Tac-Toe/README.md
     */
    public static class Method1 {
        public static class TicTacToe {
            private int n;
            private int[][] cnt;

            public TicTacToe(int n) {
                this.n = n;
                cnt = new int[2][(n << 1) + 2];
            }

            public int move(int row, int col, int player) {
                // 每次落子后判断胜负。扫全盘为 O(n^2)。一行、一列或一对角集齐 n 子即胜，只需这些计数。 每位玩家维护各行、各列、两对角的棋子数。落子时对应计数加一，任一达到 n 则获胜。单步 O(1)。
                int[] cur = cnt[player - 1];
                ++cur[row];
                ++cur[n + col];
                if (row == col) {
                    ++cur[n << 1];
                }
                if (row + col == n - 1) {
                    ++cur[n << 1 | 1];
                }
                if (cur[row] == n || cur[n + col] == n || cur[n << 1] == n || cur[n << 1 | 1] == n) {
                    return player;
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · Optimized Approach
     * Rather than storing the entire board and checking all cells in a row, column, or diagonal after each move, we can maintain running counts. By using `+1` for player 1 and `-1` for player 2, we can track the cumulative sum for each row, column, and both diagonals. A player wins when any of these sums reaches `+n` or `-n`, indicating that all `n` cells in that line belong to the same player.
     * 时间: O(1) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-tic-tac-toe.md
     */
    public static class Method2 {
        public static class TicTacToe {

            int[] rows;
            int[] cols;
            int diagonal;
            int antiDiagonal;

            public TicTacToe(int n) {
                rows = new int[n];
                cols = new int[n];
            }

            public int move(int row, int col, int player) {
                // 样例 1 中，观察本行执行后 currentPlayer 的变化（节选）  1 → -1 → 1 → -1。
                int currentPlayer = (player == 1) ? 1 : -1;

                // update currentPlayer in rows and cols arrays
                rows[row] += currentPlayer;
                cols[col] += currentPlayer;

                // update diagonal
                if (row == col) {
                    diagonal += currentPlayer;
                }

                // update anti diagonal
                if (col == (cols.length - row - 1)) {
                    antiDiagonal += currentPlayer;
                }

                int n = rows.length;
                // check if the current player wins
                if (Math.abs(rows[row]) == n ||
                        Math.abs(cols[col]) == n ||
                        Math.abs(diagonal) == n ||
                        Math.abs(antiDiagonal) == n) {
                    return player;
                }

                // No one wins
                return 0;
            }
        }
    }

    /**
     * 解法 3 · Optimized 枚举所有候选
     * In Tic-Tac-Toe, a player wins by filling an entire row, column, or diagonal. After each move, we only need to check if that specific move creates a winning condition. Instead of checking the entire board, we focus on the row and column affected by the move, and check the diagonals only if the move is on one of them.
     * 时间: O(n) 空间: O(n^2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-tic-tac-toe.md
     */
    public static class Method3 {
        public static class TicTacToe {

            private int[][] board;
            private int n;

            public TicTacToe(int n) {
                board = new int[n][n];
                this.n = n;
            }

            public int move(int row, int col, int player) {
                board[row][col] = player;
                // check if the player wins
                if ((checkRow(row, player)) ||
                    (checkColumn(col, player)) ||
                    (row == col && checkDiagonal(player)) ||
                    (col == n - row - 1 && checkAntiDiagonal(player))) {
                    return player;
                }
                // No one wins
                return 0;
            }

            private boolean checkDiagonal(int player) {
                for (int row = 0; row < n; row++) {
                    if (board[row][row] != player) {
                        return false;
                    }
                }
                return true;
            }

            private boolean checkAntiDiagonal(int player) {
                for (int row = 0; row < n; row++) {
                    if (board[row][n - row - 1] != player) {
                        return false;
                    }
                }
                return true;
            }

            private boolean checkColumn(int col, int player) {
                for (int row = 0; row < n; row++) {
                    if (board[row][col] != player) {
                        return false;
                    }
                }
                return true;
            }

            private boolean checkRow(int row, int player) {
                for (int col = 0; col < n; col++) {
                    if (board[row][col] != player) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(348, new Class<?>[]{Method1.TicTacToe.class, Method2.TicTacToe.class, Method3.TicTacToe.class}, CASES);
    }

    private static final String CASES = "{\"id\":348,\"name\":\"TicTacToe\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"TicTacToe\",\"move\",\"move\",\"move\",\"move\",\"move\",\"move\",\"move\"],[[3],[0,0,1],[0,2,2],[2,2,1],[1,1,2],[2,0,1],[1,0,2],[2,1,1]]],\"expected\":[null,0,0,0,0,0,0,1]}]}";
}
