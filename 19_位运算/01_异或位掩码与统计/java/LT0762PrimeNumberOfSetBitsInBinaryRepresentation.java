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
 * LeetCode 762 · 二进制表示中质数个计算置位 / Prime Number of Set Bits in Binary Representation · Easy
 * 配套笔记  ../LT_0762_位运算_二进制表示中质数个计算置位.md
 * 手算样例 1（参数列表 → 参考结果）  [6,10] → 4
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1367
 * https://leetcode.cn/problems/prime-number-of-set-bits-in-binary-representation/
 * 数学 + 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0762.Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation/README.md
 */
public class LT0762PrimeNumberOfSetBitsInBinaryRepresentation {
    public int countPrimeSetBits(int left, int right) {
        return new Method1.Solution().countPrimeSetBits(left, right);
    }

    /**
     * 解法 1 · 数学 + 位运算
     * 区间长度不超过 $10^4$，上界 $10^6$，二进制中 $1$ 的个数至多 $20$。枚举每个数统计比特再判断质数完全可行。 $20$ 以内质数只有八个，放进集合后 $bit\_count$ 一次查询即可。不必对每个个数做试除。
     * 时间复杂度 O(n log m)。其中 n = right - left + 1，而 m 为 [left,.. right] 范围内的最大数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0762.Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static Set<Integer> primes = Set.of(2, 3, 5, 7, 11, 13, 17, 19);

            public int countPrimeSetBits(int left, int right) {
                int ans = 0;
                for (int i = left; i <= right; ++i) {
                    if (primes.contains(Integer.bitCount(i))) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0762_prime_number_of_set_bits_in_binary_representation/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int countPrimeSetBits(int left, int right) {
                int count = 0;
                boolean[] notPrime = new boolean[33];
                notPrime[0] = true;
                notPrime[1] = true;
                sieve(notPrime);
                for (int i = left; i <= right; i++) {
                    // 1. 样例 1 中，观察本行执行后 num 的变化（节选）  6 → 7 → 8 → 9。
                    int num = i;
                    int setBits = 0;
                    // 2. 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (num > 0) {
                        num = num & (num - 1);
                        setBits++;
                    }
                    if (!notPrime[setBits]) {
                        count++;
                    }
                }
                return count;
            }

            private void sieve(boolean[] notPrime) {
                for (int i = 2; i <= 32; i++) {
                    if (!notPrime[i]) {
                        for (int j = 2 * i; j <= 32; j += i) {
                            notPrime[j] = true;
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(762, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":762,\"name\":\"countPrimeSetBits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,10],\"expected\":4},{\"inputs\":[10,15],\"expected\":5}]}";
}
