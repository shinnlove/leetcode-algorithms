package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 1044 · 最长重复子串 / Longest Duplicate Substring · Hard
 * 配套笔记  ../LT_1044_滑动窗口_最长重复子串.md
 * 答案长度二分，配合滚动哈希并处理碰撞。
 * 手算样例 1（参数列表 → 参考结果）  ["banana"] → "ana"
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #477
 * https://leetcode.cn/problems/longest-duplicate-substring/
 * 字符串哈希 + 二分查找、二分查找、哈希计数、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1044.Longest%20Duplicate%20Substring/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1044.%20Longest%20Duplicate%20Substring
 */
public class LT1044LongestDuplicateSubstring {
    public String longestDupSubstring(String s) {
        return new Method1.Solution().longestDupSubstring(s);
    }

    public String longestDupSubstringV2(String s) {
        return new Method2.Solution().longestDupSubstring(s);
    }

    /**
     * 解法 1 · 字符串哈希 + 二分查找
     * 枚举所有子串再放入集合判断重复， $n≤ 3× 10^4$ 时平方级不可行。若存在长为 $L$ 的重复子串，则更短的也存在，长度具有单调性。 对长度二分：检查函数把所有长为 $mid$ 的切片放入集合，一旦碰撞就返回该串。能找到则尝试更长，否则缩短。 实现直接用 Python 切片与哈希集合；二分过程中记下最后一次命中的串作为答案。 字符串哈希是把一个任意长度的字符串映射成一个非负整数，并且其冲突的概率几乎为 0。字符串哈希用于计算字符串哈希值，快速判断两个字符串是否相等。 取一固定值 BASE，把字符串看作是 BASE 进制数，并分配一个大于 0 的数值，代表每种字符。一般来说，我们分配的数值都远小于 BASE。例如，对于小写字母构成的字符串，可以令 a=1, b=2, ..., z=26。取一固定值 MOD，求出该 BASE 进制对 M 的余数，作为该字符串的 hash 值。
     * 时间复杂度 O(n log n)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1044.Longest%20Duplicate%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            private long[] p;
            private long[] h;

            public String longestDupSubstring(String s) {
                // 枚举所有子串再放入集合判断重复， n\le 3\times 10^4 时平方级不可行。若存在长为 L 的重复子串，则更短的也存在，长度具有单调性。 对长度二分：检查函数把所有长为 mid 的切片放入集合，一旦碰撞就返回该串。能找到则尝试更长，否则缩短。 实现直接用 Python 切片与哈希集合；二分过程中记下最后一次命中的串作为答案。
                int base = 131;
                int n = s.length();
                p = new long[n + 10];
                h = new long[n + 10];
                p[0] = 1;
                for (int i = 0; i < n; ++i) {
                    p[i + 1] = p[i] * base;
                    h[i + 1] = h[i] * base + s.charAt(i);
                }
                String ans = "";
                int left = 0, right = n;
                // 1. 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (left < right) {
                    int mid = (left + right + 1) >> 1;
                    String t = check(s, mid);
                    if (t.length() > 0) {
                        left = mid;
                        ans = t;
                    } else {
                        right = mid - 1;
                    }
                }
                return ans;
            }

            private String check(String s, int len) {
                int n = s.length();
                Set<Long> vis = new HashSet<>();
                for (int i = 1; i + len - 1 <= n; ++i) {
                    int j = i + len - 1;
                    long t = h[j] - h[i - 1] * p[j - i + 1];
                    if (vis.contains(t)) {
                        return s.substring(i - 1, j);
                    }
                    // 2. 样例 1 中，观察本行执行后 vis 的变化（节选）  [1694595] → [1694595,1679124] → [1900527,1694595,1679124] → [29080957612]。
                    vis.add(t);
                }
                return "";
            }
        }
    }

    /**
     * 解法 2 · 二分查找、哈希计数、双指针
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1044.%20Longest%20Duplicate%20Substring
     */
    public static class Method2 {
        public static class Solution {
          public String longestDupSubstring(String s) {
            final int n = s.length();
            int[] pows = new int[n];
            int bestStart = -1;
            int l = 1;
            int r = n;

            pows[0] = 1;
            for (int i = 1; i < n; ++i)
              pows[i] = (int) (pows[i - 1] * BASE % HASH);

            // 1. 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while (l < r) {
              final int m = (l + r) / 2;
              final int start = getStart(s, m, pows);
              if (start == -1) {
                r = m;
              } else {
                bestStart = start;
                l = m + 1;
              }
            }

            if (bestStart == -1)
              return "";
            if (getStart(s, l, pows) == -1)
              return s.substring(bestStart, bestStart + l - 1);
            return s.substring(bestStart, bestStart + l);
          }

          private static final long BASE = 26;
          private static final long HASH = 1_000_000_007;

          private static int val(char c) {
            return c - 'a';
          }

          // k := the length of the substring to be hashed
          private int getStart(final String s, int k, int[] pows) {
            Map<Long, List<Integer>> hashToStarts = new HashMap<>();
            long h = 0;

            // Compute the hash value of s[:k].
            for (int i = 0; i < k; ++i)
              h = (h * BASE % HASH + val(s.charAt(i))) % HASH;
            // 2. 样例 1 中，观察本行执行后 hashToStarts 的变化（节选）  {689:[]} → {465777:[]} → {17914:[]} → {17914:[]}。
            hashToStarts.put(h, new ArrayList<>());
            hashToStarts.get(h).add(0);

            // Compute the rolling hash by Rabin Karp.
            for (int i = k; i < s.length(); ++i) {
              final int startIndex = i - k + 1;
              h = ((h - (long) (pows[k - 1]) * val(s.charAt(i - k))) % HASH + HASH) % HASH;
              h = (h * BASE + val(s.charAt(i))) % HASH;
              if (hashToStarts.containsKey(h)) {
                final String currSub = s.substring(startIndex, startIndex + k);
                for (final int start : hashToStarts.get(h))
                  if (s.substring(start, start + k).equals(currSub))
                    return startIndex;
              }
              hashToStarts.put(h, new ArrayList<>());
              hashToStarts.get(h).add(startIndex);
            }

            return -1;
          }
        }
    }


    /**
     * 解法 3 · 哈希集合、计数表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1044_longest_duplicate_substring/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;
            private long[] hsh;
            private long[] pw;
            private final List[] cnt = new List[26];

            public String longestDupSubstring(String s) {
                int n = s.length();
                int base = 131;
                for (int i = 0; i < 26; i++) {
                    cnt[i] = new ArrayList<>();
                }
                hsh = new long[n + 1];
                pw = new long[n + 1];
                pw[0] = 1;
                for (int j = 1; j <= n; j++) {
                    hsh[j] = (hsh[j - 1] * base + s.charAt(j - 1)) % MOD;
                    pw[j] = pw[j - 1] * base % MOD;
                    cnt[s.charAt(j - 1) - 'a'].add(j - 1);
                }
                String ans = "";
                for (int i = 0; i < 26; i++) {
                    if (cnt[i].isEmpty()) {
                        continue;
                    }
                    List<Integer> idx = cnt[i];
                    Set<Long> set;
                    int lo = 1;
                    int hi = n - idx.get(0);
                    // 1. 当 lo 和 hi 指向同一位置，仍要处理这个位置。
                    while (lo <= hi) {
                        int len = (lo + hi) / 2;
                        set = new HashSet<>();
                        boolean found = false;
                        for (int nxt : idx) {
                            if (nxt + len <= n) {
                                // 2. 样例 1 中，观察本行执行后 substrHash 的变化（节选）  1679124 → 1679124 → 219965354 → 1694595。
                                long substrHash = getSubstrHash(nxt, nxt + len);
                                if (set.contains(substrHash)) {
                                    found = true;
                                    if (len + 1 > ans.length()) {
                                        ans = s.substring(nxt, nxt + len);
                                    }
                                    break;
                                }
                                set.add(substrHash);
                            }
                        }
                        if (found) {
                            lo = len + 1;
                        } else {
                            hi = len - 1;
                        }
                    }
                }
                return ans;
            }

            private long getSubstrHash(int l, int r) {
                return (hsh[r] - hsh[l] * pw[r - l] % MOD + MOD) % MOD;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1044, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1044,\"name\":\"longestDupSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"banana\"],\"expected\":\"ana\"},{\"inputs\":[\"abcd\"],\"expected\":\"\"}]}";
}
