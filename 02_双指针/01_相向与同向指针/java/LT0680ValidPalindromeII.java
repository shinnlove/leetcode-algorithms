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
 * LeetCode 680 · 验证回文串 II / Valid Palindrome II · Easy
 * 配套笔记  ../LT_0680_双指针_验证回文串_II.md
 * 首次不等时只允许跳过左边或右边一次。
 * 手算样例 1（参数列表 → 参考结果）  ["aba"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #175
 * https://leetcode.cn/problems/valid-palindrome-ii/
 * 双指针、枚举所有候选、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0680.Valid%20Palindrome%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-palindrome-ii.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/680.%20Valid%20Palindrome%20II
 */
public class LT0680ValidPalindromeII {
    public boolean validPalindrome(String S) {
        return new Method1.Solution().validPalindrome(S);
    }

    public boolean validPalindromeV2(String s) {
        return new Method2.Solution().validPalindrome(s);
    }

    public boolean validPalindromeV3(String s) {
        return new Method3.Solution().validPalindrome(s);
    }

    /**
     * 解法 1 · 双指针
     * 最多删一个字符使串成为回文。枚举删除位置再检查是平方级， $n$ 可达 $10^5$。 两端指针相遇前若失配，只需再验证「删左」或「删右」两段是否回文。至多一次分歧，整体仍线性。 我们用两个指针分别指向字符串的左右两端，每次判断两个指针指向的字符是否相同，如果不相同，则判断删除左指针对应的字符后字符串是否是回文字符串，或者判断删除右指针对应的字符后字符串是否是回文字符串。如果两个指针指向的字符相同，则将左右指针都往中间移动一位，直到两个指针相遇为止。 如果遍历结束，都没有遇到指针指向的字符不相同的情况，那么字符串本身就是一个回文字符串，返回 `true` 即可。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0680.Valid%20Palindrome%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private char[] s;

            public boolean validPalindrome(String S) {
                this.s = S.toCharArray();
                for (int i = 0, j = s.length - 1; i < j; ++i, --j) {
                    if (s[i] != s[j]) {
                        return check(i + 1, j) || check(i, j - 1);
                    }
                }
                return true;
            }

            private boolean check(int i, int j) {
                for (; i < j; ++i, --j) {
                    if (s[i] != s[j]) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The simplest approach is to check every possibility. First, check if the string is already a palindrome. If not, try removing each character one at a time and check if the resulting string becomes a palindrome. If any removal produces a palindrome, return `true`. This guarantees we find a solution if one exists, but it requires checking up to `n` different strings.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-palindrome-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean validPalindrome(String s) {
                if (isPalindrome(s)) {
                    return true;
                }

                for (int i = 0; i < s.length(); i++) {
                    String newS = s.substring(0, i) + s.substring(i + 1);
                    if (isPalindrome(newS)) {
                        return true;
                    }
                }

                return false;
            }

            private boolean isPalindrome(String s) {
                // right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int left = 0, right = s.length() - 1;
                while (left < right) {
                    if (s.charAt(left) != s.charAt(right)) {
                        return false;
                    }
                    left++;
                    right--;
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/680.%20Valid%20Palindrome%20II
     */
    public static class Method3 {
        public static class Solution {
          public boolean validPalindrome(String s) {
            for (int l = 0, r = s.length() - 1; l < r; ++l, --r)
              if (s.charAt(l) != s.charAt(r))
                return validPalindrome(s, l + 1, r) || validPalindrome(s, l, r - 1);
            return true;
          }

          private boolean validPalindrome(final String s, int l, int r) {
            // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while (l < r)
              if (s.charAt(l++) != s.charAt(r--))
                return false;
            return true;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(680, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":680,\"name\":\"validPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aba\"],\"expected\":true},{\"inputs\":[\"abca\"],\"expected\":true},{\"inputs\":[\"abc\"],\"expected\":false}]}";
}
