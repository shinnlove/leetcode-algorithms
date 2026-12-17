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
 * LeetCode 279 · 完全平方数 / Perfect Squares · Medium
 * 配套笔记  ../LT_0279_动态规划_完全平方数.md
 * 把平方数当作无限可用硬币。
 * 手算样例 1（参数列表 → 参考结果）  [12] → 3
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #226
 * https://leetcode.cn/problems/perfect-squares/
 * 动态规划(完全背包)、动态规划优化、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0279.Perfect%20Squares/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/perfect-squares.md
 */
public class LT0279PerfectSquares {
    public int numSquares(int n) {
        return new Method1.Solution().numSquares(n);
    }

    public int numSquaresV2(int n) {
        return new Method2.Solution().numSquares(n);
    }

    public int numSquaresV3(int n) {
        return new Method3.Solution().numSquares(n);
    }

    /**
     * 解法 1 · 动态规划(完全背包)
     * 完全平方数可重复使用，求组成 $n$ 的最少个数，即完全背包。物品为 $1^2,\ldots,m^2$（ $m=⌊\sqrt{n}⌋$）。 $f[i][j]$ 表示用前 $i$ 种平方数凑 $j$ 的最少个数，转移为不选或再加一个 $i^2$。 我们定义 $f[i][j]$ 表示使用数字 $1, 2, …, i$ 的完全平方数组成和为 $j$ 的最少数量。初始时 $f[0][0] = 0$，其余位置的值均为正无穷。 我们可以枚举使用的最后一个数字的数量 $k$，那么： $$ f[i][j] = min(f[i - 1][j], f[i - 1][j - i^2] + 1, …, f[i - 1][j - k × i^2] + k) $$ 其中 $i^2$ 表示最后一个数字 $i$ 的完全平方数。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为 sqrt(n) 的整数部分。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0279.Perfect%20Squares/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSquares(int n) {
                // 完全平方数可重复使用，求组成 n 的最少个数，即完全背包。物品为 1^2,\ldots,m^2（ m=\lfloor\sqrt{n}\rfloor）。 f[i][j] 表示用前 i 种平方数凑 j 的最少个数，转移为不选或再加一个 i^2。
                int m = (int) Math.sqrt(n);
                int[][] f = new int[m + 1][n + 1];
                for (int[] g : f) {
                    Arrays.fill(g, 1 << 30);
                }
                f[0][0] = 0;
                for (int i = 1; i <= m; ++i) {
                    for (int j = 0; j <= n; ++j) {
                        f[i][j] = f[i - 1][j];
                        if (j >= i * i) {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i][j], f[i][j - i * i] + 1);
                        }
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 动态规划优化
     * 二维表中 $f[i][j]$ 只依赖 $f[i-1][j]$ 与 $f[i][j-i^2]$，可压成一维，按 $j$ 从小到大更新。
     * f[i][j] 只与 f[i - 1][j] 和 f[i][j - i^2] 有关，因此可以将二维数组优化为一维数组，空间复杂度降为 O(n)。时间复杂度仍为 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0279.Perfect%20Squares/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numSquares(int n) {
                // 二维表中 f[i][j] 只依赖 f[i-1][j] 与 f[i][j-i^2]，可压成一维，按 j 从小到大更新。
                int m = (int) Math.sqrt(n);
                int[] f = new int[n + 1];
                Arrays.fill(f, 1 << 30);
                f[0] = 0;
                for (int i = 1; i <= m; ++i) {
                    for (int j = i * i; j <= n; ++j) {
                        // 1. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[j] = Math.min(f[j], f[j - i * i] + 1);
                    }
                }
                // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * We want to express `n` as a sum of the fewest perfect squares. At each step, we can subtract any perfect square that fits, then recursively solve for the remainder. By trying all possible perfect squares and taking the minimum, we find the optimal answer. This brute-force approach explores all combinations but results in repeated subproblems.
     * 时间: O(n ^ {√ {n}}) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/perfect-squares.md
     */
    public static class Method3 {
        public static class Solution {
            public int numSquares(int n) {
                return dfs(n);
            }

            private int dfs(int target) {
                if (target == 0) {
                    return 0;
                }

                // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  12 → 11 → 10 → 9。
                int res = target;
                for (int i = 1; i * i <= target; i++) {
                    // 2. res 是滚动维护的历史最小值。新候选 1 + dfs(target - i * i) 不能改进时保留原值。
                    res = Math.min(res, 1 + dfs(target - i * i));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(279, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":279,\"name\":\"numSquares\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12],\"expected\":3},{\"inputs\":[13],\"expected\":2}]}";
}
