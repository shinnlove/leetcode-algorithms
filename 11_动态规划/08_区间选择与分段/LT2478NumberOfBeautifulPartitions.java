package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 2478 · 完美分割的方案数 / Number of Beautiful Partitions · Hard
 * 11_动态规划 / 08_区间选择与分段 · 全局 #1993
 * https://leetcode.cn/problems/number-of-beautiful-partitions/
 * 动态规划、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2478.Number%20of%20Beautiful%20Partitions/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2478.%20Number%20of%20Beautiful%20Partitions
 */
public class LT2478NumberOfBeautifulPartitions {
    public int beautifulPartitions(String s, int k, int minLength) {
        return new Method1.Solution().beautifulPartitions(s, k, minLength);
    }

    public int beautifulPartitionsV2(String s, int k, int minLength) {
        return new Method2.Solution().beautifulPartitions(s, k, minLength);
    }

    /**
     * 解法 1 · 动态规划
     * 每段必须以质数数字开头、非质数结尾，长度至少 $minLength$，共 $k$ 段。 $n ≤ 1000$，令 $f[i][j]$ 为前 $i$ 个字符分成 $j$ 段的方案。仅当 $s[i-1]$ 可作段尾时， $f[i][j]$ 等于此前合法段尾的 $f[·][j-1]$ 之和。 用前缀和 $g$ 把求和变成 $g[i-minLength][j-1]$。首字符非质数或末字符为质数则无解。
     * 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 和 k 分别是字符串 s 的长度和分割的段数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2478.Number%20of%20Beautiful%20Partitions/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int beautifulPartitions(String s, int k, int minLength) {
                int n = s.length();
                if (!prime(s.charAt(0)) || prime(s.charAt(n - 1))) {
                    return 0;
                }
                int[][] f = new int[n + 1][k + 1];
                int[][] g = new int[n + 1][k + 1];
                f[0][0] = 1;
                g[0][0] = 1;
                final int mod = (int) 1e9 + 7;
                for (int i = 1; i <= n; ++i) {
                    if (i >= minLength && !prime(s.charAt(i - 1)) && (i == n || prime(s.charAt(i)))) {
                        for (int j = 1; j <= k; ++j) {
                            f[i][j] = g[i - minLength][j - 1];
                        }
                    }
                    for (int j = 0; j <= k; ++j) {
                        g[i][j] = (g[i - 1][j] + f[i][j]) % mod;
                    }
                }
                return f[n][k];
            }

            private boolean prime(char c) {
                return c == '2' || c == '3' || c == '5' || c == '7';
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return c == '2' || c == '3' || c == '5' || c == '7'` 给出了这一版最终取值的位置。
     * 时间 O(nk)，空间 O(nk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2478.%20Number%20of%20Beautiful%20Partitions
     */
    public static class Method2 {
        public static class Solution {
          public int beautifulPartitions(String s, int k, int minLength) {
            if (!isPrime(s.charAt(0)) || isPrime(s.charAt(s.length() - 1)))
              return 0;
            Integer[][] mem = new Integer[s.length()][k];
            return beautifulPartitions(s, minLength, k - 1, minLength, mem);
          }

          private static final int MOD = 1_000_000_007;

          // Returns the number of beautiful partitions of s[i..n) with k bars (|) left.
          private int beautifulPartitions(final String s, int i, int k, int minLength, Integer[][] mem) {
            if (i <= s.length() && k == 0)
              return 1;
            if (i >= s.length())
              return 0;
            if (mem[i][k] != null)
              return mem[i][k];

            // Don't split between s[i - 1] and s[i].
            int ans = beautifulPartitions(s, i + 1, k, minLength, mem) % MOD;

            // Split between s[i - 1] and s[i].
            if (isPrime(s.charAt(i)) && !isPrime(s.charAt(i - 1)))
              ans += beautifulPartitions(s, i + minLength, k - 1, minLength, mem);

            return mem[i][k] = ans % MOD;
          }

          private boolean isPrime(char c) {
            return c == '2' || c == '3' || c == '5' || c == '7';
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2478, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2478,\"name\":\"beautifulPartitions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"23542185131\",3,2],\"expected\":3},{\"inputs\":[\"23542185131\",3,3],\"expected\":1},{\"inputs\":[\"3312958\",3,1],\"expected\":1}]}";
}
