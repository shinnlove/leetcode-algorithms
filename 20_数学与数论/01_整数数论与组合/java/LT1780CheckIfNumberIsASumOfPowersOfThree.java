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
 * LeetCode 1780 · 判断一个数字是否可以表示成三的幂的和 / Check if Number is a Sum of Powers of Three · Medium
 * 配套笔记  ../LT_1780_数学与数论_判断一个数字是否可以表示成三的幂的和.md
 * 手算样例 1（参数列表 → 参考结果）  [12] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1331
 * https://leetcode.cn/problems/check-if-number-is-a-sum-of-powers-of-three/
 * 数学分析
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1780.Check%20if%20Number%20is%20a%20Sum%20of%20Powers%20of%20Three/README.md
 */
public class LT1780CheckIfNumberIsASumOfPowersOfThree {
    public boolean checkPowersOfThree(int n) {
        return new Method1.Solution().checkPowersOfThree(n);
    }

    /**
     * 解法 1 · 数学分析
     * 判断 $n$ 能否写成若干互异三的幂之和。这等价于三进制里每一位只能是 $0$ 或 $1$，不能出现 $2$。 反复取 $n\bmod 3$，若余数大于 $1$ 则失败，否则整除 $3$ 继续，直到 $n$ 变为 $0$。
     * 时间复杂度 O(log_3 n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1780.Check%20if%20Number%20is%20a%20Sum%20of%20Powers%20of%20Three/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkPowersOfThree(int n) {
                // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    if (n % 3 > 1) {
                        return false;
                    }
                    n /= 3;
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1780, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1780,\"name\":\"checkPowersOfThree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12],\"expected\":true},{\"inputs\":[91],\"expected\":true},{\"inputs\":[21],\"expected\":false}]}";
}
