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
 * LeetCode 342 · 4的幂 / Power of Four · Easy
 * 配套笔记  ../LT_0342_位运算_4的幂.md
 * 手算样例 1（参数列表 → 参考结果）  [16] → true
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #526
 * https://leetcode.cn/problems/power-of-four/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0342.Power%20of%20Four/README.md
 */
public class LT0342PowerOfFour {
    public boolean isPowerOfFour(int n) {
        return new Method1.Solution().isPowerOfFour(n);
    }

    /**
     * 解法 1 · 位运算
     * 判断是否为 $4$ 的幂。循环除以 $4$ 可行，但有位运算闭式。 $4^x=2^{2x}$，故须为正、恰一个 $1$，且该 $1$ 落在偶数位。 $n\& (n-1)=0$ 保证是 $2$ 的幂； $n\& 0xAAAAAAAA=0$ 排除奇数位上的那一个 $1$。三条件同时成立即可。 如果一个数是 $4$ 的幂次方，那么这个数必须是大于 $0$ 的。不妨假设这个数是 $4^x$，即 $2^{2x}$，那么这个数的二进制表示中有且仅有一个 $1$，且这个 $1$ 出现在偶数位上。 因此，我们首先判断这个数是否大于 $0$，然后判断这个数是否是 $2^{2x}$，即 $n$ 与 $n-1$ 的按位与结果是否为 $0$，最后判断这个数的 $1$ 是否出现在偶数位上，即 $n$ 与 `0xAAAAAAAA` 的按位与结果是否为 $0$。如果这三个条件都满足，那么这个数就是 $4$ 的幂次方。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0342.Power%20of%20Four/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPowerOfFour(int n) {
                return n > 0 && (n & (n - 1)) == 0 && (n & 0xaaaaaaaa) == 0;
            }
        }
    }


    /**
     * 解法 2 · 递归
     * A number is a power of four if we can repeatedly divide it by 4 until we reach 1. If at any point the number is not divisible by 4 (or becomes zero or negative), it cannot be a power of four. This naturally leads to a recursive solution where we reduce the problem size by dividing by 4 at each step.
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/power-of-four.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPowerOfFour(int n) {
                if (n == 1) {
                    return true;
                }
                if (n <= 0 || n % 4 != 0) {
                    return false;
                }
                return isPowerOfFour(n / 4);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(342, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":342,\"name\":\"isPowerOfFour\",\"systemdesign\":false,\"examples\":[{\"inputs\":[16],\"expected\":true},{\"inputs\":[5],\"expected\":false},{\"inputs\":[1],\"expected\":true}]}";
}
