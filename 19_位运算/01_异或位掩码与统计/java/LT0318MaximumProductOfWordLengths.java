package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 318 · 最大单词长度乘积 / Maximum Product of Word Lengths · Medium
 * 配套笔记  ../LT_0318_位运算_最大单词长度乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [["abcw","baz","foo","bar","xtfn","abcdef"]] → 16
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1035
 * https://leetcode.cn/problems/maximum-product-of-word-lengths/
 * 位运算、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0318.Maximum%20Product%20of%20Word%20Lengths/README.md
 */
public class LT0318MaximumProductOfWordLengths {
    public int maxProduct(String[] words) {
        return new Method1.Solution().maxProduct(words);
    }

    public int maxProductV2(String[] words) {
        return new Method2.Solution().maxProduct(words);
    }

    /**
     * 解法 1 · 位运算
     * 两词无公共字母时长度乘积才计入。集合求交为 $O(\sigma)$，词数较多时需更快的正交判定。 把每个词压成 $26$ 位掩码，按位与为零即无公共字母。对每对 $i>j$ 检查掩码并更新最大乘积。 $n≤ 1000$ 时 $O(n^2)$ 可接受。 题目需要我们找到两个没有公共字母的字符串，使得它们的长度乘积最大。我们可以将每个字符串用一个二进制数 $mask[i]$ 表示，这个二进制数的每一位表示字符串中是否含有某个字母。如果两个字符串没有公共字母，那么这两个字符串对应的二进制数的按位与的结果为 $0$，即 $mask[i] \& mask[j] = 0$。
     * 时间复杂度 O(n^2 + L)，空间复杂度 O(n)。其中 n 是字符串数组 words 的长度，而 L 是字符串数组所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0318.Maximum%20Product%20of%20Word%20Lengths/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxProduct(String[] words) {
                // 两词无公共字母时长度乘积才计入。集合求交为 O(\sigma)，词数较多时需更快的正交判定。 把每个词压成 26 位掩码，按位与为零即无公共字母。对每对 i>j 检查掩码并更新最大乘积。 n\le 1000 时 O(n^2) 可接受。
                int n = words.length;
                int[] mask = new int[n];
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (char c : words[i].toCharArray()) {
                        mask[i] |= 1 << (c - 'a');
                    }
                    for (int j = 0; j < i; ++j) {
                        if ((mask[i] & mask[j]) == 0) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  12 → 12 → 12 → 16。
                            ans = Math.max(ans, words[i].length() * words[j].length());
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数与位运算
     * 方法一对相同字母集合的词会重复比较。用哈希表保留每种掩码的最大长度，枚举时只与已出现掩码比较。相同集合只留最长串，比较次数下降。
     * N 个词总长 L。生成位掩码 O(L)，枚举词对 O(N²)，辅助 O(N)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0318.Maximum%20Product%20of%20Word%20Lengths/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxProduct(String[] words) {
                Map<Integer, Integer> mask = new HashMap<>();
                int ans = 0;
                for (var s : words) {
                    int a = s.length();
                    int x = 0;
                    for (char c : s.toCharArray()) {
                        x |= 1 << (c - 'a');
                    }
                    for (var e : mask.entrySet()) {
                        int y = e.getKey(), b = e.getValue();
                        if ((x & y) == 0) {
                            // ans 是滚动维护的历史最大值。新候选 a * b 不能改进时保留原值。
                            ans = Math.max(ans, a * b);
                        }
                    }
                    mask.merge(x, a, Math::max);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 位掩码
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0318_maximum_product_of_word_lengths/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxProduct(String[] words) {
                int n = words.length;
                int res = 0;
                int[] masks = new int[n];
                for (int i = 0; i < n; i++) {
                    masks[i] = getMask(words[i]);
                }
                for (int i = 0; i < n; i++) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        if ((masks[i] & masks[j]) == 0) {
                            res = Math.max(res, words[i].length() * words[j].length());
                        }
                    }
                }
                return res;
            }

            private int getMask(String s) {
                int mask = 0;
                for (int i = 0; i < s.length(); i++) {
                    char c = s.charAt(i);
                    // 2. 样例 1 中，观察本行执行后 mask 的变化（节选）  1 → 3 → 7 → 4194311。
                    mask = mask | (1 << (c - 'a'));
                }
                return mask;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(318, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":318,\"name\":\"maxProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"abcw\",\"baz\",\"foo\",\"bar\",\"xtfn\",\"abcdef\"]],\"expected\":16},{\"inputs\":[[\"a\",\"ab\",\"abc\",\"d\",\"cd\",\"bcd\",\"abcd\"]],\"expected\":4},{\"inputs\":[[\"a\",\"aa\",\"aaa\",\"aaaa\"]],\"expected\":0}]}";
}
