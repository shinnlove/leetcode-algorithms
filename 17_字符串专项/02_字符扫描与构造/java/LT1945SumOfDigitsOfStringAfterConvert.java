package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1945 · 字符串转化后的各位数字之和 / Sum of Digits of String After Convert · Easy
 * 配套笔记  ../LT_1945_字符串专项_字符串转化后的各位数字之和.md
 * 手算样例 1（参数列表 → 参考结果）  ["zbax",2] → 8
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1733
 * https://leetcode.cn/problems/sum-of-digits-of-string-after-convert/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1945.Sum%20of%20Digits%20of%20String%20After%20Convert/README.md
 */
public class LT1945SumOfDigitsOfStringAfterConvert {
    public int getLucky(String s, int k) {
        return new Method1.Solution().getLucky(s, k);
    }

    /**
     * 解法 1 · 模拟
     * 先把字母换成位置数字再做 $k$ 次数位和。变换规则已给定，按描述模拟即可。 字母映射后字符串长度仍为 $O(n)$，随后每次数位和使值迅速变小，循环 $k$ 次后转回整数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1945.Sum%20of%20Digits%20of%20String%20After%20Convert/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getLucky(String s, int k) {
                StringBuilder sb = new StringBuilder();
                for (char c : s.toCharArray()) {
                    sb.append(c - 'a' + 1);
                }
                s = sb.toString();
                while (k-- > 0) {
                    int t = 0;
                    for (char c : s.toCharArray()) {
                        t += c - '0';
                    }
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "17" → "8"。
                    s = String.valueOf(t);
                }
                return Integer.parseInt(s);
            }
        }
    }


    /**
     * 解法 2 · 乘除取位、递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1945.%20Sum%20of%20Digits%20of%20String%20After%20Convert
     */
    public static class Method2 {
        public static class Solution {
          public int getLucky(String s, int k) {
            int ans = convert(s);
            for (int i = 1; i < k; ++i)
              ans = getDigitSum(ans);
            return ans;
          }

          private int convert(final String s) {
            int sum = 0;
            for (final char c : s.toCharArray()) {
              final int val = c - 'a' + 1;
              // Do one transform to prevent integer overflow.
              sum += val < 10 ? val : (val % 10 + val / 10);
            }
            return sum;
          }

          private int getDigitSum(int num) {
            int digitSum = 0;
            // 1. 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
            while (num > 0) {
              digitSum += num % 10;
              // 2. 样例 1 中，观察本行执行后 num 的变化（节选）  1 → 0。
              num /= 10;
            }
            return digitSum;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1945, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1945,\"name\":\"getLucky\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"zbax\",2],\"expected\":8}]}";
}
