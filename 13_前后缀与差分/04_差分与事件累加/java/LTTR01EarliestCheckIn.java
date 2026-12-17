package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

// TR01 · 最早可入住日期 · Traveloka 模拟题
// 配套笔记  ../LT_TR01_前后缀与差分_最早可入住日期.md
public class LTTR01EarliestCheckIn {
    public static int earliestCheckIn(int[][] bookings, int capacity, int totalDays, int roomsNeeded, int nights) {
        // 1. diff[d] 表示第 d 晚相对前一晚的占用变化。
        //    最晚可以在第 totalDays 天退房，因此额外留一格。
        int[] diff = new int[totalDays + 1];
        for (int[] booking : bookings) {
            int rooms = booking[0], checkIn = booking[1], checkOut = booking[2];
            diff[checkIn] += rooms;
            diff[checkOut] -= rooms; // 退房当天的晚上已经可以再卖。
        }

        int occupied = 0;
        int streak = 0;
        for (int day = 0; day < totalDays; day++) {
            // 2. 对净变化求前缀和，得到当晚占用量。无需另存一份每日库存。
            occupied += diff[day];

            // 3. 当晚房间不足就断开，之前够住的晚数不能继续累计。
            if (capacity - occupied < roomsNeeded) {
                streak = 0;
                continue;
            }
            streak++;

            // 4. day 指向最后一晚，向前数 nights - 1 晚就是最早入住日。
            if (streak == nights) {
                return day - nights + 1;
            }
        }
        return -1;
    }

    private static void check(int[][] bookings, int capacity, int totalDays,
                              int roomsNeeded, int nights, int expected) {
        int actual = earliestCheckIn(bookings, capacity, totalDays, roomsNeeded, nights);
        if (actual != expected) {
            throw new AssertionError("期望 " + expected + "，实际 " + actual);
        }
    }

    public static void main(String[] args) {
        int[][] sample = {{2, 0, 3}, {1, 1, 5}, {2, 4, 6}, {1, 6, 8}};
        check(sample, 4, 8, 2, 3, 5);
        check(sample, 4, 8, 2, 1, 0);
        check(sample, 4, 8, 3, 2, 6);
        check(sample, 4, 8, 3, 3, -1);
        check(sample, 4, 8, 1, 8, 0);
        check(sample, 4, 8, 4, 1, -1);
        check(new int[0][3], 10, 30, 5, 7, 0);
        check(new int[][]{{1, 2, 4}, {2, 0, 2}}, 2, 4, 1, 2, 2);
        check(new int[][]{{1, 0, 1}, {1, 0, 1}}, 2, 1, 1, 1, -1);
        System.out.println("全部测试通过，示例结果为 " + earliestCheckIn(sample, 4, 8, 2, 3));
    }
}
