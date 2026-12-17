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
 * LeetCode 1861 · 旋转盒子 / Rotating the Box · Medium
 * 配套笔记  ../LT_1861_双指针_旋转盒子.md
 * 手算样例 1（参数列表 → 参考结果）  [[["#",".","#"]]] → [["."],["#"],["#"]]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #721
 * https://leetcode.cn/problems/rotating-the-box/
 * 队列模拟、双指针 - I、双指针 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1861.Rotating%20the%20Box/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotating-the-box.md
 */
public class LT1861RotatingTheBox {
    public char[][] rotateTheBox(char[][] boxGrid) {
        return new Method1.Solution().rotateTheBox(boxGrid);
    }

    public char[][] rotateTheBoxV2(char[][] boxGrid) {
        return new Method2.Solution().rotateTheBox(boxGrid);
    }

    public char[][] rotateTheBoxV3(char[][] boxGrid) {
        return new Method3.Solution().rotateTheBox(boxGrid);
    }

    /**
     * 解法 1 · 队列模拟
     * 先顺时针转 $90^\circ$，再让石头在重力下下落，障碍挡住下落。逐格模拟下落可能反复移动同一颗石头。 旋转后按列从底向上扫描：空位下标入队，遇石头则与队首空位交换，遇障碍清空队列。每格处理一次，石头落到它能到达的最低空位。 我们先将矩阵顺时针旋转 90 度，然后模拟每一列石头的下落过程。 具体地，我们使用一个队列 $q$ 来存储当前列中空位置的行号。遍历每一列，我们从下往上扫描，如果遇到一个石头，我们就将它掉落到 $q$ 中第一个空位置，并将这个空位置从 $q$ 中移除，由于当前位置变成了空位置，我们就将它的行号加入 $q$ 中；如果遇到一个障碍物，我们就清空 $q$，因为石头无法穿过障碍物；如果遇到一个空位置，我们就将它的行号加入 $q$ 中。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1861.Rotating%20the%20Box/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char[][] rotateTheBox(char[][] boxGrid) {
                // 先顺时针转 90^\circ，再让石头在重力下下落，障碍挡住下落。逐格模拟下落可能反复移动同一颗石头。 旋转后按列从底向上扫描：空位下标入队，遇石头则与队首空位交换，遇障碍清空队列。每格处理一次，石头落到它能到达的最低空位。
                int m = boxGrid.length, n = boxGrid[0].length;
                char[][] ans = new char[n][m];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        ans[j][m - i - 1] = boxGrid[i][j];
                    }
                }
                for (int j = 0; j < m; ++j) {
                    Deque<Integer> q = new ArrayDeque<>();
                    for (int i = n - 1; i >= 0; --i) {
                        if (ans[i][j] == '*') {
                            q.clear();
                        } else if (ans[i][j] == '.') {
                            q.offer(i);
                        } else if (!q.isEmpty()) {
                            ans[q.pollFirst()][j] = '#';
                            ans[i][j] = '.';
                            q.offer(i);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针 - I
     * Instead of scanning rightward for each stone, we can use a two-pointer technique. Maintain a pointer `i` that tracks the rightmost available position for a stone. Scan from right to left: when we see a stone, swap it with position `i` and decrement `i`. When we see an obstacle, reset `i` to just before the obstacle. This avoids redundant scanning and processes each cell at most twice.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotating-the-box.md
     */
    public static class Method2 {
        public static class Solution {
            public char[][] rotateTheBox(char[][] boxGrid) {
                int ROWS = boxGrid.length, COLS = boxGrid[0].length;
                for (int r = 0; r < ROWS; r++) {
                    int i = COLS - 1;
                    for (int c = COLS - 1; c >= 0; c--) {
                        if (boxGrid[r][c] == '#') {
                            char tmp = boxGrid[r][c];
                            boxGrid[r][c] = boxGrid[r][i];
                            boxGrid[r][i] = tmp;
                            i--;
                        } else if (boxGrid[r][c] == '*') {
                            i = c - 1;
                        }
                    }
                }
                char[][] res = new char[COLS][ROWS];
                for (int c = 0; c < COLS; c++) {
                    for (int r = ROWS - 1; r >= 0; r--) {
                        res[c][ROWS - 1 - r] = boxGrid[r][c];
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 双指针 - II
     * We can combine the gravity simulation and rotation into a single pass. Instead of modifying the original `grid` and then rotating, we directly write stones and obstacles to their final positions in the rotated result `grid`. This eliminates the need to modify the input and performs both operations simultaneously.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotating-the-box.md
     */
    public static class Method3 {
        public static class Solution {
            public char[][] rotateTheBox(char[][] boxGrid) {
                int ROWS = boxGrid.length, COLS = boxGrid[0].length;
                char[][] res = new char[COLS][ROWS];
                for (int c = 0; c < COLS; c++) {
                    for (int r = 0; r < ROWS; r++) {
                        res[c][r] = '.';
                    }
                }

                for (int r = 0; r < ROWS; r++) {
                    int i = COLS - 1;
                    for (int c = COLS - 1; c >= 0; c--) {
                        if (boxGrid[r][c] == '#') {
                            res[i][ROWS - r - 1] = '#';
                            i--;
                        } else if (boxGrid[r][c] == '*') {
                            res[c][ROWS - r - 1] = '*';
                            i = c - 1;
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1861, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1861,\"name\":\"rotateTheBox\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"#\",\".\",\"#\"]]],\"expected\":[[\".\"],[\"#\"],[\"#\"]]},{\"inputs\":[[[\"#\",\".\",\"*\",\".\"],[\"#\",\"#\",\"*\",\".\"]]],\"expected\":[[\"#\",\".\"],[\"#\",\"#\"],[\"*\",\"*\"],[\".\",\".\"]]},{\"inputs\":[[[\"#\",\"#\",\"*\",\".\",\"*\",\".\"],[\"#\",\"#\",\"#\",\"*\",\".\",\".\"],[\"#\",\"#\",\"#\",\".\",\"#\",\".\"]]],\"expected\":[[\".\",\"#\",\"#\"],[\".\",\"#\",\"#\"],[\"#\",\"#\",\"*\"],[\"#\",\"*\",\".\"],[\"#\",\".\",\"*\"],[\"#\",\".\",\".\"]]}]}";
}
