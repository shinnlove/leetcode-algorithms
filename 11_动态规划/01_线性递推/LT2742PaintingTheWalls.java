package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 2742 · 给墙壁刷油漆 / Painting the Walls · Hard
 * 11_动态规划 / 01_线性递推 · 全局 #1225
 * https://leetcode.cn/problems/painting-the-walls/
 * 记忆化搜索、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2742.Painting%20the%20Walls/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/painting-the-walls.md
 */
public class LT2742PaintingTheWalls {
    public int paintWalls(int[] cost, int[] time) {
        return new Method1.Solution().paintWalls(cost, time);
    }

    public int paintWallsV2(int[] cost, int[] time) {
        return new Method2.Solution().paintWalls(cost, time);
    }

    public int paintWallsV3(int[] cost, int[] time) {
        return new Method3.Solution().paintWalls(cost, time);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 付费油漆匠刷第 $i$ 面墙花费 $cost[i]$ 并耗时 $time[i]$，其间免费匠可刷同样数量的墙。枚举付费集合后验证时间，子集数为 $2^n$、 $n≤ 500$，不可行。 从左到右决定当前墙给谁刷：付给费匠则剩余免费额度增加 $time[i]$，给免费匠则额度减 $1$。状态 $(i,j)$ 表示从第 $i$ 面起、当前免费时能为 $j$ 的最少花费；剩余墙数不超过 $j$ 时花费为 $0$。记忆化后复杂度与 $n^2$ 同阶。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2742.Painting%20the%20Walls/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[] cost;
            private int[] time;
            private Integer[][] f;

            public int paintWalls(int[] cost, int[] time) {
                n = cost.length;
                this.cost = cost;
                this.time = time;
                f = new Integer[n][n << 1 | 1];
                return dfs(0, n);
            }

            private int dfs(int i, int j) {
                if (n - i <= j - n) {
                    return 0;
                }
                if (i >= n) {
                    return 1 << 30;
                }
                if (f[i][j] == null) {
                    f[i][j] = Math.min(dfs(i + 1, j + time[i]) + cost[i], dfs(i + 1, j - 1));
                }
                return f[i][j];
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems. The state `(i, remain)` can be reached through different paths, and we recompute the same results multiple times. By caching results in a memoization table, we ensure each unique state is computed only once. The table has dimensions `n x (n + 1)` since `remain` ranges from 0 to n.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/painting-the-walls.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] dp;

            public int paintWalls(int[] cost, int[] time) {
                dp = new int[cost.length][cost.length + 1];
                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }
                return dfs(cost, time, 0, cost.length);
            }

            private int dfs(int[] cost, int[] time, int i, int remain) {
                if (remain <= 0) {
                    return 0;
                }
                if (i == cost.length) {
                    return Integer.MAX_VALUE;
                }
                if (dp[i][remain] != -1) {
                    return dp[i][remain];
                }

                int paint = dfs(cost, time, i + 1, remain - 1 - time[i]);
                if (paint != Integer.MAX_VALUE) paint += cost[i];

                int skip = dfs(cost, time, i + 1, remain);
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                return dp[i][remain] = Math.min(paint, skip);
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * We can convert the top-down solution to bottom-up by filling the DP table iteratively. Starting from the last wall and working backward, we compute the minimum cost for each state. The recurrence relation remains the same: for each wall, we either pay to paint it or skip it, taking the minimum cost.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/painting-the-walls.md
     */
    public static class Method3 {
        public static class Solution {
            public int paintWalls(int[] cost, int[] time) {
                int n = cost.length;
                int[][] dp = new int[n + 1][n + 2];
                for (int remain = 1; remain <= n; remain++) {
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[n][remain] = Integer.MAX_VALUE;
                }

                for (int i = n - 1; i >= 0; i--) {
                    for (int remain = 1; remain <= n; remain++) {
                        int paint = dp[i + 1][Math.max(remain - 1 - time[i], 0)];
                        if (paint != Integer.MAX_VALUE) paint += cost[i];

                        int skip = dp[i + 1][remain];
                        dp[i][remain] = Math.min(paint, skip);
                    }
                }

                return dp[0][n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2742, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2742,\"name\":\"paintWalls\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2],[1,2,3,2]],\"expected\":3},{\"inputs\":[[2,3,4,2],[1,1,1,1]],\"expected\":4}]}";
}
