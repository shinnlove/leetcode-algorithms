package com.shinnlove.springall.algorithm.leetcode.string_17.palindrome;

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
 * LeetCode 2484 · 统计回文子序列数目 / Count Palindromic Subsequences · Hard
 * 配套笔记  ../LT_2484_字符串专项_统计回文子序列数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["103301"] → 2
 * 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
 * 17_字符串专项 / 01_回文与中心扩展 · 全局 #1585
 * https://leetcode.cn/problems/count-palindromic-subsequences/
 * 枚举 + 计数、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2484.Count%20Palindromic%20Subsequences/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2484.%20Count%20Palindromic%20Subsequences
 */
public class LT2484CountPalindromicSubsequences {
    public int countPalindromes(String s) {
        return new Method1.Solution().countPalindromes(s);
    }

    public int countPalindromesV2(String s) {
        return new Method2.Solution().countPalindromes(s);
    }

    /**
     * 解法 1 · 枚举 + 计数
     * 长度为 $5$ 的回文子序列形如 $abxba$。 $n ≤ 10^4$、字符为数字，枚举中心 $i$ 与两端数字对 $(j,k)$，左侧 $jk$ 出现次数乘右侧 $jk$ 出现次数。 预处理前缀 $pre[i][j][k]$ 与后缀 $suf$：扫到数字 $v$ 时，对每个已出现的 $j$ 累加二元组 $(j,v)$。中心两侧相乘后取模。
     * 时间复杂度 O(100n)，空间复杂度 O(100n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2484.Count%20Palindromic%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int countPalindromes(String s) {
                int n = s.length();
                int[][][] pre = new int[n + 2][10][10];
                int[][][] suf = new int[n + 2][10][10];
                int[] t = new int[n];
                for (int i = 0; i < n; ++i) {
                    t[i] = s.charAt(i) - '0';
                }
                int[] c = new int[10];
                for (int i = 1; i <= n; ++i) {
                    int v = t[i - 1];
                    for (int j = 0; j < 10; ++j) {
                        for (int k = 0; k < 10; ++k) {
                            pre[i][j][k] = pre[i - 1][j][k];
                        }
                    }
                    for (int j = 0; j < 10; ++j) {
                        pre[i][j][v] += c[j];
                    }
                    // c 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    c[v]++;
                }
                c = new int[10];
                for (int i = n; i > 0; --i) {
                    int v = t[i - 1];
                    for (int j = 0; j < 10; ++j) {
                        for (int k = 0; k < 10; ++k) {
                            suf[i][j][k] = suf[i + 1][j][k];
                        }
                    }
                    for (int j = 0; j < 10; ++j) {
                        suf[i][j][v] += c[j];
                    }
                    c[v]++;
                }
                long ans = 0;
                for (int i = 1; i <= n; ++i) {
                    for (int j = 0; j < 10; ++j) {
                        for (int k = 0; k < 10; ++k) {
                            ans += (long) pre[i - 1][j][k] * suf[i + 1][j][k];
                            ans %= MOD;
                        }
                    }
                }
                return (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2484.%20Count%20Palindromic%20Subsequences
     */
    public static class Method2 {
        public static class Solution {
          public int countPalindromes(String s) {
            final int MOD = 1_000_000_007;
            final int PATTERN_SIZE = 5;
            long ans = 0;

            for (char a = '0'; a <= '9'; ++a)
              for (char b = '0'; b <= '9'; ++b) {
                char[] pattern = {a, b, '.', b, a};
                // dp[i] := the number of subsequences of pattern[i..n) in s, where
                // pattern[2] can be any character
                long[] dp = new long[PATTERN_SIZE + 1];
                dp[PATTERN_SIZE] = 1;
                for (final char c : s.toCharArray())
                  for (int i = 0; i < PATTERN_SIZE; ++i)
                    if (pattern[i] == '.' || pattern[i] == c)
                      dp[i] += dp[i + 1];
                ans += dp[0];
                ans %= MOD;
              }

            return (int) ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2484, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2484,\"name\":\"countPalindromes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"103301\"],\"expected\":2},{\"inputs\":[\"0000000\"],\"expected\":21},{\"inputs\":[\"9999900000\"],\"expected\":2}]}";
}
