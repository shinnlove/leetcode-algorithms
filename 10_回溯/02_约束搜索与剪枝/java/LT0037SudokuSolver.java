package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;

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
 * LeetCode 37 · 解数独 / Sudoku Solver · Hard
 * 配套笔记  ../LT_0037_回溯_解数独.md
 * 数独行列宫约束，选择更少候选的位置可加速。
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #323
 * https://leetcode.cn/problems/sudoku-solver/
 * 回溯、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0037.Sudoku%20Solver/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/37.%20Sudoku%20Solver
 */
public class LT0037SudokuSolver {
    public void solveSudoku(char[][] board) {
        new Method1.Solution().solveSudoku(board);
    }

    public void solveSudokuV2(char[][] board) {
        new Method2.Solution().solveSudoku(board);
    }

    /**
     * 解法 1 · 回溯
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 空格最多八十余个，每个有 $9$ 种填法，直接枚举全部填法不可行。必须在违反行、列、宫约束时立即停止。 与「有效的数独」相同，反复扫描棋盘以检查某数字是否已用，代价较高。我们可以先将已填数字记入 $row$、 $col$、 $block$，再只对空格列表 $t$ 做搜索。 $dfs(k)$ 处理第 $k$ 个空格，枚举尚未占用的 $v$，写入后递归；找到解后用 $ok$ 截断，不再继续换数。回溯时恢复占用标记，成功路径上棋盘中的数字予以保留。 我们用数组 $row$, $col$, $box$ 分别记录每一行、每一列、每个 3x3 宫格中数字是否出现过。如果数字 $i$ 在第 $r$ 行、第 $c$ 列、第 $b$ 个 3x3 宫格中出现过，那么 $row[r][i]$, $col[c][i]$, $box[b][i]$ 都为 $true$。
     * 保守时间 O(9^E)，辅助空间 O(E+81)，E 为空格数；固定 9×9 题面下约束数组大小为常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0037.Sudoku%20Solver/README.md
     */
    public static class Method1 {
        public static class Solution {
            private boolean ok;
            private char[][] board;
            private List<Integer> t = new ArrayList<>();
            private boolean[][] row = new boolean[9][9];
            private boolean[][] col = new boolean[9][9];
            private boolean[][][] block = new boolean[3][3][9];

            public void solveSudoku(char[][] board) {
                // 空格最多八十余个，每个有 9 种填法，直接枚举全部填法不可行。必须在违反行、列、宫约束时立即停止。 与「有效的数独」相同，反复扫描棋盘以检查某数字是否已用，代价较高。我们可以先将已填数字记入 row、 col、 block，再只对空格列表 t 做搜索。 dfs(k) 处理第 k 个空格，枚举尚未占用的 v，写入后递归；找到解后用 ok 截断，不再继续换数。回溯时恢复占用标记，成功路径上棋盘中的数字予以保留。
                this.board = board;
                for (int i = 0; i < 9; ++i) {
                    for (int j = 0; j < 9; ++j) {
                        if (board[i][j] == '.') {
                            t.add(i * 9 + j);
                        } else {
                            int v = board[i][j] - '1';
                            row[i][v] = col[j][v] = block[i / 3][j / 3][v] = true;
                        }
                    }
                }
                dfs(0);
            }

            private void dfs(int k) {
                if (k == t.size()) {
                    ok = true;
                    return;
                }
                int i = t.get(k) / 9, j = t.get(k) % 9;
                for (int v = 0; v < 9; ++v) {
                    if (!row[i][v] && !col[j][v] && !block[i / 3][j / 3][v]) {
                        row[i][v] = col[j][v] = block[i / 3][j / 3][v] = true;
                        board[i][j] = (char) (v + '1');
                        dfs(k + 1);
                        row[i][v] = col[j][v] = block[i / 3][j / 3][v] = false;
                    }
                    if (ok) {
                        return;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(board, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 NP-Complete，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/37.%20Sudoku%20Solver
     */
    public static class Method2 {
        public static class Solution {
          public void solveSudoku(char[][] board) {
            dfs(board, 0);
          }

          private boolean dfs(char[][] board, int s) {
            if (s == 81)
              return true;

            final int i = s / 9;
            final int j = s % 9;

            if (board[i][j] != '.')
              return dfs(board, s + 1);

            for (char c = '1'; c <= '9'; ++c)
              if (isValid(board, i, j, c)) {
                board[i][j] = c;
                if (dfs(board, s + 1))
                  return true;
                board[i][j] = '.';
              }

            return false;
          }

          private boolean isValid(char[][] board, int row, int col, char c) {
            for (int i = 0; i < 9; ++i)
              if (board[i][col] == c || board[row][i] == c ||
                  board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c)
                return false;
            return true;
          }
        }
    }


    /**
     * 解法 3 · 回溯 (哈希集合)
     * 以 dfs(board, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间: O(9 ^ m) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sudoku-solver.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Set<Character>> rows = new ArrayList<>();
            private List<Set<Character>> cols = new ArrayList<>();
            private List<Set<Character>> boxes = new ArrayList<>();
            private List<int[]> empty = new ArrayList<>();

            public void solveSudoku(char[][] board) {
                for (int i = 0; i < 9; i++) {
                    // 样例 1 中，观察本行执行后 rows 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    rows.add(new HashSet<>());
                    cols.add(new HashSet<>());
                    boxes.add(new HashSet<>());
                }

                for (int r = 0; r < 9; r++) {
                    for (int c = 0; c < 9; c++) {
                        if (board[r][c] == '.') {
                            empty.add(new int[]{r, c});
                        } else {
                            char ch = board[r][c];
                            rows.get(r).add(ch);
                            cols.get(c).add(ch);
                            boxes.get((r / 3) * 3 + c / 3).add(ch);
                        }
                    }
                }

                dfs(board, 0);
            }

            private boolean dfs(char[][] board, int i) {
                if (i == empty.size()) return true;

                int r = empty.get(i)[0], c = empty.get(i)[1];
                int b = (r / 3) * 3 + c / 3;
                for (char ch = '1'; ch <= '9'; ch++) {
                    if (rows.get(r).contains(ch) || cols.get(c).contains(ch) ||
                        boxes.get(b).contains(ch)) {
                        continue;
                    }
                    board[r][c] = ch;
                    rows.get(r).add(ch);
                    cols.get(c).add(ch);
                    boxes.get(b).add(ch);
                    if (dfs(board, i + 1)) return true;
                    rows.get(r).remove(ch);
                    cols.get(c).remove(ch);
                    boxes.get(b).remove(ch);
                }
                board[r][c] = '.';
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(37, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":37,\"name\":\"solveSudoku\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"5\",\"3\",\".\",\".\",\"7\",\".\",\".\",\".\",\".\"],[\"6\",\".\",\".\",\"1\",\"9\",\"5\",\".\",\".\",\".\"],[\".\",\"9\",\"8\",\".\",\".\",\".\",\".\",\"6\",\".\"],[\"8\",\".\",\".\",\".\",\"6\",\".\",\".\",\".\",\"3\"],[\"4\",\".\",\".\",\"8\",\".\",\"3\",\".\",\".\",\"1\"],[\"7\",\".\",\".\",\".\",\"2\",\".\",\".\",\".\",\"6\"],[\".\",\"6\",\".\",\".\",\".\",\".\",\"2\",\"8\",\".\"],[\".\",\".\",\".\",\"4\",\"1\",\"9\",\".\",\".\",\"5\"],[\".\",\".\",\".\",\".\",\"8\",\".\",\".\",\"7\",\"9\"]]],\"expected\":[[\"5\",\"3\",\"4\",\"6\",\"7\",\"8\",\"9\",\"1\",\"2\"],[\"6\",\"7\",\"2\",\"1\",\"9\",\"5\",\"3\",\"4\",\"8\"],[\"1\",\"9\",\"8\",\"3\",\"4\",\"2\",\"5\",\"6\",\"7\"],[\"8\",\"5\",\"9\",\"7\",\"6\",\"1\",\"4\",\"2\",\"3\"],[\"4\",\"2\",\"6\",\"8\",\"5\",\"3\",\"7\",\"9\",\"1\"],[\"7\",\"1\",\"3\",\"9\",\"2\",\"4\",\"8\",\"5\",\"6\"],[\"9\",\"6\",\"1\",\"5\",\"3\",\"7\",\"2\",\"8\",\"4\"],[\"2\",\"8\",\"7\",\"4\",\"1\",\"9\",\"6\",\"3\",\"5\"],[\"3\",\"4\",\"5\",\"2\",\"8\",\"6\",\"1\",\"7\",\"9\"]]}]}";
}
