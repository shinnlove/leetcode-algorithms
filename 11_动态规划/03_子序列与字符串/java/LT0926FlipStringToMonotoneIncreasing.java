package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 926 · 将字符串翻转到单调递增 / Flip String to Monotone Increasing · Medium
 * 配套笔记  ../LT_0926_动态规划_将字符串翻转到单调递增.md
 * 手算样例 1（参数列表 → 参考结果）  ["00110"] → 1
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #696
 * https://leetcode.cn/problems/flip-string-to-monotone-increasing/
 * 前缀和 + 枚举、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0926.Flip%20String%20to%20Monotone%20Increasing/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-string-to-monotone-increasing.md
 */
public class LT0926FlipStringToMonotoneIncreasing {
    public int minFlipsMonoIncr(String s) {
        return new Method1.Solution().minFlipsMonoIncr(s);
    }

    public int minFlipsMonoIncrV2(String s) {
        return new Method2.Solution().minFlipsMonoIncr(s);
    }

    public int minFlipsMonoIncrV3(String s) {
        return new Method3.Solution().minFlipsMonoIncr(s);
    }

    /**
     * 解法 1 · 前缀和 + 枚举
     * 单调递增即某分割点左侧全为 $0$、右侧全为 $1$。 $n≤ 10^5$，对每个分割点重扫代价过高。记全串 $0$ 的个数为 $tot$，枚举分割点时用前缀 $0$ 的个数 $cur$ 即可算出左侧翻 $1$、右侧翻 $0$ 的次数 $i-cur+tot-cur$，取最小者。 我们可以先统计字符串 $s$ 中 $0$ 的个数，记为 $tot$。定义一个答案变量 $ans$，初始时 $ans = tot$，表示将所有 $0$ 变成 $1$ 的翻转次数。 然后，我们可以枚举每个位置 $i$，将位置 $i$ 及其左边的所有 $1$ 变成 $0$，将位置 $i$ 右边的所有 $0$ 变成 $1$，计算这种情况下的翻转次数，即 $i + 1 - cur + tot - cur$，其中 $cur$ 表示位置 $i$ 及其左边的 $0$ 的个数，更新答案 $ans = min(ans, i + 1 - cur + tot - cur)$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0926.Flip%20String%20to%20Monotone%20Increasing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minFlipsMonoIncr(String s) {
                // 单调递增即某分割点左侧全为 0、右侧全为 1。 n\le 10^5，对每个分割点重扫代价过高。记全串 0 的个数为 tot，枚举分割点时用前缀 0 的个数 cur 即可算出左侧翻 1、右侧翻 0 的次数 i-cur+tot-cur，取最小者。
                int n = s.length();
                int tot = 0;
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '0') {
                        ++tot;
                    }
                }
                int ans = tot, cur = 0;
                for (int i = 1; i <= n; ++i) {
                    if (s.charAt(i - 1) == '0') {
                        ++cur;
                    }
                    // ans 是滚动维护的历史最小值。新候选 i - cur + tot - cur 不能改进时保留原值。
                    ans = Math.min(ans, i - cur + tot - cur);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * A monotone increasing binary string consists of some number of 0s followed by some number of 1s. At each position, we need to decide whether to keep the character as is or flip it. The key insight is that we can track whether we are still in the "all zeros" portion or have transitioned to the "all ones" portion. If we are still allowed to have zeros (`mono = true`), we can either keep a `0` or flip a `1` to `0`, or we can t…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-string-to-monotone-increasing.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] dp;

            public int minFlipsMonoIncr(String s) {
                int n = s.length();
                dp = new int[n][2];
                for (int i = 0; i < n; i++) {
                    dp[i][0] = dp[i][1] = -1;
                }
                return dfs(0, 1, s);
            }

            private int dfs(int i, int mono, String s) {
                if (i == s.length()) return 0;
                if (dp[i][mono] != -1) return dp[i][mono];

                if (mono == 1 && s.charAt(i) == '0') {
                    // 1. 写入 dp[i][mono] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i][mono] = Math.min(1 + dfs(i + 1, 0, s), dfs(i + 1, mono, s));
                } else if (mono == 1 && s.charAt(i) == '1') {
                    dp[i][mono] = Math.min(1 + dfs(i + 1, mono, s), dfs(i + 1, 0, s));
                } else if (mono == 0 && s.charAt(i) == '1') {
                    dp[i][mono] = dfs(i + 1, mono, s);
                } else {
                    dp[i][mono] = 1 + dfs(i + 1, mono, s);
                }
                // 2. 需要交出的状态是 dp[i][mono]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][mono];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * Instead of recursion, we can iterate through the string from right to left and build up the solution. For each position, we track the minimum flips needed if that position and everything after it should be all `1`s versus if we are still in the flexible zone where `0`s are allowed. Processing from right to left lets us use already-computed results for positions ahead of the current one. The state transitions mirror the top-…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-string-to-monotone-increasing.md
     */
    public static class Method3 {
        public static class Solution {
            public int minFlipsMonoIncr(String s) {
                int n = s.length();
                int[][] dp = new int[n + 1][2];

                for (int i = n - 1; i >= 0; i--) {
                    if (s.charAt(i) == '0') {
                        // 1. 写入 dp[i][1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[i][1] = Math.min(1 + dp[i + 1][0], dp[i + 1][1]);
                        dp[i][0] = 1 + dp[i + 1][0];
                    } else { // s.charAt(i) == '1'
                        dp[i][1] = Math.min(1 + dp[i + 1][1], dp[i + 1][0]);
                        dp[i][0] = dp[i + 1][0];
                    }
                }

                // 2. 需要交出的状态是 dp[0][1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[0][1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(926, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":926,\"name\":\"minFlipsMonoIncr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"00110\"],\"expected\":1},{\"inputs\":[\"010110\"],\"expected\":2},{\"inputs\":[\"00011000\"],\"expected\":2}]}";
}
