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
 * LeetCode 2226 · 每个小孩最多能分到多少糖果 / Maximum Candies Allocated to K Children · Medium
 * 配套笔记  ../LT_2226_二分查找_每个小孩最多能分到多少糖果.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,8,6],3] → 5
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #517
 * https://leetcode.cn/problems/maximum-candies-allocated-to-k-children/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2226.Maximum%20Candies%20Allocated%20to%20K%20Children/README.md
 */
public class LT2226MaximumCandiesAllocatedToKChildren {
    public int maximumCandies(int[] candies, long k) {
        return new Method1.Solution().maximumCandies(candies, k);
    }

    /**
     * 解法 1 · 二分查找
     * 每名儿童得到的糖果数必须相同，且只能来自同一堆的连续分割。 $k$ 可达 $10^{12}$，不能按人模拟。若每人能分到 $v$ 颗，则也能分到任意更小的正整数，答案关于 $v$ 单调。 在 $[0, max(candies)]$ 上二分 $v$：一堆大小为 $x$ 的糖可切出 $⌊ x/v ⌋$ 份，总和不少于 $k$ 则可行。注意 $v=0$ 表示无法分配，二分下界取 $0$ 即可覆盖。 我们注意到，如果每个小孩能分到糖果数 $v$，那么对于任意 $v' \lt v$，每个小孩也能分到 $v'$ 颗糖果。因此，我们可以使用二分查找的方法找到最大的 $v$，使得每个小孩能分到 $v$ 颗糖果。 我们定义二分查找的左边界 $l = 0$，右边界 $r = max(candies)$，其中 $max(candies)$ 表示数组 $candies$ 中的最大值。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 表示数组 candies 的长度，而 M 表示数组 candies 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2226.Maximum%20Candies%20Allocated%20to%20K%20Children/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumCandies(int[] candies, long k) {
                // 每名儿童得到的糖果数必须相同，且只能来自同一堆的连续分割。 k 可达 10^{12}，不能按人模拟。若每人能分到 v 颗，则也能分到任意更小的正整数，答案关于 v 单调。 在 [0, \max(candies)] 上二分 v：一堆大小为 x 的糖可切出 \lfloor x/v \rfloor 份，总和不少于 k 则可行。注意 v=0 表示无法分配，二分下界取 0 即可覆盖。
                int l = 0, r = Arrays.stream(candies).max().getAsInt();
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r + 1) >> 1;
                    long cnt = 0;
                    for (int x : candies) {
                        // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 3 → 4 → 0。
                        cnt += x / mid;
                    }
                    if (cnt >= k) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、双指针
     * 时间 O(nlog(\Sigma ／candies[i]／))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2226.%20Maximum%20Candies%20Allocated%20to%20K%20Children
     */
    public static class Method2 {
        public static class Solution {
          public int maximumCandies(int[] candies, long k) {
            int l = 1;
            int r = (int) (Arrays.stream(candies).asLongStream().sum() / k);

            while (l < r) {
              final int m = (l + r) / 2;
              if (numChildren(candies, m) < k)
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return numChildren(candies, l) >= k ? l : l - 1;
          }

          private long numChildren(int[] candies, int m) {
            return Arrays.stream(candies).asLongStream().reduce(0L, (subtotal, c) -> subtotal + c / m);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2226, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2226,\"name\":\"maximumCandies\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,8,6],3],\"expected\":5},{\"inputs\":[[2,5],11],\"expected\":0}]}";
}
