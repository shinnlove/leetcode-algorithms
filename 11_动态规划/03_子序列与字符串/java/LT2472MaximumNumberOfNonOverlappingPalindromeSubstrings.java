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
 * 配套笔记  ../LT_2472_动态规划_不重叠回文子字符串的最大数目.md
 * 手算样例 1（参数列表 → 参考结果）  ["abaccdbbd",3] → 2
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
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
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        g[i][j] = s.charAt(i) == s.charAt(j) && g[i + 1][j - 1];
                    }
                }
                int[] f = new int[n + 1];
                for (int i = n - 1; i >= 0; --i) {
                    f[i] = f[i + 1];
                    for (int j = i + k - 1; j < n; ++j) {
                        if (g[i][j]) {
                            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.max(f[i], 1 + f[j + 1]);
                        }
                    }
                }
                // 3. 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0];
            }
        }
    }

    /**
     * 解法 2 · 递归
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

                // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 0 → 0 → 0。
                int res = dfs(s, k, i + 1);
                for (int j = i + k - 1; j < s.length(); j++) {
                    if (isPalindrome(s, i, j)) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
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
                    // 1. 需要交出的状态是 dp[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i];
                }

                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 0 → 0 → 0。
                int res = dfs(s, k, i + 1);
                for (int j = i + k - 1; j < s.length(); j++) {
                    if (isPalindrome(s, i, j)) {
                        // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, 1 + dfs(s, k, j + 1));
                    }
                }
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
