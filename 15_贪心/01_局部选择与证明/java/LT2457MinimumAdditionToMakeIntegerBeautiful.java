package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2457 · 美丽整数的最小增量 / Minimum Addition to Make Integer Beautiful · Medium
 * 配套笔记  ../LT_2457_贪心_美丽整数的最小增量.md
 * 手算样例 1（参数列表 → 参考结果）  [16,6] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1850
 * https://leetcode.cn/problems/minimum-addition-to-make-integer-beautiful/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2457.Minimum%20Addition%20to%20Make%20Integer%20Beautiful/README.md
 */
public class LT2457MinimumAdditionToMakeIntegerBeautiful {
    public long makeIntegerBeautiful(long n, int target) {
        return new Method1.Solution().makeIntegerBeautiful(n, target);
    }

    /**
     * 解法 1 · 贪心
     * $n ≤ 10^{12}$，要加尽可能小的 $x$ 使数位和 $≤ target$。把最低非零位进位到更高位，数位和会下降，相当于把后缀变成 $0$ 并入上一位。 循环：若 $n+x$ 的数位和仍大，找到最低非零位所在十幂 $p$，令 $x$ 变为「该位以上加一再乘 $p$」减去 $n$。直至数位和合格。
     * 时间复杂度 O(log^2 n)，空间复杂度 O(1)。其中 n 给题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2457.Minimum%20Addition%20to%20Make%20Integer%20Beautiful/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long makeIntegerBeautiful(long n, int target) {
                long x = 0;
                while (f(n + x) > target) {
                    long y = n + x;
                    long p = 10;
                    while (y % 10 == 0) {
                        y /= 10;
                        p *= 10;
                    }
                    x = (y / 10 + 1) * p - n;
                }
                return x;
            }

            private int f(long x) {
                int y = 0;
                // 边界自测  令 x 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (x > 0) {
                    y += x % 10;
                    x /= 10;
                }
                return y;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2457, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2457,\"name\":\"makeIntegerBeautiful\",\"systemdesign\":false,\"examples\":[{\"inputs\":[16,6],\"expected\":4},{\"inputs\":[467,6],\"expected\":33},{\"inputs\":[1,1],\"expected\":0}]}";
}
