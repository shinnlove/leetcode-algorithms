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
 * LeetCode 1482 · 制作 m 束花所需的最少天数 / Minimum Number of Days to Make m Bouquets · Medium
 * 配套笔记  ../LT_1482_二分查找_制作_m_束花所需的最少天数.md
 * 时间越晚可制作花束越多。
 * 手算样例 1（参数列表 → 参考结果）  [[1,10,3,10,2],3,1] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #332
 * https://leetcode.cn/problems/minimum-number-of-days-to-make-m-bouquets/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1482.Minimum%20Number%20of%20Days%20to%20Make%20m%20Bouquets/README.md
 */
public class LT1482MinimumNumberOfDaysToMakeMBouquets {
    public int minDays(int[] bloomDay, int m, int k) {
        return new Method1.Solution().minDays(bloomDay, m, k);
    }

    /**
     * 解法 1 · 二分查找
     * 天数越大越容易凑齐 $m$ 束，具有单调性。 $n≤ 10^5$、 $bloomDay_i≤ 10^9$，对天数二分。判定时从左到右数连续已开且长度为 $k$ 的段数是否至少 $m$。找不到则返回 $-1$。 根据题目描述，如果一个天数 $t$ 可以满足制作 $m$ 束花，那么对任意 $t' > t$，也一定可以满足制作 $m$ 束花。因此，我们可以使用二分查找的方法找到最小的满足制作 $m$ 束花的天数。 我们记花园中最大的开花天数为 $mx$，接下来，我们定义二分查找的左边界 $l = 1$，右边界 $r = mx + 1$。 然后，我们进行二分查找，对于每一个中间值 $mid = \frac{l + r}{2}$，我们判断是否可以制作 $m$ 束花。如果可以，我们将右边界 $r$ 更新为 $mid$，否则，我们将左边界 $l$ 更新为 $mid + 1$。 最终，当 $l = r$ 时，结束二分查找。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别为花园中的花的数量和最大的开花天数，本题中 M ≤ 10^9。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1482.Minimum%20Number%20of%20Days%20to%20Make%20m%20Bouquets/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] bloomDay;
            private int m, k;

            public int minDays(int[] bloomDay, int m, int k) {
                // 天数越大越容易凑齐 m 束，具有单调性。 n\le 10^5、 bloomDay_i\le 10^9，对天数二分。判定时从左到右数连续已开且长度为 k 的段数是否至少 m。找不到则返回 -1。
                this.bloomDay = bloomDay;
                this.m = m;
                this.k = k;
                final int mx = (int) 1e9;
                int l = 1, r = mx + 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (check(mid)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l > mx ? -1 : l;
            }

            private boolean check(int days) {
                int cnt = 0, cur = 0;
                for (int x : bloomDay) {
                    cur = x <= days ? cur + 1 : 0;
                    if (cur == k) {
                        ++cnt;
                        cur = 0;
                    }
                }
                return cnt >= m;
            }
        }
    }


    /**
     * 解法 2 · 双指针
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1482_minimum_number_of_days_to_make_m_bouquets/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minDays(int[] bloomDay, int m, int k) {
                int n = bloomDay.length;
                if (m * k > n) {
                    return -1;
                }
                int left = 1;
                int right = 1;
                for (int day : bloomDay) {
                    // 1. right 是滚动维护的历史最大值。新候选 day 不能改进时保留原值。
                    right = Math.max(right, day);
                }
                while (left < right) {
                    // 2. 样例 1 中，观察本行执行后 guess 的变化（节选）  5 → 3。
                    int guess = (left + right) / 2;
                    boolean judgeResult = judge(bloomDay, m, k, guess);
                    if (!judgeResult) {
                        left = guess + 1;
                    } else if (!judge(bloomDay, m, k, guess - 1)) {
                        return guess;
                    } else {
                        right = guess;
                    }
                }
                return left;
            }

            private boolean judge(int[] bloomDay, int m, int k, int guess) {
                int bouquets = 0;
                int cnt = 0;
                for (int j : bloomDay) {
                    if (j <= guess) {
                        cnt++;
                        if (cnt == k) {
                            cnt = 0;
                            bouquets++;
                            if (bouquets >= m) {
                                return true;
                            }
                        }
                    } else {
                        cnt = 0;
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针
     * 与首解相比，省去递归调用。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1482.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/discuss/686316/JavaC%2B%2BPython-Binary-Search
         */
        public int minDays(int[] bloomDay, int m, int k) {
            int n = bloomDay.length;
            int left = 1;
            // 1. 给 right 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int right = Integer.MAX_VALUE;
            if (m * k > n) {
                return -1;
            }
            while (left < right) {
                // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                int mid = left + (right - left) / 2;
                int flower = 0;
                int bouq = 0;
                for (int j = 0; j < n; j++) {
                    if (bloomDay[j] > mid) {
                        flower = 0;
                    } else if (++flower >= k) {
                        // 3. 样例 1 中，观察本行执行后 bouq 的变化（节选）  1 → 2 → 3 → 4。
                        bouq++;
                        flower = 0;
                    }
                }
                if (bouq < m) {
                    // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            return left;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1482, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1482,\"name\":\"minDays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,10,3,10,2],3,1],\"expected\":3},{\"inputs\":[[1,10,3,10,2],3,2],\"expected\":-1},{\"inputs\":[[7,7,7,7,12,7,7],2,3],\"expected\":12}]}";
}
