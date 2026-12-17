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
 * LeetCode 1143 · 最长公共子序列 / Longest Common Subsequence · Medium
 * 配套笔记  ../LT_1143_动态规划_最长公共子序列.md
 * 两个字符串的最长公共子序列。
 * 手算样例 1（参数列表 → 参考结果）  ["abcde","ace"] → 3
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #72
 * https://leetcode.cn/problems/longest-common-subsequence/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1143.Longest%20Common%20Subsequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-common-subsequence.md
 */
public class LT1143LongestCommonSubsequence {
    public int longestCommonSubsequence(String text1, String text2) {
        return new Method1.Solution().longestCommonSubsequence(text1, text2);
    }

    public int longestCommonSubsequenceV2(String text1, String text2) {
        return new Method2.Solution().longestCommonSubsequence(text1, text2);
    }

    public int longestCommonSubsequenceV3(String text1, String text2) {
        return new Method3.Solution().longestCommonSubsequence(text1, text2);
    }

    /**
     * 解法 1 · 动态规划
     * 公共子序列不必连续，枚举所有子序列再匹配代价过高。 $f[i][j]$ 表示两串前缀的 LCS 长度：末字符相同则由 $f[i-1][j-1]$ 加一，否则取少用一侧字符的较大值。按前缀长度递推，每个格子只依赖更短前缀。 我们定义 $f[i][j]$ 表示 $text1$ 的前 $i$ 个字符和 $text2$ 的前 $j$ 个字符的最长公共子序列的长度。那么答案为 $f[m][n]$，其中 $m$ 和 $n$ 分别为 $text1$ 和 $text2$ 的长度。 如果 $text1$ 的第 $i$ 个字符和 $text2$ 的第 $j$ 个字符相同，则 $f[i][j] = f[i - 1][j - 1] + 1$；如果 $text1$ 的第 $i$ 个字符和 $text2$ 的第 $j$ 个字符不同，则 $f[i][j] = max(f[i - 1][j], f[i][j - 1])$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为 text1 和 text2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1143.Longest%20Common%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestCommonSubsequence(String text1, String text2) {
                // 公共子序列不必连续，枚举所有子序列再匹配代价过高。 f[i][j] 表示两串前缀的 LCS 长度：末字符相同则由 f[i-1][j-1] 加一，否则取少用一侧字符的较大值。按前缀长度递推，每个格子只依赖更短前缀。
                int m = text1.length(), n = text2.length();
                int[][] f = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                            f[i][j] = f[i - 1][j - 1] + 1;
                        } else {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                        }
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(text1, text2, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * A subsequence is a sequence derived by deleting some or no characters without changing the order of the remaining elements. To find the longest common subsequence (LCS) of two strings, we compare characters one by one. If the current characters match, they contribute to the LCS, and we move both pointers forward. If they don't match, we try skipping a character from either string and take the best result. This naturally lea…
     * 时间: O(2 ^ {m + n}) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-common-subsequence.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestCommonSubsequence(String text1, String text2) {
                return dfs(text1, text2, 0, 0);
            }

            private int dfs(String text1, String text2, int i, int j) {
                if (i == text1.length() || j == text2.length()) {
                    return 0;
                }
                if (text1.charAt(i) == text2.charAt(j)) {
                    return 1 + dfs(text1, text2, i + 1, j + 1);
                }
                return Math.max(dfs(text1, text2, i + 1, j),
                                dfs(text1, text2, i, j + 1));
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution recalculates the same subproblems many times. For example, `dfs(2, 3)` might be called from multiple branches. By storing results in a memo table, we avoid redundant work. This transforms the exponential solution into a polynomial one.
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-common-subsequence.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] memo;

            public int longestCommonSubsequence(String text1, String text2) {
                memo = new int[text1.length()][text2.length()];
                for (int i = 0; i < text1.length(); i++) {
                    for (int j = 0; j < text2.length(); j++) {
                        memo[i][j] = -1;
                    }
                }
                return dfs(text1, text2, 0, 0);
            }

            private int dfs(String text1, String text2, int i, int j) {
                if (i == text1.length() || j == text2.length()) {
                    return 0;
                }
                if (memo[i][j] != -1) {
                    // 1. 需要交出的状态是 memo[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][j];
                }
                if (text1.charAt(i) == text2.charAt(j)) {
                    memo[i][j] = 1 + dfs(text1, text2, i + 1, j + 1);
                } else {
                    // 2. 写入 memo[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    memo[i][j] = Math.max(dfs(text1, text2, i + 1, j),
                                          dfs(text1, text2, i, j + 1));
                }
                return memo[i][j];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1143, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1143,\"name\":\"longestCommonSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcde\",\"ace\"],\"expected\":3},{\"inputs\":[\"abc\",\"abc\"],\"expected\":3},{\"inputs\":[\"abc\",\"def\"],\"expected\":0}]}";
}
