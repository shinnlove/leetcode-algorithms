package com.shinnlove.springall.algorithm.leetcode.string_17.palindrome;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 5 · 最长回文子串 / Longest Palindromic Substring · Medium
 * 配套笔记  ../LT_0005_字符串专项_最长回文子串.md
 * 手算样例 1（参数列表 → 参考结果）  ["babad"] → "bab"
 * 自测  检查 aba 和 abba 两种中心。长度为 2 的子串没有内部字符，只比较两端即可。
 * 17_字符串专项 / 01_回文与中心扩展 · 全局 #7
 * https://leetcode.cn/problems/longest-palindromic-substring/
 * 动态规划、枚举回文中间点、Manacher 镜像复用回文半径
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0005.Longest%20Palindromic%20Substring/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/5.%20Longest%20Palindromic%20Substring
 */
public class LT0005LongestPalindromicSubstring {
    public String longestPalindrome(String s) {
        return new Method1.Solution().longestPalindrome(s);
    }

    public String longestPalindromeV2(String s) {
        return new Method2.Solution().longestPalindrome(s);
    }

    public String longestPalindromeV3(String s) {
        return new Method3.Solution().longestPalindrome(s);
    }

    /**
     * 解法 1 · 动态规划
     * 若枚举所有子串 $s[i..j]$ 再逐一判断是否回文，时间复杂度为 $O(n^3)$。 $n ≤ 10^3$，无法通过。 每个子串若都从两端重新比较，内层更短的区间会被反复判断。回文具有最优子结构： $s[i..j]$ 为回文，当且仅当两端字符相同且 $s[i+1..j-1]$ 已是回文；长度为 $1$ 的区间显然成立。 因此可以按区间依赖填表，而不必反复扫描。 $f[i][j]$ 依赖于更短的内层，枚举顺序须保证内层先算完；填表过程中记录当前最长回文的起点与长度即可。 我们定义 $f[i][j]$ 表示字符串 $s[i..j]$ 是否为回文串，初始时 $f[i][j] = true$。 接下来，我们定义变量 $k$ 和 $mx$，其中 $k$ 表示最长回文串的起始位置， $mx$ 表示最长回文串的长度。初始时 $k = 0$, $mx = 1$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0005.Longest%20Palindromic%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String longestPalindrome(String s) {
                // 若枚举所有子串 s[i..j] 再逐一判断是否回文，时间复杂度为 O(n^3)。 n \le 10^3，无法通过。 每个子串若都从两端重新比较，内层更短的区间会被反复判断。回文具有最优子结构： s[i..j] 为回文，当且仅当两端字符相同且 s[i+1..j-1] 已是回文；长度为 1 的区间显然成立。 因此可以按区间依赖填表，而不必反复扫描。 f[i][j] 依赖于更短的内层，枚举顺序须保证内层先算完；填表过程中记录当前最长回文的起点与长度即可。
                int n = s.length();
                boolean[][] f = new boolean[n][n];
                for (boolean[] g : f) {
                    Arrays.fill(g, true);
                }
                int k = 0, mx = 1;
                for (int i = n - 2; i >= 0; --i) {
                    for (int j = i + 1; j < n; ++j) {
                        f[i][j] = false;
                        if (s.charAt(i) == s.charAt(j)) {
                            // 1. 两端相等时只看内层。先算较大的左端 i+1，才能在这里复用已知结论。
                            f[i][j] = f[i + 1][j - 1];
                            // 2. 区间包括两个端点。只有长度刷新纪录时才需要替换起点。
                            if (f[i][j] && mx < j - i + 1) {
                                mx = j - i + 1;
                                k = i;
                            }
                        }
                    }
                }
                return s.substring(k, k + mx);
            }
        }
    }

    /**
     * 解法 2 · 枚举回文中间点
     * 方法一的时间复杂度已是 $O(n^2)$，但仍需 $O(n^2)$ 的二维表。判断某一区间是否回文时，实际只依赖内一层是否回文，不必保存整张表。 注意到回文关于中心对称：固定中心向两侧扩展，直到字符不等，即可得到该中心对应的最长回文。奇数长度与偶数长度的中心不同，需要同时枚举 $(i,i)$ 与 $(i,i+1)$，否则会遗漏形如 `"bb"` 的子串。扩展得到长度 $t$ 后，可由中心下标 $i$ 反推起点，额外空间降至 $O(1)$。 我们可以枚举回文中间点，向两边扩散，找到最长的回文串。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0005.Longest%20Palindromic%20Substring/README.md
     */
    public static class Method2 {
        public static class Solution {
            private String s;
            private int n;

            public String longestPalindrome(String s) {
                // 方法一的时间复杂度已是 O(n^2)，但仍需 O(n^2) 的二维表。判断某一区间是否回文时，实际只依赖内一层是否回文，不必保存整张表。 注意到回文关于中心对称：固定中心向两侧扩展，直到字符不等，即可得到该中心对应的最长回文。奇数长度与偶数长度的中心不同，需要同时枚举 (i,i) 与 (i,i+1)，否则会遗漏形如 "bb" 的子串。扩展得到长度 t 后，可由中心下标 i 反推起点，额外空间降至 O(1)。
                this.s = s;
                n = s.length();
                int start = 0, mx = 1;
                for (int i = 0; i < n; ++i) {
                    int a = f(i, i);
                    int b = f(i, i + 1);
                    int t = Math.max(a, b);
                    // 边界自测  令 mx 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (mx < t) {
                        mx = t;
                        start = i - ((t - 1) >> 1);
                    }
                }
                return s.substring(start, start + mx);
            }

            private int f(int l, int r) {
                while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                    --l;
                    ++r;
                }
                return r - l - 1;
            }
        }
    }

    /**
     * 解法 3 · Manacher 镜像复用回文半径
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/5.%20Longest%20Palindromic%20Substring
     */
    public static class Method3 {
        public static class Solution {
          public String longestPalindrome(String s) {
            if (s.isEmpty())
              return "";

            // (start, end) indices of the longest palindrome in s
            int[] indices = {0, 0};

            for (int i = 0; i < s.length(); ++i) {
              int[] indices1 = extend(s, i, i);
              if (indices1[1] - indices1[0] > indices[1] - indices[0])
                indices = indices1;
              if (i + 1 < s.length() && s.charAt(i) == s.charAt(i + 1)) {
                int[] indices2 = extend(s, i, i + 1);
                if (indices2[1] - indices2[0] > indices[1] - indices[0])
                  indices = indices2;
              }
            }

            return s.substring(indices[0], indices[1] + 1);
          }

          // Returns the (start, end) indices of the longest palindrome extended from
          // the substring s[i..j].
          private int[] extend(final String s, int i, int j) {
            for (; i >= 0 && j < s.length(); --i, ++j)
              if (s.charAt(i) != s.charAt(j))
                break;
            return new int[] {i + 1, j - 1};
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(5, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":5,\"name\":\"longestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"babad\"],\"expected\":\"bab\"},{\"inputs\":[\"cbbd\"],\"expected\":\"bb\"},{\"inputs\":[\"aab\"],\"expected\":\"aa\"},{\"inputs\":[\"bba\"],\"expected\":\"bb\"},{\"inputs\":[\"aaa\"],\"expected\":\"aaa\"},{\"inputs\":[\"baba\"],\"expected\":\"bab\"},{\"inputs\":[\"bcbaa\"],\"expected\":\"bcb\"},{\"inputs\":[\"aaaaaa\"],\"expected\":\"aaaaaa\"},{\"inputs\":[\"baaba\"],\"expected\":\"baab\"},{\"inputs\":[\"a\"],\"expected\":\"a\"},{\"inputs\":[\"abbcba\"],\"expected\":\"bcb\"},{\"inputs\":[\"caabbacbc\"],\"expected\":\"abba\"},{\"inputs\":[\"bbaaaacca\"],\"expected\":\"aaaa\"},{\"inputs\":[\"aaaaaac\"],\"expected\":\"aaaaaa\"},{\"inputs\":[\"aacacac\"],\"expected\":\"acaca\"},{\"inputs\":[\"ccababc\"],\"expected\":\"aba\"},{\"inputs\":[\"ab\"],\"expected\":\"a\"},{\"inputs\":[\"aabcba\"],\"expected\":\"abcba\"},{\"inputs\":[\"bcabbcc\"],\"expected\":\"bb\"},{\"inputs\":[\"baab\"],\"expected\":\"baab\"},{\"inputs\":[\"cacaaacca\"],\"expected\":\"caaac\"},{\"inputs\":[\"baabaa\"],\"expected\":\"aabaa\"},{\"inputs\":[\"abbc\"],\"expected\":\"bb\"},{\"inputs\":[\"aaacbaaab\"],\"expected\":\"baaab\"},{\"inputs\":[\"bbbcaa\"],\"expected\":\"bbb\"},{\"inputs\":[\"ababcbc\"],\"expected\":\"aba\"},{\"inputs\":[\"babba\"],\"expected\":\"abba\"},{\"inputs\":[\"abcba\"],\"expected\":\"abcba\"},{\"inputs\":[\"caba\"],\"expected\":\"aba\"},{\"inputs\":[\"ab\"],\"expected\":\"a\"},{\"inputs\":[\"acccaabac\"],\"expected\":\"accca\"},{\"inputs\":[\"cccabb\"],\"expected\":\"ccc\"},{\"inputs\":[\"ccaac\"],\"expected\":\"caac\"},{\"inputs\":[\"aabacba\"],\"expected\":\"aba\"},{\"inputs\":[\"abacdfgdcaba\"],\"expected\":\"aba\"}]}";
}
