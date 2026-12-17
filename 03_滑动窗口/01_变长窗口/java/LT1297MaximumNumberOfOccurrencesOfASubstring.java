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
 * LeetCode 1297 · 子串的最大出现次数 / Maximum Number of Occurrences of a Substring · Medium
 * 配套笔记  ../LT_1297_滑动窗口_子串的最大出现次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["aababcaab",2,3,4] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1084
 * https://leetcode.cn/problems/maximum-number-of-occurrences-of-a-substring/
 * 哈希表 + 枚举、滑动窗口 + 字符串哈希
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
 */
public class LT1297MaximumNumberOfOccurrencesOfASubstring {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        return new Method1.Solution().maxFreq(s, maxLetters, minSize, maxSize);
    }

    public int maxFreqV2(String s, int maxLetters, int minSize, int maxSize) {
        return new Method2.Solution().maxFreq(s, maxLetters, minSize, maxSize);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 满足字母种类与长度约束的子串中，出现次数最大者。更长的合法串若出现 $t$ 次，其长度为 $minSize$ 的前缀也至少出现 $t$ 次，故只需统计长度为 $minSize$ 且字母种类不超过 $maxLetters$ 的子串。 $n ≤ 10^5$、 $minSize ≤ 26$，枚举所有该长窗口并用集合判种类，哈希表计数取最大。
     * 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 和 m 分别为字符串 s 的长度以及 minSize 的大小。本题中 m 不超过 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
                int ans = 0;
                Map<String, Integer> cnt = new HashMap<>();
                for (int i = 0; i < s.length() - minSize + 1; ++i) {
                    String t = s.substring(i, i + minSize);
                    Set<Character> ss = new HashSet<>();
                    for (int j = 0; j < minSize; ++j) {
                        // 1. 样例 1 中，观察本行执行后 ss 的变化（节选）  [a] → [a] → [a,b] → [a]。
                        ss.add(t.charAt(j));
                    }
                    if (ss.size() <= maxLetters) {
                        // 2. cnt 用 t 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(t, 1, Integer::sum);
                        ans = Math.max(ans, cnt.get(t));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口 + 字符串哈希
     * 方法一以字符串为键，每窗口 $O(minSize)$ 建串。滑动窗口维护种类数，字符串哈希使子串键变成 $O(1)$ 整数，总时间线性。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
     */
    public static class Method2 {
        public static class Hashing {
            private final long[] p;
            private final long[] h;
            private final long mod;

            public Hashing(String word) {
                this(word, 13331, 998244353);
            }

            public Hashing(String word, long base, int mod) {
                int n = word.length();
                p = new long[n + 1];
                h = new long[n + 1];
                p[0] = 1;
                this.mod = mod;
                for (int i = 1; i <= n; i++) {
                    p[i] = p[i - 1] * base % mod;
                    h[i] = (h[i - 1] * base + word.charAt(i - 1)) % mod;
                }
            }

            public long query(int l, int r) {
                // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
            }
        }

        public static class Solution {
            public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
                int n = s.length();
                Hashing hashing = new Hashing(s);
                int[] freq = new int[256];
                int k = 0;
                int ans = 0;
                Map<Long, Integer> cnt = new HashMap<>();

                for (int i = 1; i <= n; i++) {
                    if (++freq[s.charAt(i - 1)] == 1) {
                        k++;
                    }

                    if (i >= minSize) {
                        if (k <= maxLetters) {
                            long x = hashing.query(i - minSize + 1, i);
                            // 2. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                            ans = Math.max(ans, cnt.merge(x, 1, Integer::sum));
                        }
                        int j = i - minSize;
                        if (--freq[s.charAt(j)] == 0) {
                            k--;
                        }
                    }
                }

                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1297.%20Maximum%20Number%20of%20Occurrences%20of%20a%20Substring
     */
    public static class Method3 {
        public static class Solution {
          public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
            // Greedily consider strings with `minSize`, so ignore `maxSize`.
            int ans = 0;
            int letters = 0;
            int[] count = new int[26];
            Map<String, Integer> substringCount = new HashMap<>();

            for (int l = 0, r = 0; r < s.length(); ++r) {
              if (++count[s.charAt(r) - 'a'] == 1)
                ++letters;
              // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
              while (letters > maxLetters || r - l + 1 > minSize)
                if (--count[s.charAt(l++) - 'a'] == 0)
                  --letters;
              if (r - l + 1 == minSize)
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, substringCount.merge(s.substring(l, l + minSize), 1, Integer::sum));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1297, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1297,\"name\":\"maxFreq\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aababcaab\",2,3,4],\"expected\":2},{\"inputs\":[\"aaaa\",1,3,3],\"expected\":2},{\"inputs\":[\"aabcabcab\",2,2,3],\"expected\":3},{\"inputs\":[\"abcde\",2,3,3],\"expected\":0}]}";
}
