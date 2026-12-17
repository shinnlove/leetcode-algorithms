package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 153 · 寻找旋转排序数组中的最小值 / Find Minimum in Rotated Sorted Array · Medium
 * 配套笔记  ../LT_0153_二分查找_寻找旋转排序数组中的最小值.md
 * 无重复旋转数组找最小值。
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2]] → 1
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #65
 * https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array/
 * 二分查找、枚举所有候选、用尾值作阈值寻找第一个可行下标
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0153.Find%20Minimum%20in%20Rotated%20Sorted%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-minimum-in-rotated-sorted-array.md
 */
public class LT0153FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        return new Method1.Solution().findMin(nums);
    }

    public int findMinV2(int[] nums) {
        return new Method2.Solution().findMin(nums);
    }

    public int findMinV3(int[] nums) {
        return new Method3.Solution().findMin(nums);
    }

    /**
     * 解法 1 · 二分查找
     * 旋转后的有序数组没有重复，线性扫最小值是 $O(n)$， $n≤ 5000$ 可以，但有序性允许对数。最小值把数组分成两段递增。与末元素比较：中点更大说明最小值在右半，否则在左半（含中点）。收缩到一点即答案。 我们可以使用二分查找来解决这个问题。 首先，我们定义两个指针 $l$ 和 $r$，分别指向数组的起始位置和结束位置。然后，我们进入一个循环，直到 $l$ 小于 $r$。 在每次循环中，我们计算中间位置 $mid$，并比较 $nums[mid]$ 和 $nums[n-1]$ 的值。如果 $nums[mid]$ 大于 $nums[n-1]$，说明最小值在 $mid$ 的右侧，因此我们将 $l$ 更新为 $mid + 1$。否则，最小值在 $mid$ 的左侧或 $mid$ 本身，因此我们将 $r$ 更新为 $mid$。当循环结束时，指针 $l$ 将指向最小值的位置，我们返回 $nums[l]$ 即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0153.Find%20Minimum%20in%20Rotated%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMin(int[] nums) {
                // 旋转后的有序数组没有重复，线性扫最小值是 O(n)， n\le 5000 可以，但有序性允许对数。最小值把数组分成两段递增。与末元素比较：中点更大说明最小值在右半，否则在左半（含中点）。收缩到一点即答案。
                int l = 0, r = nums.length - 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums[mid] > nums[nums.length - 1]) {
                        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    } else {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    }
                }
                return nums[l];
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A rotated sorted array still contains all its original values, just shifted. So the simplest way to find the minimum is to look at every element and pick the smallest one. This requires no special logic and works in all cases, but it is not the most efficient.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-minimum-in-rotated-sorted-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMin(int[] nums) {
                return Arrays.stream(nums).min().getAsInt();
            }
        }
    }

    /**
     * 解法 3 · 用尾值作阈值寻找第一个可行下标
     * In a rotated sorted array, the minimum element is the first element of the rotated portion. Using binary search, we compare the middle value with the rightmost value: - If `nums[mid] < nums[right]`, then the minimum lies in the left half (including `mid`). - Otherwise, the minimum lies in the right half (excluding `mid`). This behaves exactly like finding a lower bound, gradually shrinking the search space until only the mi…
     * 时间: O(log n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-minimum-in-rotated-sorted-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int findMin(int[] nums) {
                int l = 0;
                // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int r = nums.length - 1;

                while (l < r) {
                    int m = l + (r - l) / 2;
                    if (nums[m] < nums[r]) {
                        r = m;
                    } else {
                        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = m + 1;
                    }
                }
                return nums[l];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(153, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":153,\"name\":\"findMin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,5,1,2]],\"expected\":1},{\"inputs\":[[4,5,6,7,0,1,2]],\"expected\":0},{\"inputs\":[[11,13,15,17]],\"expected\":11},{\"inputs\":[[1]],\"expected\":1}]}";
}
