package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;
import java.util.Arrays;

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
 * LeetCode 727 · 最小窗口子序列 / Minimum Window Subsequence · Hard
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1038
 * https://leetcode.cn/problems/minimum-window-subsequence/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0727.Minimum%20Window%20Subsequence/README.md
 */
public class LT0727MinimumWindowSubsequence {
    public String minWindow(String s1, String s2) {
        return new Method1.Solution().minWindow(s1, s2);
    }

    /**
     * 解法 1 · 动态规划
     * 在 $s_1$ 中找最短窗口，使其为 $s_2$ 的超序列。 $s_1$ 长至 $2× 10^4$、 $s_2$ 长至 $100$，枚举窗口再双指针匹配偏慢，也难以保证最短。 一旦匹配到 $s_2$ 的末字符，真正决定窗口长度的是「这个匹配从 $s_1$ 的哪一格开始」。把该起点随匹配进度传下去，即可在每个结束位置还原窗口。 $f[i][j]$ 表示 $s_1$ 前 $i$ 个字符匹配 $s_2$ 前 $j$ 个字符时的起点：字符相等则继承 $f[i-1][j-1]$（ $j=1$ 时起点就是 $i$），否则继承 $f[i-1][j]$。扫到 $f[i][n]>0$ 时更新最短区间。 我们定义 $f[i][j]$ 表示字符串 $s1$ 的前 $i$ 个字符包含字符串 $s2$ 的前 $j$ 个字符时的最短子串的起始位置，如果不存在则为 $0$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为字符串 s1 和 s2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0727.Minimum%20Window%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String minWindow(String s1, String s2) {
                // 在 s_1 中找最短窗口，使其为 s_2 的超序列。 s_1 长至 2\times 10^4、 s_2 长至 100，枚举窗口再双指针匹配偏慢，也难以保证最短。 一旦匹配到 s_2 的末字符，真正决定窗口长度的是「这个匹配从 s_1 的哪一格开始」。把该起点随匹配进度传下去，即可在每个结束位置还原窗口。 f[i][j] 表示 s_1 前 i 个字符匹配 s_2 前 j 个字符时的起点：字符相等则继承 f[i-1][j-1]（ j=1 时起点就是 i），否则继承 f[i-1][j]。扫到 f[i][n]>0 时更新最短区间。
                int m = s1.length(), n = s2.length();
                int[][] f = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                            f[i][j] = j == 1 ? i : f[i - 1][j - 1];
                        } else {
                            f[i][j] = f[i - 1][j];
                        }
                    }
                }
                int p = 0, k = m + 1;
                for (int i = 1; i <= m; ++i) {
                    if (s1.charAt(i - 1) == s2.charAt(n - 1) && f[i][n] > 0) {
                        int j = f[i][n] - 1;
                        if (i - j < k) {
                            k = i - j;
                            p = j;
                        }
                    }
                }
                return k > m ? "" : s1.substring(p, p + k);
            }
        }
    }


    /**
     * 解法 2 · 位掩码、动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return ans == INFINITY ? "" : S.substring(tail - ans, tail)` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_727.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * credit: https://github.com/lydxlx1/LeetCode/blob/master/src/_727.java
         */
        public String minWindow(String S, String T) {
            int[][] dp = new int[S.length() + 1][T.length() + 1];
            int INFINITY = 1 << 29;
            Arrays.fill(dp[0], INFINITY);
            // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[0][0] = 0;
            for (int i = 1; i <= S.length(); i++) {
                for (int j = 1; j <= T.length(); j++) {
                    dp[i][j] = dp[i - 1][j] + 1;
                    if (S.charAt(i - 1) == T.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    }
                }
            }
            int ans = INFINITY;
            int tail = -1;
            for (int i = 1; i <= S.length(); i++) {
                if (dp[i][T.length()] < ans) {
                    ans = dp[i][T.length()];
                    tail = i;
                }
            }
            return ans == INFINITY ? "" : S.substring(tail - ans, tail);
        }

        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 代码使用递归调用。与首解相比，省去二维状态表。 完整实现位于本题的 Java 文件。返回处 `return i == T.length()` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_727.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * This naive brute force results in TLE.
         */
        public String minWindow(String S, String T) {
            String result = S;
            for (int i = 0; i < S.length(); i++) {
                for (int j = i + T.length(); j <= S.length(); j++) {
                    String sub = S.substring(i, j);
                    if (sub.length() < result.length() && isSubsequence(T, sub)) {
                        result = sub;
                    }
                }
            }
            return result.equals(S) ? "" : result;
        }

        private boolean isSubsequence(String T, String sub) {
            int i = 0;
            for (int j = 0; i < T.length() && j < sub.length(); j++) {
                if (T.charAt(i) == sub.charAt(j)) {
                    i++;
                }
            }
            return i == T.length();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(727, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":727,\"name\":\"minWindow\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcdebdde\",\"bde\"],\"expected\":\"bcde\"},{\"inputs\":[\"jmeqksfrsdcmsiwvaovztaqenprpvnbstl\",\"u\"],\"expected\":\"\"}]}";
}
