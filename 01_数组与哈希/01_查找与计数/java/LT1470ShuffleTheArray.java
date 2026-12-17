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
 * LeetCode 1470 · 重新排列数组 / Shuffle the Array · Easy
 * 配套笔记  ../LT_1470_数组与哈希_重新排列数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,1,3,4,7],3] → [2,3,5,4,1,7]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #475
 * https://leetcode.cn/problems/shuffle-the-array/
 * 模拟、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1470.Shuffle%20the%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shuffle-the-array.md
 */
public class LT1470ShuffleTheArray {
    public int[] shuffle(int[] nums, int n) {
        return new Method1.Solution().shuffle(nums, n);
    }

    public int[] shuffleV2(int[] nums, int n) {
        return new Method2.Solution().shuffle(nums, n);
    }

    /**
     * 解法 1 · 模拟
     * 要把 $[x_1,\ldots,x_n,y_1,\ldots,y_n]$ 交错。`zip` 前半与后半后展平即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1470.Shuffle%20the%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] shuffle(int[] nums, int n) {
                int[] ans = new int[n << 1];
                for (int i = 0, j = 0; i < n; ++i) {
                    ans[j++] = nums[i];
                    ans[j++] = nums[i + n];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * Similar to the multiplication approach, we can use bit manipulation to pack two values into one integer. Since values fit in 10 bits (max 1000 < 1024 = 2^10), we can store one value in the lower 10 bits and another in the upper bits. First, we pack each `x` and its corresponding `y` into the first half of the array. Then we unpack them from back to front into their final interleaved positions, ensuring we do not overwrite v…
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shuffle-the-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] shuffle(int[] nums, int n) {
                for (int i = 0; i < n; i++) {
                    nums[i] = (nums[i] << 10) | nums[i + n]; // Store x, y in nums[i]
                }

                int j = 2 * n - 1;
                for (int i = n - 1; i >= 0; i--) {
                    int y = nums[i] & ((1 << 10) - 1);
                    int x = nums[i] >> 10;
                    nums[j] = y;
                    nums[j - 1] = x;
                    j -= 2;
                }

                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1470, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1470,\"name\":\"shuffle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,1,3,4,7],3],\"expected\":[2,3,5,4,1,7]},{\"inputs\":[[1,2,3,4,4,3,2,1],4],\"expected\":[1,4,2,3,3,2,4,1]},{\"inputs\":[[1,1,2,2],2],\"expected\":[1,2,1,2]}]}";
}
