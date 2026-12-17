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
 * LeetCode 2455 · 可被三整除的偶数的平均值 / Average Value of Even Numbers That Are Divisible by Three · Easy
 * 配套笔记  ../LT_2455_数学与数论_可被三整除的偶数的平均值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,6,10,12,15]] → 9
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1766
 * https://leetcode.cn/problems/average-value-of-even-numbers-that-are-divisible-by-three/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2455.Average%20Value%20of%20Even%20Numbers%20That%20Are%20Divisible%20by%20Three/README.md
 */
public class LT2455AverageValueOfEvenNumbersThatAreDivisibleByThree {
    public int averageValue(int[] nums) {
        return new Method1.Solution().averageValue(nums);
    }

    /**
     * 解法 1 · 模拟
     * $n ≤ 1000$，同时为偶数且整除 $3$ 即整除 $6$。累加这些数的和与个数，个数为 $0$ 则返回 $0$，否则整除平均。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2455.Average%20Value%20of%20Even%20Numbers%20That%20Are%20Divisible%20by%20Three/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int averageValue(int[] nums) {
                int s = 0, n = 0;
                for (int x : nums) {
                    if (x % 6 == 0) {
                        // 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += x;
                        ++n;
                    }
                }
                return n == 0 ? 0 : s / n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2455, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2455,\"name\":\"averageValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,6,10,12,15]],\"expected\":9},{\"inputs\":[[1,2,4,7,10]],\"expected\":0}]}";
}
