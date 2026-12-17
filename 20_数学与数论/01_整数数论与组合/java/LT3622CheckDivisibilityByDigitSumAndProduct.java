package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 3622 · 判断整除性 / Check Divisibility by Digit Sum and Product · Easy
 * 配套笔记  ../LT_3622_数学与数论_判断整除性.md
 * 手算样例 1（参数列表 → 参考结果）  [99] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1116
 * https://leetcode.cn/problems/check-divisibility-by-digit-sum-and-product/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3622.Check%20Divisibility%20by%20Digit%20Sum%20and%20Product/README.md
 */
public class LT3622CheckDivisibilityByDigitSumAndProduct {
    public boolean checkDivisibility(int n) {
        return new Method1.Solution().checkDivisibility(n);
    }

    /**
     * 解法 1 · 模拟
     * $n≤ 10^6$，取出各位数字后求和与求积即可。用 $divmod$ 从低位剥离，避免转成字符串。 积的初值须为 $1$ 而非 $0$。判断 $n$ 是否整除 $s+p$。位数为 $O(log n)$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为整数 n 的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3622.Check%20Divisibility%20by%20Digit%20Sum%20and%20Product/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkDivisibility(int n) {
                int s = 0, p = 1;
                int x = n;
                while (x != 0) {
                    int v = x % 10;
                    x /= 10;
                    // 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += v;
                    p *= v;
                }
                return n % (s + p) == 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3622, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3622,\"name\":\"checkDivisibility\",\"systemdesign\":false,\"examples\":[{\"inputs\":[99],\"expected\":true},{\"inputs\":[23],\"expected\":false}]}";
}
