package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 3336 · 最大公约数相等的子序列数量 / Find the Number of Subsequences With Equal GCD · Hard
 * 配套笔记  ../LT_3336_动态规划_最大公约数相等的子序列数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 10
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #963
 * https://leetcode.cn/problems/find-the-number-of-subsequences-with-equal-gcd/
 * 记忆化搜索、动态规划、自顶向下
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3336.%20Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD
 */
public class LT3336FindTheNumberOfSubsequencesWithEqualGcd {
    public int subsequencePairCount(int[] nums) {
        return new Method1.Solution().subsequencePairCount(nums);
    }

    public int subsequencePairCountV2(int[] nums) {
        return new Method2.Solution().subsequencePairCount(nums);
    }

    public int subsequencePairCountV3(int[] nums) {
        return new Method3.Solution().subsequencePairCount(nums);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 要统计两段不相交子序列 GCD 相等的方案。 $n,M ≤ 200$，按「下标、第一段 GCD、第二段 GCD」记忆化，状态约为 $n M^2$。 每个元素有三种去向：不选、进入第一段、进入第二段，GCD 用 $\gcd(nums[i], ·)$ 更新；空段的 GCD 约定为 $0$。 终点要求两段 GCD 相等。初始调用含两个空段，答案需减 $1$ 后再取模。 我们设计一个函数 $dfs(i, j, k)$，表示考虑数组下标 $0 \sim i$ 的元素，当前第一个子序列的 GCD 为 $j$、第二个子序列的 GCD 为 $k$ 时的方案数。约定空子序列的 GCD 为 $0$，且 $\gcd(x, 0) = x$。
     * 时间复杂度 O(nm^2 log m)，空间复杂度 O(nm^2)。其中 n 是数组长度， m 是数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private Integer[][][] f;
            private static final int MOD = 1_000_000_007;

            public int subsequencePairCount(int[] nums) {
                // 要统计两段不相交子序列 GCD 相等的方案。 n,M \le 200，按「下标、第一段 GCD、第二段 GCD」记忆化，状态约为 n M^2。 每个元素有三种去向：不选、进入第一段、进入第二段，GCD 用 \gcd(nums[i], \cdot) 更新；空段的 GCD 约定为 0。 终点要求两段 GCD 相等。初始调用含两个空段，答案需减 1 后再取模。
                this.nums = nums;
                int n = nums.length;
                int m = 0;
                for (int x : nums) {
                    if (x > m) m = x;
                }
                this.f = new Integer[n + 1][m + 1][m + 1];
                return (dfs(n, 0, 0) - 1 + MOD) % MOD;
            }

            private int dfs(int i, int j, int k) {
                if (i == 0) {
                    return j == k ? 1 : 0;
                }
                if (f[i][j][k] != null) {
                    // 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                int x = nums[i - 1];
                int res = ((dfs(i - 1, j, k) + dfs(i - 1, gcd(x, j), k)) % MOD + dfs(i - 1, j, gcd(x, k)))
                    % MOD;
                f[i][j][k] = res;
                return res;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 方法一的递归深度与三维缓存带来额外常数。同一转移可写成滚动数组：处理 $x$ 时用新表 $g$ 接收三种去向。 空间从 $O(n M^2)$ 降为 $O(M^2)$，且避免递归开销。答案仍为对角元之和减 $1$。 跳过 $f[j][k]=0$ 的格子，实际常数往往更小。 我们可以将方法一的记忆化搜索改写为递推形式。 定义 $f[j][k]$ 表示已处理当前元素后，第一个子序列 GCD 为 $j$、第二个子序列 GCD 为 $k$ 的方案数。初始时 $f[0][0] = 1$。
     * 时间复杂度 O(nm^2 log m)，空间复杂度 O(m^2)。其中 n 是数组长度， m 是数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int subsequencePairCount(int[] nums) {
                // 方法一的递归深度与三维缓存带来额外常数。同一转移可写成滚动数组：处理 x 时用新表 g 接收三种去向。 空间从 O(n M^2) 降为 O(M^2)，且避免递归开销。答案仍为对角元之和减 1。 跳过 f[j][k]=0 的格子，实际常数往往更小。
                final int MOD = 1_000_000_007;
                int m = 0;
                for (int x : nums) {
                    // 1. m 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    m = Math.max(m, x);
                }
                int[][] f = new int[m + 1][m + 1];
                f[0][0] = 1;
                for (int x : nums) {
                    int[][] g = new int[m + 1][m + 1];
                    for (int j = 0; j <= m; ++j) {
                        for (int k = 0; k <= m; ++k) {
                            if (f[j][k] == 0) {
                                continue;
                            }
                            int v = f[j][k];
                            g[j][k] = (g[j][k] + v) % MOD;
                            // 2. 样例 1 中，观察本行执行后 gj 的变化（节选）  1 → 2 → 2 → 1。
                            int gj = gcd(j, x), gk = gcd(k, x);
                            g[gj][k] = (g[gj][k] + v) % MOD;
                            g[j][gk] = (g[j][gk] + v) % MOD;
                        }
                    }
                    f = g;
                }
                long ans = 0;
                for (int i = 0; i <= m; ++i) {
                    // 3. 本轮对 ans 的贡献是 f[i][i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += f[i][i];
                }
                return (int) ((ans - 1 + MOD) % MOD);
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 3 · 自顶向下
     * 时间 O(n · max(nums)^2)，空间 O(n · max(nums)^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3336.%20Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD
     */
    public static class Method3 {
        public static class Solution {
          public int subsequencePairCount(int[] nums) {
            final int MOD = 1_000_000_007;
            final int n = nums.length;
            final int maxNum = Arrays.stream(nums).max().getAsInt();
            // dp[i][x][y] := number of disjoint pairs `seq1` and `seq2` of
            // nums[0..i - 1], where GCD(seq1) == x and GCD(seq2) == y
            int[][][] dp = new int[n + 1][maxNum + 1][maxNum + 1];
            dp[0][0][0] = 1;

            for (int i = 0; i < n; ++i)
              for (int x = 0; x <= maxNum; ++x)
                for (int y = 0; y <= maxNum; ++y) {
                  // 1. Skip nums[i].
                  dp[i + 1][x][y] += dp[i][x][y];
                  dp[i + 1][x][y] %= MOD;
                  // 2. Pick nums[i] in the first subsequence.
                  final int newX = gcd(x, nums[i]);
                  dp[i + 1][newX][y] += dp[i][x][y];
                  dp[i + 1][newX][y] %= MOD;
                  // 3. Pick nums[i] in the second subsequence.
                  final int newY = gcd(y, nums[i]);
                  dp[i + 1][x][newY] += dp[i][x][y];
                  dp[i + 1][x][newY] %= MOD;
                }

            int ans = 0;
            for (int g = 1; g <= maxNum; ++g) {
              // 本轮对 ans 的贡献是 dp[n][g][g]。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += dp[n][g][g];
              ans %= MOD;
            }
            return ans;
          }

          private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3336, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3336,\"name\":\"subsequencePairCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":10},{\"inputs\":[[10,20,30]],\"expected\":2},{\"inputs\":[[1,1,1,1]],\"expected\":50}]}";
}
