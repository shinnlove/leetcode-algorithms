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
 * LeetCode 2825 · 循环增长使字符串子序列等于另一个字符串 / Make String a Subsequence Using Cyclic Increments · Medium
 * 配套笔记  ../LT_2825_双指针_循环增长使字符串子序列等于另一个字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc","ad"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1404
 * https://leetcode.cn/problems/make-string-a-subsequence-using-cyclic-increments/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2825.Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2825.%20Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments
 */
public class LT2825MakeStringASubsequenceUsingCyclicIncrements {
    public boolean canMakeSubsequence(String str1, String str2) {
        return new Method1.Solution().canMakeSubsequence(str1, str2);
    }

    public boolean canMakeSubsequenceV2(String str1, String str2) {
        return new Method2.Solution().canMakeSubsequence(str1, str2);
    }

    /**
     * 解法 1 · 双指针
     * $str2$ 须成为 $str1$ 的子序列，且每位至多做一次循环加一。从左到右扫描 $str1$，若当前字符或其后继等于 $str2$ 的待匹配位则推进指针；指针走完即成功。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 str1 和 str2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2825.Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canMakeSubsequence(String str1, String str2) {
                int i = 0, n = str2.length();
                for (char c : str1.toCharArray()) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  b → c → d。
                    char d = c == 'z' ? 'a' : (char) (c + 1);
                    if (i < n && (str2.charAt(i) == c || str2.charAt(i) == d)) {
                        ++i;
                    }
                }
                return i == n;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2825.%20Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments
     */
    public static class Method2 {
        public static class Solution {
          public boolean canMakeSubsequence(String str1, String str2) {
            int i = 0; // str2's index

            for (final char c : str1.toCharArray())
              if (c == str2.charAt(i) || ('a' + ((c - 'a' + 1) % 26)) == str2.charAt(i))
                if (++i == str2.length())
                  return true;

            return false;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2825, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2825,\"name\":\"canMakeSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"ad\"],\"expected\":true},{\"inputs\":[\"zc\",\"ad\"],\"expected\":true},{\"inputs\":[\"ab\",\"d\"],\"expected\":false}]}";
}
