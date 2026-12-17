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
 * LeetCode 1318 · 或运算的最小翻转次数 / Minimum Flips to Make a OR b Equal to c · Medium
 * 配套笔记  ../LT_1318_位运算_或运算的最小翻转次数.md
 * 手算样例 1（参数列表 → 参考结果）  [2,6,5] → 3
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #736
 * https://leetcode.cn/problems/minimum-flips-to-make-a-or-b-equal-to-c/
 * 位运算、位异或
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1318.Minimum%20Flips%20to%20Make%20a%20OR%20b%20Equal%20to%20c/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-flips-to-make-a-or-b-equal-to-c.cpp
 */
public class LT1318MinimumFlipsToMakeAOrBEqualToC {
    public int minFlips(int a, int b, int c) {
        return new Method1.Solution().minFlips(a, b, c);
    }

    public int minFlipsV2(int a, int b, int c) {
        return new Method2.Solution().minFlips(a, b, c);
    }

    /**
     * 解法 1 · 位运算
     * 按位或等于 $c$ 的最少翻转。位与位独立，不必枚举整数。对每一位：若 $c$ 该位为 $0$，则 $a$、 $b$ 中每一个 $1$ 都要翻掉；若为 $1$，则仅当 $a$、 $b$ 该位都为 $0$ 时需要翻一次。累加 $32$ 位即可。 我们可以枚举 $a$, $b$, $c$ 的二进制表示的每一位，分别记为 $x$, $y$, $z$。如果 $x$ 和 $y$ 的按位或运算结果与 $z$ 不同，此时我们判断 $x$ 和 $y$ 是否都是 $1$，如果是，则需要翻转两次，否则只需要翻转一次。我们将所有需要翻转的次数累加即可。
     * 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M 是题目中数字的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1318.Minimum%20Flips%20to%20Make%20a%20OR%20b%20Equal%20to%20c/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minFlips(int a, int b, int c) {
                // 按位或等于 c 的最少翻转。位与位独立，不必枚举整数。对每一位：若 c 该位为 0，则 a、 b 中每一个 1 都要翻掉；若为 1，则仅当 a、 b 该位都为 0 时需要翻一次。累加 32 位即可。
                int ans = 0;
                for (int i = 0; i < 32; ++i) {
                    // 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                    int x = a >> i & 1, y = b >> i & 1, z = c >> i & 1;
                    ans += z == 0 ? x + y : (x == 0 && y == 0 ? 1 : 0);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位异或
     * 时间 O(5)，空间 O(1)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1318_minimum_flips_to_make_a_or_b_equal_to_c/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public static int csb(int n) {
                int cnt = 0;
                // 1. 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    int rsb = n & -n;
                    n -= rsb;
                    // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 1。
                    cnt++;
                }
                return cnt;
            }

            public int minFlips(int a, int b, int c) {
                int ans = 0;
                int or = a | b;
                ans += csb(or ^ c);
                int and = a & b;
                ans += csb(and & ~c);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1318, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1318,\"name\":\"minFlips\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,6,5],\"expected\":3},{\"inputs\":[4,2,7],\"expected\":1},{\"inputs\":[1,2,3],\"expected\":0}]}";
}
