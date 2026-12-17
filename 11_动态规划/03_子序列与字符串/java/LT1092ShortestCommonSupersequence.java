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
 * LeetCode 1092 · 最短公共超序列 / Shortest Common Supersequence  · Hard
 * 配套笔记  ../LT_1092_动态规划_最短公共超序列.md
 * 动态规划 + 构造：先求两个前缀的LCS长度。倒推时相同字符只取一次，不同字符沿LCS较大方向取对应字符；剩余前缀全部补入，再反转结果。
 * 手算样例 1（参数列表 → 参考结果）  ["abac","cab"] → "cabac"
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #641
 * https://leetcode.cn/problems/shortest-common-supersequence/
 * 动态规划 + 构造、动态规划 (自顶向下)、动态规划 (自顶向下) + Tracing
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1092.Shortest%20Common%20Supersequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-common-supersequence.md
 */
public class LT1092ShortestCommonSupersequence {
    public String shortestCommonSupersequence(String str1, String str2) {
        return new Method1.Solution().shortestCommonSupersequence(str1, str2);
    }

    public String shortestCommonSupersequenceV2(String str1, String str2) {
        return new Method2.Solution().shortestCommonSupersequence(str1, str2);
    }

    public String shortestCommonSupersequenceV3(String str1, String str2) {
        return new Method3.Solution().shortestCommonSupersequence(str1, str2);
    }

    /**
     * 解法 1 · 动态规划 + 构造
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 先求两个前缀的LCS长度。倒推时相同字符只取一次，不同字符沿LCS较大方向取对应字符；剩余前缀全部补入，再反转结果。 我们先用动态规划求出两个字符串的最长公共子序列，然后根据最长公共子序列构造出最短公共超序列。 定义 $f[i][j]$ 表示字符串 $str1$ 的前 $i$ 个字符和字符串 $str2$ 的前 $j$ 个字符的最长公共子序列的长度。状态转移方程如下： $$ f[i][j] = \begin{cases} 0 & i = 0 \text{ or } j = 0 \\ f[i - 1][j - 1] + 1 & str1[i - 1] = str2[j - 1] \\ max(f[i - 1][j], f[i][j - 1]) & str1[i - 1] \neq str2[j - 1] \end{cases} $$ 接下来我们基于 $f[i][j]$ 构造出最短公共超序列。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 str1 和 str2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1092.Shortest%20Common%20Supersequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String shortestCommonSupersequence(String str1, String str2) {
                // 先求两个前缀的LCS长度。倒推时相同字符只取一次，不同字符沿LCS较大方向取对应字符；剩余前缀全部补入，再反转结果。
                int m = str1.length(), n = str2.length();
                int[][] f = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                            f[i][j] = f[i - 1][j - 1] + 1;
                        } else {
                            // 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                        }
                    }
                }
                int i = m, j = n;
                StringBuilder ans = new StringBuilder();
                while (i > 0 || j > 0) {
                    if (i == 0) {
                        ans.append(str2.charAt(--j));
                    } else if (j == 0) {
                        ans.append(str1.charAt(--i));
                    } else {
                        if (f[i][j] == f[i - 1][j]) {
                            ans.append(str1.charAt(--i));
                        } else if (f[i][j] == f[i][j - 1]) {
                            ans.append(str2.charAt(--j));
                        } else {
                            ans.append(str1.charAt(--i));
                            --j;
                        }
                    }
                }
                return ans.reverse().toString();
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * 推演 cache[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * A supersequence must contain both strings as subsequences. The shortest one minimizes redundancy by sharing as many characters as possible between the two strings. This is directly related to the Longest Common Subsequence (LCS) problem. Using recursion with memoization, at each position we have a choice: if the characters match, we include it once and move both pointers. If they differ, we try including either character an…
     * 时间: O(n * m * min(n, m)) 空间: O(n * m * min(n, m))
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-common-supersequence.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Character>[][] cache;
            private int n, m;

            public String shortestCommonSupersequence(String str1, String str2) {
                n = str1.length();
                m = str2.length();
                cache = new ArrayList[n + 1][m + 1];

                List<Character> res = dfs(0, 0, str1, str2);
                StringBuilder sb = new StringBuilder();
                for (int k = res.size() - 1; k >= 0; k--) sb.append(res.get(k));
                return sb.toString();
            }

            private List<Character> dfs(int i, int j, String str1, String str2) {
                if (cache[i][j] != null) return cache[i][j];
                if (i == n) {
                    List<Character> res = new ArrayList<>();
                    for (int k = m - 1; k >= j; k--) {
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  [b] → [b,a] → [b]。
                        res.add(str2.charAt(k));
                    }
                    cache[i][j] = res;
                    return res;
                }
                if (j == m) {
                    List<Character> res = new ArrayList<>();
                    for (int k = n - 1; k >= i; k--) {
                        res.add(str1.charAt(k));
                    }
                    cache[i][j] = res;
                    return res;
                }

                List<Character> res;
                if (str1.charAt(i) == str2.charAt(j)) {
                    res = new ArrayList<>(dfs(i + 1, j + 1, str1, str2));
                    res.add(str1.charAt(i));
                } else {
                    List<Character> s1 = dfs(i + 1, j, str1, str2);
                    List<Character> s2 = dfs(i, j + 1, str1, str2);

                    if (s1.size() < s2.size()) {
                        res = new ArrayList<>(s1);
                        res.add(str1.charAt(i));
                    } else {
                        res = new ArrayList<>(s2);
                        res.add(str2.charAt(j));
                    }
                }

                cache[i][j] = res;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下) + Tracing
     * Building the actual string during recursion can be expensive due to string concatenation overhead. A more efficient approach is to first compute only the lengths using DP, then reconstruct the string by tracing back through the DP table. The DP table stores the length of the shortest supersequence from each state `(i, j)`. After filling the table, we trace from `(0, 0)` to the end, at each step deciding which character to i…
     * 时间: O(n * m) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-common-supersequence.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;
            private int n, m;

            public String shortestCommonSupersequence(String str1, String str2) {
                n = str1.length();
                m = str2.length();
                dp = new int[n + 1][m + 1];

                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }

                dfs(0, 0, str1, str2);

                return buildSCS(str1, str2);
            }

            private int dfs(int i, int j, String str1, String str2) {
                if (dp[i][j] != -1) return dp[i][j];
                if (i == n) return dp[i][j] = m - j;
                if (j == m) return dp[i][j] = n - i;

                if (str1.charAt(i) == str2.charAt(j)) {
                    dp[i][j] = 1 + dfs(i + 1, j + 1, str1, str2);
                } else {
                    // 1. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i][j] = 1 + Math.min(dfs(i + 1, j, str1, str2), dfs(i, j + 1, str1, str2));
                }
                // 2. 需要交出的状态是 dp[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][j];
            }

            private String buildSCS(String str1, String str2) {
                StringBuilder res = new StringBuilder();
                int i = 0, j = 0;

                while (i < n || j < m) {
                    if (i == n) {
                        res.append(str2.substring(j));
                        break;
                    }
                    if (j == m) {
                        res.append(str1.substring(i));
                        break;
                    }
                    if (str1.charAt(i) == str2.charAt(j)) {
                        res.append(str1.charAt(i));
                        i++;
                        j++;
                    } else if (dp[i + 1][j] < dp[i][j + 1]) {
                        res.append(str1.charAt(i));
                        i++;
                    } else {
                        res.append(str2.charAt(j));
                        j++;
                    }
                }

                return res.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1092, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1092,\"name\":\"shortestCommonSupersequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abac\",\"cab\"],\"expected\":\"cabac\"},{\"inputs\":[\"aaaaaaaa\",\"aaaaaaaa\"],\"expected\":\"aaaaaaaa\"}]}";
}
