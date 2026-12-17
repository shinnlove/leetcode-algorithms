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
 * LeetCode 516 · 最长回文子序列 / Longest Palindromic Subsequence · Medium
 * 11_动态规划 / 03_子序列与字符串 · 全局 #385
 * https://leetcode.cn/problems/longest-palindromic-subsequence/
 * 动态规划、动态规划 (Top Down)、动态规划 (自顶向下 Optimized)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0516.Longest%20Palindromic%20Subsequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindromic-subsequence.md
 */
public class LT0516LongestPalindromicSubsequence {
    public int longestPalindromeSubseq(String s) {
        return new Method1.Solution().longestPalindromeSubseq(s);
    }

    public int longestPalindromeSubseqV2(String s) {
        return new Method2.Solution().longestPalindromeSubseq(s);
    }

    public int longestPalindromeSubseqV3(String s) {
        return new Method3.Solution().longestPalindromeSubseq(s);
    }

    /**
     * 解法 1 · 动态规划
     * 最长回文子序列不是子串，不能只扩中心。枚举所有子序列再判断回文，数量过多。 设 $f[i][j]$ 为 $s[i..j]$ 的最长回文子序列长度。两端相等则由内段加 $2$，否则取丢掉左端或右端的较优者。按区间长度从短到长（代码中 $i$ 从右向左、 $j$ 向右）填表，保证转移依赖已算出。 $f[0][n-1]$ 即为答案。 我们定义 $f[i][j]$ 表示字符串 $s$ 的第 $i$ 个字符到第 $j$ 个字符之间的最长回文子序列的长度。初始时 $f[i][i] = 1$，其余位置的值均为 $0$。 如果 $s[i] = s[j]$，那么 $f[i][j] = f[i + 1][j - 1] + 2$；否则 $f[i][j] = max(f[i + 1][j], f[i][j - 1])$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0516.Longest%20Palindromic%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestPalindromeSubseq(String s) {
                // 最长回文子序列不是子串，不能只扩中心。枚举所有子序列再判断回文，数量过多。 设 f[i][j] 为 s[i..j] 的最长回文子序列长度。两端相等则由内段加 2，否则取丢掉左端或右端的较优者。按区间长度从短到长（代码中 i 从右向左、 j 向右）填表，保证转移依赖已算出。 f[0][n-1] 即为答案。
                int n = s.length();
                int[][] f = new int[n][n];
                for (int i = 0; i < n; ++i) {
                    f[i][i] = 1;
                }
                for (int i = n - 1; i >= 0; --i) {
                    for (int j = i + 1; j < n; ++j) {
                        if (s.charAt(i) == s.charAt(j)) {
                            f[i][j] = f[i + 1][j - 1] + 2;
                        } else {
                            f[i][j] = Math.max(f[i + 1][j], f[i][j - 1]);
                        }
                    }
                }
                return f[0][n - 1];
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (Top Down)
     * A palindrome reads the same forwards and backwards, so we can think of building one by expanding outward from a center. For each possible center (single character for odd length, between two characters for even length), we try to extend the palindrome by checking if the characters on both sides match. If the characters match, we include both in our subsequence and continue expanding. If they don't match, we have a choice: s…
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindromic-subsequence.md
     */
    public static class Method2 {
        public static class Solution {
            private int[][] dp;

            public int longestPalindromeSubseq(String s) {
                int n = s.length();
                dp = new int[n][n];

                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }

                for (int i = 0; i < n; i++) {
                    dfs(i, i, s);       // Odd length
                    dfs(i, i + 1, s);   // Even length
                }

                int maxLength = 0;
                for (int[] row : dp) {
                    for (int val : row) {
                        maxLength = Math.max(maxLength, val);
                    }
                }

                return maxLength;
            }

            private int dfs(int i, int j, String s) {
                if (i < 0 || j == s.length()) {
                    return 0;
                }
                if (dp[i][j] != -1) {
                    return dp[i][j];
                }

                if (s.charAt(i) == s.charAt(j)) {
                    int length = (i == j) ? 1 : 2;
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[i][j] = length + dfs(i - 1, j + 1, s);
                } else {
                    dp[i][j] = Math.max(dfs(i - 1, j, s), dfs(i, j + 1, s));
                }

                return dp[i][j];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下 Optimized)
     * Instead of expanding from centers, we can approach this problem by considering the entire string and shrinking inward. We define our subproblem as finding the longest palindromic subsequence within the substring from index `i` to index `j`. When the first and last characters match, they can both be part of our palindrome, so we add 2 and solve for the inner substring. When they don't match, one of them must be excluded, so …
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindromic-subsequence.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public int longestPalindromeSubseq(String s) {
                int n = s.length();
                dp = new int[n][n];

                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }

                return dfs(0, n - 1, s);
            }

            private int dfs(int i, int j, String s) {
                if (i > j) {
                    return 0;
                }
                if (i == j) {
                    return 1;
                }
                if (dp[i][j] != -1) {
                    return dp[i][j];
                }

                if (s.charAt(i) == s.charAt(j)) {
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[i][j] = dfs(i + 1, j - 1, s) + 2;
                } else {
                    dp[i][j] = Math.max(dfs(i + 1, j, s), dfs(i, j - 1, s));
                }

                return dp[i][j];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(516, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":516,\"name\":\"longestPalindromeSubseq\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"bbbab\"],\"expected\":4},{\"inputs\":[\"cbbd\"],\"expected\":2}]}";
}
