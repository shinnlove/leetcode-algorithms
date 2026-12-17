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
 * LeetCode 2749 · 得到整数零需要执行的最少操作数 / Minimum Operations to Make the Integer Zero · Medium
 * 配套笔记  ../LT_2749_位运算_得到整数零需要执行的最少操作数.md
 * 手算样例 1（参数列表 → 参考结果）  [3,-2] → 3
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1087
 * https://leetcode.cn/problems/minimum-operations-to-make-the-integer-zero/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2749.Minimum%20Operations%20to%20Make%20the%20Integer%20Zero/README.md
 */
public class LT2749MinimumOperationsToMakeTheIntegerZero {
    public int makeTheIntegerZero(int num1, int num2) {
        return new Method1.Solution().makeTheIntegerZero(num1, num2);
    }

    /**
     * 解法 1 · 枚举
     * 每次从 $num1$ 减去 $2^i+num2$，求最少次数使结果为 $0$。 $i$ 的范围大，搜索减数序列不可行。 若恰做 $k$ 次，则 $x=num1-k· num2$ 必须能写成 $k$ 个二的幂之和，即 $x≥ k$ 且 $x$ 的二进制中 $1$ 的个数不超过 $k$。 $k$ 从 $1$ 递增，一旦 $x<0$ 即可停止。
     * 时间复杂度 O(log x)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2749.Minimum%20Operations%20to%20Make%20the%20Integer%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int makeTheIntegerZero(int num1, int num2) {
                for (long k = 1;; ++k) {
                    long x = num1 - k * num2;
                    // 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x < 0) {
                        break;
                    }
                    if (Long.bitCount(x) <= k && k <= x) {
                        return (int) k;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2749, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2749,\"name\":\"makeTheIntegerZero\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,-2],\"expected\":3},{\"inputs\":[5,7],\"expected\":-1}]}";
}
