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
 * LeetCode 2472 · 不重叠回文子字符串的最大数目 / Maximum Number of Non-overlapping Palindrome Substrings · Hard
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1320
 * https://leetcode.cn/problems/maximum-number-of-non-overlapping-palindrome-substrings/
 * 预处理 + 动态规划、递归、动态规划 (自顶向下) - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2472.Maximum%20Number%20of%20Non-overlapping%20Palindrome%20Substrings/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
 */
public class LT2472MaximumNumberOfNonOverlappingPalindromeSubstrings {
    public int maxPalindromes(String s, int k) {
        return new Method1.Solution().maxPalindromes(s, k);
    }

    public int maxPalindromesV2(String s, int k) {
        return new Method2.Solution().maxPalindromes(s, k);
    }

    public int maxPalindromesV3(String s, int k) {
        return new Method3.Solution().maxPalindromes(s, k);
    }

    /**
     * 解法 1 · 预处理 + 动态规划
     * 要选出尽量多条长度至少为 $k$ 且互不重叠的回文子串。 $n ≤ 2000$，按切分方案搜索状态过多。子串是否回文可以先用区间 DP 在 $O(n^2)$ 内全部算好，记在 $g[i][j]$。剩下只是在这些合法区间里做不重叠选取：从位置 $i$ 出发，要么丢掉 $s[i]$，要么选一条以 $i$ 开头、长度至少为 $k$ 的回文再跳到它的右端点之后。从右往左填 $f[i]$，每个位置的决策只依赖更大的下标。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2472.Maximum%20Number%20of%20Non-overlapping%20Palindrome%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxPalindromes(String s, int k) {
                int n = s.length();
                boolean[][] g = new boolean[n][n];
                for (var row : g) {
                    Arrays.fill(row, true);
                }
                for (int i = n - 1; i >= 0; --i) {
                    for (int j = i + 1; j < n; ++j) {
                        g[i][j] = s.charAt(i) == s.charAt(j) && g[i + 1][j - 1];
                    }
                }
                int[] f = new int[n + 1];
                for (int i = n - 1; i >= 0; --i) {
                    f[i] = f[i + 1];
                    for (int j = i + k - 1; j < n; ++j) {
                        if (g[i][j]) {
                            f[i] = Math.max(f[i], 1 + f[j + 1]);
                        }
                    }
                }
                return f[0];
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 时间: O(n * 2 ^ n) 空间: O(n) for the recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxPalindromes(String s, int k) {
                return dfs(s, k, 0);
            }

            private int dfs(String s, int k, int i) {
                if (i == s.length()) {
                    return 0;
                }

                int res = dfs(s, k, i + 1);
                for (int j = i + k - 1; j < s.length(); j++) {
                    if (isPalindrome(s, i, j)) {
                        res = Math.max(res, 1 + dfs(s, k, j + 1));
                    }
                }
                return res;
            }

            private boolean isPalindrome(String s, int l, int r) {
                while (l < r) {
                    if (s.charAt(l) != s.charAt(r)) {
                        return false;
                    }
                    l++;
                    r--;
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下) - I
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 时间: O(n ^ 3) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
     */
    public static class Method3 {
        public static class Solution {
            private int[] dp;

            public int maxPalindromes(String s, int k) {
                dp = new int[s.length()];
                Arrays.fill(dp, -1);
                return dfs(s, k, 0);
            }

            private int dfs(String s, int k, int i) {
                if (i == s.length()) {
                    return 0;
                }
                if (dp[i] != -1) {
                    return dp[i];
                }

                int res = dfs(s, k, i + 1);
                for (int j = i + k - 1; j < s.length(); j++) {
                    if (isPalindrome(s, i, j)) {
                        res = Math.max(res, 1 + dfs(s, k, j + 1));
                    }
                }
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[i] = res;
                return res;
            }

            private boolean isPalindrome(String s, int l, int r) {
                while (l < r) {
                    if (s.charAt(l) != s.charAt(r)) {
                        return false;
                    }
                    l++;
                    r--;
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2472, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2472,\"name\":\"maxPalindromes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abaccdbbd\",3],\"expected\":2},{\"inputs\":[\"adbcda\",2],\"expected\":0}]}";
}
