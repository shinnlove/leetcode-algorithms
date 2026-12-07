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
 * LeetCode 1413 · 逐步求和得到正数的最小值 / Minimum Value to Get Positive Step by Step Sum · Easy
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #968
 * https://leetcode.cn/problems/minimum-value-to-get-positive-step-by-step-sum/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
 */
public class LT1413MinimumValueToGetPositiveStepByStepSum {
    public int minStartValue(int[] nums) {
        return new Method1.Solution().minStartValue(nums);
    }

    /**
     * 解法 1 · 维护最小前缀和
     * 逐步和必须始终至少为 $1$。设起始值为 $x$，则所有前缀和加上 $x$ 都不小于 $1$，即 $x≥ 1-minprefix$。 $x$ 本身还至少为 $1$。 $n≤ 100$，一遍扫描即可同时得到前缀和与其最小值 $t$，答案为 $max(1,1-t)$。
     * 顺序维护当前前缀和及最小前缀。时间 O(n)，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minStartValue(int[] nums) {
                int s = 0;
                int t = Integer.MAX_VALUE;
                for (int num : nums) {
                    s += num;
                    t = Math.min(t, s);
                }
                return Math.max(1, 1 - t);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1413, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1413,\"name\":\"minStartValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-3,2,-3,4,2]],\"expected\":5},{\"inputs\":[[1,2]],\"expected\":1},{\"inputs\":[[1,-2,-3]],\"expected\":5}]}";
}
