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
 * LeetCode 2270 · 分割数组的方案数 / Number of Ways to Split Array · Medium
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #768
 * https://leetcode.cn/problems/number-of-ways-to-split-array/
 * 前缀和、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2270.Number%20of%20Ways%20to%20Split%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
 */
public class LT2270NumberOfWaysToSplitArray {
    public int waysToSplitArray(int[] nums) {
        return new Method1.Solution().waysToSplitArray(nums);
    }

    public int waysToSplitArrayV2(int[] nums) {
        return new Method2.Solution().waysToSplitArray(nums);
    }

    /**
     * 解法 1 · 前缀和
     * 合法分割要求左段和不少于右段和，且右段非空。 $n ≤ 10^5$，不能对每个切点重新求和。左右两段之和等于总和 $s$，条件即前缀和 $t ≥ s-t$。 先算 $s$，再扫前 $n-1$ 个元素累加 $t$ 并计数。一遍线性完成。 我们首先计算数组 $nums$ 的总和 $s$，然后遍历数组 $nums$ 的前 $n-1$ 个元素，用变量 $t$ 记录前缀和，如果 $t ≥ s - t$，则将答案加一。 遍历结束后，返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2270.Number%20of%20Ways%20to%20Split%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int waysToSplitArray(int[] nums) {
                // 合法分割要求左段和不少于右段和，且右段非空。 n \le 10^5，不能对每个切点重新求和。左右两段之和等于总和 s，条件即前缀和 t \ge s-t。 先算 s，再扫前 n-1 个元素累加 t 并计数。一遍线性完成。
                long s = 0;
                for (int x : nums) {
                    s += x;
                }
                long t = 0;
                int ans = 0;
                for (int i = 0; i + 1 < nums.length; ++i) {
                    t += nums[i];
                    ans += t >= s - t ? 1 : 0;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A valid split at index `i` means the sum of elements from `0` to `i` is at least as large as the sum from `i+1` to the end. The straightforward approach is to compute both sums for every possible split point by iterating through the relevant portions of the array each time.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int waysToSplitArray(int[] nums) {
                int n = nums.length;
                int res = 0;

                for (int i = 0; i < n - 1; i++) {
                    long leftSum = 0;
                    for (int j = 0; j <= i; j++) {
                        leftSum += nums[j];
                    }

                    long rightSum = 0;
                    for (int j = i + 1; j < n; j++) {
                        rightSum += nums[j];
                    }

                    if (leftSum >= rightSum) {
                        res++;
                    }
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · 前后缀
     * 完整实现位于本题的 Java 文件。返回处 `return ways` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2270.java
     */
    public static class Method3 {
        public static class Solution {
        public int waysToSplitArray(int[] nums) {
            long[] presum = new long[nums.length];
            for (int i = 0; i < nums.length; i++) {
                if (i == 0) {
                    presum[i] = nums[i];
                } else {
                    presum[i] = presum[i - 1] + nums[i];
                }
            }
            int ways = 0;
            long firstHalf = presum[0];
            long secondHalf = presum[nums.length - 1] - presum[0];
            for (int i = 0; i < nums.length - 1; ) {
                if (firstHalf >= secondHalf) {
                    ways++;
                }
                i++;
                if (i < nums.length - 1) {
                    firstHalf = presum[i];
                    secondHalf = presum[nums.length - 1] - presum[i];
                }
            }
            return ways;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2270, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2270,\"name\":\"waysToSplitArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,4,-8,7]],\"expected\":2},{\"inputs\":[[2,3,1,0]],\"expected\":2}]}";
}
