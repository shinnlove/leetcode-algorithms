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
 * LeetCode 72 · 编辑距离 / Edit Distance · Medium
 * 配套笔记  ../LT_0072_动态规划_编辑距离.md
 * 手算样例 1（参数列表 → 参考结果）  ["horse","ros"] → 3
 * 自测  插入、删除各消耗一侧的字符，替换会同时消耗两侧。一个串为空时只能逐个补齐或删除。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #42
 * https://leetcode.cn/problems/edit-distance/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0072.Edit%20Distance/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/edit-distance.md
 */
public class LT0072EditDistance {
    public int minDistance(String word1, String word2) {
        return new Method1.Solution().minDistance(word1, word2);
    }

    public int minDistanceV2(String word1, String word2) {
        return new Method2.Solution().minDistance(word1, word2);
    }

    public int minDistanceV3(String word1, String word2) {
        return new Method3.Solution().minDistance(word1, word2);
    }

    /**
     * 解法 1 · 动态规划
     * 把 $word1$ 变成 $word2$，每次只能插入、删除或替换一个字符。若在每个位置尝试三种操作并递归处理剩余部分，同一对前缀会被不同路径反复求解， $m, n ≤ 500$ 时时间无法接受。 同一对前缀的最少操作数与到达路径无关，因此可以按前缀长度递推。定义 $f[i][j]$ 为将 $word1$ 前 $i$ 个字符变成 $word2$ 前 $j$ 个字符的最少操作数：末尾字符相同则无需改动；否则三种操作分别对应删除、插入与替换，取最小值即可。空串到另一串只能全部删除或全部插入。按 $i$、 $j$ 递增填表， $f[m][n]$ 即为答案。 我们定义 $f[i][j]$ 表示将 $word1$ 的前 $i$ 个字符转换成 $word2$ 的前 $j$ 个字符所使用的最少操作数。初始时 $f[i][0] = i$, $f[0][j] = j$。其中 $i \in [1, m], j \in [0, n]$。 考虑 $f[i][j]$：
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 word1 和 word2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0072.Edit%20Distance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDistance(String word1, String word2) {
                // 把 word1 变成 word2，每次只能插入、删除或替换一个字符。若在每个位置尝试三种操作并递归处理剩余部分，同一对前缀会被不同路径反复求解， m, n \le 500 时时间无法接受。 同一对前缀的最少操作数与到达路径无关，因此可以按前缀长度递推。定义 f[i][j] 为将 word1 前 i 个字符变成 word2 前 j 个字符的最少操作数：末尾字符相同则无需改动；否则三种操作分别对应删除、插入与替换，取最小值即可。空串到另一串只能全部删除或全部插入。按 i、 j 递增填表， f[m][n] 即为答案。
                int m = word1.length(), n = word2.length();
                int[][] f = new int[m + 1][n + 1];
                for (int j = 1; j <= n; ++j) {
                    f[0][j] = j;
                }
                for (int i = 1; i <= m; ++i) {
                    f[i][0] = i;
                    for (int j = 1; j <= n; ++j) {
                        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                            f[i][j] = f[i - 1][j - 1];
                        } else {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i - 1][j], Math.min(f[i][j - 1], f[i - 1][j - 1])) + 1;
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
     * 以 dfs(0, 0, word1, word2, m, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This problem asks for the minimum number of operations required to convert `word1` into `word2`. The allowed operations are: - insert a character - delete a character - replace a character At any position in both strings, we compare characters at indices `i` and `j`. The recursive function represents: "What is the minimum number of operations needed to convert `word1[i:]` into `word2[j:]`?"
     * 时间: O(3 ^ {m + n}) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/edit-distance.md
     */
    public static class Method2 {
        public static class Solution {
            public int minDistance(String word1, String word2) {
                int m = word1.length(), n = word2.length();

                return dfs(0, 0, word1, word2, m, n);
            }

            private int dfs(int i, int j, String word1, String word2, int m, int n) {
                if (i == m) return n - j;
                if (j == n) return m - i;

                if (word1.charAt(i) == word2.charAt(j)) {
                    return dfs(i + 1, j + 1, word1, word2, m, n);
                }

                int res = Math.min(dfs(i + 1, j, word1, word2, m, n),
                                   dfs(i, j + 1, word1, word2, m, n));
                // 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 0 → 1。
                res = Math.min(res, dfs(i + 1, j + 1, word1, word2, m, n));
                return res + 1;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * This problem asks for the minimum number of edit operations required to convert `word1` into `word2`. The allowed operations are: - insert a character - delete a character - replace a character The recursive solution explores all possibilities, but many subproblems repeat. To optimize this, we use top-down dynamic programming (memoization). A state is uniquely defined by: - `i`: current index in `word1` - `j`: current index…
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/edit-distance.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;
            public int minDistance(String word1, String word2) {
                int m = word1.length(), n = word2.length();
                dp = new int[m][n];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        dp[i][j] = -1;
                    }
                }
                return dfs(0, 0, word1, word2, m, n);
            }

            private int dfs(int i, int j, String word1, String word2, int m, int n) {
                if (i == m) return n - j;
                if (j == n) return m - i;
                if (dp[i][j] != -1) return dp[i][j];

                if (word1.charAt(i) == word2.charAt(j)) {
                    dp[i][j] = dfs(i + 1, j + 1, word1, word2, m, n);
                } else {
                    int res = Math.min(dfs(i + 1, j, word1, word2, m, n),
                                    dfs(i, j + 1, word1, word2, m, n));
                    // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 1 → 1。
                    res = Math.min(res, dfs(i + 1, j + 1, word1, word2, m, n));
                    dp[i][j] = res + 1;
                }
                // 2. 需要交出的状态是 dp[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][j];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(72, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":72,\"name\":\"minDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"horse\",\"ros\"],\"expected\":3},{\"inputs\":[\"intention\",\"execution\"],\"expected\":5},{\"inputs\":[\"\",\"a\"],\"expected\":1}]}";
}
