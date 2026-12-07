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
 * LeetCode 473 · 火柴拼正方形 / Matchsticks to Square · Medium
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #441
 * https://leetcode.cn/problems/matchsticks-to-square/
 * 排序 + 回溯、动态规划 (Bit Mask)、回溯 (枚举所有候选)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0473.Matchsticks%20to%20Square/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
 */
public class LT0473MatchsticksToSquare {
    public boolean makesquare(int[] matchsticks) {
        return new Method1.Solution().makesquare(matchsticks);
    }

    public boolean makesquareV2(int[] matchsticks) {
        return new Method2.Solution().makesquare(matchsticks);
    }

    public boolean makesquareV3(int[] matchsticks) {
        return new Method3.Solution().makesquare(matchsticks);
    }

    /**
     * 解法 1 · 排序 + 回溯
     * 四边等长即总和能被 $4$ 整除，且没有一根超过边长。把火柴分配到四条边， $n≤ 15$，朴素 $4^n$ 需剪枝。 从大到小放：当前棍尝试加入每条尚未超长的边，相同长度的边只试一次。边长或最大棍不合法则直接失败。 大棍先放更容易提前超限；相等边去重避免对称状态。 用 $edges[i]$ 记录正方形每条边当前的长度，对于第 $u$ 根火柴，尝试把它加到 $edges[i]$ 每条边，若加入后 $edges[i]$ 不超过正方形期望长度 $x$，则继续往下递归 $u+1$ 根火柴。若所有火柴都能被加入，说明满足拼成正方形的要求。 这里对 $matchsticks$ 从大到小排序，可以减少搜索次数。
     * 时间复杂度 O(4^n)。其中 n 表示 matchsticks 的长度。每根火柴可以被放入正方形的 4 条边，共有 n 根火柴。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0473.Matchsticks%20to%20Square/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean makesquare(int[] matchsticks) {
                // 四边等长即总和能被 4 整除，且没有一根超过边长。把火柴分配到四条边， n\le 15，朴素 4^n 需剪枝。 从大到小放：当前棍尝试加入每条尚未超长的边，相同长度的边只试一次。边长或最大棍不合法则直接失败。 大棍先放更容易提前超限；相等边去重避免对称状态。
                int s = 0, mx = 0;
                for (int v : matchsticks) {
                    s += v;
                    mx = Math.max(mx, v);
                }
                int x = s / 4, mod = s % 4;
                if (mod != 0 || x < mx) {
                    return false;
                }
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(matchsticks);
                int[] edges = new int[4];
                return dfs(matchsticks.length - 1, x, matchsticks, edges);
            }

            private boolean dfs(int u, int x, int[] matchsticks, int[] edges) {
                if (u < 0) {
                    return true;
                }
                for (int i = 0; i < 4; ++i) {
                    if (i > 0 && edges[i - 1] == edges[i]) {
                        continue;
                    }
                    edges[i] += matchsticks[u];
                    if (edges[i] <= x && dfs(u - 1, x, matchsticks, edges)) {
                        return true;
                    }
                    edges[i] -= matchsticks[u];
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (Bit Mask)
     * We can represent which matchsticks have been used with a bitmask. For each subset of matchsticks, we track the current "partial side" length (sum modulo target side length). If we can use all matchsticks such that each completed side reaches exactly the target length, we have a valid square. Memoization avoids recomputing results for the same subset.
     * 时间: O(n * 2 ^ n) 空间: O(n + 2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] dp;
            private int length;
            private int n;

            public boolean makesquare(int[] matchsticks) {
                int totalLength = Arrays.stream(matchsticks).sum();
                if (totalLength % 4 != 0) return false;

                length = totalLength / 4;
                if (Arrays.stream(matchsticks).max().getAsInt() > length) {
                    return false;
                }

                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(matchsticks);
                reverse(matchsticks);
                this.n = matchsticks.length;
                this.dp = new int[1 << n];
                Arrays.fill(dp, Integer.MIN_VALUE);

                return dfs((1 << n) - 1, matchsticks) == 0;
            }

            private int dfs(int mask, int[] matchsticks) {
                if (mask == 0) return 0;
                if (dp[mask] != Integer.MIN_VALUE) return dp[mask];

                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        int res = dfs(mask ^ (1 << i), matchsticks);
                        if (res >= 0 && res + matchsticks[i] <= length) {
                            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                            dp[mask] = (res + matchsticks[i]) % length;
                            return dp[mask];
                        }

                        if (mask == (1 << n) - 1) {
                            dp[mask] = -1;
                            return -1;
                        }
                    }
                }

                dp[mask] = -1;
                return dp[mask];
            }

            private void reverse(int[] matchsticks) {
                for (int i = 0, j = matchsticks.length - 1; i < j; i++, j--) {
                    int temp = matchsticks[i];
                    matchsticks[i] = matchsticks[j];
                    matchsticks[j] = temp;
                }
            }
        }
    }

    /**
     * 解法 3 · 回溯 (枚举所有候选)
     * To form a square, we need to partition matchsticks into `4` groups with equal sums. Each matchstick must be assigned to exactly one side. We try placing each matchstick on each of the `4` sides recursively. If we successfully place all matchsticks and all `4` sides have equal length, we found a valid square.
     * 时间: O(4 ^ n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean makesquare(int[] matchsticks) {
                int sum = Arrays.stream(matchsticks).sum();
                if (sum % 4 != 0) return false;

                int[] sides = new int[4];
                return dfs(matchsticks, sides, 0);
            }

            private boolean dfs(int[] matchsticks, int[] sides, int i) {
                if (i == matchsticks.length) {
                    return sides[0] == sides[1] && sides[1] == sides[2] && sides[2] == sides[3];
                }

                for (int j = 0; j < 4; j++) {
                    sides[j] += matchsticks[i];
                    if (dfs(matchsticks, sides, i + 1)) return true;
                    sides[j] -= matchsticks[i];
                }

                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(473, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":473,\"name\":\"makesquare\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2,2,2]],\"expected\":true},{\"inputs\":[[3,3,3,3,4]],\"expected\":false}]}";
}
