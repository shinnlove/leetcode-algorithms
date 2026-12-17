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
 * LeetCode 2863 · 最长半递减子数组的长度 / Maximum Length of Semi-Decreasing Subarrays · Medium
 * 配套笔记  ../LT_2863_数组与哈希_最长半递减子数组的长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[7,6,5,4,3,2,1,6,10,11]] → 8
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1743
 * https://leetcode.cn/problems/maximum-length-of-semi-decreasing-subarrays/
 * 哈希表 + 排序、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2863.Maximum%20Length%20of%20Semi-Decreasing%20Subarrays/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2863.%20Maximum%20Length%20of%20Semi-Decreasing%20Subarrays
 */
public class LT2863MaximumLengthOfSemiDecreasingSubarrays {
    public int maxSubarrayLength(int[] nums) {
        return new Method1.Solution().maxSubarrayLength(nums);
    }

    public int maxSubarrayLengthV2(int[] nums) {
        return new Method2.Solution().maxSubarrayLength(nums);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 半递减子数组要求左端大于右端，等价于最长的逆序端点对。按值从大到小扫描，维护此前出现过的最小下标 $k$，当前值的最右下标与 $k$ 即可构成候选长度。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2863.Maximum%20Length%20of%20Semi-Decreasing%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSubarrayLength(int[] nums) {
                TreeMap<Integer, List<Integer>> d = new TreeMap<>(Comparator.reverseOrder());
                for (int i = 0; i < nums.length; ++i) {
                    d.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
                }
                int ans = 0, k = 1 << 30;
                for (List<Integer> idx : d.values()) {
                    // ans 是滚动维护的历史最大值。新候选 idx.get(idx.size() - 1) - k + 1 不能改进时保留原值。
                    ans = Math.max(ans, idx.get(idx.size() - 1) - k + 1);
                    k = Math.min(k, idx.get(0));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2863.%20Maximum%20Length%20of%20Semi-Decreasing%20Subarrays
     */
    public static class Method2 {
        public static class Solution {
          public int maxSubarrayLength(int[] nums) {
            int ans = 0;
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = nums.length - 1; i >= 0; --i)
              // If nums[stack.peek()] <= nums[i], stack.peek() is better than i.
              // So, no need to push it.
              if (stack.isEmpty() || nums[stack.peek()] > nums[i])
                stack.push(i);

            for (int i = 0; i < nums.length; ++i)
              while (!stack.isEmpty() && nums[i] > nums[stack.peek()])
                // ans 是滚动维护的历史最大值。新候选 stack.pop() - i + 1 不能改进时保留原值。
                ans = Math.max(ans, stack.pop() - i + 1);

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2863, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2863,\"name\":\"maxSubarrayLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,6,5,4,3,2,1,6,10,11]],\"expected\":8},{\"inputs\":[[57,55,50,60,61,58,63,59,64,60,63]],\"expected\":6},{\"inputs\":[[1,2,3,4]],\"expected\":0}]}";
}
