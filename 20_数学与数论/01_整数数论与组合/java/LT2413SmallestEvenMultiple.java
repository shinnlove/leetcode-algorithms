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
 * LeetCode 2413 · 最小偶倍数 / Smallest Even Multiple · Easy
 * 配套笔记  ../LT_2413_数学与数论_最小偶倍数.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → 10
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #959
 * https://leetcode.cn/problems/smallest-even-multiple/
 * 数学、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2413.Smallest%20Even%20Multiple/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/311/a/README.md
 */
public class LT2413SmallestEvenMultiple {
    public int smallestEvenMultiple(int n) {
        return new Method1.Solution().smallestEvenMultiple(n);
    }

    public int smallestEvenMultipleV2(int n) {
        return new Method2.Solution().smallestEvenMultiple(n);
    }

    /**
     * 解法 1 · 数学
     * $n ≤ 150$，求 $2$ 与 $n$ 的最小公倍数。若 $n$ 为偶数，则自身已是 $2$ 的倍数；否则乘 $2$。常数时间即可。
     * 时间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2413.Smallest%20Even%20Multiple/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestEvenMultiple(int n) {
                return n % 2 == 0 ? n : n * 2;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 也可以看成是 $n$ 为奇数时，$n$ 左移一位，否则不变。因此可以用位运算解决。
     * 时间复杂度：O(1)。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/311/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int smallestEvenMultiple(int n) {
                return n << (n & 1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2413, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2413,\"name\":\"smallestEvenMultiple\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":10},{\"inputs\":[6],\"expected\":6}]}";
}
