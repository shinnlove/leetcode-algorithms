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
 * LeetCode 1118 · 一月有多少天 / Number of Days in a Month · Easy
 * 配套笔记  ../LT_1118_数学与数论_一月有多少天.md
 * 手算样例 1（参数列表 → 参考结果）  [1992,7] → 31
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1951
 * https://leetcode.cn/problems/number-of-days-in-a-month/
 * 判断闰年
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1118.Number%20of%20Days%20in%20a%20Month/README.md
 */
public class LT1118NumberOfDaysInAMonth {
    public int numberOfDays(int year, int month) {
        return new Method1.Solution().numberOfDays(year, month);
    }

    /**
     * 解法 1 · 判断闰年
     * 各月天数固定，唯一随年份变化的是二月。用「能被 $4$ 整除但不能被 $100$ 整除，或能被 $400$ 整除」判定闰年，据此写入二月天数后查表即可，无需枚举该月每一天。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1118.Number%20of%20Days%20in%20a%20Month/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfDays(int year, int month) {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                int[] days = new int[] {0, 31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
                return days[month];
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1118.%20Number%20of%20Days%20in%20a%20Month
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfDays(int year, int month) {
            final int[] days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            return month == 2 && isLeapYear(year) ? 29 : days[month];
          }

          private boolean isLeapYear(int year) {
            return year % 4 == 0 && year % 100 != 0 || year % 400 == 0;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1118, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1118,\"name\":\"numberOfDays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1992,7],\"expected\":31},{\"inputs\":[2000,2],\"expected\":29},{\"inputs\":[1900,2],\"expected\":28}]}";
}
