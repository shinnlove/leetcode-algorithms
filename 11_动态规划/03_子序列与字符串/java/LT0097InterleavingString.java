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
 * LeetCode 97 · 交错字符串 / Interleaving String · Medium
 * 配套笔记  ../LT_0097_动态规划_交错字符串.md
 * 两个源串顺序必须保留，状态是各取多少字符。
 * 手算样例 1（参数列表 → 参考结果）  ["aabcc","dbbca","aadbbcbcac"] → true
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #161
 * https://leetcode.cn/problems/interleaving-string/
 * 记忆化搜索、动态规划、滚动数组优化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0097.Interleaving%20String/README.md
 */
public class LT0097InterleavingString {
    public boolean isInterleave(String s1, String s2, String s3) {
        return new Method1.Solution().isInterleave(s1, s2, s3);
    }

    public boolean isInterleaveV2(String s1, String s2, String s3) {
        return new Method2.Solution().isInterleave(s1, s2, s3);
    }

    public boolean isInterleaveV3(String s1, String s2, String s3) {
        return new Method3.Solution().isInterleave(s1, s2, s3);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 交错串要求 $s_3$ 由 $s_1$、 $s_2$ 保序穿插而成，长度必须先相等。每一步从 $s_1$ 或 $s_2$ 取下一个字符，搜索树规模过大。 状态其实只有「 $s_1$ 用了几个、 $s_2$ 用了几个」：当前位置 $k = i + j$ 对 $s_3$ 是确定的。能否继续，取决于 $s_1[i]$ 或 $s_2[j]$ 是否等于 $s_3[k]$。对 $(i, j)$ 记忆化后，子问题个数为 $O(mn)$。 我们记字符串 $s_1$ 的长度为 $m$，字符串 $s_2$ 的长度为 $n$，如果 $m + n \neq |s_3|$，那么 $s_3$ 一定不是 $s_1$ 和 $s_2$ 的交错字符串，返回 `false`。 接下来，我们设计一个函数 $dfs(i, j)$，表示从 $s_1$ 的第 $i$ 个字符和 $s_2$ 的第 $j$ 个字符开始，能否交错组成 $s_3$ 的剩余部分。那么答案就是 $dfs(0, 0)$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 s_1 和 s_2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0097.Interleaving%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<List<Integer>, Boolean> f = new HashMap<>();
            private String s1;
            private String s2;
            private String s3;
            private int m;
            private int n;

            public boolean isInterleave(String s1, String s2, String s3) {
                // 交错串要求 s_3 由 s_1、 s_2 保序穿插而成，长度必须先相等。每一步从 s_1 或 s_2 取下一个字符，搜索树规模过大。 状态其实只有「 s_1 用了几个、 s_2 用了几个」：当前位置 k = i + j 对 s_3 是确定的。能否继续，取决于 s_1[i] 或 s_2[j] 是否等于 s_3[k]。对 (i, j) 记忆化后，子问题个数为 O(mn)。
                m = s1.length();
                n = s2.length();
                if (m + n != s3.length()) {
                    return false;
                }
                this.s1 = s1;
                this.s2 = s2;
                this.s3 = s3;
                return dfs(0, 0);
            }

            private boolean dfs(int i, int j) {
                if (i >= m && j >= n) {
                    return true;
                }
                List<Integer> key = Arrays.asList(i, j);
                if (f.containsKey(key)) {
                    return f.get(key);
                }
                int k = i + j;
                boolean ans = false;
                if (i < m && s1.charAt(i) == s3.charAt(k) && dfs(i + 1, j)) {
                    ans = true;
                }
                if (!ans && j < n && s2.charAt(j) == s3.charAt(k) && dfs(i, j + 1)) {
                    ans = true;
                }
                f.put(key, ans);
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一的递归已经给出转移。改成自底向上：令 $f[i][j]$ 表示 $s_1$ 前 $i$ 个与 $s_2$ 前 $j$ 个能否拼出 $s_3$ 前 $i+j$ 个。空串对空串为真，按 $i$、 $j$ 填表即可，避免递归栈。 我们可以将方法一中的记忆化搜索转化为动态规划。 定义 $f[i][j]$ 表示字符串 $s_1$ 的前 $i$ 个字符和字符串 $s_2$ 的前 $j$ 个字符是否能交错组成字符串 $s_3$ 的前 $i + j$ 个字符。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 s_1 和 s_2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0097.Interleaving%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isInterleave(String s1, String s2, String s3) {
                // 方法一的递归已经给出转移。改成自底向上：令 f[i][j] 表示 s_1 前 i 个与 s_2 前 j 个能否拼出 s_3 前 i+j 个。空串对空串为真，按 i、 j 填表即可，避免递归栈。
                int m = s1.length(), n = s2.length();
                if (m + n != s3.length()) {
                    return false;
                }
                boolean[][] f = new boolean[m + 1][n + 1];
                f[0][0] = true;
                for (int i = 0; i <= m; ++i) {
                    for (int j = 0; j <= n; ++j) {
                        int k = i + j - 1;
                        if (i > 0 && s1.charAt(i - 1) == s3.charAt(k)) {
                            f[i][j] = f[i - 1][j];
                        }
                        if (j > 0 && s2.charAt(j - 1) == s3.charAt(k)) {
                            f[i][j] |= f[i][j - 1];
                        }
                    }
                }
                // 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 3 · 滚动数组优化
     * 方法二仍用 $O(mn)$ 空间。进阶只要 $O(|s_2|)$ 额外空间。 $f[i][j]$ 只依赖上一行与本行左侧，一行滚动数组就能放下，对应题目要求的 $O(n)$ 空间。
     * 我们注意到，状态 f[i][j] 只和 f[i - 1][j]、 f[i][j - 1] 有关，因此可以使用滚动数组将空间复杂度优化到 O(n)。时间复杂度仍为 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0097.Interleaving%20String/README.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isInterleave(String s1, String s2, String s3) {
                // 方法二仍用 O(mn) 空间。进阶只要 O(|s_2|) 额外空间。 f[i][j] 只依赖上一行与本行左侧，一行滚动数组就能放下，对应题目要求的 O(n) 空间。
                int m = s1.length(), n = s2.length();
                if (m + n != s3.length()) {
                    return false;
                }
                boolean[] f = new boolean[n + 1];
                f[0] = true;
                for (int i = 0; i <= m; ++i) {
                    for (int j = 0; j <= n; ++j) {
                        int k = i + j - 1;
                        if (i > 0) {
                            f[j] &= s1.charAt(i - 1) == s3.charAt(k);
                        }
                        if (j > 0) {
                            f[j] |= (f[j - 1] & s2.charAt(j - 1) == s3.charAt(k));
                        }
                    }
                }
                // 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(97, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":97,\"name\":\"isInterleave\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aabcc\",\"dbbca\",\"aadbbcbcac\"],\"expected\":true},{\"inputs\":[\"aabcc\",\"dbbca\",\"aadbbbaccc\"],\"expected\":false},{\"inputs\":[\"\",\"\",\"\"],\"expected\":true}]}";
}
