package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 36 · 有效的数独 / Valid Sudoku · Medium
 * 配套笔记  ../LT_0036_数组与哈希_有效的数独.md
 * 只验证当前盘面是否合法，不需要搜索。
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #150
 * https://leetcode.cn/problems/valid-sudoku/
 * 一次遍历、哈希集合 (单次扫描)、Bitmask
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0036.Valid%20Sudoku/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-sudoku.md
 */
public class LT0036ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        return new Method1.Solution().isValidSudoku(board);
    }

    public boolean isValidSudokuV2(char[][] board) {
        return new Method2.Solution().isValidSudoku(board);
    }

    public boolean isValidSudokuV3(char[][] board) {
        return new Method3.Solution().isValidSudoku(board);
    }

    /**
     * 解法 1 · 一次遍历
     * 对每个已填数字再扫描它所在的行、列与宫，棋盘仅为 $9 × 9$，时间可以接受。同一行、列、宫却会被反复访问。 判定有效性只需知道「这一行 / 列 / 宫是否已经出现过数字 $v$」。我们可以用三张布尔表 $row[i][v]$、 $col[j][v]$、 $sub[k][v]$ 在一次遍历中记录，其中宫号 $k = ⌊ i/3 ⌋ × 3 + ⌊ j/3 ⌋$。若碰到已经出现过的数字，立即返回假。 有效的数独满足以下三个条件： - 每一行中的数字都不重复； - 每一列中的数字都不重复； - 每一个 $3 × 3$ 的宫格中的数字都不重复。 遍历数独，对于每个数字，判断其所在的行、列 以及 $3 × 3$ 的宫格是否已经出现过该数字，如果是，则返回 `false`。遍历结束，返回 `true`。
     * 时间复杂度 O(C)，空间复杂度 O(C)。其中 C 是数独中的空格数。本题中 C=81。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0036.Valid%20Sudoku/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isValidSudoku(char[][] board) {
                // 对每个已填数字再扫描它所在的行、列与宫，棋盘仅为 9 \times 9，时间可以接受。同一行、列、宫却会被反复访问。 判定有效性只需知道「这一行 / 列 / 宫是否已经出现过数字 v」。我们可以用三张布尔表 row[i][v]、 col[j][v]、 sub[k][v] 在一次遍历中记录，其中宫号 k = \lfloor i/3 \rfloor \times 3 + \lfloor j/3 \rfloor。若碰到已经出现过的数字，立即返回假。
                boolean[][] row = new boolean[9][9];
                boolean[][] col = new boolean[9][9];
                boolean[][] sub = new boolean[9][9];
                for (int i = 0; i < 9; ++i) {
                    for (int j = 0; j < 9; ++j) {
                        char c = board[i][j];
                        if (c == '.') {
                            continue;
                        }
                        // 样例 1 中，观察本行执行后 num 的变化（节选）  4 → 2 → 6 → 5。
                        int num = c - '0' - 1;
                        int k = i / 3 * 3 + j / 3;
                        if (row[i][num] || col[j][num] || sub[k][num]) {
                            return false;
                        }
                        row[i][num] = true;
                        col[j][num] = true;
                        sub[k][num] = true;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合 (单次扫描)
     * Instead of checking rows, columns, and 3×3 boxes separately, we can validate the entire Sudoku board in one single pass. For each cell, we check whether the digit has already appeared in: 1. the same row 2. the same column 3. the same 3×3 box We track these using three hash sets: - `rows[r]` keeps digits seen in row `r` - `cols[c]` keeps digits seen in column `c` - `squares[(r // 3, c // 3)]` keeps digits in the 3×3 box If …
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-sudoku.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isValidSudoku(char[][] board) {
                Map<Integer, Set<Character>> cols = new HashMap<>();
                Map<Integer, Set<Character>> rows = new HashMap<>();
                Map<String, Set<Character>> squares = new HashMap<>();

                for (int r = 0; r < 9; r++) {
                    for (int c = 0; c < 9; c++) {
                        if (board[r][c] == '.') continue;

                        // 1. 样例 1 中，观察本行执行后 squareKey 的变化（节选）  "0,0" → "0,0" → "0,1" → "0,0"。
                        String squareKey = (r / 3) + "," + (c / 3);

                        // 2. 只有第一次遇到键 r 才创建并写入 rows，后续操作都复用同一份值。
                        if (rows.computeIfAbsent(r, k -> new HashSet<>()).contains(board[r][c]) ||
                            cols.computeIfAbsent(c, k -> new HashSet<>()).contains(board[r][c]) ||
                            // 3. 只有第一次遇到键 squareKey 才创建并写入 squares，后续操作都复用同一份值。
                            squares.computeIfAbsent(squareKey, k -> new HashSet<>()).contains(board[r][c])) {
                            return false;
                        }

                        rows.get(r).add(board[r][c]);
                        cols.get(c).add(board[r][c]);
                        squares.get(squareKey).add(board[r][c]);
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · Bitmask
     * Every digit from `1` to `9` can be represented using a single bit in an integer. For example, digit `1` uses bit `0`, digit `2` uses bit `1`, …, digit `9` uses bit `8`. This means we can track which digits have appeared in a row, column, or 3×3 box using just one integer per row/column/box instead of a hash set. When we encounter a digit, we compute its bit position and check: - if that bit is already set in the row → dupli…
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-sudoku.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isValidSudoku(char[][] board) {
                int[] rows = new int[9];
                int[] cols = new int[9];
                int[] squares = new int[9];

                for (int r = 0; r < 9; r++) {
                    for (int c = 0; c < 9; c++) {
                        if (board[r][c] == '.') continue;

                        // 样例 1 中，观察本行执行后 val 的变化（节选）  4 → 2 → 6 → 5。
                        int val = board[r][c] - '1';

                        if ((rows[r] & (1 << val)) > 0 || (cols[c] & (1 << val)) > 0 ||
                            (squares[(r / 3) * 3 + (c / 3)] & (1 << val)) > 0) {
                            return false;
                        }

                        rows[r] |= (1 << val);
                        cols[c] |= (1 << val);
                        squares[(r / 3) * 3 + (c / 3)] |= (1 << val);
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(36, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":36,\"name\":\"isValidSudoku\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"5\",\"3\",\".\",\".\",\"7\",\".\",\".\",\".\",\".\"],[\"6\",\".\",\".\",\"1\",\"9\",\"5\",\".\",\".\",\".\"],[\".\",\"9\",\"8\",\".\",\".\",\".\",\".\",\"6\",\".\"],[\"8\",\".\",\".\",\".\",\"6\",\".\",\".\",\".\",\"3\"],[\"4\",\".\",\".\",\"8\",\".\",\"3\",\".\",\".\",\"1\"],[\"7\",\".\",\".\",\".\",\"2\",\".\",\".\",\".\",\"6\"],[\".\",\"6\",\".\",\".\",\".\",\".\",\"2\",\"8\",\".\"],[\".\",\".\",\".\",\"4\",\"1\",\"9\",\".\",\".\",\"5\"],[\".\",\".\",\".\",\".\",\"8\",\".\",\".\",\"7\",\"9\"]]],\"expected\":true},{\"inputs\":[[[\"8\",\"3\",\".\",\".\",\"7\",\".\",\".\",\".\",\".\"],[\"6\",\".\",\".\",\"1\",\"9\",\"5\",\".\",\".\",\".\"],[\".\",\"9\",\"8\",\".\",\".\",\".\",\".\",\"6\",\".\"],[\"8\",\".\",\".\",\".\",\"6\",\".\",\".\",\".\",\"3\"],[\"4\",\".\",\".\",\"8\",\".\",\"3\",\".\",\".\",\"1\"],[\"7\",\".\",\".\",\".\",\"2\",\".\",\".\",\".\",\"6\"],[\".\",\"6\",\".\",\".\",\".\",\".\",\"2\",\"8\",\".\"],[\".\",\".\",\".\",\"4\",\"1\",\"9\",\".\",\".\",\"5\"],[\".\",\".\",\".\",\".\",\"8\",\".\",\".\",\"7\",\"9\"]]],\"expected\":false}]}";
}
