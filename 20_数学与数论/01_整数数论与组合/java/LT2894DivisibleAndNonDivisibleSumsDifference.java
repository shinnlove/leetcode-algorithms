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
 * LeetCode 2894 · 分类求和并作差 / Divisible and Non-divisible Sums Difference · Easy
 * 配套笔记  ../LT_2894_数学与数论_分类求和并作差.md
 * 手算样例 1（参数列表 → 参考结果）  [10,3] → 19
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #812
 * https://leetcode.cn/problems/divisible-and-non-divisible-sums-difference/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2894.Divisible%20and%20Non-divisible%20Sums%20Difference/README.md
 */
public class LT2894DivisibleAndNonDivisibleSumsDifference {
    public int differenceOfSums(int n, int m) {
        return new Method1.Solution().differenceOfSums(n, m);
    }

    /**
     * 解法 1 · 模拟
     * $n$ 不大，遍历 $[1,n]$：能被 $m$ 整除则从答案中减去，否则加上，即 $num_1-num_2$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2894.Divisible%20and%20Non-divisible%20Sums%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int differenceOfSums(int n, int m) {
                int ans = 0;
                for (int i = 1; i <= n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 3 → 0 → 4。
                    ans += i % m == 0 ? -i : i;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2894.%20Divisible%20and%20Non-divisible%20Sums%20Difference
     */
    public static class Method2 {
        public static class Solution {
          public int differenceOfSums(int n, int m) {
            final int sum = (1 + n) * n / 2;
            final int num2 = getDivisibleSum(n, m);
            final int num1 = sum - num2;
            return num1 - num2;
          }

          // Returns the sum of all the integers in [1, n] that are divisible by m.
          private int getDivisibleSum(int n, int m) {
            final int last = n / m * m;
            if (last == 0)
              return 0;
            final int first = m;
            final int count = (last - first) / m + 1;
            return (first + last) * count / 2;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2894, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2894,\"name\":\"differenceOfSums\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,3],\"expected\":19},{\"inputs\":[5,6],\"expected\":15},{\"inputs\":[5,1],\"expected\":-15}]}";
}
