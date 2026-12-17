package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 1648 · 销售价值减少的颜色球 / Sell Diminishing-Valued Colored Balls · Medium
 * 配套笔记  ../LT_1648_二分查找_销售价值减少的颜色球.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5],4] → 14
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1446
 * https://leetcode.cn/problems/sell-diminishing-valued-colored-balls/
 * 贪心 + 优化模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1648.Sell%20Diminishing-Valued%20Colored%20Balls/README.md
 */
public class LT1648SellDiminishingValuedColoredBalls {
    public int maxProfit(int[] inventory, int orders) {
        return new Method1.Solution().maxProfit(inventory, orders);
    }

    /**
     * 解法 1 · 贪心 + 优化模拟
     * 每次应卖出当前库存最大的颜色。 $orders$ 可达 $10^9$，逐个卖会超时，需要按「同一最高库存的颜色个数」批量卖。 库存降序后，最高档与下一档的差值是一批，一批数量为档内颜色数乘以该差值；若超过剩余订单，再按等差数列求和拆成整轮与余数。 卖完一批后把最高库存降到下一档，继续直到订单耗尽，答案对 $10^9+7$ 取模。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组 inventory 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1648.Sell%20Diminishing-Valued%20Colored%20Balls/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int maxProfit(int[] inventory, int orders) {
                // 1. 先使 inventory 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(inventory);
                int n = inventory.length;
                for (int i = 0, j = n - 1; i < j; ++i, --j) {
                    int t = inventory[i];
                    inventory[i] = inventory[j];
                    inventory[j] = t;
                }
                long ans = 0;
                int i = 0;
                while (orders > 0) {
                    while (i < n && inventory[i] >= inventory[0]) {
                        ++i;
                    }
                    // 2. 样例 1 中，观察本行执行后 nxt 的变化（节选）  2 → 0。
                    int nxt = i < n ? inventory[i] : 0;
                    int cnt = i;
                    long x = inventory[0] - nxt;
                    long tot = cnt * x;
                    if (tot > orders) {
                        int decr = orders / cnt;
                        long a1 = inventory[0] - decr + 1, an = inventory[0];
                        ans += (a1 + an) * decr / 2 * cnt;
                        ans += (a1 - 1) * (orders % cnt);
                    } else {
                        long a1 = nxt + 1, an = inventory[0];
                        ans += (a1 + an) * x / 2 * cnt;
                        inventory[0] = nxt;
                    }
                    if (tot >= orders) {
                        orders = 0;
                    } else {
                        orders -= (int) tot;
                    }
                    ans %= MOD;
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1648.%20Sell%20Diminishing-Valued%20Colored%20Balls
     */
    public static class Method2 {
        public static class Solution {
          public int maxProfit(int[] inventory, int orders) {
            final int MOD = 1_000_000_007;
            long ans = 0;
            long largestCount = 1;

            // 先使 inventory 有序，后面的二分才能根据中点判断整侧元素。
            Arrays.sort(inventory);

            for (int i = inventory.length - 1; i >= 0; --i, ++largestCount)
              if (i == 0 || inventory[i] > inventory[i - 1]) {
                // If we are at the first inventory, or inventory[i] > inventory[i + 1].
                // In either case, we will pick inventory[i..i + largestCount - 1].
                final long pick = (i == 0) ? inventory[i] : inventory[i] - inventory[i - 1];
                if (largestCount * pick >= orders) {
                  // We have run out of orders, so we need to recalculate the number of
                  // balls that we actually pick for inventory[i..i + largestCount - 1].
                  final long actualPick = orders / largestCount;
                  final long remaining = orders % largestCount;
                  return (int) ((ans +
                                 largestCount * trapezoid(inventory[i], inventory[i] - actualPick + 1) +
                                 remaining * (inventory[i] - actualPick)) %
                                MOD);
                }
                ans += largestCount * trapezoid(inventory[i], inventory[i] - pick + 1);
                ans %= MOD;
                orders -= largestCount * pick;
              }

            throw new IllegalArgumentException();
          }

          private long trapezoid(long a, long b) {
            return (a + b) * (a - b + 1) / 2;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1648, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1648,\"name\":\"maxProfit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5],4],\"expected\":14},{\"inputs\":[[3,5],6],\"expected\":19},{\"inputs\":[[2,8,4,10,6],20],\"expected\":110},{\"inputs\":[[1000000000],1000000000],\"expected\":21}]}";
}
