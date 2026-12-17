package com.shinnlove.springall.algorithm.leetcode.dp_11.probability;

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
 * LeetCode 837 · 新 21 点 / New 21 Game · Medium
 * 配套笔记  ../LT_0837_动态规划_新_21_点.md
 * 手算样例 1（参数列表 → 参考结果）  [10,1,10] → 1.0
 * 自测  先列出下一步所有可能分支及各自概率，再检查终止状态是否还会产生后续贡献。
 * 11_动态规划 / 10_概率与期望 · 全局 #509
 * https://leetcode.cn/problems/new-21-game/
 * 记忆化搜索、动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0837.New%2021%20Game/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/new-21-game.md
 */
public class LT0837New21Game {
    public double new21Game(int n, int k, int maxPts) {
        return new Method1.Solution().new21Game(n, k, maxPts);
    }

    public double new21GameV2(int n, int k, int maxPts) {
        return new Method2.Solution().new21Game(n, k, maxPts);
    }

    public double new21GameV3(int n, int k, int maxPts) {
        return new Method3.Solution().new21Game(n, k, maxPts);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 从 $0$ 开始每次均匀加 $[1,maxPts]$，达到 $k$ 停止，求点数不超过 $n$ 的概率。 $k,n≤ 10^4$，按每次抽牌展开博弈树不可行，应对「当前点数」做记忆化。 $dfs(i)$ 为已有 $i$ 点时的成功概率。 $i≥ k$ 时停止并按是否 $≤ n$ 返回； $i=k-1$ 可闭式算出。其余用相邻状态的差分把转移从 $O(maxPts)$ 降到 $O(1)$。 我们设计一个函数 $dfs(i)$，表示当前分数为 $i$ 时，到最终停止抽取数字时，分数不超过 $n$ 的概率。那么答案就是 $dfs(0)$。
     * 以上方法的时间复杂度为 O(k maxPts)，会超出时间限制，我们需要优化一下。 时间复杂度 O(k + maxPts)，空间复杂度 O(k + maxPts)。其中 k 为最大分数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0837.New%2021%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            private double[] f;
            private int n, k, maxPts;

            public double new21Game(int n, int k, int maxPts) {
                // 从 0 开始每次均匀加 [1,maxPts]，达到 k 停止，求点数不超过 n 的概率。 k,n\le 10^4，按每次抽牌展开博弈树不可行，应对「当前点数」做记忆化。 dfs(i) 为已有 i 点时的成功概率。 i\ge k 时停止并按是否 \le n 返回； i=k-1 可闭式算出。其余用相邻状态的差分把转移从 O(maxPts) 降到 O(1)。
                f = new double[k];
                this.n = n;
                this.k = k;
                this.maxPts = maxPts;
                return dfs(0);
            }

            private double dfs(int i) {
                if (i >= k) {
                    return i <= n ? 1 : 0;
                }
                if (i == k - 1) {
                    return Math.min(n - k + 1, maxPts) * 1.0 / maxPts;
                }
                if (f[i] != 0) {
                    // 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i];
                }
                return f[i] = dfs(i + 1) + (dfs(i + 1) - dfs(i + maxPts + 1)) / maxPts;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 方法一已经从高分往低分填好这张表。同一转移是： $f[i]$ 由 $f[i+1]$ 与窗口右端 $f[i+maxPts+1]$ 推出。 $[k,min(n,k+maxPts))$ 的终止态为 $1$，其余为 $0$。答案为 $f[0]$，时间仍是线性的。 方法一已经按上述转移填表。下面直接写出同一组递推。 定义 $f[i]$ 表示当前分数为 $i$ 时，到最终停止抽取数字时，分数不超过 $n$ 的概率。那么答案就是 $f[0]$。 当 $k ≤ i ≤ min(n, k + maxPts - 1)$ 时，有 $f[i] = 1$。 当 $i = k - 1$ 时，有 $f[i] = min(n-k+1, maxPts) / maxPts$。 当 $i \lt k - 1$ 时，有 $f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts$。
     * 时间复杂度 O(k + maxPts)，空间复杂度 O(k + maxPts)。其中 k 为最大分数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0837.New%2021%20Game/README.md
     */
    public static class Method2 {
        public static class Solution {
            public double new21Game(int n, int k, int maxPts) {
                // 方法一已经从高分往低分填好这张表。同一转移是： f[i] 由 f[i+1] 与窗口右端 f[i+maxPts+1] 推出。 [k,\min(n,k+maxPts)) 的终止态为 1，其余为 0。答案为 f[0]，时间仍是线性的。
                if (k == 0) {
                    return 1.0;
                }
                double[] f = new double[k + maxPts];
                for (int i = k; i < Math.min(n + 1, k + maxPts); ++i) {
                    f[i] = 1;
                }
                // 1. 写入 f[k - 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[k - 1] = Math.min(n - k + 1, maxPts) * 1.0 / maxPts;
                for (int i = k - 2; i >= 0; --i) {
                    f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts;
                }
                // 2. 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * This problem asks for the probability of ending with a score between `k` and `n` (inclusive). Alice draws cards with values 1 to `maxPts` with equal probability until her score reaches `k` or more. We can think recursively: from a given score, what is the probability of eventually ending at or below `n`? If our score is already >= `k`, we stop drawing. The outcome is successful (probability `1`) if `score <= n`, and failed …
     * 时间: O(k * m) 空间: O(k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/new-21-game.md
     */
    public static class Method3 {
        public static class Solution {
            private double[] dp;

            public double new21Game(int n, int k, int maxPts) {
                dp = new double[k];
                for (int i = 0; i < dp.length; i++) dp[i] = -1.0;
                return dfs(0, n, k, maxPts);
            }

            private double dfs(int score, int n, int k, int maxPts) {
                if (score >= k) {
                    return score <= n ? 1.0 : 0.0;
                }
                if (dp[score] != -1.0) {
                    // 1. 需要交出的状态是 dp[score]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[score];
                }

                double prob = 0;
                for (int i = 1; i <= maxPts; i++) {
                    // 2. 样例 1 中，观察本行执行后 prob 的变化（节选）  1.0 → 2.0 → 3.0 → 4.0。
                    prob += dfs(score + i, n, k, maxPts);
                }

                dp[score] = prob / maxPts;
                return dp[score];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(837, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":837,\"name\":\"new21Game\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,1,10],\"expected\":1.0},{\"inputs\":[6,1,10],\"expected\":0.6},{\"inputs\":[21,17,10],\"expected\":0.73278}]}";
}
