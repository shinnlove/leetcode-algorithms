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
 * LeetCode 50 · Pow(x, n) / Pow(x, n) · Medium
 * 配套笔记  ../LT_0050_数学与数论_Pow(x,_n).md
 * 快速幂，负指数先用 long 接住 Integer.MIN_VALUE。
 * 手算样例 1（参数列表 → 参考结果）  [2.0,10] → 1024.0
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #101
 * https://leetcode.cn/problems/powx-n/
 * 数学（快速幂）、Binary Exponentiation (递归)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0050.Pow%28x%2C%20n%29/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pow-x-n.md
 */
public class LT0050PowxN {
    public double myPow(double x, int n) {
        return new Method1.Solution().myPow(x, n);
    }

    public double myPowV2(double x, int n) {
        return new Method2.Solution().myPow(x, n);
    }

    /**
     * 解法 1 · 数学（快速幂）
     * 若把 $x$ 连乘 $|n|$ 次， $|n|$ 最大约 $2^{31}$，线性乘法容易超时；还要单独处理 $n < 0$ 时取倒数。 一次只乘一个 $x$ 没有利用幂的倍增结构。注意到 $x^{2k} = (x^k)^2$， $x^{2k+1} = x · (x^k)^2$，指数每次可以折半。 因此按 $n$ 的二进制位累乘：当前底不断平方，遇到 $1$ 位就乘进答案。负数指数先算正幂再取倒数。快速幂把 $O(|n|)$ 压成 $O(log |n|)$。 快速幂算法的核心思想是将幂指数 $n$ 拆分为若干个二进制位上的 $1$ 的和，然后将 $x$ 的 $n$ 次幂转化为 $x$ 的若干个幂的乘积。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为幂指数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0050.Pow%28x%2C%20n%29/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double myPow(double x, int n) {
                // 若把 x 连乘 |n| 次， |n| 最大约 2^{31}，线性乘法容易超时；还要单独处理 n < 0 时取倒数。 一次只乘一个 x 没有利用幂的倍增结构。注意到 x^{2k} = (x^k)^2， x^{2k+1} = x \cdot (x^k)^2，指数每次可以折半。 因此按 n 的二进制位累乘：当前底不断平方，遇到 1 位就乘进答案。负数指数先算正幂再取倒数。快速幂把 O(|n|) 压成 O(\log |n|)。
                return n >= 0 ? qpow(x, n) : 1 / qpow(x, -(long) n);
            }

            private double qpow(double a, long n) {
                double ans = 1;
                for (; n > 0; n >>= 1) {
                    if ((n & 1) == 1) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  4.0 → 1024.0。
                        ans = ans * a;
                    }
                    a = a * a;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Binary Exponentiation (递归)
     * Computing \( x^n \) by multiplying `x` repeatedly works, but it becomes very slow when `n` is large. A much better idea is to use binary exponentiation, which is based on these observations: - If `n` is even: - \( x^n = (x^2)^{n/2} \) - If `n` is odd: - \( x^n = x × (x^2)^{(n-1)/2} \) This means we can: - halve the exponent at each step - square the base accordingly By doing this recursively, the number of multiplications r…
     * 时间: O(log n) 空间: O(log n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pow-x-n.md
     */
    public static class Method2 {
        public static class Solution {
            public double myPow(double x, int n) {
                if (x == 0) {
                    return 0;
                }
                if (n == 0) {
                    return 1;
                }

                double res = helper(x, Math.abs((long) n));
                return (n >= 0) ? res : 1 / res;
            }

            private double helper(double x, long n) {
                if (n == 0) {
                    return 1;
                }
                // 样例 1 中，观察本行执行后 half 的变化（节选）  1.0 → 2.0 → 4.0 → 32.0。
                double half = helper(x, n / 2);
                return (n % 2 == 0) ? half * half : x * half * half;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(50, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":50,\"name\":\"myPow\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2.0,10],\"expected\":1024.0},{\"inputs\":[2.1,3],\"expected\":9.261},{\"inputs\":[2.0,-2],\"expected\":0.25},{\"inputs\":[2.0,-2147483648],\"expected\":0.0}]}";
}
