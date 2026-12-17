package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;

// TR07 · 酒店价格异常检测 · Traveloka 模拟题
// 配套笔记  ../LT_TR07_滑动窗口_酒店价格异常检测.md
import java.util.ArrayList;
import java.util.List;

public class LTTR07PriceAnomalies {
    public static List<Integer> detectPriceAnomalies(int[] prices, int k) {
        List<Integer> result = new ArrayList<>();
        // 今天之前要有完整的 k 天，长度恰好为 k 时也无法判断。
        if (prices.length <= k) {
            return result;
        }

        // 第一个可以判断的下标是 k，历史窗口是 [0, k)。
        long sum = 0L;
        for (int i = 0; i < k; i++) {
            sum += prices[i];
        }

        for (int i = k; i < prices.length; i++) {
            // 此刻 sum 只含下标 [i-k, i) 的价格。先比较，避免今天影响基准。
            // 两边乘以 5k 去掉分母。从第一个乘数起就用 long，防止 int 溢出。
            long scaledPrice = 5L * k * prices[i];
            if (scaledPrice < 4L * sum || scaledPrice > 6L * sum) {
                result.add(i);  // 只收严格越界的下标，恰好相差 20% 不计。
            }

            // 先移出最早一天，再加入今天。即使今天异常，明天仍要用它。
            sum -= prices[i - k];
            sum += prices[i];
        }
        return result;
    }

    private static void check(int[] prices, int k, List<Integer> expected) {
        List<Integer> actual = detectPriceAnomalies(prices, k);
        if (!expected.equals(actual)) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual);
        }
    }

    public static void main(String[] args) {
        int[] sample = {1000, 1000, 1000, 1200, 800, 700, 1100, 1040};
        check(sample, 3, List.of(4, 5, 6));
        check(new int[]{1000, 800}, 1, List.of());
        check(new int[]{1000, 1200}, 1, List.of());
        check(new int[]{1000, 799, 959, 1000}, 1, List.of(1, 2));
        check(new int[]{2, 3, 2, 3, 4}, 2, List.of(4));
        check(new int[]{500, 600}, 2, List.of());
        check(new int[]{500}, 3, List.of());
        check(new int[]{}, 1, List.of());
        check(new int[]{1_000_000_000, 1_000_000_000, 800_000_000, 700_000_000},
                2, List.of(3));
        int[] large = new int[100_000];
        java.util.Arrays.fill(large, 1_000_000_000);
        large[99_999] = 799_999_999;
        check(large, 99_999, List.of(99_999));
        System.out.println("Sample: " + detectPriceAnomalies(sample, 3));
        System.out.println("TR07: 10 tests passed.");
    }
}
