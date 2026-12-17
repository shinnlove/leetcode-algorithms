package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Queue;
import java.util.LinkedList;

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
 * LeetCode 529 · 扫雷游戏 / Minesweeper · Medium
 * 配套笔记  ../LT_0529_图与网格搜索_扫雷游戏.md
 * 按相邻地雷计数决定是否继续扩展。
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #504
 * https://leetcode.cn/problems/minesweeper/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0529.Minesweeper/README.md
 */
public class LT0529Minesweeper {
    public char[][] updateBoard(char[][] board, int[] click) {
        return new Method1.Solution().updateBoard(board, click);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 扫雷规则是：点到雷则标 `X`；否则统计八邻地雷数，有雷则写成数字，无数则标 `B` 并向四周空白继续展开。模拟一次点击即可，不必搜索整盘。 点中 `M` 直接改 `X`。否则 DFS：先数邻雷，有则写数字并停止，否则写 `B` 并对相邻 `E` 递归。每个格子至多展开一次，保证不会重复搜索。 我们记 $click = (i, j)$，如果 $board[i][j]$ 等于 `'M'`，那么直接将 $board[i][j]$ 的值改为 `'X'` 即可。否则，我们需要统计 $board[i][j]$ 周围的地雷数量 $cnt$，如果 $cnt$ 不为 $0$，那么将 $board[i][j]$ 的值改为 $cnt$ 的字符串形式。否则，将 $board[i][j]$ 的值改为 `'B'`，并且递归地搜索处理 $board[i][j]$ 周围的未挖出的方块。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组 board 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0529.Minesweeper/README.md
     */
    public static class Method1 {
        public static class Solution {
            private char[][] board;
            private int m;
            private int n;

            public char[][] updateBoard(char[][] board, int[] click) {
                // 扫雷规则是：点到雷则标 X；否则统计八邻地雷数，有雷则写成数字，无数则标 B 并向四周空白继续展开。模拟一次点击即可，不必搜索整盘。 点中 M 直接改 X。否则 DFS：先数邻雷，有则写数字并停止，否则写 B 并对相邻 E 递归。每个格子至多展开一次，保证不会重复搜索。
                m = board.length;
                n = board[0].length;
                this.board = board;
                int i = click[0], j = click[1];
                if (board[i][j] == 'M') {
                    board[i][j] = 'X';
                } else {
                    dfs(i, j);
                }
                return board;
            }

            private void dfs(int i, int j) {
                int cnt = 0;
                for (int x = i - 1; x <= i + 1; ++x) {
                    for (int y = j - 1; y <= j + 1; ++y) {
                        if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] == 'M') {
                            ++cnt;
                        }
                    }
                }
                if (cnt > 0) {
                    board[i][j] = (char) (cnt + '0');
                } else {
                    board[i][j] = 'B';
                    for (int x = i - 1; x <= i + 1; ++x) {
                        for (int y = j - 1; y <= j + 1; ++y) {
                            if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] == 'E') {
                                dfs(x, y);
                            }
                        }
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_529.java
     */
    public static class Method2 {
        public static class Solution {
        public char[][] updateBoard(char[][] board, int[] click) {
            int m = board.length;
            int n = board[0].length;
            Queue<int[]> queue = new LinkedList();
            queue.offer(click);
            while (!queue.isEmpty()) {
                int[] curr = queue.poll();
                // 1. 样例 1 中，观察本行执行后 currRow 的变化（节选）  3 → 2 → 2 → 3。
                int currRow = curr[0];
                int currCol = curr[1];
                if (board[currRow][currCol] == 'M') {
                    board[currRow][currCol] = 'X';
                } else {
                    /*checks all eight neighbors of this curr cell, count all mines, this includes 'X' and 'M' */
                    int count = 0;
                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {
                            if (i == 0 && j == 0) {
                                // this is the curr cell itself, so we skip
                                continue;
                            }
                            int nextRow = currRow + i;
                            int nextCol = currCol + j;
                            if (nextRow >= m || nextRow < 0 || nextCol >= n || nextCol < 0) {
                                continue;
                            }
                            if (board[nextRow][nextCol] == 'M' || board[nextRow][nextCol] == 'X') {
                                count++;
                            }
                        }
                    }

                    // 2. 边界自测  令 count 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (count > 0) {
                        /*There are mines around this cell, so update it with the number of mines*/
                        board[currRow][currCol] = (char) (count + '0');
                    } else {
                        /*There is no mines around this cell, so update it to be 'B'*/
                        board[currRow][currCol] = 'B';

                        /*then we'll also check all of its eight surrounding cells, if it's 'E'. we'll also update it to be 'B' and offer it into the queue
                         * Only when we know this is a 'B', we'll offer into the queue, so below check could only happen here, not in the previous nested for loop.*/
                        for (int i = -1; i < 2; i++) {
                            for (int j = -1; j < 2; j++) {
                                if (i == 0 && j == 0) {
                                    continue;
                                }
                                int nextRow = currRow + i;
                                int nextCol = currCol + j;
                                if (nextRow >= m || nextRow < 0 || nextCol >= n || nextCol < 0) {
                                    continue;
                                }
                                if (board[nextRow][nextCol] == 'E') {
                                    /*we offer 'E' cells into the queue*/
                                    queue.offer(new int[] {nextRow, nextCol});
                                    /*then update this cell to be 'B' */
                                    board[nextRow][nextCol] = 'B';
                                }
                            }
                        }
                    }
                }
            }
            return board;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(529, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":529,\"name\":\"updateBoard\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"E\",\"E\",\"E\",\"E\",\"E\"],[\"E\",\"E\",\"M\",\"E\",\"E\"],[\"E\",\"E\",\"E\",\"E\",\"E\"],[\"E\",\"E\",\"E\",\"E\",\"E\"]],[3,0]],\"expected\":[[\"B\",\"1\",\"E\",\"1\",\"B\"],[\"B\",\"1\",\"M\",\"1\",\"B\"],[\"B\",\"1\",\"1\",\"1\",\"B\"],[\"B\",\"B\",\"B\",\"B\",\"B\"]]},{\"inputs\":[[[\"B\",\"1\",\"E\",\"1\",\"B\"],[\"B\",\"1\",\"M\",\"1\",\"B\"],[\"B\",\"1\",\"1\",\"1\",\"B\"],[\"B\",\"B\",\"B\",\"B\",\"B\"]],[1,2]],\"expected\":[[\"B\",\"1\",\"E\",\"1\",\"B\"],[\"B\",\"1\",\"X\",\"1\",\"B\"],[\"B\",\"1\",\"1\",\"1\",\"B\"],[\"B\",\"B\",\"B\",\"B\",\"B\"]]}]}";
}
