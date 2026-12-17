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
 * LeetCode 628 · 三个数的最大乘积 / Maximum Product of Three Numbers · Easy
 * 配套笔记  ../LT_0628_数学与数论_三个数的最大乘积.md
 * 最大乘积可能来自三个最大值或两个最小负数。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,-3]] → -6
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #353
 * https://leetcode.cn/problems/maximum-product-of-three-numbers/
 * 排序 + 分类讨论、一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
 */
public class LT0628MaximumProductOfThreeNumbers {
    public int maximumProduct(int[] nums) {
        return new Method1.Solution().maximumProduct(nums);
    }

    public int maximumProductV2(int[] nums) {
        return new Method2.Solution().maximumProduct(nums);
    }

    /**
     * 解法 1 · 排序 + 分类讨论
     * 三个数乘积的最大者，可能来自三个最大正数，也可能来自两个绝对值很大的负数再乘最大正数。 $n≤ 10^4$，排序后分类即可。 排序后比较 $nums[-1]× nums[-2]× nums[-3]$ 与 $nums[-1]× nums[0]× nums[1]$，覆盖全正、全负与正负并存。 我们先对数组 $nums$ 进行排序，接下来分两种情况讨论： - 如果 $nums$ 中全是非负数或者全是非正数，那么答案即为最后三个数的乘积，即 $nums[n-1] × nums[n-2] × nums[n-3]$； - 如果 $nums$ 中既有正数也有负数，那么答案可能是两个最小负数和一个最大整数的乘积，即 $nums[n-1] × nums[0] × nums[1]$；也可能是最后三个数的乘积，即 $nums[n-1] × nums[n-2] × nums[n-3]$。 最后返回两种情况的最大值即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumProduct(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                int a = nums[n - 1] * nums[n - 2] * nums[n - 3];
                int b = nums[n - 1] * nums[0] * nums[1];
                return Math.max(a, b);
            }
        }
    }

    /**
     * 解法 2 · 一次遍历
     * 方法一付出排序的 $O(n log n)$。乘积只依赖最小两个与最大三个数，一次遍历（或 `nlargest`）维护这五个极值即可降到线性。 我们可以不用对数组进行排序，而是维护五个变量，其中 $mi1$ 和 $mi2$ 表示数组中最小的两个数，而 $mx1$, $mx2$ 和 $mx3$ 表示数组中最大的三个数。 最后返回 $max(mi1 × mi2 × mx1, mx1 × mx2 × mx3)$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumProduct(int[] nums) {
                final int inf = 1 << 30;
                int mi1 = inf, mi2 = inf;
                int mx1 = -inf, mx2 = -inf, mx3 = -inf;
                for (int x : nums) {
                    // 1. 边界自测  令 x 恰好等于 mi1，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x < mi1) {
                        mi2 = mi1;
                        // 2. 样例 1 中，观察本行执行后 mi1 的变化（节选）  1 → -3。
                        mi1 = x;
                    } else if (x < mi2) {
                        mi2 = x;
                    }
                    if (x > mx1) {
                        mx3 = mx2;
                        mx2 = mx1;
                        mx1 = x;
                    } else if (x > mx2) {
                        mx3 = mx2;
                        mx2 = x;
                    } else if (x > mx3) {
                        mx3 = x;
                    }
                }
                return Math.max(mi1 * mi2 * mx1, mx1 * mx2 * mx3);
            }
        }
    }


    /**
     * 解法 3 · w/ 排序
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/628.%20Maximum%20Product%20of%20Three%20Numbers
     */
    public static class Method3 {
        public static class Solution {
          public int maximumProduct(int[] nums) {
            int min1 = Integer.MAX_VALUE; // the minimum
            int min2 = Integer.MAX_VALUE; // the second minimum
            int max1 = Integer.MIN_VALUE; // the maximum
            int max2 = Integer.MIN_VALUE; // the second maximum
            int max3 = Integer.MIN_VALUE; // the third maximum

            for (final int num : nums) {
              // 1. 边界自测  令 num 恰好等于 min1，仍会进入这一分支。若改变比较符号，最小反例是什么？
              if (num <= min1) {
                min2 = min1;
                // 2. 样例 1 中，观察本行执行后 min1 的变化（节选）  1 → -3。
                min1 = num;
              } else if (num <= min2) {
                min2 = num;
              }
              if (num >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
              } else if (num >= max2) {
                max3 = max2;
                max2 = num;
              } else if (num >= max3) {
                max3 = num;
              }
            }

            return Math.max(max1 * min1 * min2, max1 * max2 * max3);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(628, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":628,\"name\":\"maximumProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,-3]],\"expected\":-6},{\"inputs\":[[1,2,3,4]],\"expected\":24},{\"inputs\":[[-1,-2,-3]],\"expected\":-6}]}";
}
