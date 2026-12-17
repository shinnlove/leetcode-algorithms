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
 * LeetCode 172 · 阶乘后的零 / Factorial Trailing Zeroes · Medium
 * 配套笔记  ../LT_0172_数学与数论_阶乘后的零.md
 * 阶乘零数由因子五的数量决定。
 * 手算样例 1（参数列表 → 参考结果）  [3] → 0
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #252
 * https://leetcode.cn/problems/factorial-trailing-zeroes/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0172.Factorial%20Trailing%20Zeroes/README.md
 */
public class LT0172FactorialTrailingZeroes {
    public int trailingZeroes(int n) {
        return new Method1.Solution().trailingZeroes(n);
    }

    /**
     * 解法 1 · 数学
     * 阶乘末尾零来自因子 $10=2× 5$，而 $2$ 的个数远多于 $5$，因此零的个数等于 $[1,n]$ 中 $5$ 的因子个数。直接算 $n!$ 在 $n≤ 10^4$ 都会溢出。进阶要对数时间：反复 $n≤ftarrow ⌊ n/5⌋$ 累加，分别计入 $5,5^2,5^3,\ldots$ 的贡献。 题目实际上是求 $[1,n]$ 中有多少个 $5$ 的因数。 我们以 $130$ 为例来分析： 1. 第 $1$ 次除以 $5$，得到 $26$，表示存在 $26$ 个包含因数 $5$ 的数； 1. 第 $2$ 次除以 $5$，得到 $5$，表示存在 $5$ 个包含因数 $5^2$ 的数； 1. 第 $3$ 次除以 $5$，得到 $1$，表示存在 $1$ 个包含因数 $5^3$ 的数； 1. 累加得到从 $[1,n]$ 中所有 $5$ 的因数的个数。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0172.Factorial%20Trailing%20Zeroes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int trailingZeroes(int n) {
                // 阶乘末尾零来自因子 10=2\times 5，而 2 的个数远多于 5，因此零的个数等于 [1,n] 中 5 的因子个数。直接算 n! 在 n\le 10^4 都会溢出。进阶要对数时间：反复 n\leftarrow \lfloor n/5\rfloor 累加，分别计入 5,5^2,5^3,\ldots 的贡献。
                int ans = 0;
                while (n > 0) {
                    n /= 5;
                    // 本轮对 ans 的贡献是 n。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += n;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(log_5 n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/172.%20Factorial%20Trailing%20Zeroes
     */
    public static class Method2 {
        public static class Solution {
          public int trailingZeroes(int n) {
            return n == 0 ? 0 : n / 5 + trailingZeroes(n / 5);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(172, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":172,\"name\":\"trailingZeroes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":0},{\"inputs\":[5],\"expected\":1},{\"inputs\":[0],\"expected\":0}]}";
}
