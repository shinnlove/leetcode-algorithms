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
 * LeetCode 476 · 数字的补数 / Number Complement · Easy
 * 配套笔记  ../LT_0476_位运算_数字的补数.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → 2
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1530
 * https://leetcode.cn/problems/number-complement/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0476.Number%20Complement/README.md
 */
public class LT0476NumberComplement {
    public int findComplement(int num) {
        return new Method1.Solution().findComplement(num);
    }

    /**
     * 解法 1 · 位运算
     * 补数是在不含前导零的二进制长度内按位取反。直接取反会连高位的 $0$ 一起翻成 $1$。 用 $2^{bit\_length}-1$ 做掩码，与原数异或，只翻转有效位。 掩码长度恰好等于最高位 $1$ 的位置，前导零不会进入结果。
     * 时间复杂度 O(log num)，空间复杂度 O(1)。其中 num 为输入的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0476.Number%20Complement/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findComplement(int num) {
                return num ^ ((1 << (32 - Integer.numberOfLeadingZeros(num))) - 1);
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 确定最高位最多 O(W) 步，构造掩码只需 O(1) 辅助。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0476_number_complement/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findComplement(int num) {
                return ~num & ((Integer.highestOneBit(num) << 1) - 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(476, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":476,\"name\":\"findComplement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":2},{\"inputs\":[1],\"expected\":0}]}";
}
