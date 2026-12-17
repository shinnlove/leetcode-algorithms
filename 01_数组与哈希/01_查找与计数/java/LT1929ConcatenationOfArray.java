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
 * LeetCode 1929 · 数组串联 / Concatenation of Array · Easy
 * 配套笔记  ../LT_1929_数组与哈希_数组串联.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → [1,2,1,1,2,1]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #350
 * https://leetcode.cn/problems/concatenation-of-array/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1929.Concatenation%20of%20Array/README.md
 */
public class LT1929ConcatenationOfArray {
    public int[] getConcatenation(int[] nums) {
        return new Method1.Solution().getConcatenation(nums);
    }

    /**
     * 解法 1 · 模拟
     * 答案定义为原数组首尾相接。直接拼接两份 $nums$ 即满足下标映射，无需逐格赋值循环。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1929.Concatenation%20of%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] getConcatenation(int[] nums) {
                int n = nums.length;
                int[] ans = new int[n << 1];
                for (int i = 0; i < n << 1; ++i) {
                    ans[i] = nums[i % n];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1929, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1929,\"name\":\"getConcatenation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1]],\"expected\":[1,2,1,1,2,1]},{\"inputs\":[[1,3,2,1]],\"expected\":[1,3,2,1,1,3,2,1]}]}";
}
