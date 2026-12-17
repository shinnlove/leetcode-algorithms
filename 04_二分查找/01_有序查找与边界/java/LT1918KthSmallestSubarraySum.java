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
 * LeetCode 1918 · 第 K 小的子数组和 / Kth Smallest Subarray Sum · Medium
 * 配套笔记  ../LT_1918_二分查找_第_K_小的子数组和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3],4] → 3
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1687
 * https://leetcode.cn/problems/kth-smallest-subarray-sum/
 * 二分查找 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1918.Kth%20Smallest%20Subarray%20Sum/README.md
 */
public class LT1918KthSmallestSubarraySum {
    public int kthSmallestSubarraySum(int[] nums, int k) {
        return new Method1.Solution().kthSmallestSubarraySum(nums, k);
    }

    /**
     * 解法 1 · 二分查找 + 双指针
     * 子数组有 $O(n^2)$ 个，全部求出再选第 $k$ 小在 $n≤ 2× 10^4$ 时空间与时间都紧张。元素均为正，子数组和具有单调性。 和不超过 $s$ 的子数组个数随 $s$ 不减。二分 $s$，用双指针在线性时间内统计个数，与 $k$ 比较以收缩区间。 左端取数组最小值、右端取总和，二分结束后左界即为第 $k$ 小和。
     * 时间复杂度 O(n log S)，空间复杂度 O(1)。其中 n 为数组 nums 的长度，而 S 为数组 nums 中所有元素之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1918.Kth%20Smallest%20Subarray%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kthSmallestSubarraySum(int[] nums, int k) {
                int l = 1 << 30, r = 0;
                for (int x : nums) {
                    // 1. l 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                    l = Math.min(l, x);
                    r += x;
                }
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (f(nums, mid) >= k) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }

            private int f(int[] nums, int s) {
                int t = 0, j = 0;
                int cnt = 0;
                for (int i = 0; i < nums.length; ++i) {
                    t += nums[i];
                    while (t > s) {
                        t -= nums[j++];
                    }
                    // 4. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 3 → 4 → 1。
                    cnt += i - j + 1;
                }
                return cnt;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1918, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1918,\"name\":\"kthSmallestSubarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3],4],\"expected\":3},{\"inputs\":[[3,3,5,5],7],\"expected\":10}]}";
}
