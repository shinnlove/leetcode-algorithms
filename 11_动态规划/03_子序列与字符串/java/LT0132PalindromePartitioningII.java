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
 * LeetCode 132 · 分割回文串 II / Palindrome Partitioning II · Hard
 * 配套笔记  ../LT_0132_动态规划_分割回文串_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["aab"] → 1
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #532
 * https://leetcode.cn/problems/palindrome-partitioning-ii/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0132.Palindrome%20Partitioning%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning-ii.md
 */
public class LT0132PalindromePartitioningII {
    public int minCut(String s) {
        return new Method1.Solution().minCut(s);
    }

    public int minCutV2(String s) {
        return new Method2.Solution().minCut(s);
    }

    public int minCutV3(String s) {
        return new Method3.Solution().minCut(s);
    }

    /**
     * 解法 1 · 动态规划
     * 只要最少切几刀，不必列出方案。 $n≤ 2000$，回溯所有分割不可行。与上一题一样先预处理回文区间。 $f[i]$ 表示前缀 $s[0..i]$ 的最少刀数：枚举最后一个回文段 $s[j..i]$，由 $f[j-1]+1$ 转移；整段已是回文则 $0$ 刀。 我们先预处理得到字符串 $s$ 的每一个子串 $s[i..j]$ 是否为回文串，记录在二维数组 $g[i][j]$ 中，其中 $g[i][j]$ 表示子串 $s[i..j]$ 是否为回文串。 接下来，我们定义 $f[i]$ 表示字符串 $s[0..i-1]$ 的最少分割次数，初始时 $f[i]=i$。 接下来，我们考虑 $f[i]$ 如何进行状态转移。我们可以枚举上一个分割点 $j$，如果子串 $s[j..i]$ 是一个回文串，那么 $f[i]$ 就可以从 $f[j]$ 转移而来。如果 $j=0$，那么说明 $s[0..i]$ 本身就是一个回文串，此时不需要进行分割，即 $f[i]=0$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0132.Palindrome%20Partitioning%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCut(String s) {
                // 只要最少切几刀，不必列出方案。 n\le 2000，回溯所有分割不可行。与上一题一样先预处理回文区间。 f[i] 表示前缀 s[0..i] 的最少刀数：枚举最后一个回文段 s[j..i]，由 f[j-1]+1 转移；整段已是回文则 0 刀。
                int n = s.length();
                boolean[][] g = new boolean[n][n];
                for (boolean[] row : g) {
                    Arrays.fill(row, true);
                }
                for (int i = n - 1; i >= 0; --i) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        g[i][j] = s.charAt(i) == s.charAt(j) && g[i + 1][j - 1];
                    }
                }
                int[] f = new int[n];
                for (int i = 0; i < n; ++i) {
                    f[i] = i;
                }
                for (int i = 1; i < n; ++i) {
                    for (int j = 0; j <= i; ++j) {
                        if (g[j][i]) {
                            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.min(f[i], j > 0 ? 1 + f[j - 1] : 0);
                        }
                    }
                }
                // 3. 需要交出的状态是 f[n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n - 1];
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(s, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间: O(n * 2 ^ n) 空间: O(n) for the recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public int minCut(String s) {
                return dfs(s, 0) - 1;
            }

            private int dfs(String s, int i) {
                if (i == s.length()) {
                    return 0;
                }

                int res = s.length();
                for (int j = i; j < s.length(); j++) {
                    if (isPalindrome(s, i, j)) {
                        // res 是滚动维护的历史最小值。新候选 1 + dfs(s, j + 1) 不能改进时保留原值。
                        res = Math.min(res, 1 + dfs(s, j + 1));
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
     * 解法 3 · 动态规划 (自顶向下)
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-partitioning-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private Boolean[][] isPal;
            private int[] dp;

            public int minCut(String s) {
                int n = s.length();
                isPal = new Boolean[n][n];
                dp = new int[n];
                Arrays.fill(dp, -1);
                return dfs(s, 0) - 1;
            }

            private int dfs(String s, int i) {
                if (i == s.length()) {
                    return 0;
                }
                if (dp[i] != -1) {
                    // 1. 需要交出的状态是 dp[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i];
                }

                int res = s.length();
                for (int j = i; j < s.length(); j++) {
                    if (isPalindrome(s, i, j)) {
                        // 2. res 是滚动维护的历史最小值。新候选 1 + dfs(s, j + 1) 不能改进时保留原值。
                        res = Math.min(res, 1 + dfs(s, j + 1));
                    }
                }
                dp[i] = res;
                return res;
            }

            private boolean isPalindrome(String s, int l, int r) {
                if (l >= r) {
                    return true;
                }
                if (isPal[l][r] != null) {
                    // 3. 需要交出的状态是 isPal[l][r]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return isPal[l][r];
                }
                isPal[l][r] = s.charAt(l) == s.charAt(r) && isPalindrome(s, l + 1, r - 1);
                return isPal[l][r];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(132, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":132,\"name\":\"minCut\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aab\"],\"expected\":1},{\"inputs\":[\"a\"],\"expected\":0},{\"inputs\":[\"ab\"],\"expected\":1}]}";
}
