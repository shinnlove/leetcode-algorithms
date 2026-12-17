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
 * LeetCode 79 · 单词搜索 / Word Search · Medium
 * 配套笔记  ../LT_0079_回溯_单词搜索.md
 * 手算样例 1（参数列表 → 参考结果）  [[["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]],"ABCCED"] → true
 * 自测  同一路径不能重复利用某个格子，但失败后它应可用于另一条路径。只允许上下左右移动。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #24
 * https://leetcode.cn/problems/word-search/
 * 原地标记与回溯、字符频率剪枝与稀有端优先搜索、集合记录当前路径占用的格子
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0079.Word%20Search/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word.md
 */
public class LT0079WordSearch {
    public boolean exist(char[][] board, String word) {
        return new Method1.Solution().exist(board, word);
    }

    public boolean existV2(char[][] board, String word) {
        return new Method2.Solution().exist(board, word);
    }

    public boolean existV3(char[][] board, String word) {
        return new Method3.Solution().exist(board, word);
    }

    /**
     * 解法 1 · 原地标记与回溯
     * 若从每个格子出发走出长度为 $|word|$ 的路径再比对，网格至多 $6 × 6$、 $|word| ≤ 15$，不及时剪枝则搜索量过大。必须边走边比较，失配立刻返回，且同一格子不能使用两次。 路径必须与 $word$ 逐字符对齐，因此搜索状态可以写成 $dfs(i, j, k)$：当前位置 $(i, j)$ 对齐 $word[k]$。匹配后将格子改为 `'0'` 防止重入，再向四邻搜索 $k+1$，返回时还原。字母本身不是 `'0'`，因此不必另开访问数组。枚举每一个起点，任一成功即可。
     * 时间复杂度 O(mn 3^k)，空间复杂度 O(min(mn, k))。其中 m 和 n 分别是网格的行数和列数；而 k 是字符串 word 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0079.Word%20Search/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private String word;
            private char[][] board;

            public boolean exist(char[][] board, String word) {
                m = board.length;
                n = board[0].length;
                this.word = word;
                this.board = board;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (dfs(i, j, 0)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            private boolean dfs(int i, int j, int k) {
                if (k == word.length() - 1) {
                    return board[i][j] == word.charAt(k);
                }
                if (board[i][j] != word.charAt(k)) {
                    return false;
                }
                char c = board[i][j];
                // 1. 将本条路径上的格子暂时标记为不可用，防止同一字符被反复借用。
                board[i][j] = '0';
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int u = 0; u < 4; ++u) {
                    int x = i + dirs[u], y = j + dirs[u + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] != '0' && dfs(x, y, k + 1)) {
                        return true;
                    }
                }
                // 2. 这条路径没有成功，恢复原字符才能让别的起点再次尝试。
                board[i][j] = c;
                return false;
            }
        }
    }

    /**
     * 解法 2 · 字符频率剪枝与稀有端优先搜索
     * 以 dfs(board, word, r, c, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * We want to check if the word can be formed by moving up/down/left/right in the grid, using each cell at most once in a single path. Instead of keeping a separate `visited` matrix (extra space), we temporarily mark the current cell as used by replacing its character with a special value (like `'#'`). This means: - If we ever see `'#'`, we know this cell is already in our current path → we can't reuse it. - After exploring fr…
     * 时间: O(m * 4 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word.md
     */
    public static class Method2 {
        public static class Solution {
            private int ROWS, COLS;

            public boolean exist(char[][] board, String word) {
                ROWS = board.length;
                COLS = board[0].length;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (dfs(board, word, r, c, 0)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            private boolean dfs(char[][] board, String word, int r, int c, int i) {
                if (i == word.length()) {
                    return true;
                }
                if (r < 0 || c < 0 || r >= ROWS || c >= COLS ||
                    board[r][c] != word.charAt(i) || board[r][c] == '#') {
                    return false;
                }

                board[r][c] = '#';
                boolean res = dfs(board, word, r + 1, c, i + 1) ||
                              dfs(board, word, r - 1, c, i + 1) ||
                              dfs(board, word, r, c + 1, i + 1) ||
                              dfs(board, word, r, c - 1, i + 1);
                board[r][c] = word.charAt(i);
                return res;
            }
        }
    }

    /**
     * 解法 3 · 集合记录当前路径占用的格子
     * 以 dfs(board, word, r, c, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * We need to check if the word can be formed by walking up/down/left/right on the grid, using each cell at most once in the same path. So for every cell, we try to start the word there: - If the current cell matches the current character, we move to its 4 neighbors for the next character. - While exploring, we mark the cell as visited (in a hash set) so we don't reuse it in the same path. - If a path fails, we undo (backtrack…
     * 时间: O(m * 4 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word.md
     */
    public static class Method3 {
        public static class Solution {
            private int ROWS, COLS;
            private Set<Pair<Integer, Integer>> path = new HashSet<>();

            public boolean exist(char[][] board, String word) {
                ROWS = board.length;
                COLS = board[0].length;

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        if (dfs(board, word, r, c, 0)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            private boolean dfs(char[][] board, String word, int r, int c, int i) {
                if (i == word.length()) {
                    return true;
                }

                if (r < 0 || c < 0 || r >= ROWS || c >= COLS ||
                    board[r][c] != word.charAt(i) ||
                    path.contains(new Pair<>(r, c))) {
                    return false;
                }

                path.add(new Pair<>(r, c));
                boolean res = dfs(board, word, r + 1, c, i + 1) ||
                              dfs(board, word, r - 1, c, i + 1) ||
                              dfs(board, word, r, c + 1, i + 1) ||
                              dfs(board, word, r, c - 1, i + 1);
                path.remove(new Pair<>(r, c));

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(79, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":79,\"name\":\"exist\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"A\",\"B\",\"C\",\"E\"],[\"S\",\"F\",\"C\",\"S\"],[\"A\",\"D\",\"E\",\"E\"]],\"ABCCED\"],\"expected\":true},{\"inputs\":[[[\"A\",\"B\",\"C\",\"E\"],[\"S\",\"F\",\"C\",\"S\"],[\"A\",\"D\",\"E\",\"E\"]],\"SEE\"],\"expected\":true},{\"inputs\":[[[\"A\",\"B\",\"C\",\"E\"],[\"S\",\"F\",\"C\",\"S\"],[\"A\",\"D\",\"E\",\"E\"]],\"ABCB\"],\"expected\":false}]}";
}
