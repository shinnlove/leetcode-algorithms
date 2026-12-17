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
 * LeetCode 1304 · 和为零的 N 个不同整数 / Find N Unique Integers Sum up to Zero · Easy
 * 配套笔记  ../LT_1304_数学与数论_和为零的_N_个不同整数.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → [-7,-1,1,3,4]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #852
 * https://leetcode.cn/problems/find-n-unique-integers-sum-up-to-zero/
 * 构造、构造 + 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1304.Find%20N%20Unique%20Integers%20Sum%20up%20to%20Zero/README.md
 */
public class LT1304FindNUniqueIntegersSumUpToZero {
    public int[] sumZero(int n) {
        return new Method1.Solution().sumZero(n);
    }

    public int[] sumZeroV2(int n) {
        return new Method2.Solution().sumZero(n);
    }

    /**
     * 解法 1 · 构造
     * 需要 $n$ 个互不相同且和为 $0$ 的整数。随机选取后再调整容易破坏互异性。互为相反数的一对已经和为 $0$，因此放入 $1,-1,\ldots,k,-k$。若 $n$ 为奇数，再补一个 $0$，和与互异性同时成立。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1304.Find%20N%20Unique%20Integers%20Sum%20up%20to%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sumZero(int n) {
                int[] ans = new int[n];
                for (int i = 1, j = 0; i <= n / 2; ++i) {
                    ans[j++] = i;
                    ans[j++] = -i;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 构造 + 数学
     * 成对构造需要处理奇偶。将 $1$ 到 $n-1$ 直接放入，最后一项取前 $n-1$ 项之和的相反数，和必为 $0$，且该项不等于已有任一正整数。写法更短，仍保证互异。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1304.Find%20N%20Unique%20Integers%20Sum%20up%20to%20Zero/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] sumZero(int n) {
                int[] ans = new int[n];
                for (int i = 1; i < n; ++i) {
                    ans[i] = i;
                }
                ans[0] = -(n * (n - 1) / 2);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1304, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1304,\"name\":\"sumZero\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":[-7,-1,1,3,4]},{\"inputs\":[3],\"expected\":[-1,0,1]},{\"inputs\":[1],\"expected\":[0]}]}";
}
