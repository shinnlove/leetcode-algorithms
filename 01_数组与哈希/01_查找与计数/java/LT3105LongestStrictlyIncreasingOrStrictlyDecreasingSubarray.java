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
 * LeetCode 3105 · 最长的严格递增或递减子数组 / Longest Strictly Increasing or Strictly Decreasing Subarray · Easy
 * 配套笔记  ../LT_3105_数组与哈希_最长的严格递增或递减子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,3,3,2]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1096
 * https://leetcode.cn/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/
 * 两次遍历、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3105.Longest%20Strictly%20Increasing%20or%20Strictly%20Decreasing%20Subarray/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-strictly-increasing-or-strictly-decreasing-subarray.md
 */
public class LT3105LongestStrictlyIncreasingOrStrictlyDecreasingSubarray {
    public int longestMonotonicSubarray(int[] nums) {
        return new Method1.Solution().longestMonotonicSubarray(nums);
    }

    public int longestMonotonicSubarrayV2(int[] nums) {
        return new Method2.Solution().longestMonotonicSubarray(nums);
    }

    /**
     * 解法 1 · 两次遍历
     * 所求为严格递增或严格递减的最长连续段。一次扫描中同时维护两种方向，需要在转折处仔细重置，实现容易混淆。 $n$ 的规模允许两次线性遍历。递增段与递减段彼此独立，分开统计后再取较大值即可。 因此先扫一遍累计严格上升长度，再扫一遍累计严格下降长度，各自在破坏单调处重置为 $1$。两次遍历的较大值即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3105.Longest%20Strictly%20Increasing%20or%20Strictly%20Decreasing%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestMonotonicSubarray(int[] nums) {
                int ans = 1;
                for (int i = 1, t = 1; i < nums.length; ++i) {
                    if (nums[i - 1] < nums[i]) {
                        // ans 是滚动维护的历史最大值。新候选 ++t 不能改进时保留原值。
                        ans = Math.max(ans, ++t);
                    } else {
                        t = 1;
                    }
                }
                for (int i = 1, t = 1; i < nums.length; ++i) {
                    if (nums[i - 1] > nums[i]) {
                        ans = Math.max(ans, ++t);
                    } else {
                        t = 1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The straightforward approach is to check every possible starting position and see how far we can extend a monotonic subarray from there. For each starting index, we determine if the subarray is increasing or decreasing based on the first two elements, then continue as long as the pattern holds.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-strictly-increasing-or-strictly-decreasing-subarray.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestMonotonicSubarray(int[] nums) {
                int n = nums.length;
                int res = 1;

                for (int i = 0; i < n - 1; i++) {
                    int curLen = 1;
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        if (nums[j] == nums[j - 1] || ((nums[i] < nums[i + 1]) != (nums[j - 1] < nums[j]))) {
                            break;
                        }
                        curLen++;
                    }
                    // 2. res 是滚动维护的历史最大值。新候选 curLen 不能改进时保留原值。
                    res = Math.max(res, curLen);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3105, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3105,\"name\":\"longestMonotonicSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,3,2]],\"expected\":2},{\"inputs\":[[3,3,3,3]],\"expected\":1},{\"inputs\":[[3,2,1]],\"expected\":3}]}";
}
