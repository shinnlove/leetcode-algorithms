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
 * LeetCode 3381 · 长度可被 K 整除的子数组的最大元素和 / Maximum Subarray Sum With Length Divisible by K · Medium
 * 配套笔记  ../LT_3381_前后缀与差分_长度可被_K_整除的子数组的最大元素和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2],1] → 3
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #881
 * https://leetcode.cn/problems/maximum-subarray-sum-with-length-divisible-by-k/
 * 前缀和 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3381.Maximum%20Subarray%20Sum%20With%20Length%20Divisible%20by%20K/README.md
 */
public class LT3381MaximumSubarraySumWithLengthDivisibleByK {
    public long maxSubarraySum(int[] nums, int k) {
        return new Method1.Solution().maxSubarraySum(nums, k);
    }

    /**
     * 解法 1 · 前缀和 + 枚举
     * 子数组长度是 $k$ 的倍数，当且仅当两端前缀下标模 $k$ 相同。 $n ≤ 2 × 10^5$，按余数维护最小前缀和。 $f[r]$ 记录余数为 $r$ 的前缀和最小值。扫到 $j$ 时，用 $s-f[j \bmod k]$ 更新答案，再把 $s$ 写入 $f[j \bmod k]$。 初始 $f[k-1]=0$ 对应空前缀（下标 $-1$）。 根据题目描述，要使得子数组的长度可以被 $k$ 整除，等价于要求子数组 $nums[i+1 \ldots j]$ 中，满足 $i \bmod k = j \bmod k$。 我们可以枚举子数组的右端点 $j$，并使用一个长度为 $k$ 的数组 $f$ 来记录每个模 $k$ 的前缀和的最小值。初始时 $f[k-1] = 0$，表示下标 $-1$ 的前缀和为 $0$。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3381.Maximum%20Subarray%20Sum%20With%20Length%20Divisible%20by%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxSubarraySum(int[] nums, int k) {
                // 子数组长度是 k 的倍数，当且仅当两端前缀下标模 k 相同。 n \le 2 \times 10^5，按余数维护最小前缀和。 f[r] 记录余数为 r 的前缀和最小值。扫到 j 时，用 s-f[j \bmod k] 更新答案，再把 s 写入 f[j \bmod k]。 初始 f[k-1]=0 对应空前缀（下标 -1）。
                long[] f = new long[k];
                final long inf = 1L << 62;
                Arrays.fill(f, inf);
                f[k - 1] = 0;
                long s = 0;
                long ans = -inf;
                for (int i = 0; i < nums.length; ++i) {
                    // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[i];
                    ans = Math.max(ans, s - f[i % k]);
                    // 2. 写入 f[i % k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i % k] = Math.min(f[i % k], s);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3381.%20Maximum%20Subarray%20Sum%20With%20Length%20Divisible%20by%20K
     */
    public static class Method2 {
        public static class Solution {
          public long maxSubarraySum(int[] nums, int k) {
            long ans = Long.MIN_VALUE;
            long prefix = 0;
            // minPrefix[i % k] := the minimum prefix sum of the first i numbers
            long[] minPrefix = new long[k];
            Arrays.fill(minPrefix, Long.MAX_VALUE / 2);
            minPrefix[k - 1] = 0;

            for (int i = 0; i < nums.length; ++i) {
              prefix += nums[i];
              // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, prefix - minPrefix[i % k]);
              minPrefix[i % k] = Math.min(minPrefix[i % k], prefix);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3381, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3381,\"name\":\"maxSubarraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2],1],\"expected\":3},{\"inputs\":[[-1,-2,-3,-4,-5],4],\"expected\":-10},{\"inputs\":[[-5,1,2,-3,4],2],\"expected\":4}]}";
}
