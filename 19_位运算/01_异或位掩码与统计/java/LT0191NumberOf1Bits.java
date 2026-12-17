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
 * LeetCode 191 · 位1的个数 / Number of 1 Bits · Easy
 * 配套笔记  ../LT_0191_位运算_位1的个数.md
 * n&(n-1) 每次消掉最低有效一位。
 * 手算样例 1（参数列表 → 参考结果）  [11] → 3
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #180
 * https://leetcode.cn/problems/number-of-1-bits/
 * 位运算、lowbit、Bit Mask - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0191.Number%20of%201%20Bits/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-one-bits.md
 */
public class LT0191NumberOf1Bits {
    public int hammingWeight(int n) {
        return new Method1.Solution().hammingWeight(n);
    }

    public int hammingWeightV2(int n) {
        return new Method2.Solution().hammingWeight(n);
    }

    public int hammingWeightV3(int n) {
        return new Method3.Solution().hammingWeight(n);
    }

    /**
     * 解法 1 · 位运算
     * 统计二进制中 $1$ 的个数。逐位检查要看满 $32$ 位。 $n\mathbin{\&}(n-1)$ 会清掉最低的 $1$，循环次数等于 $1$ 的个数，比固定 $32$ 次更省。 利用 `n & (n - 1)` 消除 `n` 中最后一位 1 这一特点，优化过程：
     * 时间 O(b)，b 为整数一位的个数，32 位 int 中 b<=32；辅助空间 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0191.Number%20of%201%20Bits/README.md
     */
    public static class Method1 {
        public static class Solution {
            // you need to treat n as an unsigned value
            public int hammingWeight(int n) {
                int ans = 0;
                while (n != 0) {
                    // 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                    n &= n - 1;
                    ++ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · lowbit
     * 方法一用 $n\mathbin{\&}(n-1)$。 $lowbit=n\mathbin{\&}-n$ 同样取出最低的 $1$，减去它再循环，语义等价，便于和树状数组那套位运算对应。 `x -= (x & -x)` 可以消除二进制形式的最后一位 1。 同 剑指 Offer 15. 二进制中 1 的个数
     * 时间 O(b)，b 为整数一位的个数，32 位 int 中 b<=32；辅助空间 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0191.Number%20of%201%20Bits/README.md
     */
    public static class Method2 {
        public static class Solution {
            // you need to treat n as an unsigned value
            public int hammingWeight(int n) {
                int ans = 0;
                while (n != 0) {
                    n -= (n & -n);
                    ++ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Bit Mask - I
     * We are asked to count how many `1` bits are present in the binary representation of an integer `n`. This value is also known as the Hamming Weight or population count. A straightforward way to do this is to: - check each bit position one by one - see whether that bit is set (`1`) or not (`0`) Since integers are typically represented using 32 bits, we can safely check all 32 bit positions. At each position: - create a mask w…
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-one-bits.md
     */
    public static class Method3 {
        public static class Solution {
            public int hammingWeight(int n) {
                int res = 0;
                for (int i = 0; i < 32; i++) {
                    // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    if ((1 << i & n) != 0) {
                        res++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(191, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":191,\"name\":\"hammingWeight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[11],\"expected\":3},{\"inputs\":[128],\"expected\":1},{\"inputs\":[2147483645],\"expected\":30}]}";
}
