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
 * LeetCode 809 · 情感丰富的文字 / Expressive Words · Medium
 * 02_双指针 / 01_相向与同向指针 · 全局 #1923
 * https://leetcode.cn/problems/expressive-words/
 * 遍历计数 + 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0809.Expressive%20Words/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/809.%20Expressive%20Words
 */
public class LT0809ExpressiveWords {
    public int expressiveWords(String s, String[] words) {
        return new Method1.Solution().expressiveWords(s, words);
    }

    public int expressiveWordsV2(String s, String[] words) {
        return new Method2.Solution().expressiveWords(s, words);
    }

    /**
     * 解法 1 · 遍历计数 + 双指针
     * 伸展要求查询串的连续段只能拉长、且拉长后该段长度至少为 $3$，不能改字母或缩短。 $s$ 与单词都很短，对每个单词做一次双指针对齐即可。 同步扫描两串的连续段，字母必须相同；若原段更长，或目标段短于 $3$ 却与原段长度不等，则不能伸展。两串同时扫完才算匹配。
     * 时间复杂度 O(nm + Σ_{i=0}^{m-1} w_i)。其中 n 和 m 分别为字符串 s 和数组 words 的长度，而 w_i 为数组 words 中第 i 个单词的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0809.Expressive%20Words/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int expressiveWords(String s, String[] words) {
                int ans = 0;
                for (String t : words) {
                    if (check(s, t)) {
                        ++ans;
                    }
                }
                return ans;
            }

            private boolean check(String s, String t) {
                int m = s.length(), n = t.length();
                if (n > m) {
                    return false;
                }
                int i = 0, j = 0;
                while (i < m && j < n) {
                    if (s.charAt(i) != t.charAt(j)) {
                        return false;
                    }
                    int k = i;
                    while (k < m && s.charAt(k) == s.charAt(i)) {
                        ++k;
                    }
                    int c1 = k - i;
                    i = k;
                    k = j;
                    while (k < n && t.charAt(k) == t.charAt(j)) {
                        ++k;
                    }
                    int c2 = k - j;
                    j = k;
                    if (c1 < c2 || (c1 < 3 && c1 != c2)) {
                        return false;
                    }
                }
                return i == m && j == n;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return j == m` 给出了这一版最终取值的位置。
     * 时间 O(／words／max(／words[i]／)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/809.%20Expressive%20Words
     */
    public static class Method2 {
        public static class Solution {
          public int expressiveWords(String s, String[] words) {
            int ans = 0;

            for (final String word : words)
              if (isStretchy(s, word))
                ++ans;

            return ans;
          }

          private boolean isStretchy(final String s, final String word) {
            final int n = s.length();
            final int m = word.length();

            int j = 0;
            for (int i = 0; i < n; ++i)
              if (j < m && s.charAt(i) == word.charAt(j))
                ++j;
              else if (i > 1 && s.charAt(i) == s.charAt(i - 1) && s.charAt(i - 1) == s.charAt(i - 2))
                continue;
              else if (0 < i && i + 1 < n && s.charAt(i - 1) == s.charAt(i) &&
                       s.charAt(i) == s.charAt(i + 1))
                continue;
              else
                return false;

            return j == m;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(809, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":809,\"name\":\"expressiveWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"heeellooo\",[\"hello\",\"hi\",\"helo\"]],\"expected\":1}]}";
}
