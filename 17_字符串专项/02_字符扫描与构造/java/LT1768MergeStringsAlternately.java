package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1768 · 交替合并字符串 / Merge Strings Alternately · Easy
 * 配套笔记  ../LT_1768_字符串专项_交替合并字符串.md
 * 两个字符串交替追加，最后补剩余段。
 * 手算样例 1（参数列表 → 参考结果）  ["abc","pqr"] → "apbqcr"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #126
 * https://leetcode.cn/problems/merge-strings-alternately/
 * 直接模拟、双指针 - I、双指针 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1768.Merge%20Strings%20Alternately/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-strings-alternately.md
 */
public class LT1768MergeStringsAlternately {
    public String mergeAlternately(String word1, String word2) {
        return new Method1.Solution().mergeAlternately(word1, word2);
    }

    public String mergeAlternatelyV2(String word1, String word2) {
        return new Method2.Solution().mergeAlternately(word1, word2);
    }

    public String mergeAlternatelyV3(String word1, String word2) {
        return new Method3.Solution().mergeAlternately(word1, word2);
    }

    /**
     * 解法 1 · 直接模拟
     * 按交替顺序拼接两串，较短的一方用尽后接上另一串剩余。一次配对遍历即可。 $zip\_longest$ 按位取出字符（缺省为空串）再连接，得到交替合并结果。 我们遍历 `word1`, `word2` 两个字符串，依次取出字符，拼接到结果字符串中。Python 代码可以简化为一行。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1768.Merge%20Strings%20Alternately/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String mergeAlternately(String word1, String word2) {
                int m = word1.length(), n = word2.length();
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < m || i < n; ++i) {
                    // 边界自测  令 i 恰好等于 m，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (i < m) {
                        ans.append(word1.charAt(i));
                    }
                    if (i < n) {
                        ans.append(word2.charAt(i));
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 双指针 - I
     * We want to interleave characters from both strings, taking one from each in turn. Using two pointers, we can walk through both strings simultaneously. While both strings have characters remaining, we append one from each. Once one string is exhausted, we append whatever remains from the other string.
     * 时间: O(n + m) 空间: O(n + m) for the output string.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-strings-alternately.md
     */
    public static class Method2 {
        public static class Solution {
            public String mergeAlternately(String word1, String word2) {
                StringBuilder res = new StringBuilder();
                int i = 0, j = 0;
                while (i < word1.length() && j < word2.length()) {
                    res.append(word1.charAt(i++));
                    res.append(word2.charAt(j++));
                }
                res.append(word1.substring(i));
                res.append(word2.substring(j));
                return res.toString();
            }
        }
    }

    /**
     * 解法 3 · 双指针 - II
     * Instead of handling the remaining characters separately after the main loop, we can continue the loop as long as either string has characters left. In each iteration, we check if each pointer is still valid before appending. This approach handles unequal length strings naturally within a single loop.
     * 时间: O(n + m) 空间: O(n + m) for the output string.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-strings-alternately.md
     */
    public static class Method3 {
        public static class Solution {
            public String mergeAlternately(String word1, String word2) {
                int n = word1.length(), m = word2.length();
                StringBuilder res = new StringBuilder();
                int i = 0, j = 0;
                while (i < n || j < m) {
                    if (i < n) res.append(word1.charAt(i++));
                    if (j < m) res.append(word2.charAt(j++));
                }
                return res.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1768, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1768,\"name\":\"mergeAlternately\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"pqr\"],\"expected\":\"apbqcr\"},{\"inputs\":[\"ab\",\"pqrs\"],\"expected\":\"apbqrs\"},{\"inputs\":[\"abcd\",\"pq\"],\"expected\":\"apbqcd\"}]}";
}
