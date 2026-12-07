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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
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
                    long l = a * g[i - 1] - f[i - 1];
                    long r = f[n] - f[i] - a * (g[n] - g[i]);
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
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr, (a, b) -> a[0] - b[0]);
                long mid = sum(cost) / 2;
                long s = 0, ans = 0;
                for (var e : arr) {
                    int x = e[0], c = e[1];
                    s += c;
                    if (s > mid) {
                        for (var t : arr) {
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
                    s += v;
                }
                return s;
            }
        }
    }

    /**
     * 解法 3 · 二分查找、双指针
     * 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 时间 O(nlog (max(nums) - min(nums)))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
     */
    public static class Method3 {
        public static class Solution {
          public long minCost(int[] nums, int[] cost) {
            long ans = 0;
            int l = Arrays.stream(nums).min().getAsInt();
            int r = Arrays.stream(nums).max().getAsInt();

            while (l < r) {
              final int m = (l + r) / 2;
              final long cost1 = getCost(nums, cost, m);
              final long cost2 = getCost(nums, cost, m + 1);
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
