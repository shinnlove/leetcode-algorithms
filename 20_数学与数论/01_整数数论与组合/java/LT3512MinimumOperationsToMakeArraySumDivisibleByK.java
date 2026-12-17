package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;
import java.util.Arrays;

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
 * LeetCode 3512 · 使数组和能被 K 整除的最少操作次数 / Minimum Operations to Make Array Sum Divisible by K · Easy
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1006
 * https://leetcode.cn/problems/minimum-operations-to-make-array-sum-divisible-by-k/
 * 求和取模
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3512.Minimum%20Operations%20to%20Make%20Array%20Sum%20Divisible%20by%20K/README.md
 */
public class LT3512MinimumOperationsToMakeArraySumDivisibleByK {
    public int minOperations(int[] nums, int k) {
        return new Method1.Solution().minOperations(nums, k);
    }

    /**
     * 解法 1 · 求和取模
     * 每次操作使某个元素减 $1$，总和随之减 $1$。目标是总和能被 $k$ 整除，故最少次数等于 $S \bmod k$。 一次遍历求和再取模即可，不必模拟每次减一。 题目实际上是求数组元素之和对 $k$ 取模的结果。因此，我们只需要遍历数组，计算出所有元素之和，然后对 $k$ 取模，最后返回这个结果即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3512.Minimum%20Operations%20to%20Make%20Array%20Sum%20Divisible%20by%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums, int k) {
                return Arrays.stream(nums).sum() % k;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3512.java
     */
    public static class Method2 {
        public static class Solution {
        public int minOperations(int[] nums, int k) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(nums);
            long sum = 0;
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];
            }
            long remainder = sum % k;
            int ops = 0;
            for (int i = nums.length - 1; i >= 0; i--) {
                if (nums[i] >= remainder) {
                    ops += remainder;
                    return ops;
                }
                ops += nums[i];
                remainder -= nums[i];
            }
            return ops;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3512, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3512,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,7],5],\"expected\":4},{\"inputs\":[[4,1,3],4],\"expected\":0},{\"inputs\":[[3,2],6],\"expected\":5}]}";
}
