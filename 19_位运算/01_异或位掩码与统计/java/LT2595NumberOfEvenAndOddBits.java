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
 * LeetCode 2595 · 奇偶位数 / Number of Even and Odd Bits · Easy
 * 配套笔记  ../LT_2595_位运算_奇偶位数.md
 * 手算样例 1（参数列表 → 参考结果）  [50] → [1,2]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1675
 * https://leetcode.cn/problems/number-of-even-and-odd-bits/
 * 枚举、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2595.Number%20of%20Even%20and%20Odd%20Bits/README.md
 */
public class LT2595NumberOfEvenAndOddBits {
    public int[] evenOddBit(int n) {
        return new Method1.Solution().evenOddBit(n);
    }

    public int[] evenOddBitV2(int n) {
        return new Method2.Solution().evenOddBit(n);
    }

    /**
     * 解法 1 · 枚举
     * $n$ 的范围不超过 $10^3$，从低位到高位逐位检查即可。下标奇偶用 $i\oplus 1$ 翻转，该位为 $1$ 则对应计数加一。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2595.Number%20of%20Even%20and%20Odd%20Bits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] evenOddBit(int n) {
                int[] ans = new int[2];
                for (int i = 0; n > 0; n >>= 1, i ^= 1) {
                    ans[i] += n & 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 方法一位数与 $log n$ 成正比。偶数下标的位恰好是掩码 `0x5555`，与 $n$ 按位与后统计 $1$ 的个数即偶数位；奇数位用补掩码同样处理，常数时间。
     * 时间复杂度 O(1)，空间复杂度 O(1)。其中 n 为给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2595.Number%20of%20Even%20and%20Odd%20Bits/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] evenOddBit(int n) {
                int mask = 0x5555;
                int even = Integer.bitCount(n & mask);
                int odd = Integer.bitCount(n & ~mask);
                return new int[] {even, odd};
            }
        }
    }


    /**
     * 解法 3 · 反转顺序实现
     * 扫描机器字的 W 位为 O(W) 时间，两个计数 O(1)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2595.java
     */
    public static class Method3 {
        public static class Solution {
        public int[] evenOddBit(int n) {
            String str = Integer.toBinaryString(n);
            String reverse = new StringBuilder(str).reverse().toString();
            int even = 0;
            int odd = 0;
            for (int i = 0; i < str.length(); i++) {
                if (i % 2 == 0) {
                    if (reverse.charAt(i) == '1') {
                        even++;
                    }
                } else {
                    if (reverse.charAt(i) == '1') {
                        // 样例 1 中，观察本行执行后 odd 的变化（节选）  1 → 2。
                        odd++;
                    }
                }
            }
            return new int[] {even, odd};
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2595, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2595,\"name\":\"evenOddBit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[50],\"expected\":[1,2]},{\"inputs\":[2],\"expected\":[0,1]}]}";
}
