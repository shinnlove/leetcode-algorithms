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
 * LeetCode 3370 · 仅含置位位的最小整数 / Smallest Number With All Set Bits · Easy
 * 配套笔记  ../LT_3370_位运算_仅含置位位的最小整数.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → 7
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1463
 * https://leetcode.cn/problems/smallest-number-with-all-set-bits/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3370.Smallest%20Number%20With%20All%20Set%20Bits/README.md
 */
public class LT3370SmallestNumberWithAllSetBits {
    public int smallestNumber(int n) {
        return new Method1.Solution().smallestNumber(n);
    }

    /**
     * 解法 1 · 位运算
     * 求不小于 $n$ 的最小「全 $1$」二进制数，即形如 $2^p-1$。 $n ≤ 1000$，左移找最小的 $2^p>n$ 即可。 从 $x=1$ 不断左移，直到 $x-1 ≥ n$，此时 $x-1$ 的每一位都是 $1$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3370.Smallest%20Number%20With%20All%20Set%20Bits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestNumber(int n) {
                int x = 1;
                while (x - 1 < n) {
                    x <<= 1;
                }
                return x - 1;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键、递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3370.java
     */
    public static class Method2 {
        public static class Solution {
        public int smallestNumber(int n) {
            for (int num = n; ; num++) {
                if (allSetBits(num)) {
                    return num;
                }
            }
        }

        private boolean allSetBits(int num) {
            // 样例 1 中，观察本行执行后 binaryStr 的变化（节选）  "101" → "110" → "111"。
            String binaryStr = Integer.toBinaryString(num);
            for (char c : binaryStr.toCharArray()) {
                if (c != '1') {
                    return false;
                }
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3370, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3370,\"name\":\"smallestNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":7},{\"inputs\":[10],\"expected\":15},{\"inputs\":[3],\"expected\":3}]}";
}
