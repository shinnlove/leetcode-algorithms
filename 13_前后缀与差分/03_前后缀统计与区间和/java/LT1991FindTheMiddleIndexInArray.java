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
 * LeetCode 1991 · 找到数组的中间位置 / Find the Middle Index in Array · Easy
 * 配套笔记  ../LT_1991_前后缀与差分_找到数组的中间位置.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,-1,8,4]] → 3
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1500
 * https://leetcode.cn/problems/find-the-middle-index-in-array/
 * 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1991.Find%20the%20Middle%20Index%20in%20Array/README.md
 */
public class LT1991FindTheMiddleIndexInArray {
    public int findMiddleIndex(int[] nums) {
        return new Method1.Solution().findMiddleIndex(nums);
    }

    /**
     * 解法 1 · 前缀和
     * 中间下标使左右和相等。预计算总和后从左扫描：先从右侧减去当前值再比较，相等则返回，否则累加到左侧。 避免每次重新求和，空间常数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1991.Find%20the%20Middle%20Index%20in%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMiddleIndex(int[] nums) {
                int l = 0, r = Arrays.stream(nums).sum();
                for (int i = 0; i < nums.length; ++i) {
                    // 样例 1 中，观察本行执行后 r 的变化（节选）  14 → 11 → 12 → 4。
                    r -= nums[i];
                    if (l == r) {
                        return i;
                    }
                    l += nums[i];
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1991, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1991,\"name\":\"findMiddleIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,-1,8,4]],\"expected\":3},{\"inputs\":[[1,-1,4]],\"expected\":2},{\"inputs\":[[2,5]],\"expected\":-1},{\"inputs\":[[1]],\"expected\":0}]}";
}
