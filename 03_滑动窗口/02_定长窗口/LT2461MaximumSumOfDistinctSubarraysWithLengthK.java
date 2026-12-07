package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 2461 · 长度为 K 子数组中的最大和 / Maximum Sum of Distinct Subarrays With Length K · Medium
 * 03_滑动窗口 / 02_定长窗口 · 全局 #425
 * https://leetcode.cn/problems/maximum-sum-of-distinct-subarrays-with-length-k/
 * 滑动窗口 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2461.Maximum%20Sum%20of%20Distinct%20Subarrays%20With%20Length%20K/README.md
 */
public class LT2461MaximumSumOfDistinctSubarraysWithLengthK {
    public long maximumSubarraySum(int[] nums, int k) {
        return new Method1.Solution().maximumSubarraySum(nums, k);
    }

    /**
     * 解法 1 · 滑动窗口 + 哈希表
     * 定长 $k$ 且元素互异的子数组最大和， $n ≤ 10^5$。滑动窗口维护和与频次表：窗口内不同元素个数等于 $k$ 时更新答案。右端纳入、左端弹出，弹出后次数为 $0$ 则删键。 我们维护一个长度为 $k$ 的滑动窗口，用哈希表 $cnt$ 记录窗口中每个数字出现的次数，用变量 $s$ 记录窗口中所有数字的和。每次滑动窗口，如果窗口中的数字都不重复，那么更新答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2461.Maximum%20Sum%20of%20Distinct%20Subarrays%20With%20Length%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumSubarraySum(int[] nums, int k) {
                // 定长 k 且元素互异的子数组最大和， n \le 10^5。滑动窗口维护和与频次表：窗口内不同元素个数等于 k 时更新答案。右端纳入、左端弹出，弹出后次数为 0 则删键。
                int n = nums.length;
                Map<Integer, Integer> cnt = new HashMap<>(k);
                long s = 0;
                for (int i = 0; i < k; ++i) {
                    cnt.merge(nums[i], 1, Integer::sum);
                    s += nums[i];
                }
                long ans = cnt.size() == k ? s : 0;
                for (int i = k; i < n; ++i) {
                    cnt.merge(nums[i], 1, Integer::sum);
                    if (cnt.merge(nums[i - k], -1, Integer::sum) == 0) {
                        cnt.remove(nums[i - k]);
                    }
                    s += nums[i] - nums[i - k];
                    if (cnt.size() == k) {
                        ans = Math.max(ans, s);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2461_maximum_sum_of_distinct_subarrays_with_length_k/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maximumSubarraySum(int[] nums, int k) {
                Set<Integer> seen = new HashSet<>();
                long sum = 0;
                long current = 0;
                int i = 0;
                int j = 0;
                while (j < nums.length) {
                    while (seen.contains(nums[j])) {
                        int val = nums[i++];
                        seen.remove(val);
                        current -= val;
                    }
                    seen.add(nums[j]);
                    current += nums[j];
                    j++;
                    if (seen.size() == k) {
                        sum = Math.max(sum, current);
                        current -= nums[i];
                        seen.remove(nums[i]);
                        i++;
                    }
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2461, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2461,\"name\":\"maximumSubarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,4,2,9,9,9],3],\"expected\":15},{\"inputs\":[[4,4,4],3],\"expected\":0}]}";
}
