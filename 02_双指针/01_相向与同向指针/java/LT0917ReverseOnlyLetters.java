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
 * LeetCode 917 · 仅仅反转字母 / Reverse Only Letters · Easy
 * 配套笔记  ../LT_0917_双指针_仅仅反转字母.md
 * 手算样例 1（参数列表 → 参考结果）  ["ab-cd"] → "dc-ba"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1060
 * https://leetcode.cn/problems/reverse-only-letters/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0917.Reverse%20Only%20Letters/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/917.%20Reverse%20Only%20Letters
 */
public class LT0917ReverseOnlyLetters {
    public String reverseOnlyLetters(String s) {
        return new Method1.Solution().reverseOnlyLetters(s);
    }

    public String reverseOnlyLettersV2(String s) {
        return new Method2.Solution().reverseOnlyLetters(s);
    }

    /**
     * 解法 1 · 双指针
     * 只反转字母，其他字符留在原位。另开数组收集字母再倒填可行，双指针可一次完成。首尾相向跳过非字母后交换，字符串不可变故先转为数组。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0917.Reverse%20Only%20Letters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reverseOnlyLetters(String s) {
                char[] cs = s.toCharArray();
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = cs.length - 1;
                while (i < j) {
                    while (i < j && !Character.isLetter(cs[i])) {
                        ++i;
                    }
                    while (i < j && !Character.isLetter(cs[j])) {
                        --j;
                    }
                    if (i < j) {
                        char t = cs[i];
                        cs[i] = cs[j];
                        cs[j] = t;
                        ++i;
                        --j;
                    }
                }
                return new String(cs);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/917.%20Reverse%20Only%20Letters
     */
    public static class Method2 {
        public static class Solution {
          public String reverseOnlyLetters(String s) {
            StringBuilder sb = new StringBuilder(s);

            for (int i = 0, j = s.length() - 1; i < j; ++i, --j) {
              while (i < j && !Character.isLetter(s.charAt(i)))
                ++i;
              while (i < j && !Character.isLetter(s.charAt(j)))
                --j;
              sb.setCharAt(i, s.charAt(j));
              sb.setCharAt(j, s.charAt(i));
            }

            return sb.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(917, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":917,\"name\":\"reverseOnlyLetters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ab-cd\"],\"expected\":\"dc-ba\"},{\"inputs\":[\"a-bC-dEf-ghIj\"],\"expected\":\"j-Ih-gfE-dCba\"},{\"inputs\":[\"Test1ng-Leet=code-Q!\"],\"expected\":\"Qedo1ct-eeLg=ntse-T!\"}]}";
}
