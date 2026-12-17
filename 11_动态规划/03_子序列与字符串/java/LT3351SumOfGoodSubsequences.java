package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 3351 · 好子序列的元素之和 / Sum of Good Subsequences · Hard
 * 配套笔记  ../LT_3351_动态规划_好子序列的元素之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 14
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1775
 * https://leetcode.cn/problems/sum-of-good-subsequences/
 * 题解实现、动态规划、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3351.Sum%20of%20Good%20Subsequences/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3351.%20Sum%20of%20Good%20Subsequences
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/423/c/README.md
 */
public class LT3351SumOfGoodSubsequences {
    public int sumOfGoodSubsequences(int[] nums) {
        return new Method1.Solution().sumOfGoodSubsequences(nums);
    }

    public int sumOfGoodSubsequencesV2(int[] nums) {
        return new Method2.Solution().sumOfGoodSubsequences(nums);
    }

    public int sumOfGoodSubsequencesV3(int[] nums) {
        return new Method3.Solution().sumOfGoodSubsequences(nums);
    }

    /**
     * 解法 1 · 状态递推
     * 好子序列要求相邻元素差的绝对值为 $1$。 $n ≤ 10^5$，不能枚举子序列，应按值做递推。 令 $g[x]$ 为以 $x$ 结尾的好子序列条数， $f[x]$ 为其元素和。新的 $x$ 可单独成段，也可接在已有的 $x-1$ 或 $x+1$ 之后。 接上时，新和为「旧和 + 旧条数 $× x$」。按输入顺序更新，才能把「当前 $x$」与「此前同值」一并计入。最后对所有 $f$ 求和取模。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3351.Sum%20of%20Good%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumOfGoodSubsequences(int[] nums) {
                final int mod = (int) 1e9 + 7;
                int mx = 0;
                for (int x : nums) {
                    // 1. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                }
                long[] f = new long[mx + 1];
                long[] g = new long[mx + 1];
                for (int x : nums) {
                    f[x] += x;
                    g[x] += 1;
                    if (x > 0) {
                        f[x] = (f[x] + f[x - 1] + g[x - 1] * x % mod) % mod;
                        g[x] = (g[x] + g[x - 1]) % mod;
                    }
                    if (x + 1 <= mx) {
                        f[x] = (f[x] + f[x + 1] + g[x + 1] * x % mod) % mod;
                        g[x] = (g[x] + g[x + 1]) % mod;
                    }
                }
                long ans = 0;
                for (long x : f) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 9 → 14。
                    ans = (ans + x) % mod;
                }
                return (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3351.%20Sum%20of%20Good%20Subsequences
     */
    public static class Method2 {
        public static class Solution {
          public int sumOfGoodSubsequences(int[] nums) {
            final int MOD = 1000000007;
            final int maxNum = Arrays.stream(nums).max().getAsInt();
            // endsIn[i] := the number of good subsequences ending in i
            long[] endsIn = new long[maxNum + 3];
            // dp[i] := the sum of good subsequences ending in i
            long[] dp = new long[maxNum + 3];

            for (final int num : nums) {
              final long seqsToAppend = 1 + endsIn[num] + endsIn[num + 2];
              dp[num + 1] = (seqsToAppend * num + (dp[num + 1] + dp[num] + dp[num + 2])) % MOD;
              endsIn[num + 1] = (endsIn[num + 1] + seqsToAppend) % MOD;
            }

            int ans = 0;
            for (final long d : dp)
              ans = (int) (ans + d) % MOD;
            return ans;
          }
        }
    }

    /**
     * 解法 3 · 状态递推
     * - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(n)$。 也可以用数组代替哈希表，效率更高。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/423/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int sumOfGoodSubsequences(int[] nums) {
                final int MOD = 1_000_000_007;
                int mx = 0;
                for (int x : nums) {
                    // 1. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                }

                int[] f = new int[mx + 3];
                int[] cnt = new int[mx + 3];
                for (int x : nums) {
                    // 为避免出现 -1，所有下标加一
                    long c = cnt[x] + cnt[x + 2] + 1;
                    f[x + 1] = (int) ((x * c + f[x] + f[x + 1] + f[x + 2]) % MOD);
                    cnt[x + 1] = (int) ((cnt[x + 1] + c) % MOD);
                }

                long ans = 0;
                for (int s : f) {
                    // 2. 本轮对 ans 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += s;
                }
                return (int) (ans % MOD);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3351, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3351,\"name\":\"sumOfGoodSubsequences\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1]],\"expected\":14},{\"inputs\":[[3,4,5]],\"expected\":40}]}";
}
