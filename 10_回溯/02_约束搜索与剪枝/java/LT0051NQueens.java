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
 * LeetCode 51 · N 皇后 / N-Queens · Hard
 * 配套笔记  ../LT_0051_回溯_N_皇后.md
 * 棋盘每行放一个皇后，用列与对角线判冲突。
 * 手算样例 1（参数列表 → 参考结果）  [4] → [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #77
 * https://leetcode.cn/problems/n-queens/
 * DFS(回溯)、回溯、回溯 (哈希集合)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0051.N-Queens/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens.md
 */
public class LT0051NQueens {
    public List<List<String>> solveNQueens(int n) {
        return new Method1.Solution().solveNQueens(n);
    }

    public List<List<String>> solveNQueensV2(int n) {
        return new Method2.Solution().solveNQueens(n);
    }

    public List<List<String>> solveNQueensV3(int n) {
        return new Method3.Solution().solveNQueens(n);
    }

    /**
     * 解法 1 · DFS(回溯)
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 皇后不能同行、同列或同对角线。若枚举列的全排列再检查对角线， $n ≤ 9$ 时至多 $9!$ 种排列可以搜完，但冲突往往在中途已经出现，等到整盘放完才验证会浪费大量搜索，棋盘字符串也只能在叶子处构造。 一行恰好一个皇后之后，冲突只可能来自同列或同对角线。同一列、同一正对角线 $i+j$、同一反对角线 $n-i+j$ 都可以用数组在 $O(1)$ 时间内查询与更新。 为此我们按行搜索，只在三个标记均空闲时落子，并在棋盘上同步写入，回溯时撤销标记。 我们定义三个数组 $col$, $dg$ 和 $udg$，分别表示列、正对角线和反对角线上的是否有皇后，如果位置 $(i, j)$ 有皇后，那么 $col[j]$, $dg[i + j]$ 和 $udg[n - i + j]$ 都为 $1$。另外，我们用一个数组 $g$ 记录当前棋盘的状态，初始时 $g$ 中的所有元素都是 `'.'`。
     * 时间复杂度 O(n^2n!)，空间复杂度 O(n)。其中 n 是题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0051.N-Queens/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<String>> ans = new ArrayList<>();
            private int[] col;
            private int[] dg;
            private int[] udg;
            private String[][] g;
            private int n;

            public List<List<String>> solveNQueens(int n) {
                // 皇后不能同行、同列或同对角线。若枚举列的全排列再检查对角线， n \le 9 时至多 9! 种排列可以搜完，但冲突往往在中途已经出现，等到整盘放完才验证会浪费大量搜索，棋盘字符串也只能在叶子处构造。 一行恰好一个皇后之后，冲突只可能来自同列或同对角线。同一列、同一正对角线 i+j、同一反对角线 n-i+j 都可以用数组在 O(1) 时间内查询与更新。 为此我们按行搜索，只在三个标记均空闲时落子，并在棋盘上同步写入，回溯时撤销标记。
                this.n = n;
                col = new int[n];
                dg = new int[n << 1];
                udg = new int[n << 1];
                g = new String[n][n];
                for (int i = 0; i < n; ++i) {
                    Arrays.fill(g[i], ".");
                }
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i == n) {
                    List<String> t = new ArrayList<>();
                    for (int j = 0; j < n; ++j) {
                        t.add(String.join("", g[j]));
                    }
                    ans.add(t);
                    return;
                }
                for (int j = 0; j < n; ++j) {
                    if (col[j] + dg[i + j] + udg[n - i + j] == 0) {
                        g[i][j] = "Q";
                        col[j] = dg[i + j] = udg[n - i + j] = 1;
                        dfs(i + 1);
                        col[j] = dg[i + j] = udg[n - i + j] = 0;
                        g[i][j] = ".";
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 回溯
     * The goal is to place one queen in each row such that no two queens attack each other. Key observations: - A queen can attack vertically, diagonally left, and diagonally right - Since we place queens row by row from top to bottom, we only need to check rows above the current row - If a position is safe, we place a queen and move to the next row - If we reach a dead end, we backtrack by removing the last queen and trying anot…
     * 时间: O(n!) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<String>> solveNQueens(int n) {
                List<List<String>> res = new ArrayList<>();
                char[][] board = new char[n][n];
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        board[i][j] = '.';
                    }
                }
                backtrack(0, board, res);
                return res;
            }

            private void backtrack(int r, char[][] board, List<List<String>> res) {
                if (r == board.length) {
                    List<String> copy = new ArrayList<>();
                    for (char[] row : board) {
                        copy.add(new String(row));
                    }
                    res.add(copy);
                    return;
                }
                for (int c = 0; c < board.length; c++) {
                    if (isSafe(r, c, board)) {
                        board[r][c] = 'Q';
                        backtrack(r + 1, board, res);
                        board[r][c] = '.';
                    }
                }
            }

            private boolean isSafe(int r, int c, char[][] board) {
                for (int i = r - 1; i >= 0; i--) {
                    if (board[i][c] == 'Q') return false;
                }
                for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
                    if (board[i][j] == 'Q') return false;
                }
                for (int i = r - 1, j = c + 1; i >= 0 && j < board.length; i--, j++) {
                    if (board[i][j] == 'Q') return false;
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 回溯 (哈希集合)
     * Instead of checking the board every time to see if a queen is safe, we remember the attacked positions using hash sets. For any queen at position `(row, col)`: - Column conflict → same `col` - Positive diagonal conflict → same `(row + col)` - Negative diagonal conflict → same `(row - col)` By storing these in sets, we can check whether a position is safe in O(1) time. We still place one queen per row, move row by row, and b…
     * 时间: O(n!) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens.md
     */
    public static class Method3 {
        public static class Solution {
            Set<Integer> col = new HashSet<>();
            Set<Integer> posDiag = new HashSet<>();
            Set<Integer> negDiag = new HashSet<>();
            List<List<String>> res = new ArrayList<>();

            public List<List<String>> solveNQueens(int n) {
                char[][] board = new char[n][n];
                for (char[] row : board) {
                    Arrays.fill(row, '.');
                }

                backtrack(0, n, board);
                return res;
            }

            private void backtrack(int r, int n, char[][] board) {
                if (r == n) {
                    List<String> copy = new ArrayList<>();
                    for (char[] row : board) {
                        copy.add(new String(row));
                    }
                    res.add(copy);
                    return;
                }

                for (int c = 0; c < n; c++) {
                    if (col.contains(c) || posDiag.contains(r + c)
                        || negDiag.contains(r - c)) {
                        continue;
                    }

                    // 样例 1 中，观察本行执行后 col 的变化（节选）  [0] → [0,2] → [0,3] → [0,1,3]。
                    col.add(c);
                    posDiag.add(r + c);
                    negDiag.add(r - c);
                    board[r][c] = 'Q';

                    backtrack(r + 1, n, board);

                    col.remove(c);
                    posDiag.remove(r + c);
                    negDiag.remove(r - c);
                    board[r][c] = '.';
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(51, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":51,\"name\":\"solveNQueens\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":[[\".Q..\",\"...Q\",\"Q...\",\"..Q.\"],[\"..Q.\",\"Q...\",\"...Q\",\".Q..\"]]},{\"inputs\":[1],\"expected\":[[\"Q\"]]}]}";
}
