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
 * LeetCode 1639 · 通过给定词典构造目标字符串的方案数 / Number of Ways to Form a Target String Given a Dictionary · Hard
 * 配套笔记  ../LT_1639_动态规划_通过给定词典构造目标字符串的方案数.md
 * 手算样例 1（参数列表 → 参考结果）  [["acca","bbbb","caca"],"aba"] → 6
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #949
 * https://leetcode.cn/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/
 * 预处理 + 记忆化搜索、预处理 + 动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-form-a-target-string-given-a-dictionary.md
 */
public class LT1639NumberOfWaysToFormATargetStringGivenADictionary {
    public int numWays(String[] words, String target) {
        return new Method1.Solution().numWays(words, target);
    }

    public int numWaysV2(String[] words, String target) {
        return new Method2.Solution().numWays(words, target);
    }

    public int numWaysV3(String[] words, String target) {
        return new Method3.Solution().numWays(words, target);
    }

    /**
     * 解法 1 · 预处理 + 记忆化搜索
     * 各单词等长，同一列的字母可以互换使用，列必须从左到右不降地选取。直接对单词做回溯会重复且超时。 先统计第 $j$ 列字母 $c$ 的出现次数 $cnt[j][c]$，问题化为：匹配 $target[i:]$ 且当前列号为 $j$。 记忆化 $dfs(i,j)$：可跳过第 $j$ 列，或用该列匹配 $target[i]$ 并乘上计数；边界为 $i$ 走完返回 $1$、 $j$ 走完返回 $0$。 我们注意到，字符串数组 $words$ 中的每一个字符串长度都相同，不妨记为 $n$，那么我们可以预处理出一个二维数组 $cnt$，其中 $cnt[j][c]$ 表示字符串数组 $words$ 中第 $j$ 个位置的字符 $c$ 的数量。 接下来，我们设计一个函数 $dfs(i, j)$，表示构造 $target[i,..]$ 且当前从 $words$ 中选取的字符位置为 $j$ 的方案数。那么答案就是 $dfs(0, 0)$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为字符串 target 的长度，而 n 为字符串数组 words 中每个字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private String target;
            private Integer[][] f;
            private int[][] cnt;
            private final int mod = (int) 1e9 + 7;

            public int numWays(String[] words, String target) {
                // 各单词等长，同一列的字母可以互换使用，列必须从左到右不降地选取。直接对单词做回溯会重复且超时。 先统计第 j 列字母 c 的出现次数 cnt[j][c]，问题化为：匹配 target[i:] 且当前列号为 j。 记忆化 dfs(i,j)：可跳过第 j 列，或用该列匹配 target[i] 并乘上计数；边界为 i 走完返回 1、 j 走完返回 0。
                m = target.length();
                n = words[0].length();
                f = new Integer[m][n];
                this.target = target;
                cnt = new int[n][26];
                for (String w : words) {
                    for (int j = 0; j < n; ++j) {
                        cnt[j][w.charAt(j) - 'a']++;
                    }
                }
                return dfs(0, 0);
            }

            private int dfs(int i, int j) {
                if (i >= m) {
                    return 1;
                }
                if (j >= n) {
                    return 0;
                }
                if (f[i][j] != null) {
                    // 1. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 0 → 0。
                long ans = dfs(i, j + 1);
                ans += 1L * dfs(i + 1, j + 1) * cnt[j][target.charAt(i) - 'a'];
                ans %= mod;
                return f[i][j] = (int) ans;
            }
        }
    }

    /**
     * 解法 2 · 预处理 + 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一按后缀填表，每个状态都读取更大的列号。同一选择也可以记成前缀：配完 $target$ 前 $i$ 个字符、只用前 $j$ 列的方案数。 不选第 $j-1$ 列则等于 $f[i][j-1]$，选用则是 $f[i-1][j-1]$ 乘上该列计数。初值 $f[0][·]=1$，按 $i$、 $j$ 从小到大填写即可。 与方法一类似，我们可以先预处理出一个二维数组 $cnt$，其中 $cnt[j][c]$ 表示字符串数组 $words$ 中第 $j$ 个位置的字符 $c$ 的数量。 接下来，我们定义 $f[i][j]$ 表示构造 $target$ 的前 $i$ 个字符，且当前是从 $words$ 中每个单词的前 $j$ 个字符中选取字符的方案数。那么答案就是 $f[m][n]$。初始时 $f[0][j] = 1$，其中 $0 ≤ j ≤ n$。 考虑 $f[i][j]$，其中 $i \gt 0$, $j \gt 0$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为字符串 target 的长度，而 n 为字符串数组 words 中每个字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numWays(String[] words, String target) {
                // 方法一按后缀填表，每个状态都读取更大的列号。同一选择也可以记成前缀：配完 target 前 i 个字符、只用前 j 列的方案数。 不选第 j-1 列则等于 f[i][j-1]，选用则是 f[i-1][j-1] 乘上该列计数。初值 f[0][\cdot]=1，按 i、 j 从小到大填写即可。
                int m = target.length();
                int n = words[0].length();
                final int mod = (int) 1e9 + 7;
                long[][] f = new long[m + 1][n + 1];
                Arrays.fill(f[0], 1);
                int[][] cnt = new int[n][26];
                for (String w : words) {
                    for (int j = 0; j < n; ++j) {
                        cnt[j][w.charAt(j) - 'a']++;
                    }
                }
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        f[i][j] = f[i][j - 1] + f[i - 1][j - 1] * cnt[j - 1][target.charAt(i - 1) - 'a'];
                        f[i][j] %= mod;
                    }
                }
                return (int) f[m][n];
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 推演 dp[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * The naive recursion is slow because we check every word at each step. We can precompute how many times each character appears at each column position. Then instead of iterating through all words, we simply multiply by the count of matching characters.
     * 时间: O(m * (n + N)) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-form-a-target-string-given-a-dictionary.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private int[][] dp;
            private int[][] cnt;

            public int numWays(String[] words, String target) {
                int n = target.length(), m = words[0].length();
                cnt = new int[m][26];

                for (String word : words) {
                    for (int i = 0; i < word.length(); i++) {
                        cnt[i][word.charAt(i) - 'a']++;
                    }
                }

                dp = new int[n + 1][m + 1];
                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }

                return dfs(0, 0, target, n, m);
            }

            private int dfs(int i, int k, String target, int n, int m) {
                if (i == n) return 1;
                if (k == m) return 0;
                if (dp[i][k] != -1) return dp[i][k];

                int c = target.charAt(i) - 'a';
                dp[i][k] = dfs(i, k + 1, target, n, m);  // Skip k position
                dp[i][k] = (int) ((dp[i][k] + (long) cnt[k][c] * dfs(i + 1, k + 1, target, n, m)) % MOD);
                // 需要交出的状态是 dp[i][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][k];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1639, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1639,\"name\":\"numWays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"acca\",\"bbbb\",\"caca\"],\"aba\"],\"expected\":6},{\"inputs\":[[\"abba\",\"baab\"],\"bab\"],\"expected\":4}]}";
}
