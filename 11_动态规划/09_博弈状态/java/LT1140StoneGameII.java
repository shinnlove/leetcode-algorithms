package com.shinnlove.springall.algorithm.leetcode.dp_11.game;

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
 * LeetCode 1140 · 石子游戏 II / Stone Game II · Medium
 * 11_动态规划 / 09_博弈状态 · 全局 #634
 * https://leetcode.cn/problems/stone-game-ii/
 * 前缀和 + 记忆化搜索、动态规划 (自顶向下)、动态规划 (自顶向下) + 后缀 Sum
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1140.Stone%20Game%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-ii.md
 */
public class LT1140StoneGameII {
    public int stoneGameII(int[] piles) {
        return new Method1.Solution().stoneGameII(piles);
    }

    public int stoneGameIIV2(int[] piles) {
        return new Method2.Solution().stoneGameII(piles);
    }

    public int stoneGameIIV3(int[] piles) {
        return new Method3.Solution().stoneGameII(piles);
    }

    /**
     * 解法 1 · 前缀和 + 记忆化搜索
     * 双方轮流从剩余前缀取 $1..2M$ 堆，状态为起点下标与当前 $M$。直接搜索重复子问题很多。前缀和给出「从 $i$ 到末尾的石子总和」，当前人得到的是该总和减去对手在新状态的最优。 若 $2M$ 已覆盖剩余堆，则一次取完；否则枚举取堆数并记忆化。爱丽丝从 $(0,1)$ 出发。 由于玩家每次可以拿走前 $X$ 堆的所有石子，也就是说能拿走一个区间的石子，因此，我们可以先预处理出一个长度为 $n+1$ 的前缀和数组 $s$，其中 $s[i]$ 表示数组 `piles` 的前 $i$ 个元素的和。 然后我们设计一个函数 $dfs(i, m)$，表示当前轮到的人可以从数组 `piles` 的下标 $i$ 开始拿，且当前的 $M$ 为 $m$ 时，当前轮到的人能够拿到的最大石子数。初始时爱丽丝从下标 $0$ 开始，且 $M=1$，所以我们需要求的答案为 $dfs(0, 1)$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为数组 piles 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1140.Stone%20Game%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] s;
            private Integer[][] f;
            private int n;

            public int stoneGameII(int[] piles) {
                // 双方轮流从剩余前缀取 1..2M 堆，状态为起点下标与当前 M。直接搜索重复子问题很多。前缀和给出「从 i 到末尾的石子总和」，当前人得到的是该总和减去对手在新状态的最优。 若 2M 已覆盖剩余堆，则一次取完；否则枚举取堆数并记忆化。爱丽丝从 (0,1) 出发。
                n = piles.length;
                s = new int[n + 1];
                f = new Integer[n][n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + piles[i];
                }
                return dfs(0, 1);
            }

            private int dfs(int i, int m) {
                if (m * 2 >= n - i) {
                    return s[n] - s[i];
                }
                if (f[i][m] != null) {
                    return f[i][m];
                }
                int res = 0;
                for (int x = 1; x <= m * 2; ++x) {
                    res = Math.max(res, s[n] - s[i] - dfs(i + x, Math.max(m, x)));
                }
                return f[i][m] = res;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * This is a two-player game where Alice and Bob take turns picking piles from the front. The key insight is that both players play optimally, meaning Alice tries to maximize her score while Bob tries to minimize Alice's score. We can model this using recursion with memoization, tracking whose turn it is, the current index, and the value of `M`. When it's Alice's turn, she picks the option that maximizes her total; when it's B…
     * 时间: O(n ^ 3) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-ii.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][][] dp;

            public int stoneGameII(int[] piles) {
                int n = piles.length;
                dp = new int[2][n][n + 1];
                for (int[][] layer : dp) {
                    for (int[] row : layer) {
                        Arrays.fill(row, -1);
                    }
                }

                return dfs(1, 0, 1, piles);
            }

            private int dfs(int alice, int i, int M, int[] piles) {
                if (i == piles.length) return 0;
                if (dp[alice][i][M] != -1) return dp[alice][i][M];

                int res = alice == 1 ? 0 : Integer.MAX_VALUE;
                int total = 0;

                for (int X = 1; X <= 2 * M; X++) {
                    if (i + X > piles.length) break;
                    total += piles[i + X - 1];
                    if (alice == 1) {
                        res = Math.max(res, total + dfs(0, i + X, Math.max(M, X), piles));
                    } else {
                        res = Math.min(res, dfs(1, i + X, Math.max(M, X), piles));
                    }
                }

                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[alice][i][M] = res;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下) + 后缀 Sum
     * Instead of tracking both players separately, we can simplify by focusing on a single player's perspective. At each position, the current player wants to maximize their own score. The trick is that whatever stones remain after the current player's turn will be split optimally by the opponent. Using suffix sums, if the current player takes some stones, their score equals those stones plus whatever remains minus the opponent's…
     * 时间: O(n ^ 3) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;
            private int[] suffixSum;

            public int stoneGameII(int[] piles) {
                int n = piles.length;
                dp = new int[n][n + 1];
                for (int i = 0; i < n; i++) {
                    Arrays.fill(dp[i], -1);
                }

                suffixSum = new int[n];
                suffixSum[n - 1] = piles[n - 1];
                for (int i = n - 2; i >= 0; i--) {
                    suffixSum[i] = piles[i] + suffixSum[i + 1];
                }

                return dfs(0, 1);
            }

            private int dfs(int i, int M) {
                if (i == suffixSum.length) return 0;
                if (dp[i][M] != -1) return dp[i][M];

                int res = 0;
                for (int X = 1; X <= 2 * M; X++) {
                    if (i + X > suffixSum.length) break;
                    res = Math.max(res, suffixSum[i] - dfs(i + X, Math.max(M, X)));
                }

                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                return dp[i][M] = res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1140, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1140,\"name\":\"stoneGameII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,7,9,4,4]],\"expected\":10},{\"inputs\":[[1,2,3,4,5,100]],\"expected\":104}]}";
}
