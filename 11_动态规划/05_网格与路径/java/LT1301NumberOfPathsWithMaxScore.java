package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;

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
 * LeetCode 1301 · 最大得分的路径数目 / Number of Paths with Max Score · Hard
 * 配套笔记  ../LT_1301_动态规划_最大得分的路径数目.md
 * 手算样例 1（参数列表 → 参考结果）  [["E23","2X2","12S"]] → [7,1]
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1899
 * https://leetcode.cn/problems/number-of-paths-with-max-score/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1301.Number%20of%20Paths%20with%20Max%20Score/README.md
 */
public class LT1301NumberOfPathsWithMaxScore {
    public int[] pathsWithMaxScore(List<String> board) {
        return new Method1.Solution().pathsWithMaxScore(board);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 从右下走到左上，每步只能向左、向上或左上。若枚举全部路径再比较得分， $n ≤ 100$，路径条数随格子增长而迅速增加，无法完成。同一格子会被多条路径到达，且题目同时要求最大得分及其方案数。 因此从终点倒推：记 $f[i][j]$ 为到达 $(i,j)$ 的最大得分， $g[i][j]$ 为取得该得分的方案数。格子 $(i,j)$ 只可能来自 $(i+1,j)$、 $(i,j+1)$、 $(i+1,j+1)$ 三者中可达且得分最优的前驱；得分严格更优则覆盖方案数，得分相同则累加。障碍与起点不计入数字，最后对方案数取模。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1301.Number%20of%20Paths%20with%20Max%20Score/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<String> board;
            private int n;
            private int[][] f;
            private int[][] g;
            private final int mod = (int) 1e9 + 7;

            public int[] pathsWithMaxScore(List<String> board) {
                n = board.size();
                this.board = board;
                f = new int[n][n];
                g = new int[n][n];
                for (var e : f) {
                    Arrays.fill(e, -1);
                }
                f[n - 1][n - 1] = 0;
                g[n - 1][n - 1] = 1;
                for (int i = n - 1; i >= 0; --i) {
                    for (int j = n - 1; j >= 0; --j) {
                        update(i, j, i + 1, j);
                        update(i, j, i, j + 1);
                        update(i, j, i + 1, j + 1);
                        if (f[i][j] != -1) {
                            char c = board.get(i).charAt(j);
                            if (c >= '0' && c <= '9') {
                                f[i][j] += (c - '0');
                            }
                        }
                    }
                }
                int[] ans = new int[2];
                if (f[0][0] != -1) {
                    ans[0] = f[0][0];
                    ans[1] = g[0][0];
                }
                return ans;
            }

            private void update(int i, int j, int x, int y) {
                if (x >= n || y >= n || f[x][y] == -1 || board.get(i).charAt(j) == 'X'
                    || board.get(i).charAt(j) == 'S') {
                    return;
                }
                if (f[x][y] > f[i][j]) {
                    f[i][j] = f[x][y];
                    g[i][j] = g[x][y];
                } else if (f[x][y] == f[i][j]) {
                    g[i][j] = (g[i][j] + g[x][y]) % mod;
                }
            }
        }
    }


    /**
     * 解法 2 · 优化前
     * 前置题目： - 如果只算路径和，则本题类似 64. 最小路径和，我的题解。 - 如果只算方案数，则本题类似 63. 不同路径 II，我的题解。 本题是前置题目的综合题。 - 如果往左走的路径和，严格大于往上走的路径和，那么计算方案数时，只需考虑往左走的方案数。 - 如果往上走的路径和，严格大于往左走的路径和，那么计算方案数时，只需考虑往上走的方案数。 - 如果二者一样大，那么根据加法原理，要把两种方案数相加。 本题还可以往左上移动，要额外考虑往左上走的路径和以及方案数。 注意取模。为什么可以在中途取模？原理见 模运算的世界：当加减乘除遇上取模。
     * 时间复杂度：O(mn)，其中 m 和 n 分别是 board 的行数和列数。 空间复杂度：O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/16/d/1301.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] pathsWithMaxScore(List<String> board) {
                final int MOD = 1_000_000_007;
                int m = board.size();
                int n = board.get(0).length();
                int[][] maxSum = new int[m + 1][n + 1]; // 定义同 64 题（改成最大路径和）
                int[][] ways = new int[m + 1][n + 1]; // 定义同 63 题
                for (int[] row : maxSum) {
                    Arrays.fill(row, Integer.MIN_VALUE);
                }
                maxSum[0][0] = 0;
                ways[0][0] = 1;

                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        // 样例 1 中，观察本行执行后 ch 的变化（节选）  E → 2 → 3 → 2。
                        char ch = board.get(i).charAt(j);
                        if (ch == 'X') {
                            continue;
                        }
                        // 左上、正上、正左
                        maxSum[i + 1][j + 1] = Math.max(Math.max(maxSum[i][j], maxSum[i][j + 1]), maxSum[i + 1][j]);
                        int s = maxSum[i + 1][j + 1];
                        long w = 0;
                        // 如果路径和相同，则累加方案数（加法原理）
                        if (maxSum[i][j] == s) {
                            w += ways[i][j];
                        }
                        if (maxSum[i][j + 1] == s) {
                            w += ways[i][j + 1];
                        }
                        if (maxSum[i + 1][j] == s) {
                            w += ways[i + 1][j];
                        }
                        ways[i + 1][j + 1] = (int) (w % MOD);
                        if ('1' <= ch && ch <= '9') {
                            maxSum[i + 1][j + 1] += ch - '0'; // 加上当前格子的值
                        }
                    }
                }

                return maxSum[m][n] < 0 ? new int[]{0, 0} : new int[]{maxSum[m][n], ways[m][n]};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1301, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1301,\"name\":\"pathsWithMaxScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"E23\",\"2X2\",\"12S\"]],\"expected\":[7,1]},{\"inputs\":[[\"E12\",\"1X1\",\"21S\"]],\"expected\":[4,2]},{\"inputs\":[[\"E11\",\"XXX\",\"11S\"]],\"expected\":[0,0]}]}";
}
