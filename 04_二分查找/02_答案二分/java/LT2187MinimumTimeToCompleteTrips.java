package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 2187 · 完成旅途的最少时间 / Minimum Time to Complete Trips · Medium
 * 配套笔记  ../LT_2187_二分查找_完成旅途的最少时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],5] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #839
 * https://leetcode.cn/problems/minimum-time-to-complete-trips/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2187.Minimum%20Time%20to%20Complete%20Trips/README.md
 */
public class LT2187MinimumTimeToCompleteTrips {
    public long minimumTime(int[] time, int totalTrips) {
        return new Method1.Solution().minimumTime(time, totalTrips);
    }

    /**
     * 解法 1 · 二分查找
     * 时刻 $t$ 内完成的旅途数为 $\sum ⌊ t/time_i⌋$，该函数对 $t$ 单调，求最小的 $t$ 使得其不小于 $totalTrips$。枚举 $t$ 的上界可达 $min(time)×totalTrips$，线性扫描不可行。 在 $[0,mx)$ 上对「完成趟数」做二分，库函数 $bisect\_left$ 即找到最小可行时刻。 每次判定为对数组的一次线性求和。 我们注意到，如果我们能在 $t$ 时间内至少完成 $totalTrips$ 趟旅途，那么在 $t' > t$ 时间内也能至少完成 $totalTrips$ 趟旅途。因此我们可以使用二分查找的方法来找到最小的 $t$。 我们定义二分查找的左边界 $l = 1$，右边界 $r = min(time) × totalTrips$。每一次二分查找，我们计算中间值 $mid = \frac{l + r}{2}$，然后计算在 $mid$ 时间内能完成的旅途数目。
     * 时间复杂度 O(n log(mk))，空间复杂度 O(1)。其中 n 和 k 分别是数组 time 的长度和 totalTrips，而 m 是数组 time 中的最小值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2187.Minimum%20Time%20to%20Complete%20Trips/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minimumTime(int[] time, int totalTrips) {
                // 时刻 t 内完成的旅途数为 \sum \lfloor t/time_i\rfloor，该函数对 t 单调，求最小的 t 使得其不小于 totalTrips。枚举 t 的上界可达 \min(time)\timestotalTrips，线性扫描不可行。 在 [0,mx) 上对「完成趟数」做二分，库函数 \texttt{bisect\_left} 即找到最小可行时刻。 每次判定为对数组的一次线性求和。
                int mi = time[0];
                for (int v : time) {
                    // 1. mi 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                    mi = Math.min(mi, v);
                }
                long left = 1, right = (long) mi * totalTrips;
                while (left < right) {
                    long cnt = 0;
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (left + right) >> 1;
                    for (int v : time) {
                        // 3. 样例 1 中，观察本行执行后 cnt 的变化（节选）  3 → 4 → 5 → 2。
                        cnt += mid / v;
                    }
                    if (cnt >= totalTrips) {
                        // 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2187_minimum_time_to_complete_trips/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long minimumTime(int[] time, int totalTrips) {
                return bs(0, Long.MAX_VALUE, time, totalTrips);
            }

            private long bs(long left, long right, int[] time, long totalTrips) {
                if (left > right) {
                    return Long.MAX_VALUE;
                }
                // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                long mid = (left + right) >> 1;
                return isPossible(time, mid, totalTrips)
                        ? Math.min(mid, bs(left, mid - 1, time, totalTrips))
                        : bs(mid + 1, right, time, totalTrips);
            }

            private boolean isPossible(int[] time, long mid, long totalTrips) {
                long count = 0;
                for (int i : time) {
                    count += mid / i;
                    if (count >= totalTrips) {
                        return true;
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针
     * 时间 O(nlog (min(time) · totalTrips))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2187.%20Minimum%20Time%20to%20Complete%20Trips
     */
    public static class Method3 {
        public static class Solution {
          public long minimumTime(int[] time, int totalTrips) {
            long l = 1;
            long r = (long) Arrays.stream(time).min().getAsInt() * totalTrips;

            while (l < r) {
              final long m = (l + r) / 2;
              if (numTrips(time, m) >= totalTrips)
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }

          private long numTrips(int[] time, long m) {
            return Arrays.stream(time).asLongStream().reduce(0L, (subtotal, t) -> subtotal + m / t);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2187, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2187,\"name\":\"minimumTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],5],\"expected\":3},{\"inputs\":[[2],1],\"expected\":2}]}";
}
