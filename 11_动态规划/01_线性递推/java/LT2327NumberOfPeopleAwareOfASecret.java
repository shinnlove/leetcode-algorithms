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
 * LeetCode 2327 · 知道秘密的人数 / Number of People Aware of a Secret · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #1323
 * https://leetcode.cn/problems/number-of-people-aware-of-a-secret/
 * 差分数组、动态规划、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2327.Number%20of%20People%20Aware%20of%20a%20Secret/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2327.%20Number%20of%20People%20Aware%20of%20a%20Secret
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/300/c/2327.md
 */
public class LT2327NumberOfPeopleAwareOfASecret {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        return new Method1.Solution().peopleAwareOfSecret(n, delay, forget);
    }

    public int peopleAwareOfSecretV2(int n, int delay, int forget) {
        return new Method2.Solution().peopleAwareOfSecret(n, delay, forget);
    }

    public int peopleAwareOfSecretV3(int n, int delay, int forget) {
        return new Method3.Solution().peopleAwareOfSecret(n, delay, forget);
    }

    /**
     * 解法 1 · 差分数组
     * 每人在得知后的 $[delay, forget)$ 天内每天各传给一人，第 $forget$ 天遗忘。 $n ≤ 1000$，按天模拟可行。 用 $cnt[i]$ 记第 $i$ 天新知情的人数，他们会在后续区间内每天复制自身份数。差分数组 $d$ 记录「仍记得」的人数增减，前 $n$ 天的前缀和即答案。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2327.Number%20of%20People%20Aware%20of%20a%20Secret/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int peopleAwareOfSecret(int n, int delay, int forget) {
                final int mod = (int) 1e9 + 7;
                int m = (n << 1) + 10;
                long[] d = new long[m];
                long[] cnt = new long[m];
                cnt[1] = 1;
                for (int i = 1; i <= n; ++i) {
                    if (cnt[i] > 0) {
                        d[i] = (d[i] + cnt[i]) % mod;
                        d[i + forget] = (d[i + forget] - cnt[i] + mod) % mod;
                        int nxt = i + delay;
                        while (nxt < i + forget) {
                            cnt[nxt] = (cnt[nxt] + cnt[i]) % mod;
                            ++nxt;
                        }
                    }
                }
                long ans = 0;
                for (int i = 1; i <= n; ++i) {
                    ans = (ans + d[i]) % mod;
                }
                return (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2327.%20Number%20of%20People%20Aware%20of%20a%20Secret
     */
    public static class Method2 {
        public static class Solution {
          public int peopleAwareOfSecret(int n, int delay, int forget) {
            final int MOD = 1_000_000_007;
            long share = 0;
            // dp[i] := the number of people know the secret at day i
            int[] dp = new int[n]; // Maps day i to i + 1.
            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[0] = 1;

            for (int i = 1; i < n; ++i) {
              if (i - delay >= 0)
                share += dp[i - delay];
              if (i - forget >= 0)
                share -= dp[i - forget];
              share += MOD;
              share %= MOD;
              dp[i] = (int) share;
            }

            // People before day `n - forget - 1` already forget the secret.
            int ans = 0;
            for (int i = n - forget; i < n; ++i)
              ans = (ans + dp[i]) % MOD;
            return ans;
          }
        }
    }

    /**
     * 解法 3 · 前缀和
     * - 时间复杂度：$O(n)$。 - 空间复杂度：$O(n)$。 横看成岭侧成峰，对于 $known[j]$ 来说，它会被哪些 $known[i]$ 更新？ 根据 $i$ 和 $j$ 的关系 $$ i+delay≤ j≤ i+forget-1 $$ 解得 $$ j-forget +1 ≤ i≤ j - delay $$ 那么计算 $[j-forget + 1,j - delay]$ 的子数组和，就能直接得到 $known[j]$。 子数组和可以用前缀和优化，请看 原理讲解。
     * 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/300/c/2327.md
     */
    public static class Method3 {
        public static class Solution {
            public int peopleAwareOfSecret(int n, int delay, int forget) {
                final int MOD = 1_000_000_007;
                int[] sum = new int[n + 1]; // known 数组的前缀和
                sum[1] = 1;

                for (int j = 2; j <= n; j++) {
                    int known = (sum[Math.max(j - delay, 0)] - sum[Math.max(j - forget, 0)]) % MOD;
                    sum[j] = (sum[j - 1] + known) % MOD;
                }

                int ans = sum[n] - sum[Math.max(n - forget, 0)];
                return (ans % MOD + MOD) % MOD; // 保证答案非负
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2327, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2327,\"name\":\"peopleAwareOfSecret\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,2,4],\"expected\":5},{\"inputs\":[4,1,3],\"expected\":6}]}";
}
