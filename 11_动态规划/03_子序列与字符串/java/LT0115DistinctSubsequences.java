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
 * LeetCode 115 · 不同的子序列 / Distinct Subsequences · Hard
 * 配套笔记  ../LT_0115_动态规划_不同的子序列.md
 * 求匹配成目标的方案数，来源字符可跳过。
 * 手算样例 1（参数列表 → 参考结果）  ["rabbbit","rabbit"] → 3
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #355
 * https://leetcode.cn/problems/distinct-subsequences/
 * 动态规划、动态规划优化、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0115.Distinct%20Subsequences/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subsequences.md
 */
public class LT0115DistinctSubsequences {
    public int numDistinct(String s, String t) {
        return new Method1.Solution().numDistinct(s, t);
    }

    public int numDistinctV2(String s, String t) {
        return new Method2.Solution().numDistinct(s, t);
    }

    public int numDistinctV3(String s, String t) {
        return new Method3.Solution().numDistinct(s, t);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 统计 $s$ 中有多少子序列等于 $t$。对每个位置选或不选， $s$ 与 $t$ 长度可达 $1000$，朴素递归会重复计算同一后缀对。 子问题只依赖「 $s$ 用了多长、 $t$ 匹配了多长」。 $f[i][j]$ 表示 $s$ 前 $i$ 个字符形成 $t$ 前 $j$ 个字符的方案数； $s$ 当前字符与 $t$ 对齐时可以多一条「用掉这对字符」的转移。空 $t$ 有且仅有一种空子序列。 我们定义 $f[i][j]$ 表示字符串 $s$ 的前 $i$ 个字符中，子序列构成字符串 $t$ 的前 $j$ 个字符的方案数。初始时 $f[i][0]=1$，其中 $i \in [0,m]$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0115.Distinct%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numDistinct(String s, String t) {
                // 统计 s 中有多少子序列等于 t。对每个位置选或不选， s 与 t 长度可达 1000，朴素递归会重复计算同一后缀对。 子问题只依赖「 s 用了多长、 t 匹配了多长」。 f[i][j] 表示 s 前 i 个字符形成 t 前 j 个字符的方案数； s 当前字符与 t 对齐时可以多一条「用掉这对字符」的转移。空 t 有且仅有一种空子序列。
                int m = s.length(), n = t.length();
                int[][] f = new int[m + 1][n + 1];
                for (int i = 0; i < m + 1; ++i) {
                    f[i][0] = 1;
                }
                for (int i = 1; i < m + 1; ++i) {
                    for (int j = 1; j < n + 1; ++j) {
                        f[i][j] = f[i - 1][j];
                        if (s.charAt(i - 1) == t.charAt(j - 1)) {
                            f[i][j] += f[i - 1][j - 1];
                        }
                    }
                }
                // 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 动态规划优化
     * 方法一的 $f[i][j]$ 只依赖上一行。压缩成一维后，内层必须从大到小更新 $j$，以免覆盖尚未使用的 $f[j-1]$。空间降为 $O(|t|)$。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * f[i][j] 只与上一行有关，因此可以去掉第一维。内层对 j 从大到小更新，避免覆盖还未使用的 f[j-1]，空间复杂度降为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0115.Distinct%20Subsequences/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numDistinct(String s, String t) {
                // 方法一的 f[i][j] 只依赖上一行。压缩成一维后，内层必须从大到小更新 j，以免覆盖尚未使用的 f[j-1]。空间降为 O(|t|)。
                int n = t.length();
                int[] f = new int[n + 1];
                f[0] = 1;
                for (char a : s.toCharArray()) {
                    for (int j = n; j > 0; --j) {
                        char b = t.charAt(j - 1);
                        if (a == b) {
                            f[j] += f[j - 1];
                        }
                    }
                }
                // 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(s, t, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This problem asks how many distinct subsequences of string `s` are equal to string `t`. A subsequence is formed by deleting some characters from `s` without changing the order of the remaining characters. At every position in `s`, we have a choice: - skip the current character in `s` - use the current character, but only if it matches the current character in `t` The recursive function represents: “How many ways can we form…
     * 时间: O(2 ^ m) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subsequences.md
     */
    public static class Method3 {
        public static class Solution {
            public int numDistinct(String s, String t) {
                if (t.length() > s.length()) {
                    return 0;
                }
                return dfs(s, t, 0, 0);
            }

            private int dfs(String s, String t, int i, int j) {
                if (j == t.length()) {
                    return 1;
                }
                if (i == s.length()) {
                    return 0;
                }

                int res = dfs(s, t, i + 1, j);
                if (s.charAt(i) == t.charAt(j)) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 1 → 1。
                    res += dfs(s, t, i + 1, j + 1);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(115, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":115,\"name\":\"numDistinct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"rabbbit\",\"rabbit\"],\"expected\":3},{\"inputs\":[\"babgbag\",\"bag\"],\"expected\":5}]}";
}
