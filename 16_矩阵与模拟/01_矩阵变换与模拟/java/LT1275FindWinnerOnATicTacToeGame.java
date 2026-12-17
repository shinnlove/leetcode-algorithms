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
 * LeetCode 1275 · 找出井字棋的获胜者 / Find Winner on a Tic Tac Toe Game · Easy
 * 配套笔记  ../LT_1275_矩阵与模拟_找出井字棋的获胜者.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,0],[1,1],[2,1],[2,2]]] → "A"
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #917
 * https://leetcode.cn/problems/find-winner-on-a-tic-tac-toe-game/
 * 判断最后一个落棋的人能否获胜
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1275.Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game/README.md
 */
public class LT1275FindWinnerOnATicTacToeGame {
    public String tictactoe(int[][] moves) {
        return new Method1.Solution().tictactoe(moves);
    }

    /**
     * 解法 1 · 判断最后一个落棋的人能否获胜
     * $moves$ 合法且某人获胜后不会再下，故只需检查最后落子方是否已连成三。从后向前隔步取该方棋子，累计行、列、对角次数，达到 $3$ 即胜。否则满 $9$ 步为平局，未满则未结束。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 moves 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1275.Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String tictactoe(int[][] moves) {
                int n = moves.length;
                int[] cnt = new int[8];
                for (int k = n - 1; k >= 0; k -= 2) {
                    int i = moves[k][0], j = moves[k][1];
                    cnt[i]++;
                    cnt[j + 3]++;
                    if (i == j) {
                        cnt[6]++;
                    }
                    if (i + j == 2) {
                        cnt[7]++;
                    }
                    if (cnt[i] == 3 || cnt[j + 3] == 3 || cnt[6] == 3 || cnt[7] == 3) {
                        return k % 2 == 0 ? "A" : "B";
                    }
                }
                return n == 9 ? "Draw" : "Pending";
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1201_1300/s1275_find_winner_on_a_tic_tac_toe_game/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String tictactoe(int[][] moves) {
                String[][] board = new String[3][3];
                for (int i = 0; i < moves.length; i++) {
                    if (i % 2 == 0) {
                        board[moves[i][0]][moves[i][1]] = "X";
                    } else {
                        board[moves[i][0]][moves[i][1]] = "O";
                    }
                    if (i > 3 && !wins(board).equals("")) {
                        return wins(board);
                    }
                }
                return moves.length == 9 ? "Draw" : "Pending";
            }

            private String wins(String[][] board) {
                for (int i = 0; i < 3; i++) {
                    if (board[i][0] == null) {
                        continue;
                    }
                    // 样例 1 中，观察本行执行后 str 的变化（节选）  "X" → "O" → "X" → "O"。
                    String str = board[i][0];
                    if (str.equals(board[i][1]) && str.equals(board[i][2])) {
                        return getWinner(str);
                    }
                }
                for (int j = 0; j < 3; j++) {
                    if (board[0][j] == null) {
                        continue;
                    }
                    String str = board[0][j];
                    if (str.equals(board[1][j]) && str.equals(board[2][j])) {
                        return getWinner(str);
                    }
                }
                if (board[1][1] == null) {
                    return "";
                }
                String str = board[1][1];
                if (str.equals(board[0][0]) && str.equals(board[2][2])
                        || (str.equals(board[0][2]) && str.equals(board[2][0]))) {
                    return getWinner(str);
                }
                return "";
            }

            private String getWinner(String str) {
                if (str.equals("X")) {
                    return "A";
                } else {
                    return "B";
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1275, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1275,\"name\":\"tictactoe\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0],[2,0],[1,1],[2,1],[2,2]]],\"expected\":\"A\"},{\"inputs\":[[[0,0],[1,1],[0,1],[0,2],[1,0],[2,0]]],\"expected\":\"B\"},{\"inputs\":[[[0,0],[1,1],[2,0],[1,0],[1,2],[2,1],[0,1],[0,2],[2,2]]],\"expected\":\"Draw\"}]}";
}
