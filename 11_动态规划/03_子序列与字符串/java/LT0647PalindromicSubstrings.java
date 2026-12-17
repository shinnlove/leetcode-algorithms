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
 * LeetCode 647 · 回文子串 / Palindromic Substrings · Medium
 * 配套笔记  ../LT_0647_动态规划_回文子串.md
 * 统计连续回文数量，每个中心分别扩展。
 * 手算样例 1（参数列表 → 参考结果）  ["abc"] → 3
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #361
 * https://leetcode.cn/problems/palindromic-substrings/
 * 从中心向两侧扩展回文串、Manacher 算法、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0647.Palindromic%20Substrings/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindromic-substrings.md
 */
public class LT0647PalindromicSubstrings {
    public int countSubstrings(String s) {
        return new Method1.Solution().countSubstrings(s);
    }

    public int countSubstringsV2(String s) {
        return new Method2.Solution().countSubstrings(s);
    }

    public int countSubstringsV3(String s) {
        return new Method3.Solution().countSubstrings(s);
    }

    /**
     * 解法 1 · 从中心向两侧扩展回文串
     * 统计回文子串个数。DP 填 $n^2$ 个区间位也能做，但只需计数、不必存表。 枚举 $2n-1$ 个中心（奇偶长度），向两侧扩展直到失配，每成功一步计一个回文。 我们可以枚举回文串的中心位置，然后向两侧扩展，统计回文串的数量。对于长度为 $n$ 的字符串，回文串的中心位置共有 $2n-1$ 个（包括奇数长度和偶数长度的回文串）。对于每个中心位置，我们向两侧扩展，直到不满足回文串的条件为止，统计回文串的数量。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0647.Palindromic%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countSubstrings(String s) {
                // 统计回文子串个数。DP 填 n^2 个区间位也能做，但只需计数、不必存表。 枚举 2n-1 个中心（奇偶长度），向两侧扩展直到失配，每成功一步计一个回文。
                int ans = 0;
                int n = s.length();
                for (int k = 0; k < n * 2 - 1; ++k) {
                    int i = k / 2, j = (k + 1) / 2;
                    while (i >= 0 && j < n && s.charAt(i) == s.charAt(j)) {
                        ++ans;
                        --i;
                        ++j;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Manacher 算法
     * 中心扩展最坏仍是 $O(n^2)$。Manacher 在插入分隔符后线性求出每个中心的臂长 $p[i]$，该中心贡献 $⌊ p[i]/2⌋$ 个回文。 在 Manacher 算法的计算过程中，用 $p[i]-1$ 表示以第 $i$ 位为中心的最大回文长度，以第 $i$ 位为中心的回文串数量为 $≤ft ⌈ \frac{p[i]-1}{2} \right ⌉$。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0647.Palindromic%20Substrings/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countSubstrings(String s) {
                // 中心扩展最坏仍是 O(n^2)。Manacher 在插入分隔符后线性求出每个中心的臂长 p[i]，该中心贡献 \lfloor p[i]/2\rfloor 个回文。
                StringBuilder sb = new StringBuilder("^#");
                for (char ch : s.toCharArray()) {
                    sb.append(ch).append('#');
                }
                String t = sb.append('$').toString();
                int n = t.length();
                int[] p = new int[n];
                int pos = 0, maxRight = 0;
                int ans = 0;
                for (int i = 1; i < n - 1; i++) {
                    p[i] = maxRight > i ? Math.min(maxRight - i, p[2 * pos - i]) : 1;
                    while (t.charAt(i - p[i]) == t.charAt(i + p[i])) {
                        p[i]++;
                    }
                    if (i + p[i] > maxRight) {
                        // 样例 1 中，观察本行执行后 maxRight 的变化（节选）  2 → 4 → 6 → 8。
                        maxRight = i + p[i];
                        pos = i;
                    }
                    ans += p[i] / 2;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 动态规划
     * 推演 dp[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * A substring `s[i..j]` is palindromic if: - The end characters match: `s[i] == s[j]` - The inside substring `s[i+1..j-1]` is also a palindrome (or the length is ≤ 2, which is always a palindrome if ends match) So instead of re-checking characters every time, we reuse previous results: - Store whether a substring is palindromic in a DP table - Build solutions for longer substrings using shorter ones
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindromic-substrings.md
     */
    public static class Method3 {
        public static class Solution {
            public int countSubstrings(String s) {
                int res = 0, n = s.length();
                boolean[][] dp = new boolean[n][n];

                for (int i = n - 1; i >= 0; i--) {
                    for (int j = i; j < n; j++) {
                        if (s.charAt(i) == s.charAt(j) &&
                            (j - i <= 2 || dp[i + 1][j - 1])) {

                            dp[i][j] = true;
                            // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3。
                            res++;
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(647, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":647,\"name\":\"countSubstrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\"],\"expected\":3},{\"inputs\":[\"aaa\"],\"expected\":6},{\"inputs\":[\"aab\"],\"expected\":4},{\"inputs\":[\"bba\"],\"expected\":4},{\"inputs\":[\"aaa\"],\"expected\":6},{\"inputs\":[\"baba\"],\"expected\":6},{\"inputs\":[\"bcbaa\"],\"expected\":7},{\"inputs\":[\"aaaaaa\"],\"expected\":21},{\"inputs\":[\"baaba\"],\"expected\":8},{\"inputs\":[\"a\"],\"expected\":1},{\"inputs\":[\"abbcba\"],\"expected\":8},{\"inputs\":[\"caabbacbc\"],\"expected\":13},{\"inputs\":[\"bbaaaacca\"],\"expected\":18},{\"inputs\":[\"aaaaaac\"],\"expected\":22},{\"inputs\":[\"aacacac\"],\"expected\":14},{\"inputs\":[\"ccababc\"],\"expected\":10},{\"inputs\":[\"ab\"],\"expected\":2},{\"inputs\":[\"aabcba\"],\"expected\":9},{\"inputs\":[\"bcabbcc\"],\"expected\":9},{\"inputs\":[\"baab\"],\"expected\":6},{\"inputs\":[\"cacaaacca\"],\"expected\":17},{\"inputs\":[\"baabaa\"],\"expected\":11},{\"inputs\":[\"abbc\"],\"expected\":5},{\"inputs\":[\"aaacbaaab\"],\"expected\":16},{\"inputs\":[\"bbbcaa\"],\"expected\":10},{\"inputs\":[\"ababcbc\"],\"expected\":11},{\"inputs\":[\"babba\"],\"expected\":8},{\"inputs\":[\"abcba\"],\"expected\":7},{\"inputs\":[\"caba\"],\"expected\":5},{\"inputs\":[\"ab\"],\"expected\":2},{\"inputs\":[\"acccaabac\"],\"expected\":15},{\"inputs\":[\"cccabb\"],\"expected\":10},{\"inputs\":[\"ccaac\"],\"expected\":8},{\"inputs\":[\"aabacba\"],\"expected\":9}]}";
}
