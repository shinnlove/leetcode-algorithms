package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

// BK001 · 酒店活跃预订异常检测 · Booking 面试复盘
// 配套笔记  ../LT_BK001_前后缀与差分_酒店活跃预订异常检测.md
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LTBK001ReservationAnomaly {
    // 解法一 · 保留逐日计数、逐日求阈值、最后单独筛选的写法。

    public static List<Integer> detectAnomalyDays(
            List<Integer> reservationIds,
            List<Integer> checkins,
            List<Integer> checkouts) {

        // 1. 检查三组数据是否一一对应。
        int reservationSize = reservationIds.size();
        int checkinsSize = checkins.size();
        int checkoutSize = checkouts.size();

        if (reservationSize != checkinsSize || reservationSize != checkoutSize
                || reservationSize == 0) {
            return Collections.emptyList();
        }

        // 2. 原题样例包含最后一个退房日，因此为它多留一个位置。
        int maxDay = 0;
        for (int i = 0; i < checkouts.size(); i++) {
            if (checkouts.get(i) > maxDay) {
                maxDay = checkouts.get(i);
            }
        }

        int dayLength = maxDay + 1;
        int[] dailyReservedRooms = new int[dayLength];

        // 3. 逐笔遍历订单。入住日计入，退房日不计入。
        for (int i = 0; i < checkins.size(); i++) {
            int oneCheckinDay = checkins.get(i);
            int oneCheckoutDay = checkouts.get(i);

            for (int k = oneCheckinDay; k < oneCheckoutDay; k++) {
                dailyReservedRooms[k] += 1;
            }
        }

        // 4. 保存每天的异常阈值。用 double 保留小数，避免截断后漏报。
        double[] daysAverage = new double[dayLength];

        for (int i = 7; i < dayLength; i++) {
            long day7TotalCount = 0;

            // 统计第 i-7 天到第 i-1 天，不包括当天。
            for (int k = i - 1; k >= i - 7; k--) {
                day7TotalCount += dailyReservedRooms[k];
            }

            // 先用 7.0 做浮点除法求平均，再取平均值的 80%。
            daysAverage[i] = (day7TotalCount / 7.0) * 0.8;
        }

        // 5. 严格小于阈值才算异常，恰好相等时不加入结果。
        List<Integer> daysLessThanDay7AvgList = new ArrayList<>();
        for (int i = 7; i < dayLength; i++) {
            if (dailyReservedRooms[i] < daysAverage[i]) {
                daysLessThanDay7AvgList.add(i);
            }
        }

        return daysLessThanDay7AvgList;
    }

    // 解法二 · 数组先存事件的净变化，再原地还原成每日在住数。
    public static List<Integer> detectAnomalyDaysV2(
            List<Integer> reservationIds,
            List<Integer> checkins,
            List<Integer> checkouts) {
        int n = reservationIds.size();
        if (n == 0 || checkins.size() != n || checkouts.size() != n) {
            return Collections.emptyList();
        }

        int last = Collections.max(checkouts);
        if (last < 7) return Collections.emptyList();

        // 1. 一张订单在入住日生效，在退房日失效。同一天的变化要累加。
        int[] daily = new int[last + 1];
        for (int i = 0; i < n; i++) {
            daily[checkins.get(i)]++;
            daily[checkouts.get(i)]--;
        }

        // 2. 累加到今天，即为今天仍然有效的订单总数。
        for (int i = 1; i <= last; i++) {
            daily[i] += daily[i - 1];
        }

        // 3. 判断第 7 天之前，先把第 0～6 天加进窗口。
        long windowSum = 0;
        for (int i = 0; i < 7; i++) windowSum += daily[i];

        List<Integer> result = new ArrayList<>();
        for (int i = 7; i <= last; i++) {
            // 4. 窗口恰好为 [i-7, i)。交叉相乘比较，保留严格小于。
            if (35L * daily[i] < 4L * windowSum) result.add(i);

            // 5. 判断后才能加入今天，保证今天不参与自己的基准。
            windowSum -= daily[i - 7];
            windowSum += daily[i];
        }
        return result;
    }

    private static void check(List<Integer> ids, List<Integer> in, List<Integer> out,
                              List<Integer> expected) {
        var a = detectAnomalyDays(ids, in, out);
        var b = detectAnomalyDaysV2(ids, in, out);
        if (!a.equals(expected) || !b.equals(expected)) {
            throw new AssertionError("Expected " + expected + ", got " + a + " and " + b);
        }
    }

    public static void main(String[] args) {
        var ids = List.of(123, 435, 444, 532, 232, 221);
        var in = List.of(0, 3, 2, 5, 9, 10);
        var out = List.of(6, 7, 13, 9, 12, 12);
        check(ids, in, out, List.of(8, 9, 12, 13));
        check(List.of(), List.of(), List.of(), List.of());
        check(List.of(1), List.of(0), List.of(6), List.of());
        check(List.of(1), List.of(0), List.of(7), List.of(7));
        check(List.of(1, 2, 3), List.of(0, 0, 0), List.of(9, 1, 1), List.of(7, 9));
        check(List.of(1, 2, 3, 4, 5), List.of(0, 0, 0, 0, 0), List.of(8, 8, 8, 8, 7), List.of(8));
        check(List.of(1), List.of(1), List.of(), List.of());
        System.out.println("BK001 OK " + detectAnomalyDaysV2(ids, in, out));
    }
}
