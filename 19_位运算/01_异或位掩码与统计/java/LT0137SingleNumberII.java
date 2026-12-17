package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 137 · 只出现一次的数字 II / Single Number II · Medium
 * 配套笔记  ../LT_0137_位运算_只出现一次的数字_II.md
 * 其余每个数出现三次，按位模三或有限状态机。
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,3,2]] → 3
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #172
 * https://leetcode.cn/problems/single-number-ii/
 * 位运算、数字电路
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0137.Single%20Number%20II/README.md
 */
public class LT0137SingleNumberII {
    public int singleNumber(int[] nums) {
        return new Method1.Solution().singleNumber(nums);
    }

    public int singleNumberV2(int[] nums) {
        return new Method2.Solution().singleNumber(nums);
    }

    /**
     * 解法 1 · 位运算
     * 其余数出现三次、一个出现一次，异或不再直接可用，因为 $x\oplus x\oplus x=x$。进阶仍要常数空间。按位统计 $1$ 的个数再模 $3$，出现三次的位被清掉，余数即答案对应位。符号位单独处理以免溢出。 我们可以枚举每个二进制位 $i$，对于每个二进制位，我们统计所有数字在该二进制位上的和，如果该二进制位上的和能被 $3$ 整除，那么只出现一次的数字在该二进制位上为 $0$，否则为 $1$。 C++ 在处理符号位时直接加上 INT_MIN，避免对有符号整数进行可能溢出的左移。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组的长度和数组中元素的范围。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0137.Single%20Number%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int singleNumber(int[] nums) {
                // 其余数出现三次、一个出现一次，异或不再直接可用，因为 x\oplus x\oplus x=x。进阶仍要常数空间。按位统计 1 的个数再模 3，出现三次的位被清掉，余数即答案对应位。符号位单独处理以免溢出。
                int ans = 0;
                for (int i = 0; i < 32; i++) {
                    int cnt = 0;
                    for (int num : nums) {
                        // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                        cnt += num >> i & 1;
                    }
                    // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 1 → 0 → 0。
                    cnt %= 3;
                    ans |= cnt << i;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 数字电路
     * 方法一对每个位扫描整数组。用两个整数 $a,b$ 按位表示「该位出现次数模 $3$」，读入下一个数时按真值表更新，一遍扫描完成同样的模 $3$ 计数。 我们考虑一种更高效的方法，该方法使用数字电路来模拟上述的位运算。 一个整数的每个二进制位是 $0$ 或 $1$，只能表示 $2$ 种状态。但我们需要表示当前遍历过的所有整数的第 $i$ 位之和模 $3$ 的结果，因此，我们可以使用 $a$ 和 $b$ 两个整数来表示。那么会有以下三种情况： 1. 整数 $a$ 的第 $i$ 位为 $0$ 且整数 $b$ 的第 $i$ 位为 $0$，表示模 $3$ 结果是 $0$； 1. 整数 $a$ 的第 $i$ 位为 $0$ 且整数 $b$ 的第 $i$ 位为 $1$，表示模 $3$ 结果是 $1$； 1. 整数 $a$ 的第 $i$ 位为 $1$ 且整数 $b$ 的第 $i$ 位为 $0$，表示模 $3$ 结果是 $2$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0137.Single%20Number%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int singleNumber(int[] nums) {
                // 方法一对每个位扫描整数组。用两个整数 a,b 按位表示「该位出现次数模 3」，读入下一个数时按真值表更新，一遍扫描完成同样的模 3 计数。
                int a = 0, b = 0;
                for (int c : nums) {
                    // 样例 1 中，观察本行执行后 aa 的变化（节选）  0 → 2 → 0 → 0。
                    int aa = (~a & b & c) | (a & ~b & ~c);
                    int bb = ~a & (b ^ c);
                    a = aa;
                    b = bb;
                }
                return b;
            }
        }
    }


    /**
     * 解法 3 · 位异或、位掩码、哈希表
     * 位宽 W，逐位计数 O(nW)，固定 32 位时为 O(n)，位寄存器 O(1)；频数表版期望 O(n) 空间。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_137.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Credit: https://discuss.leetcode.com/topic/11877/detailed-explanation-and-generalization-of-the-bitwise-operation-method-for-single-numbers/2
         */
        public int singleNumber(int[] nums) {
            int counter1 = 0;
            int counter2 = 0;
            int mask = 0;
            for (int num : nums) {
                counter2 ^= counter1 & num;
                // 1. 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                counter1 ^= num;
                mask = ~(counter1 & counter2);
                // 2. 样例 1 中，观察本行执行后 counter1 的变化（节选）  2 → 0 → 1 → 3。
                counter1 &= mask;
                counter2 &= mask;
            }
            return counter1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(137, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":137,\"name\":\"singleNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,3,2]],\"expected\":3},{\"inputs\":[[0,1,0,1,0,1,99]],\"expected\":99}]}";
}
