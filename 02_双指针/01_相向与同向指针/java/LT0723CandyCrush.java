package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 723 · 粉碎糖果 / Candy Crush · Medium
 * 配套笔记  ../LT_0723_双指针_粉碎糖果.md
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #996
 * https://leetcode.cn/problems/candy-crush/
 * 模拟、Separate Steps: Find, Crush, Drop
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0723.Candy%20Crush/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/candy-crush.md
 */
public class LT0723CandyCrush {
    public int[][] candyCrush(int[][] board) {
        return new Method1.Solution().candyCrush(board);
    }

    public int[][] candyCrushV2(int[][] board) {
        return new Method2.Solution().candyCrush(board);
    }

    /**
     * 解法 1 · 模拟
     * 要反复消除横竖连续三个及以上的相同糖果并下落，直到稳定。棋盘不大，直接按规则模拟是可行的。 若边消边落，后一次消除可能破坏前一次尚未结算的连通，题目要求同一时刻所有稳定的三连一起消去。因此先整盘标记，再统一下落。 用负数标记待消格（比较时取绝对值），一行一列扫长度为 $3$ 的窗口；若本轮有标记，则每列自底向上把正数落下、上空填零，并继续下一轮。 我们可以逐行和逐列遍历矩阵，找到连续三个相同的元素，将它们标记为负数。如果成功标记，我们需要将矩阵中的元素下移，直到没有元素可以下移为止。
     * 时间复杂度 O(m^2n^2)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0723.Candy%20Crush/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] candyCrush(int[][] board) {
                // 要反复消除横竖连续三个及以上的相同糖果并下落，直到稳定。棋盘不大，直接按规则模拟是可行的。 若边消边落，后一次消除可能破坏前一次尚未结算的连通，题目要求同一时刻所有稳定的三连一起消去。因此先整盘标记，再统一下落。 用负数标记待消格（比较时取绝对值），一行一列扫长度为 3 的窗口；若本轮有标记，则每列自底向上把正数落下、上空填零，并继续下一轮。
                int m = board.length, n = board[0].length;
                boolean run = true;

                while (run) {
                    run = false;
                    for (int i = 0; i < m; i++) {
                        for (int j = 2; j < n; j++) {
                            if (board[i][j] != 0 && Math.abs(board[i][j]) == Math.abs(board[i][j - 1])
                                && Math.abs(board[i][j]) == Math.abs(board[i][j - 2])) {
                                run = true;
                                // 1. 样例 1 中，观察本行执行后 val 的变化（节选）  2 → 5 → 5 → 3。
                                int val = Math.abs(board[i][j]);
                                board[i][j] = board[i][j - 1] = board[i][j - 2] = -val;
                            }
                        }
                    }
                    for (int j = 0; j < n; j++) {
                        for (int i = 2; i < m; i++) {
                            if (board[i][j] != 0 && Math.abs(board[i][j]) == Math.abs(board[i - 1][j])
                                && Math.abs(board[i][j]) == Math.abs(board[i - 2][j])) {
                                run = true;
                                int val = Math.abs(board[i][j]);
                                board[i][j] = board[i - 1][j] = board[i - 2][j] = -val;
                            }
                        }
                    }
                    if (run) {
                        for (int j = 0; j < n; j++) {
                            int k = m - 1;
                            for (int i = m - 1; i >= 0; i--) {
                                if (board[i][j] > 0) {
                                    board[k][j] = board[i][j];
                                    k--;
                                }
                            }
                            // 2. 边界自测  令 k 恰好等于 0，仍会进入循环体。若改变比较符号，最小反例是什么？
                            while (k >= 0) {
                                board[k][j] = 0;
                                k--;
                            }
                        }
                    }
                }

                return board;
            }
        }
    }

    /**
     * 解法 2 · Separate Steps: Find, Crush, Drop
     * We simulate the candy crush game by repeatedly performing three operations: find all candies that need to be crushed (three or more adjacent same-colored candies horizontally or vertically), crush them by setting their values to zero, and then drop remaining candies down to fill the gaps. We repeat this cycle until no more candies can be crushed.
     * 时间: O(m^2 · n^2) 空间: O(m · n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/candy-crush.md
     */
    public static class Method2 {
        public static class Solution {
            int m, n;

            Set<Pair<Integer, Integer>> find(int[][] board) {
                Set<Pair<Integer, Integer>> crushedSet = new HashSet<>();

                // Check vertically adjacent candies
                for (int r = 1; r < m - 1; r++) {
                    for (int c = 0; c < n; c++) {
                        if (board[r][c] == 0) {
                            continue;
                        }
                        if (board[r][c] == board[r - 1][c] && board[r][c] == board[r + 1][c]) {
                            crushedSet.add(new Pair<>(r, c));
                            crushedSet.add(new Pair<>(r - 1, c));
                            crushedSet.add(new Pair<>(r + 1, c));
                        }
                    }
                }

                // Check horizontally adjacent candies
                for (int r = 0; r < m; r++) {
                    for (int c = 1; c < n - 1; c++) {
                        if (board[r][c] == 0) {
                            continue;
                        }
                        if (board[r][c] == board[r][c - 1] && board[r][c] == board[r][c + 1]) {
                            crushedSet.add(new Pair<>(r, c));
                            crushedSet.add(new Pair<>(r, c - 1));
                            crushedSet.add(new Pair<>(r, c + 1));
                        }
                    }
                }
                return crushedSet;
            }

            void crush(int[][] board, Set<Pair<Integer, Integer>> crushedSet) {
                for (Pair<Integer, Integer> pair : crushedSet) {
                    // 1. 样例 1 中，观察本行执行后 r 的变化（节选）  9 → 8 → 7 → 8。
                    int r = pair.getKey();
                    int c = pair.getValue();
                    board[r][c] = 0;
                }
            }

            void drop(int[][] board) {
                for (int c = 0; c < n; c++) {
                    int lowestZero = -1;

                    // Iterate over each column
                    for (int r = m - 1; r >= 0; r--) {
                        if (board[r][c] == 0) {
                            // 2. lowestZero 是滚动维护的历史最大值。新候选 r 不能改进时保留原值。
                            lowestZero = Math.max(lowestZero, r);
                        } else if (lowestZero >= 0) {
                            int temp = board[r][c];
                            board[r][c] = board[lowestZero][c];
                            board[lowestZero][c] = temp;
                            lowestZero--;
                        }
                    }
                }
            }

            public int[][] candyCrush(int[][] board) {
                m = board.length;
                n = board[0].length;
                Set<Pair<Integer, Integer>> crushedSet = find(board);
                while (!crushedSet.isEmpty()) {
                    crush(board, crushedSet);
                    drop(board);
                    crushedSet = find(board);
                }

                return board;
            }
        }
    }


    /**
     * 解法 3 · In-place Modification
     * Instead of using a separate set to track crushed candies, we can mark them in-place by negating their values. This allows us to identify candies to crush while still being able to check for matching (using absolute values). After marking, we convert all negative values to `0`. This reduces space usage compared to maintaining a separate set.
     * 时间: O(m^2 · n^2) 空间: O(1) constant space
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/candy-crush.md
     */
    public static class Method3 {
        public static class Solution {
            int m, n;
            boolean findAndCrush(int[][] board) {
                boolean complete = true;

                // Check vertically adjacent candies
                for (int r = 1; r < m - 1; r++) {
                    for (int c = 0; c < n; c++) {
                        if (board[r][c] == 0) {
                            continue;
                        }
                        if (Math.abs(board[r][c]) == Math.abs(board[r - 1][c]) && Math.abs(board[r][c]) == Math.abs(board[r + 1][c])) {
                            board[r][c] = -Math.abs(board[r][c]);
                            board[r - 1][c] = -Math.abs(board[r - 1][c]);
                            board[r + 1][c] = -Math.abs(board[r + 1][c]);
                            complete = false;
                        }
                    }
                }

                // Check horizontally adjacent candies
                for (int r = 0; r < m; r++) {
                    for (int c = 1; c < n - 1; c++) {
                        if (board[r][c] == 0) {
                            continue;
                        }
                        if (Math.abs(board[r][c]) == Math.abs(board[r][c - 1]) && Math.abs(board[r][c]) == Math.abs(board[r][c + 1])) {
                            board[r][c] = -Math.abs(board[r][c]);
                            board[r][c - 1] = -Math.abs(board[r][c - 1]);
                            board[r][c + 1] = -Math.abs(board[r][c + 1]);
                            complete = false;
                        }
                    }
                }

                // Set the value of each candy to be crushed as 0
                for (int r = 0; r < m; r++) {
                    for (int c = 0; c < n; c++) {
                        if (board[r][c] < 0) {
                            board[r][c] = 0;
                        }
                    }
                }

                return complete;
            }

            void drop(int[][] board) {
                for (int c = 0; c < n; c++) {
                    int lowestZero = -1;

                    // Iterate over each column
                    for (int r = m - 1; r >= 0; r--) {
                        if (board[r][c] == 0) {
                            // 1. lowestZero 是滚动维护的历史最大值。新候选 r 不能改进时保留原值。
                            lowestZero = Math.max(lowestZero, r);
                        } else if (lowestZero >= 0) {
                            int temp = board[r][c];
                            board[r][c] = board[lowestZero][c];
                            board[lowestZero][c] = temp;
                            // 2. 样例 1 中，观察本行执行后 lowestZero 的变化（节选）  8 → 7 → 6 → 5。
                            lowestZero--;
                        }
                    }
                }
            }

            public int[][] candyCrush(int[][] board) {
                m = board.length;
                n = board[0].length;

                // Continue with the three steps until we can no longer find any crushable candies.
                while (!findAndCrush(board)) {
                    drop(board);
                }

                return board;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(723, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":723,\"name\":\"candyCrush\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[110,5,112,113,114],[210,211,5,213,214],[310,311,3,313,314],[410,411,412,5,414],[5,1,512,3,3],[610,4,1,613,614],[710,1,2,713,714],[810,1,2,1,1],[1,1,2,2,2],[4,1,4,4,1014]]],\"expected\":[[0,0,0,0,0],[0,0,0,0,0],[0,0,0,0,0],[110,0,0,0,114],[210,0,0,0,214],[310,0,0,113,314],[410,0,0,213,414],[610,211,112,313,614],[710,311,412,613,714],[810,411,512,713,1014]]},{\"inputs\":[[[1,3,5,5,2],[3,4,3,3,1],[3,2,4,5,2],[2,4,4,5,5],[1,4,4,1,1]]],\"expected\":[[1,3,0,0,0],[3,4,0,5,2],[3,2,0,3,1],[2,4,0,5,2],[1,4,3,1,1]]}]}";
}
