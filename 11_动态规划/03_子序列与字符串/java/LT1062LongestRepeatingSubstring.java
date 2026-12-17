package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 1062 · 最长重复子串的长度 / Longest Repeating Substring · Medium
 * 配套笔记  ../LT_1062_动态规划_最长重复子串的长度.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd"] → 0
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1301
 * https://leetcode.cn/problems/longest-repeating-substring/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1062.Longest%20Repeating%20Substring/README.md
 */
public class LT1062LongestRepeatingSubstring {
    public int longestRepeatingSubstring(String s) {
        return new Method1.Solution().longestRepeatingSubstring(s);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 最长重复子串可用后缀数组或二分哈希， $n≤ 2000$ 时 $O(n^2)$ 的 DP 更直接。以不同位置 $i>j$ 结尾的公共后缀长度，在 $s[i]=s[j]$ 时比以 $i-1,j-1$ 结尾的长度多 $1$。 令 $f[i][j]$ 为该公共后缀长，枚举 $i$ 与 $j<i$，相等则转移并更新全局最大。 答案即最大的 $f[i][j]$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1062.Longest%20Repeating%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestRepeatingSubstring(String s) {
                int n = s.length();
                int[][] f = new int[n][n];
                int ans = 0;
                for (int i = 1; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (s.charAt(i) == s.charAt(j)) {
                            f[i][j] = 1 + (j > 0 ? f[i - 1][j - 1] : 0);
                            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, f[i][j]);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1062.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * My completely original solution, although kind of brute-force, on 1/20/2022.
         * Two pointer technique:
         * j starts from the right, i starts from the left,
         * as soon as we are able to find a repeated substring, we return.
         */
        public int longestRepeatingSubstring(String s) {
            Set<String> seen = new HashSet<>();
            for (int j = s.length() - 1; j > 0; j--) {
                for (int i = 0; i + j <= s.length(); i++) {
                    if (!seen.add(s.substring(i, i + j))) {
                        return j;
                    }
                }
                seen.clear();
            }
            return 0;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1062, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1062,\"name\":\"longestRepeatingSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\"],\"expected\":0},{\"inputs\":[\"abbaba\"],\"expected\":2},{\"inputs\":[\"aabcaabdaab\"],\"expected\":3}]}";
}
