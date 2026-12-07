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
 * LeetCode 1800 · 最大升序子数组和 / Maximum Ascending Subarray Sum · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1131
 * https://leetcode.cn/problems/maximum-ascending-subarray-sum/
 * 直接模拟、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1800.Maximum%20Ascending%20Subarray%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-ascending-subarray-sum.md
 */
public class LT1800MaximumAscendingSubarraySum {
    public int maxAscendingSum(int[] nums) {
        return new Method1.Solution().maxAscendingSum(nums);
    }

    public int maxAscendingSumV2(int[] nums) {
        return new Method2.Solution().maxAscendingSum(nums);
    }

    /**
     * 解法 1 · 直接模拟
     * 题目要求的是连续且严格递增的子数组之和的最大值。若枚举全部子数组再检验是否升序，时间复杂度为 $O(n^2)$。 $n ≤ 100$，该做法可以通过，但会把大量不满足升序的区间一并检查。 升序一旦在某对相邻元素处断开，则跨越该处的任何区间都不再合法。因此只需从左到右维护当前这一段升序的和 $t$：能接上则累加并更新答案，否则从当前元素重新起段。一次遍历即可得到全局最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1800.Maximum%20Ascending%20Subarray%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxAscendingSum(int[] nums) {
                int ans = 0, t = 0;
                for (int i = 0; i < nums.length; ++i) {
                    if (i == 0 || nums[i] > nums[i - 1]) {
                        t += nums[i];
                        ans = Math.max(ans, t);
                    } else {
                        t = nums[i];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * An ascending subarray is a contiguous sequence where each element is strictly greater than the previous. We want the maximum sum among all such subarrays. The brute force approach considers every possible starting position. From each start, we extend the subarray as long as elements keep increasing, accumulating the sum. We track the maximum sum seen across all starting positions.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-ascending-subarray-sum.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxAscendingSum(int[] nums) {
                int res = 0;
                for (int i = 0; i < nums.length; i++) {
                    int curSum = nums[i];
                    for (int j = i + 1; j < nums.length; j++) {
                        if (nums[j] <= nums[j - 1]) {
                            break;
                        }
                        curSum += nums[j];
                    }
                    res = Math.max(res, curSum);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1800, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1800,\"name\":\"maxAscendingSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,20,30,5,10,50]],\"expected\":65},{\"inputs\":[[10,20,30,40,50]],\"expected\":150},{\"inputs\":[[12,17,15,13,10,11,12]],\"expected\":33}]}";
}
