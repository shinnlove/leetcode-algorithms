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
 * LeetCode 1335 · 工作计划的最低难度 / Minimum Difficulty of a Job Schedule · Hard
 * 配套笔记  ../LT_1335_动态规划_工作计划的最低难度.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,5,4,3,2,1],2] → 7
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1495
 * https://leetcode.cn/problems/minimum-difficulty-of-a-job-schedule/
 * 动态规划、动态规划 (自顶向下)、动态规划 (自顶向下 Optimized)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1335.Minimum%20Difficulty%20of%20a%20Job%20Schedule/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
 */
public class LT1335MinimumDifficultyOfAJobSchedule {
    public int minDifficulty(int[] jobDifficulty, int d) {
        return new Method1.Solution().minDifficulty(jobDifficulty, d);
    }

    public int minDifficultyV2(int[] jobDifficulty, int d) {
        return new Method2.Solution().minDifficulty(jobDifficulty, d);
    }

    public int minDifficultyV3(int[] jobDifficulty, int d) {
        return new Method3.Solution().minDifficulty(jobDifficulty, d);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 把工作序列切成 $d$ 段，每段难度为段内最大值，总和尽量小。工作不可重排， $n ≤ 300$、 $d ≤ 10$，枚举切分点仍过多。前 $i$ 份工作用 $j$ 天的最优只依赖「最后一天做完 $[k..i]$」。 令 $f[i][j]$ 为该最优。倒序枚举 $k$ 时可同步维护段内最大值，转移到 $f[k-1][j-1]$。工作数不足天数则无解。
     * 时间复杂度 O(n^2d)，空间复杂度 O(nd)。其中 n 和 d 分别为工作数量和需要计划的天数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1335.Minimum%20Difficulty%20of%20a%20Job%20Schedule/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDifficulty(int[] jobDifficulty, int d) {
                final int inf = 1 << 30;
                int n = jobDifficulty.length;
                int[][] f = new int[n + 1][d + 1];
                for (var g : f) {
                    Arrays.fill(g, inf);
                }
                f[0][0] = 0;
                for (int i = 1; i <= n; ++i) {
                    for (int j = 1; j <= Math.min(d, i); ++j) {
                        int mx = 0;
                        for (int k = i; k > 0; --k) {
                            // mx 是滚动维护的历史最大值。新候选 jobDifficulty[k - 1] 不能改进时保留原值。
                            mx = Math.max(mx, jobDifficulty[k - 1]);
                            f[i][j] = Math.min(f[i][j], f[k - 1][j - 1] + mx);
                        }
                    }
                }
                return f[n][d] >= inf ? -1 : f[n][d];
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * We need to split `n` jobs across `d` days, where each day must have at least one job, and the difficulty of a day is the maximum difficulty among all jobs scheduled that day. This is a classic partitioning problem. At each step, we decide how many consecutive jobs to assign to the current day, then recursively solve for the remaining jobs and days. We track the maximum job difficulty seen so far for the current day and expl…
     * 时间: O(n * d * m) 空间: O(n * d * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][][] dp;

            public int minDifficulty(int[] jobDifficulty, int d) {
                int n = jobDifficulty.length;
                if (n < d) return -1;
                int m = 0;
                for (int i = 0; i < n; i++) {
                    // 1. m 是滚动维护的历史最大值。新候选 jobDifficulty[i] 不能改进时保留原值。
                    m = Math.max(m, jobDifficulty[i]);
                }

                dp = new int[n][d + 1][m + 5];
                for (int[][] layer : dp) {
                    for (int[] row : layer) {
                        Arrays.fill(row, -1);
                    }
                }

                return dfs(0, d, -1, jobDifficulty);
            }

            private int dfs(int i, int d, int curMax, int[] jobDifficulty) {
                if (i == jobDifficulty.length) return d == 0 ? 0 : Integer.MAX_VALUE / 2;
                if (d == 0) return Integer.MAX_VALUE / 2;
                if (dp[i][d][curMax + 1] != -1) return dp[i][d][curMax + 1];

                // 2. 样例 1 中，观察本行执行后 maxSoFar 的变化（节选）  6 → 6 → 6 → 6。
                int maxSoFar = Math.max(curMax, jobDifficulty[i]);
                int res = Math.min(
                    dfs(i + 1, d, maxSoFar, jobDifficulty),
                    maxSoFar + dfs(i + 1, d - 1, -1, jobDifficulty)
                );

                dp[i][d][curMax + 1] = res;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下 Optimized)
     * The previous approach tracks `cur_max` as part of the state, which can lead to many states. We can optimize by restructuring: instead of tracking the current maximum, we iterate over all possible ending positions for the current day. For each starting position `i` and remaining days `d`, we try ending the day at positions `i, i+1, ..., n-d` (leaving enough jobs for remaining days). While iterating, we maintain a running max…
     * 时间: O(n ^ 2 * d) 空间: O(n * d)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int minDifficulty(int[] jobDifficulty, int d) {
                int n = jobDifficulty.length;
                if (n < d) return -1;

                dp = new int[n][d + 1];
                for (int[] row : dp) Arrays.fill(row, -1);

                return dfs(0, d, jobDifficulty);
            }

            private int dfs(int i, int d, int[] jobDifficulty) {
                if (dp[i][d] != -1) return dp[i][d];

                int n = jobDifficulty.length;
                // 1. 样例 1 中，观察本行执行后 maxi 的变化（节选）  6 → 5 → 4 → 3。
                int maxi = jobDifficulty[i];
                if (d == 1) {
                    for (int j = i; j < n; j++) {
                        // 2. maxi 是滚动维护的历史最大值。新候选 jobDifficulty[j] 不能改进时保留原值。
                        maxi = Math.max(maxi, jobDifficulty[j]);
                    }
                    dp[i][d] = maxi;
                    return maxi;
                }

                int res = Integer.MAX_VALUE / 2;
                // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < n; j++) {
                    res = Math.min(res, maxi + dfs(j, d - 1, jobDifficulty));
                    maxi = Math.max(maxi, jobDifficulty[j]);
                }
                dp[i][d] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1335, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1335,\"name\":\"minDifficulty\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,5,4,3,2,1],2],\"expected\":7},{\"inputs\":[[9,9,9],4],\"expected\":-1},{\"inputs\":[[1,1,1],3],\"expected\":3},{\"inputs\":[[7,1,7,1,7,1],3],\"expected\":15},{\"inputs\":[[11,111,22,222,33,333,44,444],6],\"expected\":843}]}";
}
