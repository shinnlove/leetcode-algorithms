package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 1749 · 任意子数组和的绝对值的最大值 / Maximum Absolute Sum of Any Subarray · Medium
 * 配套笔记  ../LT_1749_动态规划_任意子数组和的绝对值的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,-3,2,3,-4]] → 5
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #670
 * https://leetcode.cn/problems/maximum-absolute-sum-of-any-subarray/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1749.Maximum%20Absolute%20Sum%20of%20Any%20Subarray/README.md
 */
public class LT1749MaximumAbsoluteSumOfAnySubarray {
    public int maxAbsoluteSum(int[] nums) {
        return new Method1.Solution().maxAbsoluteSum(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 子数组和的绝对值最大，等于最大子段和与最小子段和绝对值之中的较大者。 Kadane 同时维护以当前位置结尾的最大和 $f$ 与最小和 $g$，答案取 $f$ 与 $|g|$ 的全程最大。 我们定义 $f[i]$ 表示以 $nums[i]$ 结尾的子数组的和的最大值，定义 $g[i]$ 表示以 $nums[i]$ 结尾的子数组的和的最小值。那么 $f[i]$ 和 $g[i]$ 的状态转移方程如下： $$ \begin{aligned} f[i] &= max(f[i - 1], 0) + nums[i] \\ g[i] &= min(g[i - 1], 0) + nums[i] \end{aligned} $$ 最后答案为 $max(f[i], |g[i]|)$ 的最大值。
     * 由于 f[i] 和 g[i] 只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量代替数组，将空间复杂度降低到 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1749.Maximum%20Absolute%20Sum%20of%20Any%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxAbsoluteSum(int[] nums) {
                // 子数组和的绝对值最大，等于最大子段和与最小子段和绝对值之中的较大者。 Kadane 同时维护以当前位置结尾的最大和 f 与最小和 g，答案取 f 与 |g| 的全程最大。
                int f = 0, g = 0;
                int ans = 0;
                for (int x : nums) {
                    // 1. 样例 1 中，观察本行执行后 f 的变化（节选）  1 → -2 → 2 → 5。
                    f = Math.max(f, 0) + x;
                    g = Math.min(g, 0) + x;
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, Math.max(f, Math.abs(g)));
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · Kadane's
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1749.%20Maximum%20Absolute%20Sum%20of%20Any%20Subarray
     */
    public static class Method2 {
        public static class Solution {
          public int maxAbsoluteSum(int[] nums) {
            int sum = 0;
            int maxPrefix = 0;
            int minPrefix = 0;

            for (final int num : nums) {
              // 1. 本轮对 sum 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
              sum += num;
              maxPrefix = Math.max(maxPrefix, sum);
              // 2. minPrefix 是滚动维护的历史最小值。新候选 sum 不能改进时保留原值。
              minPrefix = Math.min(minPrefix, sum);
            }

            return maxPrefix - minPrefix;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1749, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1749,\"name\":\"maxAbsoluteSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-3,2,3,-4]],\"expected\":5},{\"inputs\":[[2,-5,1,-4,3,-2]],\"expected\":8}]}";
}
