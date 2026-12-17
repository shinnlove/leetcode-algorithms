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
 * LeetCode 633 · 平方数之和 / Sum of Square Numbers · Medium
 * 配套笔记  ../LT_0633_数学与数论_平方数之和.md
 * 双指针寻找两个平方数的和。
 * 手算样例 1（参数列表 → 参考结果）  [5] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #405
 * https://leetcode.cn/problems/sum-of-square-numbers/
 * 数学 + 双指针、数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0633.Sum%20of%20Square%20Numbers/README.md
 */
public class LT0633SumOfSquareNumbers {
    public boolean judgeSquareSum(int c) {
        return new Method1.Solution().judgeSquareSum(c);
    }

    public boolean judgeSquareSumV2(int c) {
        return new Method2.Solution().judgeSquareSum(c);
    }

    /**
     * 解法 1 · 数学 + 双指针
     * 判断是否存在 $a^2+b^2=c$。对每个 $a$ 再开方检查 $c-a^2$ 需要多次开方。 $c$ 可达 $2^{31}-1$，从 $0$ 与 $\sqrt{c}$ 两端相向移动即可。 和偏小则增大 $a$，偏大则减小 $b$。平方关于指针单调，不会漏解。 我们可以使用双指针的方法来解决这个问题，定义两个指针 $a$ 和 $b$，分别指向 $0$ 和 $\sqrt{c}$。在每一步中，我们会计算 $s = a^2 + b^2$ 的值，然后比较 $s$ 与 $c$ 的大小。如果 $s = c$，我们就找到了两个整数 $a$ 和 $b$，使得 $a^2 + b^2 = c$。如果 $s < c$，我们将 $a$ 的值增加 $1$，如果 $s > c$，我们将 $b$ 的值减小 $1$。我们不断进行这个过程直到找到答案，或者 $a$ 的值大于 $b$ 的值，返回 `false`。
     * 时间复杂度 O(√{c})，空间复杂度 O(1)。其中 c 是给定的非负整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0633.Sum%20of%20Square%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean judgeSquareSum(int c) {
                // 判断是否存在 a^2+b^2=c。对每个 a 再开方检查 c-a^2 需要多次开方。 c 可达 2^{31}-1，从 0 与 \sqrt{c} 两端相向移动即可。 和偏小则增大 a，偏大则减小 b。平方关于指针单调，不会漏解。
                long a = 0, b = (long) Math.sqrt(c);
                // 边界自测  令 a 恰好等于 b，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (a <= b) {
                    long s = a * a + b * b;
                    if (s == c) {
                        return true;
                    }
                    if (s < c) {
                        ++a;
                    } else {
                        --b;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 双指针是 $O(\sqrt{c})$ 的搜索。数论上， $c$ 能写成两平方和当且仅当所有形如 $4k+3$ 的素因子幂次为偶数。质因数分解后按此判定，复杂度同阶但不再枚举 $(a,b)$。 这个问题实际上是关于一个数能否表示为两个平方数之和的条件。这个定理可以追溯到费马（Fermat）和欧拉（Euler），它在数论中是一个经典结果。 具体来说，这个定理可以表述为： 一个正整数 \( n \) 能表示为两个平方数之和的充要条件是：\( n \) 的所有形如 \( 4k + 3 \) 的素数因子的幂次均为偶数。 这意味着，如果我们将 $n$ 分解成素数因子乘积的形式，即 $n = p_1^{e_1} p_2^{e_2} … p_k^{e_k}$，其中 $p_i$ 是素数且 $e_i$ 是它们对应的幂次，那么 $n$ 可以表示为两个平方数之和，当且仅当所有 $4k + 3$ 形式的素数因子 $p_i$ 的幂次 $e_i$ 都是偶数。
     * 时间复杂度 O(√{c})，空间复杂度 O(1)。其中 c 是给定的非负整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0633.Sum%20of%20Square%20Numbers/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean judgeSquareSum(int c) {
                // 双指针是 O(\sqrt{c}) 的搜索。数论上， c 能写成两平方和当且仅当所有形如 4k+3 的素因子幂次为偶数。质因数分解后按此判定，复杂度同阶但不再枚举 (a,b)。
                int n = (int) Math.sqrt(c);
                for (int i = 2; i <= n; ++i) {
                    if (c % i == 0) {
                        int exp = 0;
                        while (c % i == 0) {
                            c /= i;
                            ++exp;
                        }
                        if (i % 4 == 3 && exp % 2 != 0) {
                            return false;
                        }
                    }
                }
                return c % 4 != 3;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(633, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":633,\"name\":\"judgeSquareSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":true},{\"inputs\":[3],\"expected\":false}]}";
}
