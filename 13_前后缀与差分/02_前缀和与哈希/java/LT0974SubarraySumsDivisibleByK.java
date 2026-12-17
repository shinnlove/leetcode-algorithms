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
 * LeetCode 974 · 和可被 K 整除的子数组 / Subarray Sums Divisible by K · Medium
 * 配套笔记  ../LT_0974_前后缀与差分_和可被_K_整除的子数组.md
 * 同余前缀相减能被 K 整除，负余数需归一。
 * 手算样例 1（参数列表 → 参考结果）  [[4,5,0,-2,-3,1],5] → 7
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #222
 * https://leetcode.cn/problems/subarray-sums-divisible-by-k/
 * 哈希表 + 前缀和、前缀和 + Array、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0974.Subarray%20Sums%20Divisible%20by%20K/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sums-divisible-by-k.md
 */
public class LT0974SubarraySumsDivisibleByK {
    public int subarraysDivByK(int[] nums, int k) {
        return new Method1.Solution().subarraysDivByK(nums, k);
    }

    public int subarraysDivByKV2(int[] nums, int k) {
        return new Method2.Solution().subarraysDivByK(nums, k);
    }

    public int subarraysDivByKV3(int[] nums, int k) {
        return new Method3.Solution().subarraysDivByK(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和
     * 子数组和能被 $k$ 整除，当且仅当两端前缀和模 $k$ 相同。枚举区间为平方级。扫描时用计数表记录每个余数出现次数，当前余数 $s$ 的历史次数即为以该位置结尾的合法子数组数。初始 $cnt[0]=1$ 对应空前缀。 假设存在 $i ≤ j$，使得 $nums[i,..j]$ 的和能被 $k$ 整除，如果我们令 $s_i$ 表示 $nums[0,..i]$ 的和，令 $s_j$ 表示 $nums[0,..j]$ 的和，那么 $s_j - s_i$ 能被 $k$ 整除，即 $(s_j - s_i) \bmod k = 0$，也即 $s_j \bmod k = s_i \bmod k$。因此，我们可以用哈希表统计前缀和模 $k$ 的值的个数，从而快速判断是否存在满足条件的子数组。 我们用一个哈希表 $cnt$ 统计前缀和模 $k$ 的值的个数，即 $cnt[i]$ 表示前缀和模 $k$ 的值为 $i$ 的个数。初始时 $cnt[0]=1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0974.Subarray%20Sums%20Divisible%20by%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subarraysDivByK(int[] nums, int k) {
                // 子数组和能被 k 整除，当且仅当两端前缀和模 k 相同。枚举区间为平方级。扫描时用计数表记录每个余数出现次数，当前余数 s 的历史次数即为以该位置结尾的合法子数组数。初始 cnt[0]=1 对应空前缀。
                Map<Integer, Integer> cnt = new HashMap<>();
                cnt.put(0, 1);
                int ans = 0, s = 0;
                for (int x : nums) {
                    s = ((s + x) % k + k) % k;
                    // 查 cnt 时，键 s 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans += cnt.getOrDefault(s, 0);
                    cnt.merge(s, 1, Integer::sum);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和 + Array
     * Since remainders when dividing by `k` are always in the range `[0, k-1]`, we can use a fixed-size array instead of a hash map. This gives slightly better constant factors. We also handle negative numbers by adding `k` to the modulo result, ensuring all remainders are non-negative.
     * 时间: O(n + k) 空间: O(k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sums-divisible-by-k.md
     */
    public static class Method2 {
        public static class Solution {
            public int subarraysDivByK(int[] nums, int k) {
                int[] count = new int[k];
                count[0] = 1;
                int prefix = 0, res = 0;

                for (int num : nums) {
                    prefix = (prefix + num % k + k) % k;
                    // 本轮对 res 的贡献是 count[prefix]。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += count[prefix];
                    count[prefix]++;
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest approach checks every possible subarray. For each starting index, we extend the subarray one element at a time, keeping a running sum. If the sum is divisible by `k` (i.e., `sum % k == 0`), we count it.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sums-divisible-by-k.md
     */
    public static class Method3 {
        public static class Solution {
            public int subarraysDivByK(int[] nums, int k) {
                int n = nums.length, res = 0;

                for (int i = 0; i < n; i++) {
                    int curSum = 0;
                    for (int j = i; j < n; j++) {
                        // 样例 1 中，观察本行执行后 curSum 的变化（节选）  4 → 9 → 9 → 7。
                        curSum += nums[j];
                        if (curSum % k == 0) {
                            res++;
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(974, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":974,\"name\":\"subarraysDivByK\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,5,0,-2,-3,1],5],\"expected\":7},{\"inputs\":[[5],9],\"expected\":0}]}";
}
