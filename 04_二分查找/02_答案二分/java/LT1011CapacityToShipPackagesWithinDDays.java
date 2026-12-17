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
 * LeetCode 1011 · 在 D 天内送达包裹的能力 / Capacity To Ship Packages Within D Days · Medium
 * 配套笔记  ../LT_1011_二分查找_在_D_天内送达包裹的能力.md
 * 容量越大运输所需天数越少。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10],5] → 15
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #298
 * https://leetcode.cn/problems/capacity-to-ship-packages-within-d-days/
 * 二分查找、Linear Search
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1011.Capacity%20To%20Ship%20Packages%20Within%20D%20Days/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
 */
public class LT1011CapacityToShipPackagesWithinDDays {
    public int shipWithinDays(int[] weights, int days) {
        return new Method1.Solution().shipWithinDays(weights, days);
    }

    public int shipWithinDaysV2(int[] weights, int days) {
        return new Method2.Solution().shipWithinDays(weights, days);
    }

    /**
     * 解法 1 · 二分查找
     * 运载能力的下界是最重包裹，上界是全部重量之和，在该范围内逐一验证所需天数， $n≤ 5× 10^4$ 且总和可达千万级，线性枚举不可行。 能力增大时所需天数不会增加，因此「能否在 $days$ 天内运完」对能力值单调，最小可行能力可以用二分定位。 对给定上限 $x$，按顺序把包裹装入当前船，超重则换一天。在 $[max w_i,\sum w_i]$ 上二分第一次使 $check$ 为真的位置。 我们注意到，如果运载能力 $x$ 能够在 $days$ 天内运送完所有包裹，那么运载能力 $x + 1$ 也能在 $days$ 天内运送完所有包裹。也即是说，随着运载能力的增加，运送天数只会减少，不会增加。这存在一个单调性，因此我们可以使用二分查找的方法来寻找最小的运载能力。
     * 时间复杂度 O(n log Σ\limits_{i=0}^{n-1} weights[i])，空间复杂度 O(1)。其中 n 为包裹数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1011.Capacity%20To%20Ship%20Packages%20Within%20D%20Days/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shipWithinDays(int[] weights, int days) {
                // 运载能力的下界是最重包裹，上界是全部重量之和，在该范围内逐一验证所需天数， n\le 5\times 10^4 且总和可达千万级，线性枚举不可行。 能力增大时所需天数不会增加，因此「能否在 days 天内运完」对能力值单调，最小可行能力可以用二分定位。 对给定上限 x，按顺序把包裹装入当前船，超重则换一天。在 [\max w_i,\sum w_i] 上二分第一次使 check 为真的位置。
                int left = 0, right = 0;
                for (int w : weights) {
                    // 1. left 是滚动维护的历史最大值。新候选 w 不能改进时保留原值。
                    left = Math.max(left, w);
                    right += w;
                }
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (check(mid, weights, days)) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }

            private boolean check(int mx, int[] weights, int days) {
                int ws = 0, cnt = 1;
                for (int w : weights) {
                    // 4. 样例 1 中，观察本行执行后 ws 的变化（节选）  1 → 3 → 6 → 10。
                    ws += w;
                    if (ws > mx) {
                        ws = w;
                        ++cnt;
                    }
                }
                return cnt <= days;
            }
        }
    }

    /**
     * 解法 2 · 线性扫描
     * The minimum possible ship capacity must be at least as large as the heaviest package (otherwise that package could never be shipped). Starting from this minimum value, we can try each capacity one by one, simulating the shipping process to see if all packages can be delivered within the given number of days. The first capacity that works is our answer.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
     */
    public static class Method2 {
        public static class Solution {
            public int shipWithinDays(int[] weights, int days) {
                int res = 0;
                for (int weight : weights) {
                    // 1. res 是滚动维护的历史最大值。新候选 weight 不能改进时保留原值。
                    res = Math.max(res, weight);
                }
                while (true) {
                    int ships = 1;
                    // 2. 样例 1 中，观察本行执行后 cap 的变化（节选）  10 → 11 → 12 → 13。
                    int cap = res;
                    for (int weight : weights) {
                        if (cap - weight < 0) {
                            ships++;
                            cap = res;
                        }
                        cap -= weight;
                    }
                    if (ships <= days) {
                        return res;
                    }
                    res++;
                }
            }
        }
    }


    /**
     * 解法 3 · 省去二分定位的实现
     * 与首解相比，省去二分定位。 完整实现位于本题的 Java 文件。返回处 `return bestGuess` 给出了这一版最终取值的位置。
     * 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1011.java
     */
    public static class Method3 {
        public static class Solution {
        public int daysToShip(int[] weights, int capacity) {
            int days = 0;
            int currentShip = 0;

            for (int k : weights) {
                if (currentShip + k > capacity) {
                    currentShip = 0;
                    days += 1;
                }
                // 1. 样例 1 中，观察本行执行后 currentShip 的变化（节选）  1 → 3 → 6 → 10。
                currentShip += k;
            }

            return days + 1;
        }

        public int shipWithinDays(int[] weights, int D) {

            int sum = 0;
            int max = 0;

            for (int k : weights) {
                // 2. 本轮对 sum 的贡献是 k。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += k;
                max = Math.max(max, k);
            }

            // Minimum possible capacity needs to be as much as the heaviest package
            int lower = max;
            // Maximum possible capacity is the total weight of all packages
            int upper = sum;

            if (daysToShip(weights, lower) <= D) {
                return lower;
            }

            // Guess is for capacity
            int currentGuess;
            int bestGuess = -1;

            // Binary search
            while (lower <= upper) {
                currentGuess = (upper + lower) / 2;
                if (daysToShip(weights, currentGuess) <= D) {
                    bestGuess = currentGuess;
                    upper = currentGuess - 1;
                } else {
                    lower = currentGuess + 1;
                }
            }

            return bestGuess;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1011, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1011,\"name\":\"shipWithinDays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7,8,9,10],5],\"expected\":15},{\"inputs\":[[3,2,2,4,1,4],3],\"expected\":6},{\"inputs\":[[1,2,3,1,1],4],\"expected\":3}]}";
}
