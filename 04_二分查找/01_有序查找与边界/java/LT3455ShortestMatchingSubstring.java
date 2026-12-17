package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 3455 · 最短匹配子字符串 / Shortest Matching Substring · Hard
 * 配套笔记  ../LT_3455_二分查找_最短匹配子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["abaacbaecebce","ba*c*ce"] → 8
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1880
 * https://leetcode.cn/problems/shortest-matching-substring/
 * 题解实现、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3455.Shortest%20Matching%20Substring/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3455.%20Shortest%20Matching%20Substring
 */
public class LT3455ShortestMatchingSubstring {
    public int shortestMatchingSubstring(String s, String p) {
        return new Method1.Solution().shortestMatchingSubstring(s, p);
    }

    public int shortestMatchingSubstringV2(String s, String p) {
        return new Method2.Solution().shortestMatchingSubstring(s, p);
    }

    /**
     * 解法 1 · 逐项维护状态
     * $p$ 恰含两个 $*$，把模式拆成三段字面量 $a$、 $b$、 $c$。 $|s|,|p|≤ 10^5$，不能对每个起点做朴素匹配。 最短匹配由三段在 $s$ 中的出现位置决定：找到 $a$ 的一次出现后，在其右侧找最早的 $b$，再找最早的 $c$。 用 KMP 或 Z 函数预处理三段的全部出现下标，再对 $a$ 的每个出现做双指针推进 $b$、 $c$。长度取 $c$ 的右端减 $a$ 的左端，没有则返回 $-1$。
     * 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是 s 和 p 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3455.Shortest%20Matching%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shortestMatchingSubstring(String s, String p) {
                int star = p.indexOf('*');
                int star2 = p.indexOf('*', star + 1);
                String a = p.substring(0, star);
                String b = p.substring(star + 1, star2);
                String c = p.substring(star2 + 1);
                int[] A = starts(s, a);
                int[] B = starts(s, b);
                int[] C = starts(s, c);
                int ans = s.length() + 1;
                int j = 0, k = 0;
                for (int i : A) {
                    while (j < B.length && B[j] < i + a.length()) {
                        ++j;
                    }
                    if (j == B.length) {
                        break;
                    }
                    while (k < C.length && C[k] < B[j] + b.length()) {
                        ++k;
                    }
                    if (k == C.length) {
                        break;
                    }
                    // ans 是滚动维护的历史最小值。新候选 C[k] + c.length() - i 不能改进时保留原值。
                    ans = Math.min(ans, C[k] + c.length() - i);
                }
                return ans > s.length() ? -1 : ans;
            }

            private int[] starts(String s, String pat) {
                int n = s.length();
                if (pat.isEmpty()) {
                    int[] res = new int[n + 1];
                    for (int i = 0; i <= n; ++i) {
                        res[i] = i;
                    }
                    return res;
                }
                int m = pat.length();
                int[] lps = new int[m];
                for (int i = 1, len = 0; i < m;) {
                    if (pat.charAt(i) == pat.charAt(len)) {
                        lps[i++] = ++len;
                    } else if (len > 0) {
                        len = lps[len - 1];
                    } else {
                        ++i;
                    }
                }
                int[] tmp = new int[n];
                int cnt = 0;
                for (int i = 0, j = 0; i < n;) {
                    if (s.charAt(i) == pat.charAt(j)) {
                        ++i;
                        ++j;
                        if (j == m) {
                            tmp[cnt++] = i - m;
                            j = lps[j - 1];
                        }
                    } else if (j > 0) {
                        j = lps[j - 1];
                    } else {
                        ++i;
                    }
                }
                int[] res = new int[cnt];
                System.arraycopy(tmp, 0, res, 0, cnt);
                return res;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 时间 O(／s／ + ／p／)，空间 O(／s／ + ／p／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3455.%20Shortest%20Matching%20Substring
     */
    public static class Method2 {
        public static class Solution {
          public int shortestMatchingSubstring(String s, String p) {
            final String[] parts = split(p);
            final String a = parts[0];
            final String b = parts[1];
            final String c = parts[2];
            final int ns = s.length();
            final int na = a.length();
            final int nb = b.length();
            final int nc = c.length();
            int[] lpsA = getLPS(a + "#" + s);
            int[] lpsB = getLPS(b + "#" + s);
            int[] lpsC = getLPS(c + "#" + s);
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;

            for (int i = 0, j = 0, k = 0; i + nb + nc < ns; ++i) {
              while (i < ns && lpsA[na + 1 + i] != na)
                ++i;
              while (j < ns && (j < i + nb || lpsB[nb + 1 + j] != nb))
                ++j;
              while (k < ns && (k < j + nc || lpsC[nc + 1 + k] != nc))
                ++k;
              if (k == ns)
                break;
              // 2. ans 是滚动维护的历史最小值。新候选 k - i + na 不能改进时保留原值。
              ans = Math.min(ans, k - i + na);
            }

            return ans == Integer.MAX_VALUE ? -1 : ans;
          }

          // Returns the lps array, where lps[i] is the length of the longest prefix of
          // pattern[0..i] which is also a suffix of this substring.
          private int[] getLPS(String pattern) {
            int[] lps = new int[pattern.length()];
            for (int i = 1, j = 0; i < pattern.length(); ++i) {
              while (j > 0 && pattern.charAt(j) != pattern.charAt(i))
                j = lps[j - 1];
              if (pattern.charAt(i) == pattern.charAt(j))
                lps[i] = ++j;
            }
            return lps;
          }

          private String[] split(final String p) {
            final int i = p.indexOf('*');
            final int j = p.indexOf('*', i + 1);
            return new String[] {p.substring(0, i), p.substring(i + 1, j), p.substring(j + 1)};
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3455, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3455,\"name\":\"shortestMatchingSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abaacbaecebce\",\"ba*c*ce\"],\"expected\":8},{\"inputs\":[\"baccbaadbc\",\"cc*baa*adb\"],\"expected\":-1},{\"inputs\":[\"a\",\"**\"],\"expected\":0},{\"inputs\":[\"madlogic\",\"*adlogi*\"],\"expected\":6}]}";
}
