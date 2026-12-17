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
 * LeetCode 1099 · 小于 K 的两数之和 / Two Sum Less Than K · Easy
 * 配套笔记  ../LT_1099_二分查找_小于_K_的两数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[34,23,1,24,75,33,54,8],60] → 58
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1507
 * https://leetcode.cn/problems/two-sum-less-than-k/
 * 排序 + 二分查找、排序 + 双指针、计数 Sort
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1099.Two%20Sum%20Less%20Than%20K/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-less-than-k.md
 */
public class LT1099TwoSumLessThanK {
    public int twoSumLessThanK(int[] nums, int k) {
        return new Method1.Solution().twoSumLessThanK(nums, k);
    }

    public int twoSumLessThanKV2(int[] nums, int k) {
        return new Method2.Solution().twoSumLessThanK(nums, k);
    }

    public int twoSumLessThanKV3(int[] nums, int k) {
        return new Method3.Solution().twoSumLessThanK(nums, k);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 小于 $k$ 的最大两数之和，枚举一对是平方级。排序后对每个 $x$ 找小于 $k-x$ 的最大右端，可用二分。 对下标 $i$，在 $(i,n)$ 上 `bisect_left` 定位 $k-x$，前一个位置若仍大于 $i$ 则更新答案。 无合法对时保持 $-1$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1099.Two%20Sum%20Less%20Than%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int twoSumLessThanK(int[] nums, int k) {
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int ans = -1;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    int j = search(nums, k - nums[i], i + 1, n) - 1;
                    if (i < j) {
                        // 2. ans 是滚动维护的历史最大值。新候选 nums[i] + nums[j] 不能改进时保留原值。
                        ans = Math.max(ans, nums[i] + nums[j]);
                    }
                }
                return ans;
            }

            private int search(int[] nums, int x, int l, int r) {
                while (l < r) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        // 4. 样例 1 中，观察本行执行后 l 的变化（节选）  5 → 7 → 6 → 6。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 双指针
     * 每个 $x$ 一次二分共 $O(n log n)$。两端相向是同一单调性：和偏小则左端右移以增大，和达到 $k$ 则右端左移。 双指针一次扫完所有互异下标对的帕累托前沿，常数更小。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1099.Two%20Sum%20Less%20Than%20K/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int twoSumLessThanK(int[] nums, int k) {
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int ans = -1;
                for (int i = 0, j = nums.length - 1; i < j;) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  76 → 55 → 62 → 42。
                    int s = nums[i] + nums[j];
                    if (s < k) {
                        // 3. ans 是滚动维护的历史最大值。新候选 s 不能改进时保留原值。
                        ans = Math.max(ans, s);
                        ++i;
                    } else {
                        --j;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 计数 Sort
     * 时间: O(n + m) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-less-than-k.md
     */
    public static class Method3 {
        public static class Solution {
            public int twoSumLessThanK(int[] nums, int k) {
                int[] count = new int[1001];
                for (int num : nums) {
                    count[num]++;
                }

                int res = -1;
                int lo = 1, hi = 1000;
                while (lo <= hi) {
                    if (lo + hi >= k || count[hi] == 0) {
                        // 1. 样例 1 中，观察本行执行后 hi 的变化（节选）  999 → 998 → 997 → 996。
                        hi--;
                    } else {
                        if (count[lo] > (lo < hi ? 0 : 1)) {
                            // 2. res 是滚动维护的历史最大值。新候选 lo + hi 不能改进时保留原值。
                            res = Math.max(res, lo + hi);
                        }
                        lo++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1099, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1099,\"name\":\"twoSumLessThanK\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[34,23,1,24,75,33,54,8],60],\"expected\":58},{\"inputs\":[[10,20,30],15],\"expected\":-1}]}";
}
