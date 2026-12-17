package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 3069 · 将元素分配到两个数组中 I / Distribute Elements Into Two Arrays I · Easy
 * 配套笔记  ../LT_3069_双指针_将元素分配到两个数组中_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → [2,3,1]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1008
 * https://leetcode.cn/problems/distribute-elements-into-two-arrays-i/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3069.Distribute%20Elements%20Into%20Two%20Arrays%20I/README.md
 */
public class LT3069DistributeElementsIntoTwoArraysI {
    public int[] resultArray(int[] nums) {
        return new Method1.Solution().resultArray(nums);
    }

    /**
     * 解法 1 · 模拟
     * 前两个元素分到两数组，之后总是追加到当前末项较大的那一边。 $n ≤ 50$，按规则模拟。 只需比较两数组的最后一个元素，不必回顾历史。 扫完后拼接 $arr_1+arr_2$。 我们创建两个数组 $arr1$ 和 $arr2$，分别存放数组 $nums$ 中的元素，初始时 $arr1$ 中只有 $nums[0]$， $arr2$ 中只有 $nums[1]$。 然后遍历 $nums$ 下标从 $2$ 开始的元素，如果 $arr1$ 的最后一个元素大于 $arr2$ 的最后一个元素，就将当前元素追加到 $arr1$，否则追加到 $arr2$。 最后将 $arr2$ 中的元素追加到 $arr1$ 中，返回 $arr1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3069.Distribute%20Elements%20Into%20Two%20Arrays%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] resultArray(int[] nums) {
                int n = nums.length;
                int[] arr1 = new int[n];
                int[] arr2 = new int[n];
                arr1[0] = nums[0];
                arr2[0] = nums[1];
                int i = 0, j = 0;
                for (int k = 2; k < n; ++k) {
                    if (arr1[i] > arr2[j]) {
                        arr1[++i] = nums[k];
                    } else {
                        arr2[++j] = nums[k];
                    }
                }
                for (int k = 0; k <= j; ++k) {
                    arr1[++i] = arr2[k];
                }
                return arr1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3069, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3069,\"name\":\"resultArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3]],\"expected\":[2,3,1]},{\"inputs\":[[5,4,3,8]],\"expected\":[5,3,4,8]}]}";
}
