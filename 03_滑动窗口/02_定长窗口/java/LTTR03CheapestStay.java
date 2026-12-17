package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;

// TR03 · 连续入住的最低价格 · Traveloka 模拟题
// 配套笔记  ../LT_TR03_滑动窗口_连续入住的最低价格.md
import java.util.Arrays;

public class LTTR03CheapestStay {
    public static long[] cheapestStay(int[] prices, int nights) {
        // 1. 先排除无法形成完整入住区间的请求，避免初始化时越界。
        if (nights <= 0 || nights > prices.length) {
            return new long[]{-1, -1};
        }

        // 2. 第一个窗口覆盖 [0, nights)。总价可能达到 10^14 分。
        long window = 0L;
        for (int day = 0; day < nights; day++) {
            window += prices[day];
        }
        int bestDay = 0;
        long minCost = window;

        // 3. right 是新加入的一晚，移出旧窗口的第一晚，保留重叠部分。
        for (int right = nights; right < prices.length; right++) {
            window -= prices[right - nights];
            window += prices[right];

            // 4. 从早到晚枚举，只在严格更便宜时更新，同价就能保留最早日期。
            if (window < minCost) {
                minCost = window;
                bestDay = right - nights + 1;
            }
        }
        return new long[]{bestDay, minCost};
    }

    private static void check(int[] prices, int nights, long day, long cost) {
        long[] actual = cheapestStay(prices, nights);
        long[] expected = {day, cost};
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError("期望 " + Arrays.toString(expected)
                    + "，实际 " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        int[] sample = {15000, 11000, 9000, 13000, 9000, 9000, 18000};
        check(sample, 3, 2, 31000);
        check(new int[]{100, 800, 100}, 2, 0, 900);
        check(new int[]{800, 0, 0, 400}, 1, 1, 0);
        check(new int[]{400, 300, 200}, 3, 0, 900);
        check(new int[]{400, 300, 200}, 2, 1, 500);
        check(new int[]{700, 800}, 3, -1, -1);
        check(new int[]{}, 1, -1, -1);
        check(sample, 0, -1, -1);
        check(sample, -1, -1, -1);
        int[] large = new int[100_000];
        Arrays.fill(large, 1_000_000_000);
        check(large, 100_000, 0, 100_000_000_000_000L);
        System.out.println("全部测试通过，示例结果为 " + Arrays.toString(cheapestStay(sample, 3)));
    }
}
