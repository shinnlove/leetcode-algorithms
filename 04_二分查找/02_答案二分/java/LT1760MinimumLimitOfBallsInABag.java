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
 * LeetCode 1760 · 袋子里最少数目的球 / Minimum Limit of Balls in a Bag · Medium
 * 配套笔记  ../LT_1760_二分查找_袋子里最少数目的球.md
 * 手算样例 1（参数列表 → 参考结果）  [[9],2] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #672
 * https://leetcode.cn/problems/minimum-limit-of-balls-in-a-bag/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1760.Minimum%20Limit%20of%20Balls%20in%20a%20Bag/README.md
 */
public class LT1760MinimumLimitOfBallsInABag {
    public int minimumSize(int[] nums, int maxOperations) {
        return new Method1.Solution().minimumSize(nums, maxOperations);
    }

    /**
     * 解法 1 · 二分查找
     * 一次操作把一袋拆成两袋正整数，目标是最小化最终各袋的最大值，操作次数不超过 $maxOperations$。最大值越大越容易满足，具有单调性。 二分上限 $mx$：一袋 $x$ 需拆 $(x-1)//mx$ 次。若总次数不超过限制则尝试更小的 $mx$。答案为最小可行上限。 本题需要我们最小化开销，即最小化单个袋子里球数目的最大值。随着最大值的增大，操作次数会减少，越容易满足条件。 因此，我们可以二分枚举单个袋子里球数目的最大值，判断是否能在 $maxOperations$ 次操作内得到。 具体地，我们定义二分查找的左边界 $l = 1$，右边界 $r = max(nums)$。然后我们不断二分枚举中间值 $mid = \frac{l + r}{2}$，对于每个 $mid$，我们计算在这个 $mid$ 下，需要的操作次数。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1760.Minimum%20Limit%20of%20Balls%20in%20a%20Bag/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumSize(int[] nums, int maxOperations) {
                // 一次操作把一袋拆成两袋正整数，目标是最小化最终各袋的最大值，操作次数不超过 maxOperations。最大值越大越容易满足，具有单调性。 二分上限 mx：一袋 x 需拆 (x-1)//mx 次。若总次数不超过限制则尝试更小的 mx。答案为最小可行上限。
                int l = 1, r = Arrays.stream(nums).max().getAsInt();
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    long s = 0;
                    for (int x : nums) {
                        // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2 → 4。
                        s += (x - 1) / mid;
                    }
                    if (s <= maxOperations) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(nlog(max(nums)))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1760.%20Minimum%20Limit%20of%20Balls%20in%20a%20Bag
     */
    public static class Method2 {
        public static class Solution {
          public int minimumSize(int[] nums, int maxOperations) {
            int l = 1;
            int r = Arrays.stream(nums).max().getAsInt();

            while (l < r) {
              final int m = (l + r) / 2;
              if (numOperations(nums, m) <= maxOperations)
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }

          // Returns the number of operations required to make m penalty.
          private int numOperations(int[] nums, int m) {
            int operations = 0;
            for (final int num : nums)
              operations += (num - 1) / m;
            return operations;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1760, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1760,\"name\":\"minimumSize\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9],2],\"expected\":3},{\"inputs\":[[2,4,8,2],4],\"expected\":2}]}";
}
