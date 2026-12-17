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
 * LeetCode 2535 · 数组元素和与数字和的绝对差 / Difference Between Element Sum and Digit Sum of an Array · Easy
 * 配套笔记  ../LT_2535_数学与数论_数组元素和与数字和的绝对差.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,15,6,3]] → 9
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1638
 * https://leetcode.cn/problems/difference-between-element-sum-and-digit-sum-of-an-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2535.Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array/README.md
 */
public class LT2535DifferenceBetweenElementSumAndDigitSumOfAnArray {
    public int differenceOfSum(int[] nums) {
        return new Method1.Solution().differenceOfSum(nums);
    }

    /**
     * 解法 1 · 模拟
     * 元素和减去各位数字之和的绝对值。每个数拆位即可，无需额外结构。 遍历时累加原值到 $x$，同时除十取余累加到 $y$。元素和从不小于数字和，直接返回 $x-y$。
     * 时间复杂度 O(n log_{10} M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2535.Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int differenceOfSum(int[] nums) {
                int x = 0, y = 0;
                for (int v : nums) {
                    x += v;
                    for (; v > 0; v /= 10) {
                        y += v % 10;
                    }
                }
                return x - y;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2535.%20Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int differenceOfSum(int[] nums) {
            final int elementSum = Arrays.stream(nums).sum();
            final int allDigitSum = getAllDigitSum(nums);
            return Math.abs(elementSum - allDigitSum);
          }

          private int getAllDigitSum(int[] nums) {
            int allDigitSum = 0;
            for (final int num : nums)
              allDigitSum += getDigitSum(num);
            return allDigitSum;
          }

          private int getDigitSum(int num) {
            int digitSum = 0;
            // 1. 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
            while (num > 0) {
              digitSum += num % 10;
              // 2. 样例 1 中，观察本行执行后 num 的变化（节选）  0 → 1 → 0 → 0。
              num /= 10;
            }
            return digitSum;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2535, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2535,\"name\":\"differenceOfSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,15,6,3]],\"expected\":9},{\"inputs\":[[1,2,3,4]],\"expected\":0}]}";
}
