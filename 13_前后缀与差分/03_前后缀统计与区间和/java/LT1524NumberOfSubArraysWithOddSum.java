package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 1524 · 和为奇数的子数组数目 / Number of Sub-arrays With Odd Sum · Medium
 * 配套笔记  ../LT_1524_前后缀与差分_和为奇数的子数组数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,5]] → 4
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #792
 * https://leetcode.cn/problems/number-of-sub-arrays-with-odd-sum/
 * 前缀和 + 计数器、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1524.Number%20of%20Sub-arrays%20With%20Odd%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-with-odd-sum.md
 */
public class LT1524NumberOfSubArraysWithOddSum {
    public int numOfSubarrays(int[] arr) {
        return new Method1.Solution().numOfSubarrays(arr);
    }

    public int numOfSubarraysV2(int[] arr) {
        return new Method2.Solution().numOfSubarrays(arr);
    }

    public int numOfSubarraysV3(int[] arr) {
        return new Method3.Solution().numOfSubarrays(arr);
    }

    /**
     * 解法 1 · 前缀和 + 计数器
     * 统计子数组和为奇数的个数。子数组有 $O(n^2)$ 个， $n≤ 10^5$，直接求和不可行。子数组和的奇偶等于两端前缀和之差的奇偶。 前缀和为奇当且仅当此前偶数前缀的个数可与之配对（奇减偶为奇），偶前缀则与已有奇前缀配对。扫描时维护奇、偶前缀计数，每走一步按当前前缀奇偶累加配对并更新计数，最后对 $10^9+7$ 取模。 我们定义一个长度为 $2$ 的数组 $cnt$ 作为计数器，其中 $cnt[0]$ 和 $cnt[1]$ 分别表示前缀和为偶数和奇数的子数组的个数。初始时 $cnt[0] = 1$，而 $cnt[1] = 0$。 接下来，我们维护当前前缀和的奇偶性 $s$，初始时 $s = 0$。 遍历数组 $arr$，对于遍历到的每个元素 $x$，将 $s$ 更新为 $(s + x) \mod 2$，然后将 $cnt[s \oplus 1]$ 的值累加到答案中，再将 $cnt[s]$ 的值加 $1$。 遍历结束后，我们即可得到答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1524.Number%20of%20Sub-arrays%20With%20Odd%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numOfSubarrays(int[] arr) {
                // 统计子数组和为奇数的个数。子数组有 O(n^2) 个， n\le 10^5，直接求和不可行。子数组和的奇偶等于两端前缀和之差的奇偶。 前缀和为奇当且仅当此前偶数前缀的个数可与之配对（奇减偶为奇），偶前缀则与已有奇前缀配对。扫描时维护奇、偶前缀计数，每走一步按当前前缀奇偶累加配对并更新计数，最后对 10^9+7 取模。
                int[] cnt = {1, 0};
                int ans = 0, s = 0;
                final int mod = (int) 1e9 + 7;
                for (int x : arr) {
                    s = (s + x) % 2;
                    ans = (ans + cnt[s ^ 1]) % mod;
                    // cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * We use memoization to count subarrays ending at each position. For a subarray starting at index `i`, the parity of its sum depends on the running parity as we extend rightward. By caching results for each `(index, parity)` state, we avoid redundant calculations.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-with-odd-sum.md
     */
    public static class Method2 {
        public static class Solution {
            int[][] memo;
            int[] arr;
            int mod = (int)1e9 + 7;

            public int numOfSubarrays(int[] arr) {
                int n = arr.length;
                this.arr = arr;
                memo = new int[n][2];
                for (int i = 0; i < n; i++) {
                    memo[i][0] = -1;
                    memo[i][1] = -1;
                }

                int res = 0;
                for (int i = 0; i < n; i++) {
                    res = (res + dp(i, 0)) % mod;
                }
                return res;
            }

            private int dp(int i, int parity) {
                if (i == arr.length) return 0;
                if (memo[i][parity] != -1) return memo[i][parity];

                int newParity = (parity + arr[i]) % 2;
                int res = newParity + dp(i + 1, newParity);
                return memo[i][parity] = res % mod;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * We can convert the top-down approach to bottom-up by processing indices from right to left. For each position, we compute how many odd-sum subarrays can be formed starting there, given either even or odd running parity.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-with-odd-sum.md
     */
    public static class Method3 {
        public static class Solution {
            public int numOfSubarrays(int[] arr) {
                int n = arr.length;
                int mod = (int)1e9 + 7;
                int[][] dp = new int[n + 1][2];

                for (int i = n - 1; i >= 0; i--) {
                    for (int parity = 0; parity <= 1; parity++) {
                        int newParity = (parity + arr[i]) % 2;
                        dp[i][parity] = (newParity + dp[i + 1][newParity]) % mod;
                    }
                }

                int res = 0;
                for (int i = 0; i < n; i++) {
                    res = (res + dp[i][0]) % mod;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1524, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1524,\"name\":\"numOfSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5]],\"expected\":4},{\"inputs\":[[2,4,6]],\"expected\":0},{\"inputs\":[[1,2,3,4,5,6,7]],\"expected\":16}]}";
}
