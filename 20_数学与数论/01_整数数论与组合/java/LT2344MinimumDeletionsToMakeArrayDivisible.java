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
 * LeetCode 2344 · 使数组可以被整除的最少删除次数 / Minimum Deletions to Make Array Divisible · Hard
 * 配套笔记  ../LT_2344_数学与数论_使数组可以被整除的最少删除次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,2,4,3],[9,6,9,3,15]] → 2
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1943
 * https://leetcode.cn/problems/minimum-deletions-to-make-array-divisible/
 * 数学 + 排序、数学 + 枚举（无需排序）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
 */
public class LT2344MinimumDeletionsToMakeArrayDivisible {
    public int minOperations(int[] nums, int[] numsDivide) {
        return new Method1.Solution().minOperations(nums, numsDivide);
    }

    public int minOperationsV2(int[] nums, int[] numsDivide) {
        return new Method2.Solution().minOperations(nums, numsDivide);
    }

    /**
     * 解法 1 · 数学 + 排序
     * 删去若干元素后，剩下的最小值须整除 $numsDivide$ 中每一个。该最小值必是 $\gcd(numsDivide)$ 的因子。 $n$ 可达 $10^5$。 先求 $x=\gcd(numsDivide)$，再将 $nums$ 升序扫描，第一个整除 $x$ 的值之前的个数即为删除次数；若没有则无解。
     * 时间复杂度 O(m + log M + n log n)。其中 n 和 m 分别是数组 nums 和 numsDivide 的长度，而 M 是数组 numsDivide 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums, int[] numsDivide) {
                int x = 0;
                for (int v : numsDivide) {
                    x = gcd(x, v);
                }
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length; ++i) {
                    if (x % nums[i] == 0) {
                        return i;
                    }
                }
                return -1;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 2 · 数学 + 枚举（无需排序）
     * 方法一为找最小合法因子而排序。直接扫描得到能整除 $x$ 的最小 $y$，再数小于 $y$ 的元素，时间降为线性。
     * 时间复杂度 O(m + log M + n)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums 和 numsDivide 的长度，而 M 是数组 numsDivide 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(int[] nums, int[] numsDivide) {
                int x = 0;
                for (int v : numsDivide) {
                    x = gcd(x, v);
                }
                int y = 1 << 30;
                for (int v : nums) {
                    if (x % v == 0) {
                        // y 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                        y = Math.min(y, v);
                    }
                }
                if (y == 1 << 30) {
                    return -1;
                }
                int ans = 0;
                for (int v : nums) {
                    if (v < y) {
                        ++ans;
                    }
                }
                return ans;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2301_2400/s2344_minimum_deletions_to_make_array_divisible/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minOperations(int[] nums, int[] numsDivide) {
                int g = numsDivide[0];
                for (int i : numsDivide) {
                    // 1. 样例 1 中，观察本行执行后 g 的变化（节选）  9 → 3 → 3 → 3。
                    g = gcd(g, i);
                }
                int minOp = 0;
                // 2. 给 smallest 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int smallest = Integer.MAX_VALUE;
                for (int num : nums) {
                    if (g % num == 0) {
                        // 3. smallest 是滚动维护的历史最小值。新候选 num 不能改进时保留原值。
                        smallest = Math.min(smallest, num);
                    }
                }
                for (int num : nums) {
                    if (num < smallest) {
                        ++minOp;
                    }
                }
                return smallest == Integer.MAX_VALUE ? -1 : minOp;
            }

            private int gcd(int a, int b) {
                while (b > 0) {
                    int tmp = a;
                    a = b;
                    b = tmp % b;
                }
                return a;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2344, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2344,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,2,4,3],[9,6,9,3,15]],\"expected\":2},{\"inputs\":[[4,3,6],[8,2,6,10]],\"expected\":-1}]}";
}
