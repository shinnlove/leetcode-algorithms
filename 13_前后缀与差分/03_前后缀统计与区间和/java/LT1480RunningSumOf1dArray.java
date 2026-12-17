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
 * LeetCode 1480 · 一维数组的动态和 / Running Sum of 1d Array · Easy
 * 配套笔记  ../LT_1480_前后缀与差分_一维数组的动态和.md
 * 直接累计得到每个前缀。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [1,3,6,10]
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #330
 * https://leetcode.cn/problems/running-sum-of-1d-array/
 * 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1480.Running%20Sum%20of%201d%20Array/README.md
 */
public class LT1480RunningSumOf1dArray {
    public int[] runningSum(int[] nums) {
        return new Method1.Solution().runningSum(nums);
    }

    /**
     * 解法 1 · 前缀和
     * 输出每个前缀的和。 $n≤ 1000$，一次 `accumulate` 即可。 我们直接遍历数组，对于当前元素 $nums[i]$，我们将其与前缀和 $nums[i-1]$ 相加，即可得到当前元素的前缀和 $nums[i]$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1480.Running%20Sum%20of%201d%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] runningSum(int[] nums) {
                for (int i = 1; i < nums.length; ++i) {
                    nums[i] += nums[i - 1];
                }
                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1480, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1480,\"name\":\"runningSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":[1,3,6,10]},{\"inputs\":[[1,1,1,1,1]],\"expected\":[1,2,3,4,5]},{\"inputs\":[[3,1,2,10,1]],\"expected\":[3,4,6,16,17]},{\"inputs\":[[5,-5,-5]],\"expected\":[5,0,-5]},{\"inputs\":[[-5,-1,3]],\"expected\":[-5,-6,-3]},{\"inputs\":[[5,-3,2]],\"expected\":[5,2,4]},{\"inputs\":[[0,0,-1,-5]],\"expected\":[0,0,-1,-6]},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":[3,0,3,7,6]},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":[5,0,1,5,2,3]},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":[4,3,0,-3,-3]},{\"inputs\":[[-1]],\"expected\":[-1]},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":[5,0,5,6,9,13]},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":[-4,-4,1,-4,1,-2,-6,-2,-2]},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":[5,3,2,4,0,1,1,-2,3]},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":[2,-2,-1,-1,-5,-9,-6]},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":[3,-2,-4,-1,-5,-5,-3]},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":[3,6,11,13,15,10,8]},{\"inputs\":[[-3,5]],\"expected\":[-3,2]},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":[5,6,4,9,8,7]},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":[1,6,11,13,9,10,7]},{\"inputs\":[[1,4,5,5]],\"expected\":[1,5,10,15]},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":[4,8,11,15,15,17,18,14,13]},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":[1,4,8,12,11,13]},{\"inputs\":[[4,0,0,3]],\"expected\":[4,4,4,7]},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":[-1,-3,0,-3,-3,-7,-6,-7,-10]},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":[-2,2,5,3,4,8]},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":[1,1,-2,-6,-5,-10,-8]},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":[3,-1,4,-1,4]},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":[-1,-5,-9,-14,-11]},{\"inputs\":[[-3,1,1,0]],\"expected\":[-3,-2,-1,-1]},{\"inputs\":[[4,0]],\"expected\":[4,4]},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":[-1,3,7,7,5,9,9,13,16]},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":[-3,2,-3,-8,-12,-7]},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":[-4,-2,-1,-3,1]},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":[1,2,2,5,8,12,7]}]}";
}
