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
 * LeetCode 2000 · 反转单词前缀 / Reverse Prefix of Word · Easy
 * 配套笔记  ../LT_2000_双指针_反转单词前缀.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcdefd","d"] → "dcbaefd"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1129
 * https://leetcode.cn/problems/reverse-prefix-of-word/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2000.Reverse%20Prefix%20of%20Word/README.md
 */
public class LT2000ReversePrefixOfWord {
    public String reversePrefix(String word, char ch) {
        return new Method1.Solution().reversePrefix(word, ch);
    }

    /**
     * 解法 1 · 模拟
     * 字符串长度 $n ≤ 250$，线性定位 $ch$ 并反转前缀即可。若 $ch$ 不出现，则结果就是原串，无需额外处理。 关键在于只翻转「首次出现位置」及其左侧，右侧保持不动。`find` 一次扫描得到下标 $i$；若 $i=-1$ 则直接返回。 因此用切片 $word[i::-1]$ 得到含 $ch$ 的反转前缀，再拼接 $word[i+1:]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 word 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2000.Reverse%20Prefix%20of%20Word/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reversePrefix(String word, char ch) {
                int j = word.indexOf(ch);
                if (j == -1) {
                    return word;
                }
                char[] cs = word.toCharArray();
                for (int i = 0; i < j; ++i, --j) {
                    char t = cs[i];
                    cs[i] = cs[j];
                    cs[j] = t;
                }
                return String.valueOf(cs);
            }
        }
    }


    /**
     * 解法 2 · 反转顺序实现
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2000.%20Reverse%20Prefix%20of%20Word
     */
    public static class Method2 {
        public static class Solution {
          public String reversePrefix(String word, char ch) {
            final int i = word.indexOf(ch) + 1;
            return new StringBuilder(word.substring(0, i)) //
                .reverse()                                 //
                .append(word.substring(i))                 //
                .toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2000, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2000,\"name\":\"reversePrefix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcdefd\",\"d\"],\"expected\":\"dcbaefd\"},{\"inputs\":[\"xyxzxe\",\"z\"],\"expected\":\"zxyxxe\"},{\"inputs\":[\"abcd\",\"z\"],\"expected\":\"abcd\"}]}";
}
