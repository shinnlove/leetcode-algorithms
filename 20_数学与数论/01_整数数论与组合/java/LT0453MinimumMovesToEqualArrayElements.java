package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;
import java.util.Arrays;
import java.util.Collections;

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
 * LeetCode 453 · 最小操作次数使数组元素相等 / Minimum Moves to Equal Array Elements · Medium
 * 配套笔记  ../LT_0453_数学与数论_最小操作次数使数组元素相等.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1077
 * https://leetcode.cn/problems/minimum-moves-to-equal-array-elements/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0453.Minimum%20Moves%20to%20Equal%20Array%20Elements/README.md
 */
public class LT0453MinimumMovesToEqualArrayElements {
    public int minMoves(int[] nums) {
        return new Method1.Solution().minMoves(nums);
    }

    /**
     * 解法 1 · 数学
     * 每次把 $n-1$ 个数加一，等价于把剩下那个数减一，直到全部等于最小值。模拟加一会改动整个数组。 因此答案是每个数减到最小值的次数之和，即 $\sum nums - n·min(nums)$。 一次求最小与总和即可，不必真的执行操作。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0453.Minimum%20Moves%20to%20Equal%20Array%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMoves(int[] nums) {
                long s = 0;
                int mi = nums[0];
                for (int x : nums) {
                    // 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    mi = Math.min(mi, x);
                }
                return (int) (s - (long) mi * nums.length);
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/java/453_Minimum_Moves_to_Equal_Array_Elements.java
     */
    public static class Method2 {
        public static class Solution {
            public int minMoves(int[] nums) {
                if (nums.length == 0) return 0;
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int min_num = nums[0];
                int ans = 0;
                for (int num : nums) {
                    // 2. 本轮对 ans 的贡献是 num - min_num。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += num - min_num;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(453, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":453,\"name\":\"minMoves\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":3},{\"inputs\":[[1,1,1]],\"expected\":0}]}";
}
