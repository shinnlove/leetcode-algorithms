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
 * LeetCode 2517 · 礼盒的最大甜蜜度 / Maximum Tastiness of Candy Basket · Medium
 * 配套笔记  ../LT_2517_二分查找_礼盒的最大甜蜜度.md
 * 手算样例 1（参数列表 → 参考结果）  [[13,5,1,8,21,2],3] → 8
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1841
 * https://leetcode.cn/problems/maximum-tastiness-of-candy-basket/
 * 贪心 + 二分查找、二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2517.Maximum%20Tastiness%20of%20Candy%20Basket/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2517.%20Maximum%20Tastiness%20of%20Candy%20Basket
 */
public class LT2517MaximumTastinessOfCandyBasket {
    public int maximumTastiness(int[] price, int k) {
        return new Method1.Solution().maximumTastiness(price, k);
    }

    public int maximumTastinessV2(int[] price, int k) {
        return new Method2.Solution().maximumTastiness(price, k);
    }

    /**
     * 解法 1 · 贪心 + 二分查找
     * 礼盒的甜蜜度是所选 $k$ 个价格中任意两两差的最小值，要求该最小值尽量大。枚举子集在 $n≤ 10^5$ 时不可行。 若甜蜜度 $x$ 可达，则更小的值也可达，故对 $x$ 二分。排序后从左到右贪心：与上一所选价格之差至少为 $x$ 就选，能选出 $k$ 个则 $x$ 可行。上界为最大价与最小价之差。
     * 时间复杂度 O(n(log n + log M))，空间复杂度 O(log n)。其中 n 是数组 price 的长度；而 M 是数组 price 中的最大值，本题中 M ≤ 10^9。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2517.Maximum%20Tastiness%20of%20Candy%20Basket/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumTastiness(int[] price, int k) {
                // 1. 先使 price 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(price);
                int l = 0, r = price[price.length - 1] - price[0];
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r + 1) >> 1;
                    if (check(price, k, mid)) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }

            private boolean check(int[] price, int k, int x) {
                int cnt = 0, pre = -x;
                for (int cur : price) {
                    if (cur - pre >= x) {
                        // 3. 样例 1 中，观察本行执行后 pre 的变化（节选）  1 → 13 → 1 → 8。
                        pre = cur;
                        ++cnt;
                    }
                }
                return cnt >= k;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、排序
     * 时间 O(sort + n · (max(price) - min(price)))，空间 O(sort + 1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2517.%20Maximum%20Tastiness%20of%20Candy%20Basket
     */
    public static class Method2 {
        public static class Solution {
          public int maximumTastiness(int[] price, int k) {
            // 1. 先使 price 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(price);

            int l = 0;
            int r = Arrays.stream(price).max().getAsInt() - Arrays.stream(price).min().getAsInt() + 1;

            while (l < r) {
              final int m = (l + r) / 2;
              if (numBaskets(price, m) >= k)
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
              else
                r = m;
            }

            return l - 1;
          }

          // Returns the number of baskets we can pick for m tastiness.
          private int numBaskets(int[] price, int m) {
            int baskets = 0;
            // 3. 样例 1 中，观察本行执行后 prevPrice 的变化（节选）  -10 → -5 → -8 → -9。
            int prevPrice = -m;
            for (final int p : price)
              if (p >= prevPrice + m) {
                prevPrice = p;
                ++baskets;
              }
            return baskets;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2517, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2517,\"name\":\"maximumTastiness\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[13,5,1,8,21,2],3],\"expected\":8},{\"inputs\":[[1,3,1],2],\"expected\":2},{\"inputs\":[[7,7,7,7],2],\"expected\":0}]}";
}
