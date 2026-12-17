package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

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
 * LeetCode 2787 · 将一个数字表示成幂的和的方案数 / Ways to Express an Integer as Sum of Powers · Medium
 * 配套笔记  ../LT_2787_动态规划_将一个数字表示成幂的和的方案数.md
 * 手算样例 1（参数列表 → 参考结果）  [10,2] → 1
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #955
 * https://leetcode.cn/problems/ways-to-express-an-integer-as-sum-of-powers/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2787.Ways%20to%20Express%20an%20Integer%20as%20Sum%20of%20Powers/README.md
 */
public class LT2787WaysToExpressAnIntegerAsSumOfPowers {
    public int numberOfWays(int n, int x) {
        return new Method1.Solution().numberOfWays(n, x);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 把 $n$ 写成若干互不相同正整数的 $x$ 次幂之和，求方案数。幂次增长很快，可用的底数不超过 $n$，但选或不选仍是子集问题。 这是以 $i^x$ 为物品、容量为 $n$ 的 $0$-$1$ 背包。 $f[i][j]$ 表示考虑前 $i$ 个底数、和为 $j$ 的方案，转移为不选或选 $i^x$。答案为 $f[n][n]$，对 $10^9+7$ 取模。 我们定义 $f[i][j]$ 表示在前 $i$ 个正整数中选取一些数的 $x$ 次幂之和等于 $j$ 的方案数，初始时 $f[0][0] = 1$，其余均为 $0$。答案为 $f[n][n]$。 对于每个正整数 $i$，我们可以选择不选它或者选它： - 不选它：此时方案数为 $f[i-1][j]$； - 选它：此时方案数为 $f[i-1][j-i^x]$（前提是 $j ≥ i^x$）。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是题目中给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2787.Ways%20to%20Express%20an%20Integer%20as%20Sum%20of%20Powers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfWays(int n, int x) {
                // 把 n 写成若干互不相同正整数的 x 次幂之和，求方案数。幂次增长很快，可用的底数不超过 n，但选或不选仍是子集问题。 这是以 i^x 为物品、容量为 n 的 0-1 背包。 f[i][j] 表示考虑前 i 个底数、和为 j 的方案，转移为不选或选 i^x。答案为 f[n][n]，对 10^9+7 取模。
                final int mod = (int) 1e9 + 7;
                int[][] f = new int[n + 1][n + 1];
                f[0][0] = 1;
                for (int i = 1; i <= n; ++i) {
                    long k = (long) Math.pow(i, x);
                    for (int j = 0; j <= n; ++j) {
                        f[i][j] = f[i - 1][j];
                        if (k <= j) {
                            f[i][j] = (f[i][j] + f[i - 1][j - (int) k]) % mod;
                        }
                    }
                }
                // 需要交出的状态是 f[n][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n][n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2787, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2787,\"name\":\"numberOfWays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,2],\"expected\":1},{\"inputs\":[4,1],\"expected\":2}]}";
}
