package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 462 · 最小操作次数使数组元素相等 II / Minimum Moves to Equal Array Elements II · Medium
 * 配套笔记  ../LT_0462_数学与数论_最小操作次数使数组元素相等_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 2
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1557
 * https://leetcode.cn/problems/minimum-moves-to-equal-array-elements-ii/
 * 排序 + 中位数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0462.Minimum%20Moves%20to%20Equal%20Array%20Elements%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/462.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20II
 */
public class LT0462MinimumMovesToEqualArrayElementsIi {
    public int minMoves2(int[] nums) {
        return new Method1.Solution().minMoves2(nums);
    }

    public int minMoves2V2(int[] nums) {
        return new Method2.Solution().minMoves2(nums);
    }

    /**
     * 解法 1 · 排序 + 中位数
     * 每次把一个数加一或减一，求变成相等的最少次数。目标值若选两端，距离之和会变大。 一维点到汇合点的距离之和在中位数处最小：两端点到汇合点的贡献是常数，问题缩小到内部点。排序后取中位数，累加绝对差。 不必关心最终值是奇数长度的正中还是偶数长度的两个中位之一，二者距离和相同。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0462.Minimum%20Moves%20to%20Equal%20Array%20Elements%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMoves2(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int k = nums[nums.length >> 1];
                int ans = 0;
                for (int v : nums) {
                    // 2. 本轮对 ans 的贡献是 Math.abs(v - k)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += Math.abs(v - k);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/462.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20II
     */
    public static class Method2 {
        public static class Solution {
          public int minMoves2(int[] nums) {
            final int n = nums.length;
            final int median = quickSelect(nums, 0, n - 1, (n + 1) / 2);
            int ans = 0;

            for (final int num : nums)
              // 1. 本轮对 ans 的贡献是 Math.abs(num - median)。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += Math.abs(num - median);

            return ans;
          }

          private int quickSelect(int[] nums, int l, int r, int k) {
            final int randIndex = new Random().nextInt(r - l + 1) + l;
            swap(nums, randIndex, r);
            final int pivot = nums[r];

            // 2. 样例 1 中，观察本行执行后 nextSwapped 的变化（节选）  0 → 0 → 1。
            int nextSwapped = l;
            for (int i = l; i < r; ++i)
              if (nums[i] <= pivot)
                swap(nums, nextSwapped++, i);
            swap(nums, nextSwapped, r);

            final int count = nextSwapped - l + 1;
            if (count == k)
              return nums[nextSwapped];
            if (count > k)
              return quickSelect(nums, l, nextSwapped - 1, k);
            return quickSelect(nums, nextSwapped + 1, r, k - count);
          }

          private void swap(int[] nums, int i, int j) {
            final int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(462, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":462,\"name\":\"minMoves2\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":2},{\"inputs\":[[1,10,2,9]],\"expected\":16}]}";
}
