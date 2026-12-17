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
 * LeetCode 1060 · 有序数组中的缺失元素 / Missing Element in Sorted Array · Medium
 * 配套笔记  ../LT_1060_二分查找_有序数组中的缺失元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,7,9,10],1] → 5
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #690
 * https://leetcode.cn/problems/missing-element-in-sorted-array/
 * 二分查找、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1060.Missing%20Element%20in%20Sorted%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/missing-element-in-sorted-array.md
 */
public class LT1060MissingElementInSortedArray {
    public int missingElement(int[] nums, int k) {
        return new Method1.Solution().missingElement(nums, k);
    }

    public int missingElementV2(int[] nums, int k) {
        return new Method2.Solution().missingElement(nums, k);
    }

    /**
     * 解法 1 · 二分查找
     * 有序且互异，下标 $i$ 之前缺失的个数是 $nums[i]-nums[0]-i$。线性扫到第 $k$ 个缺失即可，但进阶要求对数时间。 $missing(i)$ 随 $i$ 递增。若 $k$ 大于末尾缺失数，答案在数组右侧；否则二分最小的满足 $missing(i)≥ k$ 的 $i$，再从 $nums[i-1]$ 补上剩余缺口。 二分边界为 $[0,n-1]$。 我们设计一个函数 $missing(i)$，表示 $nums[i]$ 与 $nums[0]$ 之间缺失的元素个数。那么 $missing(i)$ 就等于 $nums[i] - nums[0] - i$。我们可以通过二分查找找到最小的 $i$，使得 $missing(i) ≥ k$，那么 $nums[i - 1] + k - missing(i - 1)$ 就是第 $k$ 个缺失的元素。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1060.Missing%20Element%20in%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int missingElement(int[] nums, int k) {
                // 有序且互异，下标 i 之前缺失的个数是 nums[i]-nums[0]-i。线性扫到第 k 个缺失即可，但进阶要求对数时间。 missing(i) 随 i 递增。若 k 大于末尾缺失数，答案在数组右侧；否则二分最小的满足 missing(i)\ge k 的 i，再从 nums[i-1] 补上剩余缺口。 二分边界为 [0,n-1]。
                int n = nums.length;
                if (k > missing(nums, n - 1)) {
                    return nums[n - 1] + k - missing(nums, n - 1);
                }
                int l = 0, r = n - 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (missing(nums, mid) >= k) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return nums[l - 1] + k - missing(nums, l - 1);
            }

            private int missing(int[] nums, int i) {
                return nums[i] - nums[0] - i;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * Since the array is sorted and strictly increasing, any missing numbers must fall in the gaps between consecutive elements. For each pair of adjacent elements, we can calculate how many numbers are missing by looking at the difference minus one. As we scan through the array, we count missing numbers until we accumulate at least `k` of them. Once we find the gap that contains the `k`-th missing number, we can compute its exac…
     * 时间: O(n) 空间: O(1) constant space
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/missing-element-in-sorted-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int missingElement(int[] nums, int k) {
                int n = nums.length;

                for (int i = 1; i < n; ++i) {
                    int missedInGap = nums[i] - nums[i - 1] - 1;
                    // 边界自测  令 missedInGap 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (missedInGap >= k) {
                        return nums[i - 1] + k;
                    }
                    k -= missedInGap;
                }

                return nums[n - 1] + k;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1060, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1060,\"name\":\"missingElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,7,9,10],1],\"expected\":5},{\"inputs\":[[4,7,9,10],3],\"expected\":8},{\"inputs\":[[1,2,4],3],\"expected\":6}]}";
}
