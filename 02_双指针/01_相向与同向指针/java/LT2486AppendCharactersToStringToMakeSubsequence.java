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
 * LeetCode 2486 · 追加字符以获得子序列 / Append Characters to String to Make Subsequence · Medium
 * 配套笔记  ../LT_2486_双指针_追加字符以获得子序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["coaching","coding"] → 4
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1274
 * https://leetcode.cn/problems/append-characters-to-string-to-make-subsequence/
 * 双指针、Index Jumping
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2486.Append%20Characters%20to%20String%20to%20Make%20Subsequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/append-characters-to-string-to-make-subsequence.md
 */
public class LT2486AppendCharactersToStringToMakeSubsequence {
    public int appendCharacters(String s, String t) {
        return new Method1.Solution().appendCharacters(s, t);
    }

    public int appendCharactersV2(String s, String t) {
        return new Method2.Solution().appendCharacters(s, t);
    }

    /**
     * 解法 1 · 双指针
     * 只能在 $s$ 末尾追加，使 $t$ 成为子序列，追加量即 $t$ 未能被 $s$ 匹配的后缀长度。 $n ≤ 10^5$，双指针在 $s$ 上贪心匹配 $t$ 的前缀，返回 $n-j$。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 s 和 t 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2486.Append%20Characters%20to%20String%20to%20Make%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int appendCharacters(String s, String t) {
                int n = t.length(), j = 0;
                for (int i = 0; i < s.length() && j < n; ++i) {
                    if (s.charAt(i) == t.charAt(j)) {
                        ++j;
                    }
                }
                return n - j;
            }
        }
    }

    /**
     * 解法 2 · Index Jumping
     * The two-pointer approach scans `s` character by character, which can be slow if `s` is long and the characters we need are sparse. We can speed this up by precomputing where each character appears in `s`. For any position, we can instantly jump to the next occurrence of the character we need. We build a table where `store[i][c]` tells us the nearest index at or after position `i` where character `c` appears. This lets us sk…
     * 时间: O(n + m) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/append-characters-to-string-to-make-subsequence.md
     */
    public static class Method2 {
        public static class Solution {
            public int appendCharacters(String s, String t) {
                int n = s.length(), m = t.length();
                int[][] store = new int[n][26];
                for (int[] row : store) {
                    Arrays.fill(row, n + 1);
                }
                store[n - 1][s.charAt(n - 1) - 'a'] = n - 1;

                for (int i = n - 2; i >= 0; i--) {
                    store[i] = store[i + 1].clone();
                    store[i][s.charAt(i) - 'a'] = i;
                }

                int i = 0, j = 0;
                while (i < n && j < m) {
                    if (store[i][t.charAt(j) - 'a'] == n + 1) {
                        break;
                    }
                    i = store[i][t.charAt(j) - 'a'] + 1;
                    j++;
                }

                return m - j;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2486, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2486,\"name\":\"appendCharacters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"coaching\",\"coding\"],\"expected\":4},{\"inputs\":[\"abcde\",\"a\"],\"expected\":0},{\"inputs\":[\"z\",\"abcde\"],\"expected\":5}]}";
}
