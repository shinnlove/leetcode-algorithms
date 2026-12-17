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
 * LeetCode 3250 · 单调数组对的数目 I / Find the Count of Monotonic Pairs I · Hard
 * 配套笔记  ../LT_3250_动态规划_单调数组对的数目_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,2]] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1922
 * https://leetcode.cn/problems/find-the-count-of-monotonic-pairs-i/
 * 动态规划 + 前缀和优化、动态规划、前缀和优化 DP
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3250.Find%20the%20Count%20of%20Monotonic%20Pairs%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3250.%20Find%20the%20Count%20of%20Monotonic%20Pairs%20I
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/410/d/README.md
 */
public class LT3250FindTheCountOfMonotonicPairsI {
    public int countOfPairs(int[] nums) {
        return new Method1.Solution().countOfPairs(nums);
    }

    public int countOfPairsV2(int[] nums) {
        return new Method2.Solution().countOfPairs(nums);
    }

    /**
     * 解法 1 · 动态规划 + 前缀和优化
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 要把 $nums[i]$ 拆成 $arr1[i]+arr2[i]$，且 $arr1$ 不降、 $arr2$ 不升。 $n≤ 2000$、 $nums[i]≤ 50$，若每位枚举拆法再校验则指数。状态可取「考虑到 $i$ 且 $arr1[i]=j$」。 $arr1$ 不降要求上一值 $j'≤ j$； $arr2$ 不升给出 $j'≤ j+nums[i-1]-nums[i]$。右端是一段前缀，对 $f[i-1]$ 做前缀和后 $O(1)$ 转移。答案为最后一行合法 $j$ 之和。
     * 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 表示数组 nums 的长度，而 m 表示数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3250.Find%20the%20Count%20of%20Monotonic%20Pairs%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countOfPairs(int[] nums) {
                final int mod = (int) 1e9 + 7;
                int n = nums.length;
                int m = Arrays.stream(nums).max().getAsInt();
                int[][] f = new int[n][m + 1];
                for (int j = 0; j <= nums[0]; ++j) {
                    f[0][j] = 1;
                }
                int[] g = new int[m + 1];
                for (int i = 1; i < n; ++i) {
                    g[0] = f[i - 1][0];
                    for (int j = 1; j <= m; ++j) {
                        g[j] = (g[j - 1] + f[i - 1][j]) % mod;
                    }
                    for (int j = 0; j <= nums[i]; ++j) {
                        int k = Math.min(j, j + nums[i - 1] - nums[i]);
                        if (k >= 0) {
                            f[i][j] = g[k];
                        }
                    }
                }
                int ans = 0;
                for (int j = 0; j <= nums[n - 1]; ++j) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 4。
                    ans = (ans + f[n - 1][j]) % mod;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n · max(nums))，空间 O(n · max(nums))
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3250.%20Find%20the%20Count%20of%20Monotonic%20Pairs%20I
     */
    public static class Method2 {
        public static class Solution {
          public int countOfPairs(int[] nums) {
            final int MOD = 1_000_000_007;
            final int MAX = 1000;
            final int n = nums.length;
            int ans = 0;
            // dp[i][num] := the number of valid ways to fill the arrays up to index i
            // with arr1[i] = num
            int[][] dp = new int[n][MAX + 1];

            for (int num = 0; num <= nums[0]; ++num)
              dp[0][num] = 1;

            for (int i = 1; i < n; ++i) {
              int ways = 0;
              int prevNum = 0;
              // To satisfy arr1, prevNum <= num.
              // To satisfy arr2, nums[i - 1] - prevNum >= nums[i] - num.
              //               => prevNum <= min(num, num - (nums[i] - nums[i - 1])).
              // As we move from `num` to `num + 1`, the range of valid `prevNum` values
              // becomes prevNum <= min(num + 1, num + 1 - (nums[i] - nums[i - 1])).
              // Since the range of `prevNum` can only increase by at most 1, there's
              // no need to iterate through all possible values of `prevNum`. We can
              // simply increment `prevNum` by 1 if it meets the condition.
              for (int num = 0; num <= nums[i]; ++num) {
                if (prevNum <= Math.min(num, num - (nums[i] - nums[i - 1]))) {
                  // 样例 1 中，观察本行执行后 ways 的变化（节选）  1 → 2 → 3 → 0。
                  ways = (ways + dp[i - 1][prevNum]) % MOD;
                  ++prevNum;
                }
                dp[i][num] = ways;
              }
            }

            for (int i = 0; i <= MAX; ++i)
              ans = (ans + dp[n - 1][i]) % MOD;

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3250, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3250,\"name\":\"countOfPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,2]],\"expected\":4},{\"inputs\":[[5,5,5,5]],\"expected\":126}]}";
}
