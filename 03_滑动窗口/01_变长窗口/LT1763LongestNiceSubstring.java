package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1763 · 最长的美好子字符串 / Longest Nice Substring · Easy
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1376
 * https://leetcode.cn/problems/longest-nice-substring/
 * 枚举 + 哈希表、枚举 + 位运算、哈希集合、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1763.%20Longest%20Nice%20Substring
 */
public class LT1763LongestNiceSubstring {
    public String longestNiceSubstring(String s) {
        return new Method1.Solution().longestNiceSubstring(s);
    }

    public String longestNiceSubstringV2(String s) {
        return new Method2.Solution().longestNiceSubstring(s);
    }

    public String longestNiceSubstringV3(String s) {
        return new Method3.Solution().longestNiceSubstring(s);
    }

    /**
     * 解法 1 · 枚举 + 哈希表
     * 美好子串要求每个出现的字母大小写都在。 $n$ 很小，可枚举全部子串。 固定左端 $i$，向右扩张并用集合记录字符；集合内每个字母的大小写都在且更长时更新答案。同长时保留先出现的那段。
     * 时间复杂度 O(n^2C)，空间复杂度 O(C)。其中 n 为字符串 s 的长度，而 C 为字符集的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String longestNiceSubstring(String s) {
                int n = s.length();
                int k = -1;
                int mx = 0;
                for (int i = 0; i < n; ++i) {
                    Set<Character> ss = new HashSet<>();
                    for (int j = i; j < n; ++j) {
                        ss.add(s.charAt(j));
                        boolean ok = true;
                        for (char a : ss) {
                            char b = (char) (a ^ 32);
                            if (!(ss.contains(a) && ss.contains(b))) {
                                ok = false;
                                break;
                            }
                        }
                        if (ok && mx < j - i + 1) {
                            mx = j - i + 1;
                            k = i;
                        }
                    }
                }
                return k == -1 ? "" : s.substring(k, k + mx);
            }
        }
    }

    /**
     * 解法 2 · 枚举 + 位运算
     * 方法一对每个窗口扫描集合判断大小写，多一个 $C$ 因子。字母只有 $26$ 对，可用两个位掩码分别记小写与大写，窗口合法当且仅当两掩码相等。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String longestNiceSubstring(String s) {
                int n = s.length();
                int k = -1;
                int mx = 0;
                for (int i = 0; i < n; ++i) {
                    int lower = 0, upper = 0;
                    for (int j = i; j < n; ++j) {
                        char c = s.charAt(j);
                        if (Character.isLowerCase(c)) {
                            lower |= 1 << (c - 'a');
                        } else {
                            upper |= 1 << (c - 'A');
                        }
                        if (lower == upper && mx < j - i + 1) {
                            mx = j - i + 1;
                            k = i;
                        }
                    }
                }
                return k == -1 ? "" : s.substring(k, k + mx);
            }
        }
    }

    /**
     * 解法 3 · 哈希集合、前缀和
     * 完整实现位于本题的 Java 文件。返回处 `return Character.isLowerCase(c) ? Character.toUpperCase(c) : Character.toLowerCase(c)` 给出了这一版最终取值的位置。
     * 时间 O(nlog n) \to O(n^2)，空间 O(nlog n) \to O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1763.%20Longest%20Nice%20Substring
     */
    public static class Method3 {
        public static class Solution {
          public String longestNiceSubstring(String s) {
            if (s.length() < 2)
              return "";

            Set<Character> seen = s.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());

            for (int i = 0; i < s.length(); ++i)
              if (!seen.contains(toggleCase(s.charAt(i)))) {
                final String prefix = longestNiceSubstring(s.substring(0, i));
                final String suffix = longestNiceSubstring(s.substring(i + 1));
                return prefix.length() >= suffix.length() ? prefix : suffix;
              }

            return s;
          }

          private char toggleCase(char c) {
            return Character.isLowerCase(c) ? Character.toUpperCase(c) : Character.toLowerCase(c);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1763, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1763,\"name\":\"longestNiceSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"YazaAay\"],\"expected\":\"aAa\"},{\"inputs\":[\"Bb\"],\"expected\":\"Bb\"},{\"inputs\":[\"c\"],\"expected\":\"\"},{\"inputs\":[\"dDzeE\"],\"expected\":\"dD\"}]}";
}
