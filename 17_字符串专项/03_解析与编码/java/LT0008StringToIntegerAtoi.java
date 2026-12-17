package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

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
 * LeetCode 8 · 字符串转换整数 (atoi) / String to Integer (atoi) · Medium
 * 配套笔记  ../LT_0008_字符串专项_字符串转换整数_(atoi).md
 * 跳空格符号后解析数字，溢出要在乘十之前判断。
 * 手算样例 1（参数列表 → 参考结果）  ["42"] → 42
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #274
 * https://leetcode.cn/problems/string-to-integer-atoi/
 * 遍历字符串
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0008.String%20to%20Integer%20%28atoi%29/README.md
 */
public class LT0008StringToIntegerAtoi {
    public int myAtoi(String s) {
        return new Method1.Solution().myAtoi(s);
    }

    /**
     * 解法 1 · 遍历字符串
     * 转换规则只需从左到右扫描一遍，时间复杂度为 $O(n)$， $n ≤ 200$ 可以接受。顺序不可颠倒：符号出现在数字之前，数字必须连续，一旦遇到非数字就应停止；最后还要把结果限制在 $32$ 位整数范围内。 若不允许使用 $64$ 位整数，则不能先算出完整结果再截断。我们累加绝对值，每次乘 $10$ 之前与 $⌊ (2^{31}-1)/10 ⌋$ 比较，一旦越界则按符号分别返回 $2^{31}-1$ 或 $-2^{31}$。正负情形共用同一上界，最后再乘以 $sign$；空串或全空格没有数字，返回 $0$。 我们首先判断字符串是否为空，如果是，直接返回 $0$。 否则，我们需要遍历字符串，跳过前导空格，判断第一个非空格字符是否为正负号。 接着遍历后面的字符，如果是数字，我们判断添加该数字是否会导致整数溢出，如果会，我们根据正负号返回结果。否则我们将数字添加到结果中。继续遍历后面的字符，直到遇到非数字字符或者遍历结束。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。我们只需要依次处理所有字符。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0008.String%20to%20Integer%20%28atoi%29/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int myAtoi(String s) {
                // 转换规则只需从左到右扫描一遍，时间复杂度为 O(n)， n \le 200 可以接受。顺序不可颠倒：符号出现在数字之前，数字必须连续，一旦遇到非数字就应停止；最后还要把结果限制在 32 位整数范围内。 若不允许使用 64 位整数，则不能先算出完整结果再截断。我们累加绝对值，每次乘 10 之前与 \lfloor (2^{31}-1)/10 \rfloor 比较，一旦越界则按符号分别返回 2^{31}-1 或 -2^{31}。正负情形共用同一上界，最后再乘以 sign；空串或全空格没有数字，返回 0。
                if (s == null) return 0;
                int n = s.length();
                if (n == 0) return 0;
                int i = 0;
                while (s.charAt(i) == ' ') {
                    if (++i == n) return 0;
                }
                int sign = 1;
                if (s.charAt(i) == '-') sign = -1;
                if (s.charAt(i) == '-' || s.charAt(i) == '+') ++i;
                int res = 0, flag = Integer.MAX_VALUE / 10;
                for (; i < n; ++i) {
                    if (s.charAt(i) < '0' || s.charAt(i) > '9') break;
                    if (res > flag || (res == flag && s.charAt(i) > '7'))
                        return sign > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                    // res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    res = res * 10 + (s.charAt(i) - '0');
                }
                return sign * res;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/8.%20String%20to%20Integer%20%28atoi%29
     */
    public static class Method2 {
        public static class Solution {
          public int myAtoi(String s) {
            s = s.strip();
            if (s.isEmpty())
              return 0;

            final int sign = s.charAt(0) == '-' ? -1 : 1;
            if (s.charAt(0) == '+' || s.charAt(0) == '-')
              s = s.substring(1);

            long num = 0;

            for (final char c : s.toCharArray()) {
              if (!Character.isDigit(c))
                break;
              // num 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
              num = num * 10 + (c - '0');
              if (sign * num <= Integer.MIN_VALUE)
                return Integer.MIN_VALUE;
              if (sign * num >= Integer.MAX_VALUE)
                return Integer.MAX_VALUE;
            }

            return sign * (int) num;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(8, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":8,\"name\":\"myAtoi\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"42\"],\"expected\":42},{\"inputs\":[\" -042\"],\"expected\":-42},{\"inputs\":[\"1337c0d3\"],\"expected\":1337},{\"inputs\":[\"0-1\"],\"expected\":0},{\"inputs\":[\"words and 987\"],\"expected\":0},{\"inputs\":[\"-2147483649\"],\"expected\":-2147483648}]}";
}
