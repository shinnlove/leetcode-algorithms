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
 * LeetCode 560 · 和为 K 的子数组 / Subarray Sum Equals K · Medium
 * 配套笔记  ../LT_0560_前后缀与差分_和为_K_的子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1],2] → 2
 * 自测  子数组非空且可含负数。前缀和若多次出现，每个出现位置都可能提供一个有效起点。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #46
 * https://leetcode.cn/problems/subarray-sum-equals-k/
 * 哈希表 + 前缀和、哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0560.Subarray%20Sum%20Equals%20K/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sum-equals-k.md
 */
public class LT0560SubarraySumEqualsK {
    public int subarraySum(int[] nums, int k) {
        return new Method1.Solution().subarraySum(nums, k);
    }

    public int subarraySumV2(int[] nums, int k) {
        return new Method2.Solution().subarraySum(nums, k);
    }

    public int subarraySumV3(int[] nums, int k) {
        return new Method3.Solution().subarraySum(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和
     * 统计和为 $k$ 的子数组个数。枚举两端是 $O(n^2)$，在 $n ≤ 2 × 10^4$ 时偏紧。 若前缀和为 $s$，则需要此前有多少个前缀等于 $s-k$。哈希表统计已出现的前缀和次数，初值 $cnt[0]=1$ 表示空前缀。边走边查再更新，避免用到当前下标自己。 我们定义一个哈希表 $cnt$，用于存储数组 $nums$ 的前缀和出现的次数。初始时，我们将 $cnt[0]$ 的值设为 $1$，表示前缀和 $0$ 出现了一次。 我们遍历数组 $nums$，计算前缀和 $s$，然后将 $cnt[s - k]$ 的值累加到答案中，并将 $cnt[s]$ 的值增加 $1$。 遍历结束后，我们返回答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0560.Subarray%20Sum%20Equals%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subarraySum(int[] nums, int k) {
                // 统计和为 k 的子数组个数。枚举两端是 O(n^2)，在 n \le 2 \times 10^4 时偏紧。 若前缀和为 s，则需要此前有多少个前缀等于 s-k。哈希表统计已出现的前缀和次数，初值 cnt[0]=1 表示空前缀。边走边查再更新，避免用到当前下标自己。
                Map<Integer, Integer> cnt = new HashMap<>();
                cnt.put(0, 1);
                int ans = 0, s = 0;
                for (int x : nums) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    ans += cnt.getOrDefault(s - k, 0);
                    // 2. cnt 用 s 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(s, 1, Integer::sum);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * The key insight is that if `prefixSum[j] - prefixSum[i] = k`, then the subarray from index `i+1` to `j` has sum `k`. This transforms the problem: for each position, we want to count how many earlier positions have a prefix sum equal to `currentPrefixSum - k`. A hash map lets us track prefix sum frequencies as we iterate, giving O(1) lookups.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sum-equals-k.md
     */
    public static class Method2 {
        public static class Solution {
            public int subarraySum(int[] nums, int k) {
                int res = 0, curSum = 0;
                Map<Integer, Integer> prefixSums = new HashMap<>();
                prefixSums.put(0, 1);

                for (int num : nums) {
                    // 1. 样例 1 中，观察本行执行后 curSum 的变化（节选）  1 → 2 → 3。
                    curSum += num;
                    int diff = curSum - k;
                    // 2. 查 prefixSums 时，键 diff 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    res += prefixSums.getOrDefault(diff, 0);
                    prefixSums.put(curSum, prefixSums.getOrDefault(curSum, 0) + 1);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest approach is to consider every possible subarray and check if its sum equals `k`. For each starting index, we extend the subarray element by element, maintaining a running sum. Whenever the sum equals `k`, we count it.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sum-equals-k.md
     */
    public static class Method3 {
        public static class Solution {
            public int subarraySum(int[] nums, int k) {
                int res = 0;
                for (int i = 0; i < nums.length; i++) {
                    int sum = 0;
                    for (int j = i; j < nums.length; j++) {
                        // 本轮对 sum 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += nums[j];
                        if (sum == k) res++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(560, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":560,\"name\":\"subarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1],2],\"expected\":2},{\"inputs\":[[1,2,3],3],\"expected\":2},{\"inputs\":[[5,-5,-5],5],\"expected\":1},{\"inputs\":[[-5,-1,3],2],\"expected\":1},{\"inputs\":[[5,-3,2],5],\"expected\":1},{\"inputs\":[[0,0,-1,-5],0],\"expected\":3},{\"inputs\":[[3,-3,3,4,-1],1],\"expected\":0},{\"inputs\":[[5,-5,1,4,-3,1],-4],\"expected\":1},{\"inputs\":[[4,-1,-3,-3,0],-2],\"expected\":0},{\"inputs\":[[-1],-3],\"expected\":0},{\"inputs\":[[5,-5,5,1,3,4],-1],\"expected\":0},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0],5],\"expected\":5},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5],-2],\"expected\":7},{\"inputs\":[[2,-4,1,0,-4,-4,3],0],\"expected\":1},{\"inputs\":[[3,-5,-2,3,-4,0,2],2],\"expected\":2},{\"inputs\":[[3,3,5,2,2,-5,-2],-2],\"expected\":1},{\"inputs\":[[-3,5],4],\"expected\":0},{\"inputs\":[[5,1,-2,5,-1,-1],4],\"expected\":3},{\"inputs\":[[1,5,5,2,-4,1,-3],-5],\"expected\":0},{\"inputs\":[[1,4,5,5],-1],\"expected\":0},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1],-2],\"expected\":2},{\"inputs\":[[1,3,4,4,-1,2],2],\"expected\":1},{\"inputs\":[[4,0,0,3],-5],\"expected\":0},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3],-1],\"expected\":2},{\"inputs\":[[-2,4,3,-2,1,4],1],\"expected\":2},{\"inputs\":[[1,0,-3,-4,1,-5,2],2],\"expected\":1},{\"inputs\":[[3,-4,5,-5,5],5],\"expected\":3},{\"inputs\":[[-1,-4,-4,-5,3],-2],\"expected\":1},{\"inputs\":[[-3,1,1,0],1],\"expected\":3},{\"inputs\":[[4,0],-4],\"expected\":0},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3],4],\"expected\":7},{\"inputs\":[[-3,5,-5,-5,-4,5],-5],\"expected\":3},{\"inputs\":[[-4,2,1,-2,4],-1],\"expected\":2},{\"inputs\":[[1,1,0,3,3,4,-5],0],\"expected\":1}]}";
}
