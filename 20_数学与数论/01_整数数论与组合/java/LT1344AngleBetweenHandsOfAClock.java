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
 * LeetCode 1344 · 时钟指针的夹角 / Angle Between Hands of a Clock · Medium
 * 配套笔记  ../LT_1344_数学与数论_时钟指针的夹角.md
 * 手算样例 1（参数列表 → 参考结果）  [12,30] → 165
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #548
 * https://leetcode.cn/problems/angle-between-hands-of-a-clock/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1344.Angle%20Between%20Hands%20of%20a%20Clock/README.md
 */
public class LT1344AngleBetweenHandsOfAClock {
    public double angleClock(int hour, int minutes) {
        return new Method1.Solution().angleClock(hour, minutes);
    }

    /**
     * 解法 1 · 数学
     * 时钟上时针、分针的较小夹角。时针同时受小时与分钟影响：每小时 $30^\circ$，每分钟再偏 $0.5^\circ$；分针每分钟 $6^\circ$。两者差的绝对值与 $360^\circ$ 减去该差取较小者，即为劣角。 时针每小时移动 30 度，每分钟移动 0.5 度。分针每分钟移动 6 度。如果指针之间的夹角大于 180 度，则取其与 360 度的差值，以确保获得最小的夹角。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1344.Angle%20Between%20Hands%20of%20a%20Clock/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double angleClock(int hour, int minutes) {
                // 时钟上时针、分针的较小夹角。时针同时受小时与分钟影响：每小时 30^\circ，每分钟再偏 0.5^\circ；分针每分钟 6^\circ。两者差的绝对值与 360^\circ 减去该差取较小者，即为劣角。
                double h = 30 * hour + 0.5 * minutes;
                double m = 6 * minutes;
                double diff = Math.abs(h - m);
                return Math.min(diff, 360 - diff);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1344, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1344,\"name\":\"angleClock\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,30],\"expected\":165},{\"inputs\":[3,30],\"expected\":75},{\"inputs\":[3,15],\"expected\":7.5}]}";
}
