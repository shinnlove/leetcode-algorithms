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
 * LeetCode 1134 · 阿姆斯特朗数 / Armstrong Number · Easy
 * 配套笔记  ../LT_1134_数学与数论_阿姆斯特朗数.md
 * 手算样例 1（参数列表 → 参考结果）  [153] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1954
 * https://leetcode.cn/problems/armstrong-number/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1134.Armstrong%20Number/README.md
 */
public class LT1134ArmstrongNumber {
    public boolean isArmstrong(int n) {
        return new Method1.Solution().isArmstrong(n);
    }

    /**
     * 解法 1 · 模拟
     * 阿姆斯壮数要求各位数字的 $k$ 次幂之和等于自身， $k$ 为位数。先由十进制长度得 $k$，再反复取模累加幂次并整除缩小，最后与原数比较。位数很少，直接模拟即可。
     * 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为给定的数字。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1134.Armstrong%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isArmstrong(int n) {
                int k = (n + "").length();
                int s = 0;
                for (int x = n; x > 0; x /= 10) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  27 → 152 → 153。
                    s += Math.pow(x % 10, k);
                }
                return s == n;
            }
        }
    }


    /**
     * 解法 2 · Calculate k by Converting to String
     * An Armstrong number equals the sum of its digits each raised to the power of the total digit count. For example, 153 has 3 digits, and 1^3 + 5^3 + 3^3 = 153. The straightforward approach is to convert the number to a string to count digits, then extract each digit and compute the sum of powers. We compare this sum to the original number.
     * 时间: O(M) 空间: O(1) constant space
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/armstrong-number.md
     */
    public static class Method2 {
        public static class Solution {
            public int getSumOfKthPowerOfDigits(int n, int k) {
                int result = 0;

                while (n != 0) {
                    // 样例 1 中，观察本行执行后 result 的变化（节选）  27 → 152 → 153。
                    result += Math.pow(n % 10, k);
                    n /= 10;
                }

                return result;
            }

            public boolean isArmstrong(int n) {
                int length = String.valueOf(n).length();

                return getSumOfKthPowerOfDigits(n, length) == n;
            }
        }
    }


    /**
     * 解法 3 · 字符排序键实现
     * 时间 O(log n)，空间 O(log n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1134.%20Armstrong%20Number
     */
    public static class Method3 {
        public static class Solution {
          public boolean isArmstrong(int n) {
            final String s = String.valueOf(n);
            final int k = s.length();
            for (final char c : s.toCharArray())
              n -= Math.pow(c - '0', k);
            return n == 0;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1134, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1134,\"name\":\"isArmstrong\",\"systemdesign\":false,\"examples\":[{\"inputs\":[153],\"expected\":true},{\"inputs\":[123],\"expected\":false}]}";
}
