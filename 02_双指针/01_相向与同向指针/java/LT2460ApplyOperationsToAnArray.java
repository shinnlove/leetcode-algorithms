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
 * LeetCode 2460 · 对数组执行操作 / Apply Operations to an Array · Easy
 * 配套笔记  ../LT_2460_双指针_对数组执行操作.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1,1,0]] → [1,4,2,0,0,0]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #985
 * https://leetcode.cn/problems/apply-operations-to-an-array/
 * 模拟、模拟 (空间压缩)、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2460.Apply%20Operations%20to%20an%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/apply-operations-to-an-array.md
 */
public class LT2460ApplyOperationsToAnArray {
    public int[] applyOperations(int[] nums) {
        return new Method1.Solution().applyOperations(nums);
    }

    public int[] applyOperationsV2(int[] nums) {
        return new Method2.Solution().applyOperations(nums);
    }

    public int[] applyOperationsV3(int[] nums) {
        return new Method3.Solution().applyOperations(nums);
    }

    /**
     * 解法 1 · 模拟
     * $n ≤ 2000$，按题意从左到右合并相等相邻项（左倍增、右置零），再把非零稳定排序到左侧。两遍线性扫描即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2460.Apply%20Operations%20to%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] applyOperations(int[] nums) {
                int n = nums.length;
                for (int i = 0; i < n - 1; ++i) {
                    if (nums[i] == nums[i + 1]) {
                        nums[i] <<= 1;
                        nums[i + 1] = 0;
                    }
                }
                int[] ans = new int[n];
                int i = 0;
                for (int x : nums) {
                    // 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x > 0) {
                        ans[i++] = x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 模拟 (空间压缩)
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/apply-operations-to-an-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] applyOperations(int[] nums) {
                int n = nums.length;
                for (int i = 0; i < n - 1; i++) {
                    if (nums[i] == nums[i + 1]) {
                        nums[i] *= 2;
                        nums[i + 1] = 0;
                    }
                }

                int l = 0;
                for (int r = 0; r < n; r++) {
                    if (nums[r] != 0) {
                        nums[l++] = nums[r];
                    }
                }

                // 边界自测  令 l 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (l < n) {
                    nums[l++] = 0;
                }

                return nums;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/apply-operations-to-an-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] applyOperations(int[] nums) {
                int n = nums.length;
                for (int i = 0; i < n - 1; i++) {
                    if (nums[i] == nums[i + 1]) {
                        nums[i] *= 2;
                        nums[i + 1] = 0;
                    }
                }

                int l = 0;
                for (int r = 0; r < n; r++) {
                    if (nums[r] != 0) {
                        int temp = nums[l];
                        nums[l] = nums[r];
                        nums[r] = temp;
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3。
                        l++;
                    }
                }

                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2460, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2460,\"name\":\"applyOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,1,1,0]],\"expected\":[1,4,2,0,0,0]},{\"inputs\":[[0,1]],\"expected\":[1,0]}]}";
}
