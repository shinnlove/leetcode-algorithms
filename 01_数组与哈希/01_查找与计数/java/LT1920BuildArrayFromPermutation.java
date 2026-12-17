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
 * LeetCode 1920 · 基于排列构建数组 / Build Array from Permutation · Easy
 * 配套笔记  ../LT_1920_数组与哈希_基于排列构建数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,2,1,5,3,4]] → [0,1,2,4,5,3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #529
 * https://leetcode.cn/problems/build-array-from-permutation/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1920.Build%20Array%20from%20Permutation/README.md
 */
public class LT1920BuildArrayFromPermutation {
    public int[] buildArray(int[] nums) {
        return new Method1.Solution().buildArray(nums);
    }

    /**
     * 解法 1 · 模拟
     * $ans[i]=nums[nums[i]]$ 已由题面给出，且允许使用额外数组。直接按定义构造即可，不必原地编码。 一次遍历写下每个映射，时间为 $O(n)$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1920.Build%20Array%20from%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] buildArray(int[] nums) {
                int[] ans = new int[nums.length];
                for (int i = 0; i < nums.length; ++i) {
                    ans[i] = nums[nums[i]];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1920, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1920,\"name\":\"buildArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,2,1,5,3,4]],\"expected\":[0,1,2,4,5,3]},{\"inputs\":[[5,0,1,2,3,4]],\"expected\":[4,5,0,1,2,3]}]}";
}
