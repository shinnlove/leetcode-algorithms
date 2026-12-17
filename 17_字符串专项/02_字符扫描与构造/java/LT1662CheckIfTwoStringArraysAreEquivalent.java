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
 * LeetCode 1662 · 检查两个字符串数组是否相等 / Check If Two String Arrays are Equivalent · Easy
 * 配套笔记  ../LT_1662_字符串专项_检查两个字符串数组是否相等.md
 * 手算样例 1（参数列表 → 参考结果）  [["ab","c"],["a","bc"]] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1810
 * https://leetcode.cn/problems/check-if-two-string-arrays-are-equivalent/
 * 字符串拼接、直接遍历、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1662.Check%20If%20Two%20String%20Arrays%20are%20Equivalent/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-two-string-arrays-are-equivalent.md
 */
public class LT1662CheckIfTwoStringArraysAreEquivalent {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        return new Method1.Solution().arrayStringsAreEqual(word1, word2);
    }

    public boolean arrayStringsAreEqualV2(String[] word1, String[] word2) {
        return new Method2.Solution().arrayStringsAreEqual(word1, word2);
    }

    public boolean arrayStringsAreEqualV3(String[] word1, String[] word2) {
        return new Method3.Solution().arrayStringsAreEqual(word1, word2);
    }

    /**
     * 解法 1 · 字符串拼接
     * 两个数组拼接后是否相等。总长很小，直接 $join$ 再比较即可。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为数组中字符串的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1662.Check%20If%20Two%20String%20Arrays%20are%20Equivalent/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
                return String.join("", word1).equals(String.join("", word2));
            }
        }
    }

    /**
     * 解法 2 · 直接遍历
     * 方法一生成了两个新串。用四指针在原数组上逐字符比较，空间降为 $O(1)$：字符不等立即失败，走到串尾则切到下一单词。
     * 时间复杂度 O(m)，空间复杂度 O(1)。其中 m 为数组中字符串的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1662.Check%20If%20Two%20String%20Arrays%20are%20Equivalent/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
                int i1 = 0, j1 = 0, i2 = 0, j2 = 0;
                while (i1 < word1.length && i2 < word2.length) {
                    if (word1[i1].charAt(j1) != word2[i2].charAt(j2)) {
                        return false;
                    }
                    ++j1;
                    if (j1 == word1[i1].length()) {
                        ++i1;
                        j1 = 0;
                    }
                    ++j2;
                    if (j2 == word2[i2].length()) {
                        ++i2;
                        j2 = 0;
                    }
                }
                return i1 == word1.length && i2 == word2.length;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * We can avoid creating any concatenated strings by using four pointers: two to track which string we are currently in (one for each array), and two to track the character position within those strings. We compare characters one at a time, advancing through both arrays simultaneously.
     * 时间: O(n + m) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-two-string-arrays-are-equivalent.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
                int w1 = 0, w2 = 0; // Index of word
                int i = 0, j = 0;   // Index of character

                while (w1 < word1.length && w2 < word2.length) {
                    if (word1[w1].charAt(i) != word2[w2].charAt(j)) {
                        return false;
                    }

                    i++;
                    j++;

                    if (i == word1[w1].length()) {
                        w1++;
                        i = 0;
                    }
                    if (j == word2[w2].length()) {
                        // 样例 1 中，观察本行执行后 w2 的变化（节选）  1 → 2。
                        w2++;
                        j = 0;
                    }
                }
                return w1 == word1.length && w2 == word2.length;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1662, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1662,\"name\":\"arrayStringsAreEqual\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"ab\",\"c\"],[\"a\",\"bc\"]],\"expected\":true},{\"inputs\":[[\"a\",\"cb\"],[\"ab\",\"c\"]],\"expected\":false},{\"inputs\":[[\"abc\",\"d\",\"defg\"],[\"abcddefg\"]],\"expected\":true}]}";
}
