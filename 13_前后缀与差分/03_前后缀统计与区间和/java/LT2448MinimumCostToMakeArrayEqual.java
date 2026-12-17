package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2448 · 使数组相等的最小开销 / Minimum Cost to Make Array Equal · Hard
 * 配套笔记  ../LT_2448_前后缀与差分_使数组相等的最小开销.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,5,2],[2,3,1,14]] → 8
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1380
 * https://leetcode.cn/problems/minimum-cost-to-make-array-equal/
 * 前缀和 + 排序 + 枚举、排序 + 中位数、二分查找、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
 */
public class LT2448MinimumCostToMakeArrayEqual {
    public long minCost(int[] nums, int[] cost) {
        return new Method1.Solution().minCost(nums, cost);
    }

    public long minCostV2(int[] nums, int[] cost) {
        return new Method2.Solution().minCost(nums, cost);
    }

    public long minCostV3(int[] nums, int[] cost) {
        return new Method3.Solution().minCost(nums, cost);
    }

    /**
     * 解法 1 · 前缀和 + 排序 + 枚举
     * 把所有数变成同一 $x$ 的代价是 $\sum |a_i-x|b_i$， $n ≤ 10^5$ 不能对每个可能 $x$ 暴力。按 $a$ 排序后，代价由左右加权和组成，可用 $a_i b_i$ 与 $b_i$ 的前缀和在枚举 $x=a_i$ 时 $O(1)$ 求出。 最优 $x$ 必取某个 $a_i$（分段线性），故枚举排序后的每个位置取最小代价。
     * 时间复杂度 O(n log n)。其中 n 为数组 nums 的长度。主要是排序的时间复杂度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minCost(int[] nums, int[] cost) {
                int n = nums.length;
                int[][] arr = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    arr[i] = new int[] {nums[i], cost[i]};
                }
                Arrays.sort(arr, (a, b) -> a[0] - b[0]);
                long[] f = new long[n + 1];
                long[] g = new long[n + 1];
                for (int i = 1; i <= n; ++i) {
                    long a = arr[i - 1][0], b = arr[i - 1][1];
                    f[i] = f[i - 1] + a * b;
                    g[i] = g[i - 1] + b;
                }
                long ans = Long.MAX_VALUE;
                for (int i = 1; i <= n; ++i) {
                    long a = arr[i - 1][0];
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 2 → 18 → 56。
                    long l = a * g[i - 1] - f[i - 1];
                    long r = f[n] - f[i] - a * (g[n] - g[i]);
                    // 2. ans 是滚动维护的历史最小值。新候选 l + r 不能改进时保留原值。
                    ans = Math.min(ans, l + r);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 中位数
     * 方法一枚举了每个 $a_i$ 作为目标。将 $b_i$ 视为 $a_i$ 的出现次数后，加权中位数即为最优目标，只需找到前缀权超过一半的那个 $a$，再算一次总代价。
     * 时间复杂度 O(n log n)。其中 n 为数组 nums 的长度。主要是排序的时间复杂度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long minCost(int[] nums, int[] cost) {
                int n = nums.length;
                int[][] arr = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    arr[i] = new int[] {nums[i], cost[i]};
                }
                Arrays.sort(arr, (a, b) -> a[0] - b[0]);
                long mid = sum(cost) / 2;
                long s = 0, ans = 0;
                for (var e : arr) {
                    int x = e[0], c = e[1];
                    // 1. 本轮对 s 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c;
                    if (s > mid) {
                        for (var t : arr) {
                            // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 2 → 5 → 8。
                            ans += (long) Math.abs(t[0] - x) * t[1];
                        }
                        break;
                    }
                }
                return ans;
            }

            private long sum(int[] arr) {
                long s = 0;
                for (int v : arr) {
                    // 3. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += v;
                }
                return s;
            }
        }
    }

    /**
     * 解法 3 · 二分查找、双指针
     * 时间 O(nlog (max(nums) - min(nums)))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
     */
    public static class Method3 {
        public static class Solution {
          public long minCost(int[] nums, int[] cost) {
            long ans = 0;
            int l = Arrays.stream(nums).min().getAsInt();
            int r = Arrays.stream(nums).max().getAsInt();

            // 1. 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while (l < r) {
              final int m = (l + r) / 2;
              final long cost1 = getCost(nums, cost, m);
              final long cost2 = getCost(nums, cost, m + 1);
              // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  20 → 8 → 8。
              ans = Math.min(cost1, cost2);
              if (cost1 < cost2)
                r = m;
              else
                l = m + 1;
            }

            return ans;
          }

          private long getCost(int[] nums, int[] cost, int target) {
            long res = 0;
            for (int i = 0; i < nums.length; ++i)
              res += Math.abs(nums[i] - target) * (long) cost[i];
            return res;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2448, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2448,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5,2],[2,3,1,14]],\"expected\":8},{\"inputs\":[[2,2,2,2,2],[4,2,8,1,3]],\"expected\":0}]}";
}
