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
 * LeetCode 266 · 回文排列 / Palindrome Permutation · Easy
 * 配套笔记  ../LT_0266_位运算_回文排列.md
 * 手算样例 1（参数列表 → 参考结果）  ["code"] → false
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1271
 * https://leetcode.cn/problems/palindrome-permutation/
 * 计数、Using Array、Single Pass
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0266.Palindrome%20Permutation/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-permutation.md
 */
public class LT0266PalindromePermutation {
    public boolean canPermutePalindrome(String s) {
        return new Method1.Solution().canPermutePalindrome(s);
    }

    public boolean canPermutePalindromeV2(String s) {
        return new Method2.Solution().canPermutePalindrome(s);
    }

    public boolean canPermutePalindromeV3(String s) {
        return new Method3.Solution().canPermutePalindrome(s);
    }

    /**
     * 解法 1 · 计数
     * 能排成回文当且仅当最多一个字符出现奇数次。统计频次后看奇数个计数是否少于 $2$。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中字符集为小写字母，因此 ／\Sigma／=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0266.Palindrome%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canPermutePalindrome(String s) {
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    ++cnt[c - 'a'];
                }
                int odd = 0;
                for (int x : cnt) {
                    // 样例 1 中，观察本行执行后 odd 的变化（节选）  0 → 0 → 1 → 2。
                    odd += x & 1;
                }
                return odd < 2;
            }
        }
    }

    /**
     * 解法 2 · Using Array
     * Since we know the input contains only ASCII characters (128 possible values), we can replace the hash map with a fixed-size array. Array access is faster than hash map lookups, and we avoid the overhead of hashing. The logic is identical to the hash map approach, but we use the character's ASCII value as the array index.
     * 时间: O(n) 空间: O(1) If the we assume the input contains only ASCII characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-permutation.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canPermutePalindrome(String s) {
                int[] map = new int[128];
                for (int i = 0; i < s.length(); i++) {
                    map[s.charAt(i)]++;
                }
                int count = 0;
                for (int key = 0; key < map.length && count <= 1; key++) {
                    count += map[key] % 2;
                }
                return count <= 1;
            }
        }
    }

    /**
     * 解法 3 · Single Pass
     * We can optimize further by tracking the odd count dynamically as we process each character. When a character's frequency becomes even, we decrement the odd count. When it becomes odd, we increment. This way, we know the final answer immediately after one pass without needing a second loop.
     * 时间: O(n) 空间: O(1) If the we assume the input contains only ASCII characters.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-permutation.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canPermutePalindrome(String s) {
                int[] map = new int[128];
                int count = 0;
                for (int i = 0; i < s.length(); i++) {
                    map[s.charAt(i)]++;
                    if (map[s.charAt(i)] % 2 == 0) count--;
                    else count++;
                }
                return count <= 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(266, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":266,\"name\":\"canPermutePalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"code\"],\"expected\":false},{\"inputs\":[\"aab\"],\"expected\":true},{\"inputs\":[\"carerac\"],\"expected\":true}]}";
}
