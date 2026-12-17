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
 * LeetCode 3403 · 从盒子中找出字典序最大的字符串 I / Find the Lexicographically Largest String From the Box I · Medium
 * 配套笔记  ../LT_3403_双指针_从盒子中找出字典序最大的字符串_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["dbca",2] → "dbc"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #925
 * https://leetcode.cn/problems/find-the-lexicographically-largest-string-from-the-box-i/
 * 枚举子串左端点
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3403.Find%20the%20Lexicographically%20Largest%20String%20From%20the%20Box%20I/README.md
 */
public class LT3403FindTheLexicographicallyLargestStringFromTheBoxI {
    public String answerString(String word, int numFriends) {
        return new Method1.Solution().answerString(word, numFriends);
    }

    /**
     * 解法 1 · 枚举子串左端点
     * 需要把 $word$ 切成 $numFriends$ 段非空子串，并取出其中字典序最大的一段。若 $numFriends=1$，整串就是唯一一段。 $n$ 通常不大，枚举所有合法切法会重复比较同一子串。真正决定字典序的是「左端点固定时，更长的子串不会更小」。 其余朋友至少各占一个字符，故以 $i$ 为左端的一段最长为 $n-(numFriends-1)$。枚举左端点，取该长度的切片，再在这些候选中取字典序最大者即可。 如果我们固定子字符串的左端点，那么子字符串越长，字典序越大。假设子字符串左端点为 $i$，剩余子字符串的最小长度为 $numFriends - 1$，那么子字符串的右端点可以取到 $min(n, i + n - (numFriends - 1))$，其中 $n$ 为字符串的长度。注意我们说的是左开右闭。 我们枚举所有可能的左端点，取出对应的子字符串，比较字典序，最终得到字典序最大的子字符串。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3403.Find%20the%20Lexicographically%20Largest%20String%20From%20the%20Box%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String answerString(String word, int numFriends) {
                // 需要把 word 切成 numFriends 段非空子串，并取出其中字典序最大的一段。若 numFriends=1，整串就是唯一一段。 n 通常不大，枚举所有合法切法会重复比较同一子串。真正决定字典序的是「左端点固定时，更长的子串不会更小」。 其余朋友至少各占一个字符，故以 i 为左端的一段最长为 n-(numFriends-1)。枚举左端点，取该长度的切片，再在这些候选中取字典序最大者即可。
                if (numFriends == 1) {
                    return word;
                }
                int n = word.length();
                String ans = "";
                for (int i = 0; i < n; ++i) {
                    String t = word.substring(i, Math.min(n, i + n - (numFriends - 1)));
                    if (ans.compareTo(t) < 0) {
                        ans = t;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3403.%20Find%20the%20Lexicographically%20Largest%20String%20From%20the%20Box%20I
     */
    public static class Method2 {
        public static class Solution {
          public String answerString(String word, int numFriends) {
            if (numFriends == 1)
              return word;
            final String s = lastSubstring(word);
            final int sz = word.length() - numFriends + 1;
            return s.substring(0, Math.min(s.length(), sz));
          }

          // Same as 1163. Last Substring in Lexicographical Order
          private String lastSubstring(String s) {
            int i = 0;
            int j = 1;
            int k = 0; // the number of the same letters of s[i..n) and s[j..n)

            while (j + k < s.length())
              if (s.charAt(i + k) == s.charAt(j + k)) {
                ++k;
              } else if (s.charAt(i + k) > s.charAt(j + k)) {
                // Skip s[j..j + k) and advance to s[j + k + 1] to find a possible
                // lexicographically larger substring since s[i..i + k) == s[j..j + k)
                // and s[i + k] > s[j + k).
                j = j + k + 1;
                k = 0;
              } else {
                // Skip s[i..i + k) and advance to s[i + k + 1] or s[j] to find a
                // possible lexicographically larger substring since
                // s[i..i + k) == s[j..j + k) and s[i + k] < s[j + k).
                // Note that it's unnecessary to explore s[i + k + 1..j) if
                // i + k + 1 < j since they are already explored by j.
                i = Math.max(i + k + 1, j);
                j = i + 1;
                k = 0;
              }

            return s.substring(i);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3403, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3403,\"name\":\"answerString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"dbca\",2],\"expected\":\"dbc\"},{\"inputs\":[\"gggg\",4],\"expected\":\"g\"}]}";
}
