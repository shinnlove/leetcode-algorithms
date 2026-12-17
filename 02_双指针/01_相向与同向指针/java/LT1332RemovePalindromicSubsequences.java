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
 * LeetCode 1332 · 删除回文子序列 / Remove Palindromic Subsequences · Easy
 * 配套笔记  ../LT_1332_双指针_删除回文子序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["ababa"] → 1
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1398
 * https://leetcode.cn/problems/remove-palindromic-subsequences/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1332.Remove%20Palindromic%20Subsequences/README.md
 */
public class LT1332RemovePalindromicSubsequences {
    public int removePalindromeSub(String s) {
        return new Method1.Solution().removePalindromeSub(s);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 每次删除一个回文子序列，字符只有 `'a'`、`'b'`。任意同字母子序列都是回文，故至多两次（先删完 `'a'` 再删完 `'b'`）。若 $s$ 本身已是回文，一次即可。判断 $s$ 是否等于其反转即可在两者之间抉择。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1332.Remove%20Palindromic%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int removePalindromeSub(String s) {
                for (int i = 0, j = s.length() - 1; i < j; ++i, --j) {
                    if (s.charAt(i) != s.charAt(j)) {
                        return 2;
                    }
                }
                return 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1332, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1332,\"name\":\"removePalindromeSub\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ababa\"],\"expected\":1},{\"inputs\":[\"abb\"],\"expected\":2},{\"inputs\":[\"baabb\"],\"expected\":2}]}";
}
