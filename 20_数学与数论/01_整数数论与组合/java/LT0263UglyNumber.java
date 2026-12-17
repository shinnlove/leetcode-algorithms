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
 * LeetCode 263 · 丑数 / Ugly Number · Easy
 * 配套笔记  ../LT_0263_数学与数论_丑数.md
 * 只消除因子二三五，最后应为一。
 * 手算样例 1（参数列表 → 参考结果）  [6] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #439
 * https://leetcode.cn/problems/ugly-number/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0263.Ugly%20Number/README.md
 */
public class LT0263UglyNumber {
    public boolean isUgly(int n) {
        return new Method1.Solution().isUgly(n);
    }

    /**
     * 解法 1 · 逐次除去因子 2、3、5
     * 丑数的质因子只能是 $2,3,5$。非正数直接否决；否则不断除掉这三个因子，最后剩 $1$ 则为丑数。
     * 每几步至少消去一位二进制位，时间 O(log(n+1))，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0263.Ugly%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isUgly(int n) {
                if (n < 1) return false;
                while (n % 2 == 0) {
                    n /= 2;
                }
                while (n % 3 == 0) {
                    n /= 3;
                }
                while (n % 5 == 0) {
                    n /= 5;
                }
                return n == 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(263, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":263,\"name\":\"isUgly\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6],\"expected\":true},{\"inputs\":[1],\"expected\":true},{\"inputs\":[14],\"expected\":false}]}";
}
