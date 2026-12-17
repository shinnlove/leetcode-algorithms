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
 * LeetCode 3794 · 反转字符串前缀 / Reverse String Prefix · Easy
 * 配套笔记  ../LT_3794_双指针_反转字符串前缀.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcd",2] → "bacd"
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1450
 * https://leetcode.cn/problems/reverse-string-prefix/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3794.Reverse%20String%20Prefix/README.md
 */
public class LT3794ReverseStringPrefix {
    public String reversePrefix(String s, int k) {
        return new Method1.Solution().reversePrefix(s, k);
    }

    /**
     * 解法 1 · 模拟
     * 只需反转前 $k$ 个字符， $k$ 不超过串长。切片取前缀反转再拼回后缀即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3794.Reverse%20String%20Prefix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reversePrefix(String s, int k) {
                StringBuilder sb = new StringBuilder(s.substring(0, k));
                return sb.reverse().toString() + s.substring(k);
            }
        }
    }


    /**
     * 解法 2 · 前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3794_reverse_string_prefix/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String reversePrefix(String s, int k) {
                char[] arr = s.toCharArray();
                for (int i = 0; i < k / 2; i++) {
                    char temp = arr[i];
                    arr[i] = arr[k - 1 - i];
                    arr[k - 1 - i] = temp;
                }
                return new String(arr);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3794, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3794,\"name\":\"reversePrefix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",2],\"expected\":\"bacd\"},{\"inputs\":[\"xyz\",3],\"expected\":\"zyx\"},{\"inputs\":[\"hey\",1],\"expected\":\"hey\"}]}";
}
