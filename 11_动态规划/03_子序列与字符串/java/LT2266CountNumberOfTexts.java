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
 * LeetCode 2266 · 统计打字方案数 / Count Number of Texts · Medium
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1628
 * https://leetcode.cn/problems/count-number-of-texts/
 * 分组 + 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
 */
public class LT2266CountNumberOfTexts {
    public int countTexts(String pressedKeys) {
        return new Method1.Solution().countTexts(pressedKeys);
    }

    /**
     * 解法 1 · 分组 + 动态规划
     * 连续相同按键可分成若干长度不超过该键字母数的段，求解码方案数。 $n ≤ 10^5$，按整串搜索不可行。不同字符的段互相独立，方案数相乘。一段长度为 $m$ 的相同按键，等价于爬楼梯：普通键一步 $1..3$，键 $7$、 $9$ 一步 $1..4$。 预先打表 $f[i]$、 $g[i]$ 到 $10^5$，再按 $groupby$ 分段相乘取模。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 pressedKeys 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int N = 100010;
            private static final int MOD = (int) 1e9 + 7;
            private static long[] f = new long[N];
            private static long[] g = new long[N];
            static {
                f[0] = f[1] = 1;
                f[2] = 2;
                f[3] = 4;
                g[0] = g[1] = 1;
                g[2] = 2;
                g[3] = 4;
                for (int i = 4; i < N; ++i) {
                    f[i] = (f[i - 1] + f[i - 2] + f[i - 3]) % MOD;
                    g[i] = (g[i - 1] + g[i - 2] + g[i - 3] + g[i - 4]) % MOD;
                }
            }

            public int countTexts(String pressedKeys) {
                long ans = 1;
                for (int i = 0, n = pressedKeys.length(); i < n; ++i) {
                    char c = pressedKeys.charAt(i);
                    int j = i;
                    while (j + 1 < n && pressedKeys.charAt(j + 1) == c) {
                        ++j;
                    }
                    int cnt = j - i + 1;
                    ans = c == '7' || c == '9' ? ans * g[cnt] : ans * f[cnt];
                    ans %= MOD;
                    i = j;
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return true` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2266.%20Count%20Number%20of%20Texts
     */
    public static class Method2 {
        public static class Solution {
          public int countTexts(String pressedKeys) {
            final int MOD = 1_000_000_007;
            final int n = pressedKeys.length();
            // dp[i] := the number of possible text messages of pressedKeys[i..n)
            long[] dp = new long[n + 1];
            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[n] = 1; // ""

            for (int i = n - 1; i >= 0; --i) {
              dp[i] = dp[i + 1];
              if (isSame(pressedKeys, i, 2))
                dp[i] += dp[i + 2];
              if (isSame(pressedKeys, i, 3))
                dp[i] += dp[i + 3];
              if ((pressedKeys.charAt(i) == '7' || pressedKeys.charAt(i) == '9') &&
                  isSame(pressedKeys, i, 4))
                dp[i] += dp[i + 4];
              dp[i] %= MOD;
            }

            return (int) dp[0];
          }

          // Returns true if s[i..i + k) are the same digits.
          private boolean isSame(final String s, int i, int k) {
            if (i + k > s.length())
              return false;
            for (int j = i + 1; j < i + k; ++j)
              if (s.charAt(j) != s.charAt(i))
                return false;
            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2266, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2266,\"name\":\"countTexts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"22233\"],\"expected\":8},{\"inputs\":[\"222222222222222222222222222222222222\"],\"expected\":82876089}]}";
}
