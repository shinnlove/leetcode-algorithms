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
 * LeetCode 3610 · 目标和所需的最小质数个数 / Minimum Number of Primes to Sum to Target · Medium
 * 配套笔记  ../LT_3610_动态规划_目标和所需的最小质数个数.md
 * 手算样例 1（参数列表 → 参考结果）  [10,2] → 4
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #1872
 * https://leetcode.cn/problems/minimum-number-of-primes-to-sum-to-target/
 * 预处理 + 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3610.Minimum%20Number%20of%20Primes%20to%20Sum%20to%20Target/README.md
 */
public class LT3610MinimumNumberOfPrimesToSumToTarget {
    public int minNumberOfPrimes(int n, int m) {
        return new Method1.Solution().minNumberOfPrimes(n, m);
    }

    /**
     * 解法 1 · 预处理 + 动态规划
     * 用前 $m$ 个素数（可重复）凑出 $n$，是完全背包。 $n,m≤ 1000$，枚举组合不可行，但 $O(mn)$ 的递推可接受。 先线性筛出前 $1000$ 个素数。令 $f[i]$ 为和为 $i$ 的最少个数，初值 $f[0]=0$，其余为 $\infty$。 对每个素数 $p$ 按 $i$ 从小到大更新 $f[i]=min(f[i],f[i-p]+1)$，允许同一素数使用多次。若 $f[n]$ 仍为 $\infty$ 则返回 $-1$。
     * 时间复杂度 O(mn)，空间复杂度 O(n + M)。其中 M 为预处理的素数个数（这里为 1000）。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3610.Minimum%20Number%20of%20Primes%20to%20Sum%20to%20Target/README.md
     */
    public static class Method1 {
        public static class Solution {
            static List<Integer> primes = new ArrayList<>();
            static {
                int x = 2;
                int M = 1000;
                while (primes.size() < M) {
                    boolean is_prime = true;
                    for (int p : primes) {
                        if (p * p > x) {
                            break;
                        }
                        if (x % p == 0) {
                            is_prime = false;
                            break;
                        }
                    }
                    if (is_prime) {
                        // 1. 样例 1 中，观察本行执行后 primes 的变化（节选）  [2] → [2,3] → [2,3,5] → [2,3,5,7]。
                        primes.add(x);
                    }
                    x++;
                }
            }

            public int minNumberOfPrimes(int n, int m) {
                int[] f = new int[n + 1];
                final int inf = 1 << 30;
                Arrays.fill(f, inf);
                f[0] = 0;
                for (int x : primes.subList(0, m)) {
                    for (int i = x; i <= n; i++) {
                        // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i] = Math.min(f[i], f[i - x] + 1);
                    }
                }
                return f[n] < inf ? f[n] : -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3610, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3610,\"name\":\"minNumberOfPrimes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,2],\"expected\":4},{\"inputs\":[15,5],\"expected\":3},{\"inputs\":[7,6],\"expected\":1}]}";
}
