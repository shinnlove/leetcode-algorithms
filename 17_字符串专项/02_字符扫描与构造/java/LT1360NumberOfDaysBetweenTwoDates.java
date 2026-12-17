package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1360 · 日期之间隔几天 / Number of Days Between Two Dates · Easy
 * 配套笔记  ../LT_1360_字符串专项_日期之间隔几天.md
 * 手算样例 1（参数列表 → 参考结果）  ["2019-06-29","2019-06-30"] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1210
 * https://leetcode.cn/problems/number-of-days-between-two-dates/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1360.Number%20of%20Days%20Between%20Two%20Dates/README.md
 */
public class LT1360NumberOfDaysBetweenTwoDates {
    public int daysBetweenDates(String date1, String date2) {
        return new Method1.Solution().daysBetweenDates(date1, date2);
    }

    /**
     * 解法 1 · 数学
     * 两个合法日期相差的天数。直接按月累加容易漏闰年。把两天都换成距 $1971$-$01$-$01$ 的天数：先按年累加 $365$ 或 $366$，再按月查表（二月视闰年），最后加日，两者相减取绝对。
     * 时间复杂度 O(y + m)，空间复杂度 O(1)。其中 y 表示给定的日期距离 `1971-01-01` 的年数，而 m 表示给定的日期的月数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1360.Number%20of%20Days%20Between%20Two%20Dates/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int daysBetweenDates(String date1, String date2) {
                return Math.abs(calcDays(date1) - calcDays(date2));
            }

            private boolean isLeapYear(int year) {
                return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
            }

            private int daysInMonth(int year, int month) {
                int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
                days[1] += isLeapYear(year) ? 1 : 0;
                return days[month - 1];
            }

            private int calcDays(String date) {
                int year = Integer.parseInt(date.substring(0, 4));
                int month = Integer.parseInt(date.substring(5, 7));
                // 样例 1 中，观察本行执行后 day 的变化（节选）  29 → 30。
                int day = Integer.parseInt(date.substring(8));
                int days = 0;
                for (int y = 1971; y < year; ++y) {
                    days += isLeapYear(y) ? 366 : 365;
                }
                for (int m = 1; m < month; ++m) {
                    days += daysInMonth(year, m);
                }
                days += day;
                return days;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1360, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1360,\"name\":\"daysBetweenDates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2019-06-29\",\"2019-06-30\"],\"expected\":1},{\"inputs\":[\"2020-01-15\",\"2019-12-31\"],\"expected\":15}]}";
}
