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
 * LeetCode 384 · 打乱数组 / Shuffle an Array · Medium
 * 配套笔记  ../LT_0384_数学与数论_打乱数组.md
 * 手算样例 1（参数列表 → 参考结果）  [["Solution","shuffle","reset","shuffle"],[[[1,2,3]],[],[],[]]] → [null,[3,1,2],[1,2,3],[1,3,2]]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #726
 * https://leetcode.cn/problems/shuffle-an-array/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0384.Shuffle%20an%20Array/README.md
 */
public class LT0384ShuffleAnArray {
    /**
     * 解法 1 · 等概率交换洗牌
     * 实现重置与均匀乱序。重置须保留原数组副本。Fisher–Yates 从左到右把 $i$ 与 $[i,n)$ 中随机位置交换，每个排列等概。 `reset` 从副本拷回；`shuffle` 就地洗牌后返回。
     * 保存初始数组 O(n)。Fisher–Yates 洗牌 O(n)，生成独立数组时额外 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0384.Shuffle%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private int[] original;
            private Random rand;

            public Solution(int[] nums) {
                this.nums = nums;
                this.original = Arrays.copyOf(nums, nums.length);
                this.rand = new Random();
            }

            public int[] reset() {
                nums = Arrays.copyOf(original, original.length);
                return nums;
            }

            public int[] shuffle() {
                for (int i = 0; i < nums.length; ++i) {
                    swap(i, i + rand.nextInt(nums.length - i));
                }
                return nums;
            }

            private void swap(int i, int j) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }

        /**
         * Your Solution object will be instantiated and called as such:
         * Solution obj = new Solution(nums);
         * int[] param_1 = obj.reset();
         * int[] param_2 = obj.shuffle();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(384, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":384,\"name\":\"Solution\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Solution\",\"shuffle\",\"reset\",\"shuffle\"],[[[1,2,3]],[],[],[]]],\"expected\":[null,[3,1,2],[1,2,3],[1,3,2]]}]}";
}
