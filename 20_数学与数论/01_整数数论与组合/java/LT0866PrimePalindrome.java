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
 * LeetCode 866 · 回文质数 / Prime Palindrome · Medium
 * 配套笔记  ../LT_0866_数学与数论_回文质数.md
 * 手算样例 1（参数列表 → 参考结果）  [6] → 7
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1257
 * https://leetcode.cn/problems/prime-palindrome/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0866.Prime%20Palindrome/README.md
 */
public class LT0866PrimePalindrome {
    public int primePalindrome(int n) {
        return new Method1.Solution().primePalindrome(n);
    }

    /**
     * 解法 1 · 构造回文候选并判素数
     * 求不小于 $n$ 的最小回文素数。 $n$ 达 $10^8$，从 $n$ 起逐个判断素数在最坏情况下偏慢，但偶数位数回文必被 $11$ 整除。 因此在 $(10^7,10^8)$ 直接跳到 $10^8$。其余情况递增并同时检测回文与素性，保证找到的第一个即答案。
     * 设总共尝试了 P 个候选、最大候选 M。逐候选试除最多 O(P√M) 时间，构造和核对回文数至多 O(log M) 空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0866.Prime%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int primePalindrome(int n) {
                while (true) {
                    if (reverse(n) == n && isPrime(n)) {
                        return n;
                    }
                    if (n > 10000000 && n < 100000000) {
                        n = 100000000;
                    }
                    ++n;
                }
            }

            private boolean isPrime(int x) {
                if (x < 2) {
                    return false;
                }
                for (int v = 2; v * v <= x; ++v) {
                    if (x % v == 0) {
                        return false;
                    }
                }
                return true;
            }

            private int reverse(int x) {
                int res = 0;
                while (x != 0) {
                    // res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    res = res * 10 + x % 10;
                    x /= 10;
                }
                return res;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0866_prime_palindrome/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private boolean isPrime(int n) {
                if (n % 2 == 0) {
                    return n == 2;
                }
                for (int i = 3, s = (int) Math.sqrt(n); i <= s; i += 2) {
                    if (n % i == 0) {
                        return false;
                    }
                }
                return true;
            }

            private int next(int num) {
                char[] s = String.valueOf(num + 1).toCharArray();
                for (int i = 0, n = s.length; i < (n >> 1); i++) {
                    while (s[i] != s[n - 1 - i]) {
                        increment(s, n - 1 - i);
                    }
                }
                return Integer.parseInt(new String(s));
            }

            private void increment(char[] s, int i) {
                while (s[i] == '9') {
                    s[i--] = '0';
                }
                s[i]++;
            }

            public int primePalindrome(int n) {
                // 边界自测  令 n 恰好等于 2，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (n <= 2) {
                    return 2;
                }
                int p = next(n - 1);
                while (!isPrime(p)) {
                    if (10_000_000 <= p && p < 100_000_000) {
                        p = 100_000_000;
                    }
                    p = next(p);
                }
                return p;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(866, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":866,\"name\":\"primePalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6],\"expected\":7},{\"inputs\":[8],\"expected\":11},{\"inputs\":[13],\"expected\":101}]}";
}
