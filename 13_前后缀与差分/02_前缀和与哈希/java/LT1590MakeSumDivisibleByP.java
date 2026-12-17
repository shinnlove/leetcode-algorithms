package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;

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
 * LeetCode 1590 · 使数组和能被 P 整除 / Make Sum Divisible by P · Medium
 * 配套笔记  ../LT_1590_前后缀与差分_使数组和能被_P_整除.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,4,2],6] → 1
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #659
 * https://leetcode.cn/problems/make-sum-divisible-by-p/
 * 前缀和 + 哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1590.Make%20Sum%20Divisible%20by%20P/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-sum-divisible-by-p.md
 */
public class LT1590MakeSumDivisibleByP {
    public int minSubarray(int[] nums, int p) {
        return new Method1.Solution().minSubarray(nums, p);
    }

    public int minSubarrayV2(int[] nums, int p) {
        return new Method2.Solution().minSubarray(nums, p);
    }

    /**
     * 解法 1 · 前缀和 + 哈希表
     * 删除最短子数组，使剩余元素之和能被 $p$ 整除。 $n≤ 10^5$，不能枚举子数组。设总和模 $p$ 为 $k$，删除段的和也必须模 $p$ 等于 $k$。 扫描前缀和模 $p$，用哈希表记下每种余数最近一次出现的位置。当前余数为 $cur$ 时，查找余数 $(cur-k)\bmod p$ 的最近下标，两者之间即为候选删除段。全程删除则无解。 我们可以先求出数组 $nums$ 所有元素之和模 $p$ 的值，记为 $k$。如果 $k$ 为 $0$，说明数组 $nums$ 所有元素之和就是 $p$ 的倍数，直接返回 $0$ 即可。 如果 $k$ 不为 $0$，我们需要找到一个最短的子数组，使得删除该子数组后，剩余元素之和模 $p$ 的值为 $0$。 我们可以遍历数组 $nums$，维护当前的前缀和模 $p$ 的值，记为 $cur$。用哈希表 $last$ 记录每个前缀和模 $p$ 的值最后一次出现的位置。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1590.Make%20Sum%20Divisible%20by%20P/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSubarray(int[] nums, int p) {
                // 删除最短子数组，使剩余元素之和能被 p 整除。 n\le 10^5，不能枚举子数组。设总和模 p 为 k，删除段的和也必须模 p 等于 k。 扫描前缀和模 p，用哈希表记下每种余数最近一次出现的位置。当前余数为 cur 时，查找余数 (cur-k)\bmod p 的最近下标，两者之间即为候选删除段。全程删除则无解。
                int k = 0;
                for (int x : nums) {
                    k = (k + x) % p;
                }
                if (k == 0) {
                    return 0;
                }
                Map<Integer, Integer> last = new HashMap<>();
                last.put(0, -1);
                int n = nums.length;
                int ans = n;
                int cur = 0;
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 cur 的变化（节选）  3 → 4 → 2 → 4。
                    cur = (cur + nums[i]) % p;
                    int target = (cur - k + p) % p;
                    if (last.containsKey(target)) {
                        // 2. ans 是滚动维护的历史最小值。新候选 i - last.get(target) 不能改进时保留原值。
                        ans = Math.min(ans, i - last.get(target));
                    }
                    last.put(cur, i);
                }
                return ans == n ? -1 : ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We need to find the shortest subarray to remove so that the remaining elements sum to a multiple of `p`. The brute force approach tries every possible subarray length starting from 1. For each length, we slide a window across the array and check if removing that window leaves a sum divisible by `p`. We return the first (smallest) length `l` that works.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-sum-divisible-by-p.md
     */
    public static class Method2 {
        public static class Solution {
            public int minSubarray(int[] nums, int p) {
                int n = nums.length;
                long totSum = 0;
                for (int num : nums) totSum += num;

                if (totSum % p == 0) return 0;

                for (int l = 1; l < n; l++) {
                    long curSum = 0;
                    for (int i = 0; i < n; i++) {
                        // 样例 1 中，观察本行执行后 curSum 的变化（节选）  3 → 4 → 5。
                        curSum += nums[i];
                        if (i >= l) curSum -= nums[i - l];

                        long remainSum = totSum - curSum;
                        if (remainSum % p == 0) return l;
                    }
                }

                return -1;
            }
        }
    }


    /**
     * 解法 3 · 前缀和
     * If the total sum has remainder `r` when divided by `p`, we need to remove a subarray whose sum also has remainder `r` (mod `p`). This transforms the problem into finding the shortest subarray with a specific remainder. Using prefix sums, if the current prefix has remainder `curSum`, we look for an earlier prefix with remainder `(curSum - r + p) % p`. A hash map stores the most recent index for each remainder, allowing `O(1)…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-sum-divisible-by-p.md
     */
    public static class Method3 {
        public static class Solution {
            public int minSubarray(int[] nums, int p) {
                long total = 0;
                for (int num : nums) total += num;
                int remain = (int)(total % p);
                if (remain == 0) return 0;

                int res = nums.length;
                long curSum = 0;
                Map<Integer, Integer> map = new HashMap<>();
                map.put(0, -1);

                for (int i = 0; i < nums.length; i++) {
                    // 1. 样例 1 中，观察本行执行后 curSum 的变化（节选）  3 → 4 → 2 → 4。
                    curSum = (curSum + nums[i]) % p;
                    int prefix = (int)((curSum - remain + p) % p);
                    if (map.containsKey(prefix)) {
                        // 2. res 是滚动维护的历史最小值。新候选 i - map.get(prefix) 不能改进时保留原值。
                        res = Math.min(res, i - map.get(prefix));
                    }
                    map.put((int)curSum, i);
                }

                return res == nums.length ? -1 : res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1590, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1590,\"name\":\"minSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,4,2],6],\"expected\":1},{\"inputs\":[[6,3,5,2],9],\"expected\":2},{\"inputs\":[[1,2,3],3],\"expected\":0}]}";
}
