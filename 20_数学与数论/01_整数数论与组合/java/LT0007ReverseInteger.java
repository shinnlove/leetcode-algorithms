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
 * LeetCode 7 · 整数反转 / Reverse Integer · Medium
 * 配套笔记  ../LT_0007_数学与数论_整数反转.md
 * 反转前检查是否会越过 int 边界。
 * 手算样例 1（参数列表 → 参考结果）  [123] → 321
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #241
 * https://leetcode.cn/problems/reverse-integer/
 * 数学、递归、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0007.Reverse%20Integer/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-integer.md
 */
public class LT0007ReverseInteger {
    public int reverse(int x) {
        return new Method1.Solution().reverse(x);
    }

    public int reverseV2(int x) {
        return new Method2.Solution().reverse(x);
    }

    public int reverseV3(int x) {
        return new Method3.Solution().reverse(x);
    }

    /**
     * 解法 1 · 数学
     * 若将整数转为字符串再反转，不必处理算术溢出。题目假定环境无法存储 $64$ 位整数，因此需要在 $32$ 位范围内逐位还原，并在运算过程中判断是否越界。 我们可以不断取出 $x$ 的个位 $y$，再累加到答案末尾，等价于 $ans ≤ftarrow 10·ans+y$。在乘 $10$ 之前就必须判断结果是否仍落在 $[-2^{31}, 2^{31}-1]$ 内，一旦越界则返回 $0$。 该判断可以化简为：当前 $ans$ 是否仍位于 $[⌊ mi/10 ⌋, ⌊ mx/10 ⌋]$。若在此范围内，再接入一位数字一定合法；若已经越出，则必然溢出。 我们不妨记 $mi$ 和 $mx$ 分别为 $-2^{31}$ 和 $2^{31} - 1$，则 $x$ 的反转结果 $ans$ 需要满足 $mi ≤ ans ≤ mx$。 我们可以通过不断地对 $x$ 取余来获取 $x$ 的最后一位数字 $y$，并将 $y$ 添加到 $ans$ 的末尾。
     * 时间复杂度 O(log ／x／)，空间复杂度 O(1)。其中 ／x／ 为 x 的绝对值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0007.Reverse%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int reverse(int x) {
                // 若将整数转为字符串再反转，不必处理算术溢出。题目假定环境无法存储 64 位整数，因此需要在 32 位范围内逐位还原，并在运算过程中判断是否越界。 我们可以不断取出 x 的个位 y，再累加到答案末尾，等价于 ans \leftarrow 10\cdotans+y。在乘 10 之前就必须判断结果是否仍落在 [-2^{31}, 2^{31}-1] 内，一旦越界则返回 0。 该判断可以化简为：当前 ans 是否仍位于 [\lfloor mi/10 \rfloor, \lfloor mx/10 \rfloor]。若在此范围内，再接入一位数字一定合法；若已经越出，则必然溢出。
                int ans = 0;
                for (; x != 0; x /= 10) {
                    if (ans < Integer.MIN_VALUE / 10 || ans > Integer.MAX_VALUE / 10) {
                        return 0;
                    }
                    // ans 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    ans = ans * 10 + x % 10;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We want to reverse the digits of an integer while preserving its sign and ensuring the result fits within the 32-bit signed integer range. Instead of reversing digits using strings, this approach uses pure arithmetic and recursion. The idea is simple: - Take the last digit of the number - Append it to a running reversed value - Remove the last digit from the number - Repeat until the number becomes `0` Recursion naturally f…
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-integer.md
     */
    public static class Method2 {
        public static class Solution {
            public int reverse(int x) {
                long res = rec(Math.abs(x), 0) * (x < 0 ? -1 : 1);
                if (res < Integer.MIN_VALUE || res > Integer.MAX_VALUE) {
                    return 0;
                }
                return (int) res;
            }

            private long rec(int n, long rev) {
                if (n == 0) {
                    return rev;
                }
                // rev 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                rev = rev * 10 + n % 10;
                return rec(n / 10, rev);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We want to reverse the digits of an integer `x` (for example, `123 -> 321`, `-120 -> -21`). A very simple way to do this is: - ignore the sign for a moment and work with the absolute value - convert the number to a string so digits become easy to manipulate - reverse the string and convert it back to an integer - restore the original sign if `x` was negative Finally, the problem usually requires that the answer must fit in …
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-integer.md
     */
    public static class Method3 {
        public static class Solution {
            public int reverse(int x) {
                if (x == Integer.MIN_VALUE) {
                    return 0;
                }
                int org = x;
                x = Math.abs(x);
                long res = Long.parseLong(new StringBuilder(
                           String.valueOf(x)).reverse().toString()
                        );
                // 边界自测  令 org 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (org < 0) {
                    res *= -1;
                }
                if (res < -(1 << 31) || res > (1 << 31) - 1) {
                    return 0;
                }
                return (int)res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(7, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":7,\"name\":\"reverse\",\"systemdesign\":false,\"examples\":[{\"inputs\":[123],\"expected\":321},{\"inputs\":[-123],\"expected\":-321},{\"inputs\":[120],\"expected\":21},{\"inputs\":[-2147483648],\"expected\":0}]}";
}
