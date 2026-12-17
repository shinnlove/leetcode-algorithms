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
 * LeetCode 999 · 可以被一步捕获的棋子数 / Available Captures for Rook · Easy
 * 配套笔记  ../LT_0999_矩阵与模拟_可以被一步捕获的棋子数.md
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1540
 * https://leetcode.cn/problems/available-captures-for-rook/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0999.Available%20Captures%20for%20Rook/README.md
 */
public class LT0999AvailableCapturesForRook {
    public int numRookCaptures(char[][] board) {
        return new Method1.Solution().numRookCaptures(board);
    }

    /**
     * 解法 1 · 模拟
     * $8× 8$ 棋盘上一辆车，沿直线吃卒、象挡路。先定位 `'R'`，再向四向走：遇象停止，遇卒计数并停止该方向。规模固定，模拟即可。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是棋盘的行数和列数，本题中 m = n = 8。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0999.Available%20Captures%20for%20Rook/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numRookCaptures(char[][] board) {
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                int n = board.length;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (board[i][j] == 'R') {
                            int ans = 0;
                            for (int k = 0; k < 4; ++k) {
                                int x = i + dirs[k], y = j + dirs[k + 1];
                                while (x >= 0 && x < n && y >= 0 && y < n && board[x][y] != 'B') {
                                    if (board[x][y] == 'p') {
                                        ++ans;
                                        break;
                                    }
                                    x += dirs[k];
                                    y += dirs[k + 1];
                                }
                            }
                            return ans;
                        }
                    }
                }
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(999, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":999,\"name\":\"numRookCaptures\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"p\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"R\",\".\",\".\",\".\",\"p\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"p\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"]]],\"expected\":3},{\"inputs\":[[[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\"p\",\"p\",\"p\",\"p\",\"p\",\".\",\".\"],[\".\",\"p\",\"p\",\"B\",\"p\",\"p\",\".\",\".\"],[\".\",\"p\",\"B\",\"R\",\"B\",\"p\",\".\",\".\"],[\".\",\"p\",\"p\",\"B\",\"p\",\"p\",\".\",\".\"],[\".\",\"p\",\"p\",\"p\",\"p\",\"p\",\".\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"]]],\"expected\":0},{\"inputs\":[[[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"p\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"p\",\".\",\".\",\".\",\".\"],[\"p\",\"p\",\".\",\"R\",\".\",\"p\",\"B\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"B\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\"p\",\".\",\".\",\".\",\".\"],[\".\",\".\",\".\",\".\",\".\",\".\",\".\",\".\"]]],\"expected\":3}]}";
}
