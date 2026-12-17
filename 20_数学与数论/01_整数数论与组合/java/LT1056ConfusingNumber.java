package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 1056 · 易混淆数 / Confusing Number · Easy
 * 配套笔记  ../LT_1056_数学与数论_易混淆数.md
 * 手算样例 1（参数列表 → 参考结果）  [6] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1979
 * https://leetcode.cn/problems/confusing-number/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1056.Confusing%20Number/README.md
 */
public class LT1056ConfusingNumber {
    public boolean confusingNumber(int n) {
        return new Method1.Solution().confusingNumber(n);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 旋转后可得到合法数字的数位只有 $0,1,6,8,9$，且 $6$ 与 $9$ 互换。从低到高检查并同时构造旋转结果，即可判断是否「易混淆」。 映射表 $d$ 给出每位旋转后的值，非法位立即失败。把映射值从低到高拼成 $y$，相当于把原数旋转 $180^\circ$。 $y\neq n$ 时成立；前导零自然消在整数里。
     * 按位旋转 d 个十进制数字，时间 O(d)，数字累加版辅助 O(1)，构造字符串时为 O(d)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1056.Confusing%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean confusingNumber(int n) {
                int[] d = new int[] {0, 1, -1, -1, -1, -1, 9, -1, 8, 6};
                int x = n, y = 0;
                while (x > 0) {
                    int v = x % 10;
                    if (d[v] < 0) {
                        return false;
                    }
                    // y 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    y = y * 10 + d[v];
                    x /= 10;
                }
                return y != n;
            }
        }
    }


    /**
     * 解法 2 · Invert and Reverse
     * A confusing number looks different when rotated 180 degrees. Only digits `0`, `1`, `6`, `8`, and `9` remain valid after rotation (`6` becomes `9` and vice versa). We invert each digit, reverse the result, and check if it differs from the original.
     * 时间: O(L) 空间: O(L) extra space used
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/confusing-number.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean confusingNumber(int n) {
                // Use 'invertMap' to invert each valid digit.
                Map<Character, Character> invertMap = new HashMap<>() {{
                    put('0', '0');
                    put('1', '1');
                    put('6', '9');
                    put('8', '8');
                    put('9', '6');
                }};
                StringBuilder sb = new StringBuilder();

                // Iterate over each digit of 'n'.
                for (char ch : String.valueOf(n).toCharArray()) {
                    if (!invertMap.containsKey(ch)) {
                        return false;
                    }

                    // Append the inverted digit of 'ch' to the end of 'rotatedNumber'.
                    sb.append(invertMap.get(ch));
                }

                // Check if the reversed 'rotatedNumber' equals 'n'.
                sb.reverse();
                return Integer.parseInt(sb.toString()) != n;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按位旋转 d 个十进制数字，时间 O(d)，数字累加版辅助 O(1)，构造字符串时为 O(d)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1056.java
     */
    public static class Method3 {
        public static class Solution {
        Map<Integer, Integer> map =
                new HashMap<Integer, Integer>() {
                    {
                        put(0, 0);
                        put(1, 1);
                        put(8, 8);
                        put(6, 9);
                        put(9, 6);
                    }
                };

        public boolean confusingNumber(int N) {
            if (N == 0) {
                return false;
            }
            int newNumber = 0;
            int originalN = N;
            while (N != 0) {
                newNumber *= 10;
                int digit = N % 10;
                if (!map.containsKey(digit)) {
                    return false;
                }
                digit = map.get(digit);
                newNumber += digit;
                N /= 10;
            }
            return newNumber != originalN;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1056, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1056,\"name\":\"confusingNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6],\"expected\":true},{\"inputs\":[89],\"expected\":true},{\"inputs\":[11],\"expected\":false},{\"inputs\":[25],\"expected\":false}]}";
}
