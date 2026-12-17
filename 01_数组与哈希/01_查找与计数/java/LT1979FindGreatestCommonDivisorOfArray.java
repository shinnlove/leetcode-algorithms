package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1979 · 找出数组的最大公约数 / Find Greatest Common Divisor of Array · Easy
 * 配套笔记  ../LT_1979_数组与哈希_找出数组的最大公约数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,6,9,10]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1209
 * https://leetcode.cn/problems/find-greatest-common-divisor-of-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1979.Find%20Greatest%20Common%20Divisor%20of%20Array/README.md
 */
public class LT1979FindGreatestCommonDivisorOfArray {
    public int findGCD(int[] nums) {
        return new Method1.Solution().findGCD(nums);
    }

    /**
     * 解法 1 · 模拟
     * 数组的最大公约数等于最大元与最小元的公约数，其余元素不必参与。一遍求两端再调用 $\gcd$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1979.Find%20Greatest%20Common%20Divisor%20of%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findGCD(int[] nums) {
                int a = 1, b = 1000;
                for (int x : nums) {
                    // a 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    a = Math.max(a, x);
                    b = Math.min(b, x);
                }
                return gcd(a, b);
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1979, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1979,\"name\":\"findGCD\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,6,9,10]],\"expected\":2},{\"inputs\":[[7,5,6,8,3]],\"expected\":1},{\"inputs\":[[3,3]],\"expected\":3}]}";
}
