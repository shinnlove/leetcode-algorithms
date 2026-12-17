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
 * LeetCode 2697 · 字典序最小回文串 / Lexicographically Smallest Palindrome · Easy
 * 配套笔记  ../LT_2697_双指针_字典序最小回文串.md
 * 手算样例 1（参数列表 → 参考结果）  ["egcfe"] → "efcfe"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1397
 * https://leetcode.cn/problems/lexicographically-smallest-palindrome/
 * 贪心 + 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2697.Lexicographically%20Smallest%20Palindrome/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2697.%20Lexicographically%20Smallest%20Palindrome
 */
public class LT2697LexicographicallySmallestPalindrome {
    public String makeSmallestPalindrome(String s) {
        return new Method1.Solution().makeSmallestPalindrome(s);
    }

    public String makeSmallestPalindromeV2(String s) {
        return new Method2.Solution().makeSmallestPalindrome(s);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * 只能把字母改小，且最终须为回文。两端应对称，字典序最小应取两端中的较小者同时写入。 $n ≤ 10^5$，双指针一次扫描即可，无需枚举改哪些位。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2697.Lexicographically%20Smallest%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String makeSmallestPalindrome(String s) {
                char[] cs = s.toCharArray();
                for (int i = 0, j = cs.length - 1; i < j; ++i, --j) {
                    cs[i] = cs[j] = (char) Math.min(cs[i], cs[j]);
                }
                return new String(cs);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2697.%20Lexicographically%20Smallest%20Palindrome
     */
    public static class Method2 {
        public static class Solution {
          public String makeSmallestPalindrome(String s) {
            char[] chars = s.toCharArray();
            for (int i = 0, j = s.length() - 1; i < j; ++i, --j) {
              final char minChar = (char) Math.min(chars[i], chars[j]);
              chars[i] = minChar;
              chars[j] = minChar;
            }
            return new String(chars);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2697, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2697,\"name\":\"makeSmallestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"egcfe\"],\"expected\":\"efcfe\"},{\"inputs\":[\"abcd\"],\"expected\":\"abba\"},{\"inputs\":[\"seven\"],\"expected\":\"neven\"}]}";
}
