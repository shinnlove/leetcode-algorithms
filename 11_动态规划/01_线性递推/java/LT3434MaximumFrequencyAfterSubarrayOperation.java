package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 3434 · 子数组操作后的最大频率 / Maximum Frequency After Subarray Operation · Medium
 * 配套笔记  ../LT_3434_动态规划_子数组操作后的最大频率.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6],1] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1089
 * https://leetcode.cn/problems/maximum-frequency-after-subarray-operation/
 * 枚举所有候选、Kadane's Algorithm - I、Kadane's Algorithm - II
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-after-subarray-operation.md
 */
public class LT3434MaximumFrequencyAfterSubarrayOperation {
    public int maxFrequency(int[] nums, int k) {
        return new Method1.Solution().maxFrequency(nums, k);
    }

    public int maxFrequencyV2(int[] nums, int k) {
        return new Method2.Solution().maxFrequency(nums, k);
    }

    public int maxFrequencyV3(int[] nums, int k) {
        return new Method3.Solution().maxFrequency(nums, k);
    }

    /**
     * 解法 1 · 枚举所有候选
     * The operation lets us pick a subarray and add a constant to every element in it. Our goal is to maximize how often some value `k` appears. The key insight is that we want to convert elements of some value `num` into `k` by choosing the right constant. For each candidate `num`, we try every possible subarray, count how many `num` values we convert to `k`, and subtract any `k` values that get changed to something else within …
     * 时间: O(50 * n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-after-subarray-operation.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFrequency(int[] nums, int k) {
                int n = nums.length;
                int cntK = 0;
                for (int x : nums) if (x == k) cntK++;
                int res = cntK;

                for (int num = 1; num <= 50; num++) {
                    if (num == k) continue;
                    for (int i = 0; i < n; i++) {
                        int tmp = cntK;
                        int cnt = 0;
                        for (int j = i; j < n; j++) {
                            if (nums[j] == num) {
                                cnt++;
                            } else if (nums[j] == k) {
                                cntK--;
                            }
                            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            res = Math.max(res, cnt + cntK);
                        }
                        cntK = tmp;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · Kadane's Algorithm - I
     * The brute force tries all subarrays, but we can use Kadane's algorithm to find the best subarray in linear time. For a fixed target value `num`, we want to find a subarray where converting `num` to `k` gives the maximum net gain. Treat each `num` as `+1` (we gain a `k`) and each `k` as `-1` (we lose a `k`). Kadane's algorithm finds the maximum sum subarray, giving us the best gain for that target.
     * 时间: O(50 * n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-after-subarray-operation.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxFrequency(int[] nums, int k) {
                int cntK = 0;
                for (int num : nums) {
                    if (num == k) cntK++;
                }
                int res = 0;

                for (int i = 1; i <= 50; i++) {
                    if (i == k) continue;
                    int cnt = 0;
                    for (int num : nums) {
                        if (num == i) cnt++;
                        if (num == k) cnt--;
                        // cnt 是滚动维护的历史最大值。新候选 0 不能改进时保留原值。
                        cnt = Math.max(cnt, 0);
                        res = Math.max(res, cntK + cnt);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · Kadane's Algorithm - II
     * We can process all target values simultaneously in a single pass. For each number, we track the best running sum ending at the current position. When we see a number, its count can either extend from its previous best or start fresh from `k`'s position (since we could start our subarray here). The maximum difference between any count and `k`'s count represents the best gain achievable.
     * 时间: O(n) 空间: O(50)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-after-subarray-operation.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxFrequency(int[] nums, int k) {
                Map<Integer, Integer> cnt = new HashMap<>();
                int res = 0;
                for (int num : nums) {
                    // 1. 查 cnt 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    int prev = Math.max(cnt.getOrDefault(num, 0), cnt.getOrDefault(k, 0));
                    cnt.put(num, prev + 1);
                    // 2. 查 cnt 时，键 k 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    res = Math.max(res, cnt.get(num) - cnt.getOrDefault(k, 0));
                }
                return cnt.getOrDefault(k, 0) + res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3434, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3434,\"name\":\"maxFrequency\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6],1],\"expected\":2},{\"inputs\":[[10,2,3,4,5,5,4,3,2,2],10],\"expected\":4}]}";
}
