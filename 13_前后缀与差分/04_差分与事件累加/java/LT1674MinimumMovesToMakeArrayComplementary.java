package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 1674 · 使数组互补的最少操作次数 / Minimum Moves to Make Array Complementary · Medium
 * 配套笔记  ../LT_1674_前后缀与差分_使数组互补的最少操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,4,3],4] → 1
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #707
 * https://leetcode.cn/problems/minimum-moves-to-make-array-complementary/
 * 差分数组、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1674.Minimum%20Moves%20to%20Make%20Array%20Complementary/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1674.%20Minimum%20Moves%20to%20Make%20Array%20Complementary
 */
public class LT1674MinimumMovesToMakeArrayComplementary {
    public int minMoves(int[] nums, int limit) {
        return new Method1.Solution().minMoves(nums, limit);
    }

    public int minMovesV2(int[] nums, int limit) {
        return new Method2.Solution().minMoves(nums, limit);
    }

    /**
     * 解法 1 · 差分数组
     * 要把每对 $nums[i]+nums[n-1-i]$ 都变成同一个和 $s$，每次把一个数改到 $[1,limit]$。 $n$ 与 $limit$ 都可达 $10^5$，不能对每个 $s$ 再扫一遍数对。 一对 $(x,y)$（ $x≤ y$）对 $s$ 的代价在若干区间上分别是 $2$、 $1$、 $0$、 $1$、 $2$，用差分数组把这些区间更新叠在 $[2,2·limit]$ 上。 前缀和后取最小即最少修改次数。 假设最终的数组中，数对 $nums[i]$ 和 $nums[n-i-1]$ 的和为 $s$。 我们不妨设 $x$ 为 $nums[i]$ 和 $nums[n-i-1]$ 的较小值，设 $y$ 为 $nums[i]$ 和 $nums[n-i-1]$ 的较大值。 对于每一对数，我们有以下几种情况： - 如果不需要替换，那么 $x + y = s$。 - 如果替换一次，那么 $x + 1 ≤ s ≤ y + limit$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1674.Minimum%20Moves%20to%20Make%20Array%20Complementary/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMoves(int[] nums, int limit) {
                // 要把每对 nums[i]+nums[n-1-i] 都变成同一个和 s，每次把一个数改到 [1,limit]。 n 与 limit 都可达 10^5，不能对每个 s 再扫一遍数对。 一对 (x,y)（ x\le y）对 s 的代价在若干区间上分别是 2、 1、 0、 1、 2，用差分数组把这些区间更新叠在 [2,2\cdotlimit] 上。 前缀和后取最小即最少修改次数。
                int[] d = new int[2 * limit + 2];
                int n = nums.length;
                for (int i = 0; i < n / 2; ++i) {
                    int x = Math.min(nums[i], nums[n - i - 1]);
                    int y = Math.max(nums[i], nums[n - i - 1]);
                    d[2] += 2;
                    d[x + 1] -= 2;
                    // 1. d 以 x + 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    d[x + 1] += 1;
                    d[x + y] -= 1;
                    // 2. d 以 x + y + 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    d[x + y + 1] += 1;
                    d[y + limit + 1] -= 1;
                    d[y + limit + 1] += 2;
                }
                int ans = n;
                for (int i = 2, s = 0; i < d.length; ++i) {
                    // 3. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += d[i];
                    ans = Math.min(ans, s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n + limit)，空间 O(limit)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1674.%20Minimum%20Moves%20to%20Make%20Array%20Complementary
     */
    public static class Method2 {
        public static class Solution {
          public int minMoves(int[] nums, int limit) {
            final int n = nums.length;
            int ans = n;
            // delta[i] := the number of moves needed when target goes from i - 1 to i
            int[] delta = new int[limit * 2 + 2];

            for (int i = 0; i < n / 2; ++i) {
              final int a = nums[i];
              final int b = nums[n - 1 - i];
              // 1. delta 以 Math.min(a, b) + 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
              --delta[Math.min(a, b) + 1];
              --delta[a + b];
              // 2. delta 以 a + b + 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++delta[a + b + 1];
              ++delta[Math.max(a, b) + limit + 1];
            }

            // Initially, we need `moves` when the target is 2.
            for (int i = 2, moves = n; i <= limit * 2; ++i) {
              moves += delta[i];
              // 3. ans 是滚动维护的历史最小值。新候选 moves 不能改进时保留原值。
              ans = Math.min(ans, moves);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1674, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1674,\"name\":\"minMoves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,4,3],4],\"expected\":1},{\"inputs\":[[1,2,2,1],2],\"expected\":2},{\"inputs\":[[1,2,1,2],2],\"expected\":0}]}";
}
