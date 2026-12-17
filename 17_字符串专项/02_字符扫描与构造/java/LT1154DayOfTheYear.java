package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.Calendar;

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
 * LeetCode 1154 · 一年中的第几天 / Day of the Year · Easy
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #983
 * https://leetcode.cn/problems/day-of-the-year/
 * 直接计算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1154.Day%20of%20the%20Year/README.md
 */
public class LT1154DayOfTheYear {
    public int dayOfYear(String date) {
        return new Method1.Solution().dayOfYear(date);
    }

    /**
     * 解法 1 · 逐项维护状态
     * 年内序号是此前各月天数之和再加日。拆出年、月、日后按闰年规则确定二月天数，累加 $days[0..m-2]$ 与 $d$ 即可，不必构造完整日期对象。 根据题意，给定的日期是公元纪年法的日期，因此可以直接计算出该日期是当年的第几天。 首先，根据给定的日期计算出年月日，分别为 $y$, $m$, $d$。 然后，根据公元纪年法的闰年规则，计算出当年二月份的天数，闰年的二月份有 $29$ 天，平年的二月份有 $28$ 天。 > 闰年的计算规则是：年份能被 $400$ 整除，或者年份能被 $4$ 整除且不能被 $100$ 整除。 最后，根据给定的日期计算出当年的第几天，即把前面每个月的天数累加起来，再加上当月的天数即可。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1154.Day%20of%20the%20Year/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int dayOfYear(String date) {
                int y = Integer.parseInt(date.substring(0, 4));
                int m = Integer.parseInt(date.substring(5, 7));
                int d = Integer.parseInt(date.substring(8));
                int v = y % 400 == 0 || (y % 4 == 0 && y % 100 != 0) ? 29 : 28;
                int[] days = {31, v, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
                int ans = d;
                for (int i = 0; i < m - 1; ++i) {
                    ans += days[i];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1154.java
     */
    public static class Method2 {
        public static class Solution {
        Calendar cal = Calendar.getInstance();

        public int dayOfYear(String date) {
            int year = Integer.parseInt(date.substring(0, 4));
            int month = Integer.parseInt(date.substring(5, 7));
            int day = Integer.parseInt(date.substring(8, 10));
            int thirtyDays = 30;
            int thirtyOneDays = 31;
            if (month == 1) {
                return day;
            } else if (month == 2) {
                return day + thirtyOneDays;
            } else {
                int daysInFeb = isLeapYear(year) ? 29 : 28;
                if (month == 3) {
                    return thirtyOneDays + daysInFeb + day;
                } else if (month == 4) {
                    return 2 * thirtyOneDays + daysInFeb + day;
                } else if (month == 5) {
                    return 2 * thirtyOneDays + daysInFeb + day + thirtyDays;
                } else if (month == 6) {
                    return 3 * thirtyOneDays + daysInFeb + day + thirtyDays;
                } else if (month == 7) {
                    return 3 * thirtyOneDays + daysInFeb + day + 2 * thirtyDays;
                } else if (month == 8) {
                    return 4 * thirtyOneDays + daysInFeb + day + 2 * thirtyDays;
                } else if (month == 9) {
                    return 5 * thirtyOneDays + daysInFeb + day + 2 * thirtyDays;
                } else if (month == 10) {
                    return 5 * thirtyOneDays + daysInFeb + day + 3 * thirtyDays;
                } else if (month == 11) {
                    return 6 * thirtyOneDays + daysInFeb + day + 3 * thirtyDays;
                } else {
                    return 6 * thirtyOneDays + daysInFeb + day + 4 * thirtyDays;
                }
            }
        }

        private boolean isLeapYear(int year) {
            cal.set(Calendar.YEAR, year);
            return cal.getActualMaximum(Calendar.DAY_OF_YEAR) > 365;
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1154.%20Day%20of%20the%20Year
     */
    public static class Method3 {
        public static class Solution {
          public int dayOfYear(String date) {
            int ans = 0;
            int year = Integer.valueOf(date.substring(0, 4));
            int month = Integer.valueOf(date.substring(5, 7));
            int day = Integer.valueOf(date.substring(8));
            int[] days = new int[] {31, isLeapYear(year) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

            for (int i = 0; i < month - 1; ++i)
              ans += days[i];

            return ans + day;
          }

          private boolean isLeapYear(int year) {
            return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1154, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1154,\"name\":\"dayOfYear\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2019-01-09\"],\"expected\":9},{\"inputs\":[\"2019-02-10\"],\"expected\":41}]}";
}
