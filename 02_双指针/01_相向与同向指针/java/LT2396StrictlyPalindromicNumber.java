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
 * LeetCode 2396 · 严格回文的数字 / Strictly Palindromic Number · Medium
 * 配套笔记  ../LT_2396_双指针_严格回文的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [9] → false
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #997
 * https://leetcode.cn/problems/strictly-palindromic-number/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2396.Strictly%20Palindromic%20Number/README.md
 */
public class LT2396StrictlyPalindromicNumber {
    public boolean isStrictlyPalindromic(int n) {
        return new Method1.Solution().isStrictlyPalindromic(n);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 要求 $n$ 在每一个 $2..n-2$ 进制下都是回文。 $n ≥ 4$，可先看特殊进制而非真的转换所有进制。 $n=4$ 的二进制为 $100$； $n>4$ 时 $n-2$ 进制为 $12$。两者都不是回文，因此恒为假。 当 $n = 4$ 时，二进制表示为 $100$，不是回文串； 当 $n \gt 4$ 时，此时 $n - 2$ 进制表示为 $12$，不是回文串。 因此，我们可以直接返回 `false`。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2396.Strictly%20Palindromic%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isStrictlyPalindromic(int n) {
                // 要求 n 在每一个 2..n-2 进制下都是回文。 n \ge 4，可先看特殊进制而非真的转换所有进制。 n=4 的二进制为 100； n>4 时 n-2 进制为 12。两者都不是回文，因此恒为假。
                return false;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2301_2400/s2396_strictly_palindromic_number/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean isStrictlyPalindromic(int n) {
                for (int i = 2; i <= n - 2; i++) {
                    String num = Integer.toString(i);
                    String s = baseConversion(num, 10, i);
                    if (!checkPalindrome(s)) {
                        return false;
                    }
                }
                return true;
            }

            private String baseConversion(String number, int sBase, int dBase) {
                // Parse the number with source radix
                // and return in specified radix(base)
                return Integer.toString(Integer.parseInt(number, sBase), dBase);
            }

            private boolean checkPalindrome(String s) {
                int start = 0;
                // end 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int end = s.length() - 1;
                while (start <= end) {
                    if (s.charAt(start) != s.charAt(end)) {
                        return false;
                    }
                    start++;
                    end--;
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2396, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2396,\"name\":\"isStrictlyPalindromic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[9],\"expected\":false},{\"inputs\":[4],\"expected\":false}]}";
}
