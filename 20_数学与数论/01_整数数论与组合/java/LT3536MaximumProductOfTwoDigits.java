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
 * LeetCode 3536 · 两个数字的最大乘积 / Maximum Product of Two Digits · Easy
 * 配套笔记  ../LT_3536_数学与数论_两个数字的最大乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [31] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #972
 * https://leetcode.cn/problems/maximum-product-of-two-digits/
 * 找到最大和次大数字、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3536.Maximum%20Product%20of%20Two%20Digits/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3536.%20Maximum%20Product%20of%20Two%20Digits
 */
public class LT3536MaximumProductOfTwoDigits {
    public int maxProduct(int n) {
        return new Method1.Solution().maxProduct(n);
    }

    public int maxProductV2(int n) {
        return new Method2.Solution().maxProduct(n);
    }

    /**
     * 解法 1 · 找到最大和次大数字
     * 两位数字之积在选取最大与次大时最大，与数位顺序无关。拆位维护 $a ≥ b$ 两个变量即可，不必把数字存进数组再排序。 遍历 $O(log n)$ 位后返回 $a · b$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是输入数字的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3536.Maximum%20Product%20of%20Two%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxProduct(int n) {
                int a = 0, b = 0;
                for (; n > 0; n /= 10) {
                    int x = n % 10;
                    // 边界自测  令 a 恰好等于 x，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a < x) {
                        b = a;
                        a = x;
                    } else if (b < x) {
                        b = x;
                    }
                }
                return a * b;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3536.%20Maximum%20Product%20of%20Two%20Digits
     */
    public static class Method2 {
        public static class Solution {
          public int maxProduct(int n) {
            char[] s = String.valueOf(n).toCharArray();
            // 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(s);
            final int sz = s.length;
            return (s[sz - 1] - '0') * (s[sz - 2] - '0');
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3536, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3536,\"name\":\"maxProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[31],\"expected\":3},{\"inputs\":[22],\"expected\":4},{\"inputs\":[124],\"expected\":8}]}";
}
