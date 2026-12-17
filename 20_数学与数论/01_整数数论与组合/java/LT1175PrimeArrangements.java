package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 1175 · 质数排列 / Prime Arrangements · Easy
 * 配套笔记  ../LT_1175_数学与数论_质数排列.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → 12
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1955
 * https://leetcode.cn/problems/prime-arrangements/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1175.Prime%20Arrangements/README.md
 */
public class LT1175PrimeArrangements {
    public int numPrimeArrangements(int n) {
        return new Method1.Solution().numPrimeArrangements(n);
    }

    /**
     * 解法 1 · 数学
     * 质数只能放在质数下标，合数只能放在合数下标，方案数为 $cnt!×(n-cnt)!$。 $n≤ 100$，用埃氏筛一次得到 $[1,n]$ 内质数个数，再算两个阶乘并取模。
     * 时间复杂度 O(n log log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1175.Prime%20Arrangements/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int numPrimeArrangements(int n) {
                int cnt = count(n);
                long ans = f(cnt) * f(n - cnt);
                return (int) (ans % MOD);
            }

            private long f(int n) {
                long ans = 1;
                for (int i = 2; i <= n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 6 → 2。
                    ans = (ans * i) % MOD;
                }
                return ans;
            }

            private int count(int n) {
                int cnt = 0;
                boolean[] primes = new boolean[n + 1];
                Arrays.fill(primes, true);
                for (int i = 2; i <= n; ++i) {
                    if (primes[i]) {
                        ++cnt;
                        for (int j = i + i; j <= n; j += i) {
                            primes[j] = false;
                        }
                    }
                }
                return cnt;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1175, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1175,\"name\":\"numPrimeArrangements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":12},{\"inputs\":[100],\"expected\":682289015}]}";
}
