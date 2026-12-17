package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 162 · 寻找峰值 / Find Peak Element · Medium
 * 配套笔记  ../LT_0162_二分查找_寻找峰值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1]] → 2
 * 自测  相邻元素互不相等。走上坡时往右必能遇到峰顶，末尾也能成为峰顶。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #21
 * https://leetcode.cn/problems/find-peak-element/
 * 二分查找、递归 二分查找、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0162.Find%20Peak%20Element/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-peak-element.md
 */
public class LT0162FindPeakElement {
    public int findPeakElement(int[] nums) {
        return new Method1.Solution().findPeakElement(nums);
    }

    public int findPeakElementV2(int[] nums) {
        return new Method2.Solution().findPeakElement(nums);
    }

    public int findPeakElementV3(int[] nums) {
        return new Method3.Solution().findPeakElement(nums);
    }

    /**
     * 解法 1 · 二分查找
     * 相邻元素不同，两端外侧视为负无穷，峰值一定存在。线性扫描 $n≤ 1000$ 可以，题目希望 $O(log n)$。比较中点与右侧：右侧更小则左半（含中点）存在峰值，否则右半存在。不断缩小，相遇即峰值下标。 我们定义二分查找的左边界 $left=0$，右边界 $right=n-1$，其中 $n$ 是数组的长度。在每一步二分查找中，我们找到当前区间的中间元素 $mid$，然后比较 $mid$ 与其右边元素 $mid+1$ 的值： - 如果 $mid$ 的值大于 $mid+1$ 的值，则左侧存在峰值元素，我们将右边界 $right$ 更新为 $mid$； - 否则，右侧存在峰值元素，我们将左边界 $left$ 更新为 $mid+1$。 - 最后，当左边界 $left$ 与右边界 $right$ 相等时，我们就找到了数组的峰值元素。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。每一步二分查找可以将搜索区间减少一半，因此时间复杂度为 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0162.Find%20Peak%20Element/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findPeakElement(int[] nums) {
                // 相邻元素不同，两端外侧视为负无穷，峰值一定存在。线性扫描 n\le 1000 可以，题目希望 O(\log n)。比较中点与右侧：右侧更小则左半（含中点）存在峰值，否则右半存在。不断缩小，相遇即峰值下标。
                int left = 0, right = nums.length - 1;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    // 在下降边上可以保留 mid 及左侧。在上升边上 mid 一定不是峰顶。
                    if (nums[mid] > nums[mid + 1]) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    /**
     * 解法 2 · 递归 二分查找
     * This is the same binary search logic implemented recursively. At each step, we compare the middle element with its right neighbor. If the middle is greater, a peak lies in the left half (including `mid`). Otherwise, a peak lies in the right half. The recursion continues until the search range narrows to a single element, which must be a peak.
     * 时间: O(log n) 空间: O(log n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-peak-element.md
     */
    public static class Method2 {
        public static class Solution {
            public int findPeakElement(int[] nums) {
                return binarySearch(nums, 0, nums.length - 1);
            }

            private int binarySearch(int[] nums, int l, int r) {
                if (l == r) {
                    return l;
                }
                int m = l + (r - l) / 2;
                if (nums[m] > nums[m + 1]) {
                    return binarySearch(nums, l, m);
                }
                return binarySearch(nums, m + 1, r);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * A peak element is greater than its neighbors. Since adjacent elements are guaranteed to be different and elements outside the array are treated as negative infinity, we can scan from left to right. The first time we find an element greater than its next neighbor, we have found a peak. If no such element exists before the last index, the last element itself must be a peak (since the array keeps increasing).
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-peak-element.md
     */
    public static class Method3 {
        public static class Solution {
            public int findPeakElement(int[] nums) {
                for (int i = 0; i < nums.length - 1; i++) {
                    if (nums[i] > nums[i + 1]) {
                        return i;
                    }
                }
                return nums.length - 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(162, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":162,\"name\":\"findPeakElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1]],\"expected\":2},{\"inputs\":[[1,2,1,3,5,6,4]],\"expected\":5}]}";
}
