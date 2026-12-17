package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 392 · 判断子序列 / Is Subsequence · Easy
 * 配套笔记  ../LT_0392_双指针_判断子序列.md
 * 只向前推进目标指针，判断子序列。
 * 手算样例 1（参数列表 → 参考结果）  ["abc","ahbgdc"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #106
 * https://leetcode.cn/problems/is-subsequence/
 * 双指针、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0392.Is%20Subsequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-subsequence.md
 */
public class LT0392IsSubsequence {
    public boolean isSubsequence(String s, String t) {
        return new Method1.Solution().isSubsequence(s, t);
    }

    public boolean isSubsequenceV2(String s, String t) {
        return new Method2.Solution().isSubsequence(s, t);
    }

    public boolean isSubsequenceV3(String s, String t) {
        return new Method3.Solution().isSubsequence(s, t);
    }

    /**
     * 解法 1 · 双指针
     * 判断 $s$ 是否为 $t$ 的子序列。对 $s$ 每个字符在 $t$ 中找下一个出现即可。双指针一次扫描。 $i$ 指向 $s$， $j$ 扫 $t$：相等则 $i$ 前进。 $i$ 走到末尾则是子序列。 我们定义两个指针 $i$ 和 $j$，分别指向字符串 $s$ 和 $t$ 的初始位置。每次我们比较两个指针指向的字符，如果相同，则两个指针同时右移；如果不同，则只有 $j$ 右移。当指针 $i$ 移动到字符串 $s$ 的末尾时，说明 $s$ 是 $t$ 的子序列。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 s 和 t 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0392.Is%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isSubsequence(String s, String t) {
                int m = s.length(), n = t.length();
                int i = 0, j = 0;
                while (i < m && j < n) {
                    if (s.charAt(i) == t.charAt(j)) {
                        ++i;
                    }
                    ++j;
                }
                return i == m;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * To check if `s` is a subsequence of `t`, we need to find all characters of `s` in `t` in the same order, though not necessarily contiguous. Recursively, we compare the current characters of both strings: if they match, we advance both pointers; if they do not match, we only advance the pointer in `t` to continue searching. The base cases are reaching the end of `s` (success) or the end of `t` before finishing `s` (failure).
     * 时间: O(n * m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-subsequence.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isSubsequence(String s, String t) {
                return rec(s, t, 0, 0);
            }

            private boolean rec(String s, String t, int i, int j) {
                if (i == s.length()) return true;
                if (j == t.length()) return false;
                if (s.charAt(i) == t.charAt(j)) {
                    return rec(s, t, i + 1, j + 1);
                }
                return rec(s, t, i, j + 1);
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution may recompute the same subproblems multiple times. By adding memoization, we cache the result for each `(i, j)` state so that each pair is computed at most once. This transforms the exponential worst case into a polynomial time solution while keeping the recursive structure intact.
     * 时间: O(n * m) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-subsequence.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isSubsequence(String s, String t) {
                int n = s.length(), m = t.length();
                int[][] memo = new int[n][m];
                for (int[] row : memo) {
                    Arrays.fill(row, -1);
                }
                return rec(s, t, 0, 0, memo);
            }

            private boolean rec(String s, String t, int i, int j, int[][] memo) {
                if (i == s.length()) return true;
                if (j == t.length()) return false;
                if (memo[i][j] != -1) return memo[i][j] == 1;
                if (s.charAt(i) == t.charAt(j)) {
                    memo[i][j] = rec(s, t, i + 1, j + 1, memo) ? 1 : 0;
                } else {
                    memo[i][j] = rec(s, t, i, j + 1, memo) ? 1 : 0;
                }
                return memo[i][j] == 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(392, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":392,\"name\":\"isSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"ahbgdc\"],\"expected\":true},{\"inputs\":[\"axc\",\"ahbgdc\"],\"expected\":false}]}";
}
