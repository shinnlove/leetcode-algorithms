package com.shinnlove.springall.algorithm.leetcode.math_20.combinatorics;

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
 * LeetCode 2221 · 数组的三角和 / Find Triangular Sum of an Array · Medium
 * 配套笔记  ../LT_2221_数学与数论_数组的三角和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 8
 * 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
 * 20_数学与数论 / 03_组合计数与模运算 · 全局 #1312
 * https://leetcode.cn/problems/find-triangular-sum-of-an-array/
 * 模拟、组合数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2221.Find%20Triangular%20Sum%20of%20an%20Array/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/75/b/2221.md
 */
public class LT2221FindTriangularSumOfAnArray {
    public int triangularSum(int[] nums) {
        return new Method1.Solution().triangularSum(nums);
    }

    public int triangularSumV2(int[] nums) {
        return new Method2.Solution().triangularSum(nums);
    }

    /**
     * 解法 1 · 模拟
     * 每一轮把相邻两数之和模 $10$ 写成新数组，直到剩一个数。 $n ≤ 10^3$，模拟 $n$ 轮、第 $k$ 轮做 $k$ 次加法，总时间 $O(n^2)$，可以通过。无需闭式或组合数，按题意原地更新即可。 从长为 $n-1$ 的一轮做到长为 $1$，内层把 $nums[i]$ 写成 $(nums[i]+nums[i+1]) \bmod 10$。最后留下的 $nums[0]$ 即三角和。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2221.Find%20Triangular%20Sum%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int triangularSum(int[] nums) {
                for (int k = nums.length - 1; k > 0; --k) {
                    for (int i = 0; i < k; ++i) {
                        nums[i] = (nums[i] + nums[i + 1]) % 10;
                    }
                }
                return nums[0];
            }
        }
    }

    /**
     * 解法 2 · 组合数学
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/75/b/2221.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = 10;
            private static final int MX = 1000;
            private static final int[] POW2 = new int[]{2, 4, 8, 6};

            // 计算组合数，需要计算阶乘及其逆元
            private static final int[] f = new int[MX + 1]; // f[n] = n!（去掉质因子 2 和 5）
            private static final int[] invF = new int[MX + 1]; // invF[n] = n!^-1（去掉质因子 2 和 5）
            private static final int[] p2 = new int[MX + 1]; // n! 中的 2 的幂次
            private static final int[] p5 = new int[MX + 1]; // n! 中的 5 的幂次

            private static boolean initialized = false;

            // 这样写比 static block 快
            private void init() {
                if (initialized) {
                    return;
                }
                initialized = true;

                f[0] = invF[0] = 1;
                for (int i = 1; i <= MX; i++) {
                    int x = i;

                    // 分离质因子 2，计算 2 的幂次
                    int e2 = Integer.numberOfTrailingZeros(x);
                    x >>= e2;
            
                    // 分离质因子 5，计算 5 的幂次
                    int e5 = 0;
                    while (x % 5 == 0) {
                        e5++;
                        x /= 5;
                    }

                    f[i] = f[i - 1] * x % MOD;
                    invF[i] = pow(f[i], 3); // 欧拉定理求逆元
                    p2[i] = p2[i - 1] + e2;
                    p5[i] = p5[i - 1] + e5;
                }
            }

            private int pow(int x, int n) {
                int res = 1;
                // 1. 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    if (n % 2 > 0) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 1 → 1 → 1。
                        res = res * x % MOD;
                    }
                    x = x * x % MOD;
                    n /= 2;
                }
                return res;
            }

            private int comb(int n, int k) {
                int e2 = p2[n] - p2[k] - p2[n - k];
                return f[n] * invF[k] * invF[n - k] *
                        (e2 > 0 ? POW2[(e2 - 1) % 4] : 1) *
                        (p5[n] - p5[k] - p5[n - k] > 0 ? 5 : 1) % MOD;
            }

            public int triangularSum(int[] nums) {
                init();
                int n = nums.length;
                int ans = 0;
                for (int i = 0; i < n; i++) {
                    ans += comb(n - 1, i) * nums[i];
                }
                return ans % MOD;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2221, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2221,\"name\":\"triangularSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":8},{\"inputs\":[[5]],\"expected\":5}]}";
}
