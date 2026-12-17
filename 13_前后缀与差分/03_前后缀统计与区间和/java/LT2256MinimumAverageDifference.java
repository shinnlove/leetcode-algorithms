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
 * LeetCode 2256 · 最小平均差 / Minimum Average Difference · Medium
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1433
 * https://leetcode.cn/problems/minimum-average-difference/
 * 遍历、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2256.Minimum%20Average%20Difference/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2256.%20Minimum%20Average%20Difference
 */
public class LT2256MinimumAverageDifference {
    public int minimumAverageDifference(int[] nums) {
        return new Method1.Solution().minimumAverageDifference(nums);
    }

    public int minimumAverageDifferenceV2(int[] nums) {
        return new Method2.Solution().minimumAverageDifference(nums);
    }

    /**
     * 解法 1 · 遍历
     * 对每个分割点求左右两段整数平均值之差的绝对值，取最小者的最左下标。 $n ≤ 10^5$，每点重新求和不可行。左右和可以一边扫描一边维护。 先记下总和 $suf$，从左往右把 $x$ 加入 $pre$ 并从 $suf$ 减去。左段长度为 $i+1$，右段为空时平均视为 $0$。记下差值最小的下标。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2256.Minimum%20Average%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumAverageDifference(int[] nums) {
                int n = nums.length;
                long pre = 0, suf = 0;
                for (int x : nums) {
                    suf += x;
                }
                int ans = 0;
                long mi = Long.MAX_VALUE;
                for (int i = 0; i < n; ++i) {
                    pre += nums[i];
                    suf -= nums[i];
                    long a = pre / (i + 1);
                    long b = n - i - 1 == 0 ? 0 : suf / (n - i - 1);
                    long t = Math.abs(a - b);
                    if (t < mi) {
                        ans = i;
                        mi = t;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2256.%20Minimum%20Average%20Difference
     */
    public static class Method2 {
        public static class Solution {
          public int minimumAverageDifference(int[] nums) {
            final int n = nums.length;
            int ans = 0;
            int minDiff = Integer.MAX_VALUE;
            long prefix = 0;
            long suffix = Arrays.stream(nums).asLongStream().sum();

            for (int i = 0; i < nums.length; ++i) {
              prefix += nums[i];
              suffix -= nums[i];
              final int prefixAvg = (int) (prefix / (i + 1));
              final int suffixAvg = (i == n - 1) ? 0 : (int) (suffix / (n - 1 - i));
              final int diff = Math.abs(prefixAvg - suffixAvg);
              if (diff < minDiff) {
                ans = i;
                minDiff = diff;
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2256, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2256,\"name\":\"minimumAverageDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,3,9,5,3]],\"expected\":3},{\"inputs\":[[0]],\"expected\":0}]}";
}
