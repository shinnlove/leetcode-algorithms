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
 * LeetCode 693 · 交替位二进制数 / Binary Number with Alternating Bits · Easy
 * 配套笔记  ../LT_0693_位运算_交替位二进制数.md
 * 模拟：判断相邻二进制位是否严格交替。逐位比较即可。   反复取最低位并右移，与上一比特相同则失败，扫完为真。
 * 手算样例 1（参数列表 → 参考结果）  [5] → true
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #875
 * https://leetcode.cn/problems/binary-number-with-alternating-bits/
 * 模拟、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0693.Binary%20Number%20with%20Alternating%20Bits/README.md
 */
public class LT0693BinaryNumberWithAlternatingBits {
    public boolean hasAlternatingBits(int n) {
        return new Method1.Solution().hasAlternatingBits(n);
    }

    public boolean hasAlternatingBitsV2(int n) {
        return new Method2.Solution().hasAlternatingBits(n);
    }

    /**
     * 解法 1 · 模拟
     * 判断相邻二进制位是否严格交替。逐位比较即可。 反复取最低位并右移，与上一比特相同则失败，扫完为真。 我们将 $n$ 循环右移直至为 $0$，依次检测 $n$ 的二进制位是否交替出现。若循环过程中发现 $0$, $1$ 没有交替出现，直接返回 $false$。否则循环结束返回 $true$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0693.Binary%20Number%20with%20Alternating%20Bits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasAlternatingBits(int n) {
                int prev = -1;
                while (n != 0) {
                    // 样例 1 中，观察本行执行后 curr 的变化（节选）  1 → 0 → 1。
                    int curr = n & 1;
                    if (prev == curr) {
                        return false;
                    }
                    prev = curr;
                    n >>= 1;
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 模拟是 $O(log n)$。 $n\oplus(n\gg 1)$ 若各位交替会变成一串 $1$，再与 $n+1$ 相与应为 $0$，常数时间判定。 假设 $01$ 交替出现，那么我们可以通过错位异或将尾部全部转为 $1$，加 $1$ 可以得到 $2$ 的幂次的一个数 $n$（ $n$ 中只有一个位是 $1$），接着利用 $n \& (n + 1)$ 可以消除最后一位的 $1$。 此时判断是否为 $0$，若是，说明假设成立，是 $01$ 交替串。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0693.Binary%20Number%20with%20Alternating%20Bits/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean hasAlternatingBits(int n) {
                n ^= (n >> 1);
                return (n & (n + 1)) == 0;
            }
        }
    }


    /**
     * 解法 3 · 位异或、位掩码
     * 扫描 W 位 O(W)，直接异或判定在机器字模型 O(1)，辅助 O(1)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_693.java
     */
    public static class Method3 {
        public static class Solution {
        public boolean hasAlternatingBits(int n) {
            return Integer.bitCount(((n >> 1) ^ n) + 1) == 1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(693, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":693,\"name\":\"hasAlternatingBits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":true},{\"inputs\":[7],\"expected\":false},{\"inputs\":[11],\"expected\":false}]}";
}
