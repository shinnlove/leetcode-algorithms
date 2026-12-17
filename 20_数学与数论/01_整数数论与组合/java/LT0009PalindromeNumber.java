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
 * LeetCode 9 · 回文数 / Palindrome Number · Easy
 * 配套笔记  ../LT_0009_数学与数论_回文数.md
 * 反转一半避免整个整数溢出。
 * 手算样例 1（参数列表 → 参考结果）  [121] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #116
 * https://leetcode.cn/problems/palindrome-number/
 * 反转一半数字、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0009.Palindrome%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-number.md
 */
public class LT0009PalindromeNumber {
    public boolean isPalindrome(int x) {
        return new Method1.Solution().isPalindrome(x);
    }

    public boolean isPalindromeV2(int x) {
        return new Method2.Solution().isPalindrome(x);
    }

    /**
     * 解法 1 · 反转一半数字
     * 判断 $x$ 是否回文，一种做法是转为字符串再比较。题目进阶要求不使用字符串；若将整个 $x$ 反转后再比较，则可能超出 $32$ 位整数范围。 我们只需反转后半部分：不断将 $x$ 的个位接到 $y$ 上，直到 $y$ 不再小于剩余的前半部分。负数带有负号，不可能是回文数；非零却以 $0$ 结尾的数，反转后会丢失末尾的 $0$，也可以直接返回 `false`。 循环在两半长度对齐时停止。位数为偶数时比较 $x$ 与 $y$；位数为奇数时，中间一位落在 $y$ 上，比较 $x$ 与 $⌊ y/10 ⌋$。 我们先判断特殊情况： - 如果 $x \lt 0$，那么 $x$ 不是回文数，直接返回 `false`； - 如果 $x \gt 0$ 且 $x$ 的个位数是 $0$，那么 $x$ 不是回文数，直接返回 `false`； - 如果 $x$ 的个位数不是 $0$，那么 $x$ 可能是回文数，继续执行下面的步骤。
     * 时间复杂度 O(log_{10}(n))，空间复杂度 O(1)。其中 n 是 x。对于每次迭代，我们会将输入除以 10，因此时间复杂度为 O(log_{10}(n))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0009.Palindrome%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPalindrome(int x) {
                if (x < 0 || (x > 0 && x % 10 == 0)) {
                    return false;
                }
                int y = 0;
                for (; y < x; x /= 10) {
                    // y 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    y = y * 10 + x % 10;
                }
                return x == y || x == y / 10;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * We can compare digits from both ends without converting to a string or reversing the entire number. The idea is to extract the leftmost and rightmost digits and compare them. We use a divisor to extract the leftmost digit and modulo to extract the rightmost digit, then shrink the number from both ends.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-number.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPalindrome(int x) {
                // 1. 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (x < 0) {
                    return false;
                }

                long div = 1;
                while (x >= 10 * div) {
                    // 2. 样例 1 中，观察本行执行后 div 的变化（节选）  10 → 100。
                    div *= 10;
                }

                while (x != 0) {
                    if (x / div != x % 10) {
                        return false;
                    }
                    x = (int) (x % div) / 10;
                    div /= 100;
                }

                return true;
            }
        }
    }


    /**
     * 解法 3 · Convert to String
     * The most straightforward approach is to convert the integer to a string and check if the string is a palindrome by reversing it. If the original string equals its reversed version, the number is a palindrome.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-number.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isPalindrome(int x) {
                String s = String.valueOf(x);
                return s.equals(new StringBuilder(s).reverse().toString());
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(9, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":9,\"name\":\"isPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[121],\"expected\":true},{\"inputs\":[-121],\"expected\":false},{\"inputs\":[10],\"expected\":false}]}";
}
