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
 * LeetCode 419 · 棋盘上的战舰 / Battleships in a Board · Medium
 * 配套笔记  ../LT_0419_图与网格搜索_棋盘上的战舰.md
 * 手算样例 1（参数列表 → 参考结果）  [[["X",".",".","X"],[".",".",".","X"],[".",".",".","X"]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #553
 * https://leetcode.cn/problems/battleships-in-a-board/
 * 直接遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0419.Battleships%20in%20a%20Board/README.md
 */
public class LT0419BattleshipsInABoard {
    public int countBattleships(char[][] board) {
        return new Method1.Solution().countBattleships(board);
    }

    /**
     * 解法 1 · 直接遍历
     * 战舰横放或竖放且彼此不相邻。深度优先搜索可以染色整艘舰，但会改图或占用额外标记。题目进阶要求一次遍历、常数空间。 每艘舰有唯一的「左上角」：该 $X$ 的上方与左方都不是 $X$。统计这样的格子即可。 不相邻保证一艘舰只有一个左上角，不会漏计或重计。 我们可以遍历矩阵，找到每个战舰的左上角，即当前位置为 `X` 且上方和左方都不是 `X` 的位置，将答案加一。 遍历结束后，返回答案即可。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0419.Battleships%20in%20a%20Board/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countBattleships(char[][] board) {
                // 战舰横放或竖放且彼此不相邻。深度优先搜索可以染色整艘舰，但会改图或占用额外标记。题目进阶要求一次遍历、常数空间。 每艘舰有唯一的「左上角」：该 \texttt{X} 的上方与左方都不是 \texttt{X}。统计这样的格子即可。 不相邻保证一艘舰只有一个左上角，不会漏计或重计。
                int m = board.length, n = board[0].length;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (board[i][j] == '.') {
                            continue;
                        }
                        if (i > 0 && board[i - 1][j] == 'X') {
                            continue;
                        }
                        if (j > 0 && board[i][j - 1] == 'X') {
                            continue;
                        }
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归
     * 以 dfs(board, i, j, m, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_419.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * My original solution, actually modified the input. I just undo it at the end.
         */
        public int countBattleships(char[][] board) {
            if (board == null || board.length == 0) {
                return 0;
            }
            int result = 0;
            int m = board.length;
            int n = board[0].length;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (board[i][j] == 'X') {
                        // 样例 1 中，观察本行执行后 result 的变化（节选）  1 → 2。
                        result++;
                        dfs(board, i, j, m, n);
                    }
                }
            }

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (board[i][j] == '#') {
                        board[i][j] = 'X';
                    }
                }
            }
            return result;
        }

        private void dfs(char[][] board, int x, int y, int m, int n) {
            if (x < 0 || x >= m || y < 0 || y >= n || board[x][y] != 'X') {
                return;
            }
            if (board[x][y] == 'X') {
                board[x][y] = '#';
            }
            dfs(board, x + 1, y, m, n);
            dfs(board, x, y + 1, m, n);
            dfs(board, x - 1, y, m, n);
            dfs(board, x, y - 1, m, n);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(419, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":419,\"name\":\"countBattleships\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"X\",\".\",\".\",\"X\"],[\".\",\".\",\".\",\"X\"],[\".\",\".\",\".\",\"X\"]]],\"expected\":2},{\"inputs\":[[[\".\"]]],\"expected\":0}]}";
}
