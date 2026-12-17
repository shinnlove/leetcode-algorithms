package com.shinnlove.springall.algorithm.leetcode.prefix_13.matrix;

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
 * LeetCode 2017 · 网格游戏 / Grid Game · Medium
 * 配套笔记  ../LT_2017_前后缀与差分_网格游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,5,4],[1,5,1]]] → 4
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #1814
 * https://leetcode.cn/problems/grid-game/
 * 前缀和、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2017.Grid%20Game/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grid-game.md
 */
public class LT2017GridGame {
    public long gridGame(int[][] grid) {
        return new Method1.Solution().gridGame(grid);
    }

    public long gridGameV2(int[][] grid) {
        return new Method2.Solution().gridGame(grid);
    }

    /**
     * 解法 1 · 前缀和
     * 两行网格，第一个机器人从左上到右下只能先右后下再右，拐弯列 $j$ 唯一决定其路径。第二个机器人在剩余格子中取最优，只会走「第一行 $j$ 右侧」或「第二行 $j$ 左侧」之一。 $n ≤ 5 × 10^4$，枚举 $j$ 须 $O(1)$ 得到两段和。用第一行剩余后缀 $s_1$ 与第二行已走前缀 $s_2$，第二个机器人得 $max(s_1,s_2)$。 第一个机器人要最小化该值，故对每个 $j$ 取 $min$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是网格的列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2017.Grid%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long gridGame(int[][] grid) {
                long ans = Long.MAX_VALUE;
                long s1 = 0, s2 = 0;
                for (int v : grid[0]) {
                    // 1. 样例 1 中，观察本行执行后 s1 的变化（节选）  2 → 7 → 11。
                    s1 += v;
                }
                int n = grid[0].length;
                for (int j = 0; j < n; ++j) {
                    s1 -= grid[0][j];
                    // 2. ans 是滚动维护的历史最小值。新候选 Math.max(s1, s2) 不能改进时保留原值。
                    ans = Math.min(ans, Math.max(s1, s2));
                    s2 += grid[1][j];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * Robot 1 must go right along row `0`, drop down to row `1` at some column, then continue right. After Robot 1 collects its points (setting those cells to `0`), Robot 2 follows optimally. Robot 1 wants to minimize Robot 2's maximum possible score. We try every possible column where Robot 1 drops down and simulate Robot 2's best response.
     * 时间: O(n ^ 3) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grid-game.md
     */
    public static class Method2 {
        public static class Solution {
            public long gridGame(int[][] grid) {
                int cols = grid[0].length;
                long res = Long.MAX_VALUE;

                long top1 = 0;
                for (int i = 0; i < cols; i++) {
                    // 1. 样例 1 中，观察本行执行后 top1 的变化（节选）  2 → 7 → 11。
                    top1 += grid[0][i];
                    long bottom1 = 0;
                    for (int j = i; j < cols; j++) {
                        bottom1 += grid[1][j];
                    }

                    long top2 = 0, robot2 = 0;
                    for (int j = 0; j < cols; j++) {
                        if (j > i) {
                            top2 += grid[0][j];
                        }

                        long bottom2 = 0;
                        for (int k = j; k < i; k++) {
                            bottom2 += grid[1][k];
                        }
                        // 2. robot2 是滚动维护的历史最大值。新候选 top2 + bottom2 不能改进时保留原值。
                        robot2 = Math.max(robot2, top2 + bottom2);
                    }

                    // 3. res 是滚动维护的历史最小值。新候选 robot2 不能改进时保留原值。
                    res = Math.min(res, robot2);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2017, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2017,\"name\":\"gridGame\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,5,4],[1,5,1]]],\"expected\":4},{\"inputs\":[[[3,3,1],[8,5,2]]],\"expected\":4},{\"inputs\":[[[1,3,1,15],[1,3,3,1]]],\"expected\":7}]}";
}
