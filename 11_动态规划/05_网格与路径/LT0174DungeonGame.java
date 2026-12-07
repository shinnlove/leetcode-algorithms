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
 * LeetCode 174 · 地下城游戏 / Dungeon Game · Hard
 * 11_动态规划 / 05_网格与路径 · 全局 #447
 * https://leetcode.cn/problems/dungeon-game/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0174.Dungeon%20Game/README.md
 */
public class LT0174DungeonGame {
    public int calculateMinimumHP(int[][] dungeon) {
        return new Method1.Solution().calculateMinimumHP(dungeon);
    }

    /**
     * 解法 1 · 动态规划
     * 骑士只能向右或向下，血量随时至少为 $1$，求出发前最少初始血量。自顶向下枚举路径在 $200× 200$ 上不可行。前方需要的血量决定当前最低要求，因此从终点倒推：到达下一格所需血量减去本格收益，再与 $1$ 取最大，避免出现非正血量。两个方向取更省的那条。 我们定义 $dp[i][j]$ 表示从 $(i, j)$ 到终点所需的最小初始值，那么 $dp[i][j]$ 的值可以由 $dp[i+1][j]$ 和 $dp[i][j+1]$ 得到，即： $$ dp[i][j] = max(min(dp[i+1][j], dp[i][j+1]) - dungeon[i][j], 1) $$ 初始时 $dp[m][n-1]$ 和 $dp[m-1][n]$ 都为 $1$，其他位置的值为最大值。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为地牢的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0174.Dungeon%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int calculateMinimumHP(int[][] dungeon) {
                // 骑士只能向右或向下，血量随时至少为 1，求出发前最少初始血量。自顶向下枚举路径在 200\times 200 上不可行。前方需要的血量决定当前最低要求，因此从终点倒推：到达下一格所需血量减去本格收益，再与 1 取最大，避免出现非正血量。两个方向取更省的那条。
                int m = dungeon.length, n = dungeon[0].length;
                int[][] dp = new int[m + 1][n + 1];
                for (int[] e : dp) {
                    Arrays.fill(e, 1 << 30);
                }
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[m][n - 1] = dp[m - 1][n] = 1;
                for (int i = m - 1; i >= 0; --i) {
                    for (int j = n - 1; j >= 0; --j) {
                        dp[i][j] = Math.max(1, Math.min(dp[i + 1][j], dp[i][j + 1]) - dungeon[i][j]);
                    }
                }
                return dp[0][0];
            }
        }
    }


    /**
     * 解法 2 · 记忆化
     * 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0174_dungeon_game/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int calculateMinimumHP(int[][] dungeon) {
                int m = dungeon.length;
                int n = dungeon[0].length;
                int[][] memo = new int[m][n];
                return Math.max(1, 1 - traverse(dungeon, 0, 0, memo));
            }

            private int traverse(int[][] dungeon, int r, int c, int[][] memo) {
                if (r == dungeon.length - 1 && c == dungeon[0].length - 1) {
                    return dungeon[r][c];
                }
                if (memo[r][c] != 0) {
                    return memo[r][c];
                }
                int res = Integer.MIN_VALUE;
                if (r + 1 < dungeon.length) {
                    res = Math.max(res, traverse(dungeon, r + 1, c, memo));
                }
                if (c + 1 < dungeon[0].length) {
                    res = Math.max(res, traverse(dungeon, r, c + 1, memo));
                }
                res = Math.min(dungeon[r][c], res + dungeon[r][c]);
                memo[r][c] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(174, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":174,\"name\":\"calculateMinimumHP\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[-2,-3,3],[-5,-10,1],[10,30,-5]]],\"expected\":7},{\"inputs\":[[[0]]],\"expected\":1}]}";
}
