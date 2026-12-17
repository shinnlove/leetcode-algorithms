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
 * LeetCode 2140 · 解决智力问题 / Solving Questions With Brainpower · Medium
 * 配套笔记  ../LT_2140_动态规划_解决智力问题.md
 * 手算样例 1（参数列表 → 参考结果）  [[[3,2],[4,3],[4,4],[2,5]]] → 5
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #836
 * https://leetcode.cn/problems/solving-questions-with-brainpower/
 * 记忆化搜索、动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2140.Solving%20Questions%20With%20Brainpower/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/solving-questions-with-brainpower.md
 */
public class LT2140SolvingQuestionsWithBrainpower {
    public long mostPoints(int[][] questions) {
        return new Method1.Solution().mostPoints(questions);
    }

    public long mostPointsV2(int[][] questions) {
        return new Method2.Solution().mostPoints(questions);
    }

    public long mostPointsV3(int[][] questions) {
        return new Method3.Solution().mostPoints(questions);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 每题可选做或不做，做则跳过随后 $brainpower$ 题。子问题重叠，若对每条路径单独展开则为指数级。 $n≤ 10^5$，需线性转移。 从下标 $i$ 出发的最优分只取决于「做第 $i$ 题后跳到 $i+b+1$」与「跳过到 $i+1$」二者之较大者，可用记忆化搜索。 $dfs(i)$ 返回该最优值，答案为 $dfs(0)$。 我们设计一个函数 $dfs(i)$，表示从第 $i$ 个问题开始解决，能够获得的最高分数。那么答案就是 $dfs(0)$。 函数 $dfs(i)$ 的计算方式如下： - 如果 $i ≥ n$，表示已经解决完所有问题，返回 $0$； - 否则，设第 $i$ 个问题的分数为 $p$，需要跳过的问题数为 $b$，那么 $dfs(i) = max(p + dfs(i + b + 1), dfs(i + 1))$。 为了避免重复计算，我们可以使用记忆化搜索的方法，用一个数组 $f$ 记录所有已经计算过的 $dfs(i)$ 的值。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是问题的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2140.Solving%20Questions%20With%20Brainpower/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private Long[] f;
            private int[][] questions;

            public long mostPoints(int[][] questions) {
                // 每题可选做或不做，做则跳过随后 brainpower 题。子问题重叠，若对每条路径单独展开则为指数级。 n\le 10^5，需线性转移。 从下标 i 出发的最优分只取决于「做第 i 题后跳到 i+b+1」与「跳过到 i+1」二者之较大者，可用记忆化搜索。 dfs(i) 返回该最优值，答案为 dfs(0)。
                n = questions.length;
                f = new Long[n];
                this.questions = questions;
                return dfs(0);
            }

            private long dfs(int i) {
                if (i >= n) {
                    return 0;
                }
                if (f[i] != null) {
                    // 1. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i];
                }
                int p = questions[i][0], b = questions[i][1];
                // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                return f[i] = Math.max(p + dfs(i + b + 1), dfs(i + 1));
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 后缀最优只依赖更靠后的下标，同一转移从后往前填表即可。 令 $f[i]$ 为从 $i$ 起的最高分，则 $f[i]=max(f[i+1],p+f[i+b+1])$，越界视为 $0$。 自 $n-1$ 递推到 $0$，返回 $f[0]$。 我们定义 $f[i]$ 表示从第 $i$ 个问题开始解决，能够获得的最高分数。那么答案就是 $f[0]$。 考虑 $f[i]$，第 $i$ 个问题的分数为 $p$，需要跳过的问题数为 $b$。如果我们解决了第 $i$ 个问题，那么接下来我们需要解决 $b$ 个问题，因此 $f[i] = p + f[i + b + 1]$。如果我们跳过了第 $i$ 个问题，那么接下来我们从第 $i + 1$ 个问题开始解决，因此 $f[i] = f[i + 1]$。两者取最大值即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是问题的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2140.Solving%20Questions%20With%20Brainpower/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long mostPoints(int[][] questions) {
                // 后缀最优只依赖更靠后的下标，同一转移从后往前填表即可。 令 f[i] 为从 i 起的最高分，则 f[i]=\max(f[i+1],p+f[i+b+1])，越界视为 0。 自 n-1 递推到 0，返回 f[0]。
                int n = questions.length;
                long[] f = new long[n + 1];
                for (int i = n - 1; i >= 0; --i) {
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  2 → 4 → 4 → 3。
                    int p = questions[i][0], b = questions[i][1];
                    int j = i + b + 1;
                    // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.max(f[i + 1], p + (j > n ? 0 : f[j]));
                }
                // 3. 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * The plain recursion has overlapping subproblems since we may compute the maximum points from the same index multiple times. By storing results in a memoization table, we avoid redundant calculations. Each index is computed at most once, giving us linear time complexity.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/solving-questions-with-brainpower.md
     */
    public static class Method3 {
        public static class Solution {
            private long[] dp;

            public long mostPoints(int[][] questions) {
                dp = new long[questions.length];
                return dfs(0, questions);
            }

            private long dfs(int i, int[][] questions) {
                if (i >= questions.length) return 0;
                if (dp[i] != 0) return dp[i];
                // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i] = Math.max(dfs(i + 1, questions), questions[i][0] + dfs(i + 1 + questions[i][1], questions));
                return dp[i];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2140, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2140,\"name\":\"mostPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,2],[4,3],[4,4],[2,5]]],\"expected\":5},{\"inputs\":[[[1,1],[2,2],[3,3],[4,4],[5,5]]],\"expected\":7}]}";
}
