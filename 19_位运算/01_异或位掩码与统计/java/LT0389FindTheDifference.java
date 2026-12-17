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
 * LeetCode 389 · 找不同 / Find the Difference · Easy
 * 配套笔记  ../LT_0389_位运算_找不同.md
 * 多出的一个字符可异或抵消求得。
 * 手算样例 1（参数列表 → 参考结果）  ["abcd","abcde"] → "e"
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #386
 * https://leetcode.cn/problems/find-the-difference/
 * 计数、求和、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0389.Find%20the%20Difference/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference.md
 */
public class LT0389FindTheDifference {
    public char findTheDifference(String s, String t) {
        return new Method1.Solution().findTheDifference(s, t);
    }

    public char findTheDifferenceV2(String s, String t) {
        return new Method2.Solution().findTheDifference(s, t);
    }

    public char findTheDifferenceV3(String s, String t) {
        return new Method3.Solution().findTheDifference(s, t);
    }

    /**
     * 解法 1 · 计数
     * $t$ 由 $s$ 打乱后再加一个字母。统计差即可。 计数 $s$，扫 $t$ 减一，减成负数的字符即多出的那个。 我们可以用一个哈希表或数组 $cnt$ 统计字符串 $s$ 中每个字符出现的次数，再遍历字符串 $t$，对于每个字符，我们在 $cnt$ 中减去一次出现的次数，如果对应次数为负数，则说明该字符在 $t$ 中出现的次数大于在 $s$ 中出现的次数，因此该字符为被添加的字符。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串的长度，而 \Sigma 表示字符集，这里字符集为所有小写字母，所以 ／\Sigma／=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0389.Find%20the%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char findTheDifference(String s, String t) {
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    ++cnt[s.charAt(i) - 'a'];
                }
                for (int i = 0;; ++i) {
                    if (--cnt[t.charAt(i) - 'a'] < 0) {
                        return t.charAt(i);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 求和
     * 计数需 $O(\Sigma)$ 空间。两边 ASCII 之和的差即多出字符的码点，常数空间。 我们可以将字符串 $t$ 中每个字符的 ASCII 码的值求和，再减去字符串 $s$ 中每个字符的 ASCII 码的值求和，最后的结果即为被添加的字符的 ASCII 码对应的值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0389.Find%20the%20Difference/README.md
     */
    public static class Method2 {
        public static class Solution {
            public char findTheDifference(String s, String t) {
                int ss = 0;
                for (int i = 0; i < t.length(); ++i) {
                    // 样例 1 中，观察本行执行后 ss 的变化（节选）  97 → 195 → 294 → 394。
                    ss += t.charAt(i);
                }
                for (int i = 0; i < s.length(); ++i) {
                    ss -= s.charAt(i);
                }
                return (char) ss;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * After sorting both strings, corresponding characters at each position should match since `t` is a shuffled version of `s` plus one character. The first position where they differ reveals the added character. If all positions match, the added character is at the end of `t`.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference.md
     */
    public static class Method3 {
        public static class Solution {
            public char findTheDifference(String s, String t) {
                char[] sArr = s.toCharArray();
                char[] tArr = t.toCharArray();
                // 直接重排 sArr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(sArr);
                Arrays.sort(tArr);
                for (int i = 0; i < sArr.length; i++) {
                    if (sArr[i] != tArr[i]) {
                        return tArr[i];
                    }
                }
                return tArr[tArr.length - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(389, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":389,\"name\":\"findTheDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",\"abcde\"],\"expected\":\"e\"},{\"inputs\":[\"\",\"y\"],\"expected\":\"y\"}]}";
}
