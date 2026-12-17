package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2438 · 二的幂数组中查询范围内的乘积 / Range Product Queries of Powers · Medium
 * 配套笔记  ../LT_2438_前后缀与差分_二的幂数组中查询范围内的乘积.md
 * 手算样例 1（参数列表 → 参考结果）  [15,[[0,1],[2,2],[0,3]]] → [2,4,64]
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1359
 * https://leetcode.cn/problems/range-product-queries-of-powers/
 * 位运算 + 模拟、暴力
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2438.Range%20Product%20Queries%20of%20Powers/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/89/b/README.md
 */
public class LT2438RangeProductQueriesOfPowers {
    public int[] productQueries(int n, int[][] queries) {
        return new Method1.Solution().productQueries(n, queries);
    }

    public int[] productQueriesV2(int n, int[][] queries) {
        return new Method2.Solution().productQueries(n, queries);
    }

    /**
     * 解法 1 · 位运算 + 模拟
     * $n$ 分解为升序的 $2$ 的幂，即其二进制中的各个置位。 $n ≤ 10^9$，用 $n\mathbin{\&}-n$ 反复取最低位即可得到 $powers$，长度不超过 $30$。 询问至多 $10^5$、区间长度至多 $30$，对每个 $[l,r]$ 直接连乘取模即可，不必前缀积。
     * 时间复杂度 O(m log n)，空间复杂度 O(log n)。其中 m 为数组 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2438.Range%20Product%20Queries%20of%20Powers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] productQueries(int n, int[][] queries) {
                int[] powers = new int[Integer.bitCount(n)];
                for (int i = 0; n > 0; ++i) {
                    int x = n & -n;
                    powers[i] = x;
                    n -= x;
                }
                int m = queries.length;
                int[] ans = new int[m];
                final int mod = (int) 1e9 + 7;
                for (int i = 0; i < m; ++i) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 2 → 0。
                    int l = queries[i][0], r = queries[i][1];
                    long x = 1;
                    for (int j = l; j <= r; ++j) {
                        x = x * powers[j] % mod;
                    }
                    ans[i] = (int) x;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 暴力
     * 把 $n$ 分解为若干不同的 $2$ 的幂之和，把这些 $2$ 的幂添加到数组 $powers$ 中。示例 1 的 $n=15=1+2+4+8$，分解得到的 $powers=[1,2,4,8]$。 如何快速分解？这可以用 $\text{lowbit}$ 计算，详见 从集合论到位运算，常见位运算技巧分类总结！ 对于每个询问，直接遍历 $powers$ 的子数组，计算元素积。 注意取模，为什么可以在中途取模，见 模运算的世界：当加减乘除遇上取模。
     * 时间复杂度：O(mlog n)，其中 m 为 queries 的长度。 空间复杂度：O(log n)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/89/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] productQueries(int n, int[][] queries) {
                final int MOD = 1_000_000_007;
                // 例如二进制 1100 分解为 100 + 1000
                // 第一轮循环 lowbit(1100) = 100，然后 1100 ^ 100 = 1000
                // 第二轮循环 lowbit(1000) = 1000，然后 1000 ^ 1000 = 0，循环结束
                List<Integer> powers = new ArrayList<>();
                // 1. 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    int lowbit = n & -n;
                    // 2. 样例 1 中，观察本行执行后 powers 的变化（节选）  [1] → [1,2] → [1,2,4] → [1,2,4,8]。
                    powers.add(lowbit);
                    n ^= lowbit;
                }

                int[] ans = new int[queries.length];
                for (int i = 0; i < queries.length; i++) {
                    int[] q = queries[i];
                    long mul = 1;
                    for (int j = q[0]; j <= q[1]; j++) {
                        mul = mul * powers.get(j) % MOD;
                    }
                    ans[i] = (int) mul;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 前缀和
     * - 时间复杂度：$O(m + log^2 n)$，其中 $m$ 为 $queries$ 的长度。 - 空间复杂度：$O(log^2 n)$。返回值不计入。 比如 $powers=[2^1,2^3,2^4,2^6]$，对应的幂次数组 $e=[1,3,4,6]$。计算 $powers$ 子数组的元素积，等价于先计算 $e$ 中对应的子数组和，然后再计算 $2$ 的幂。比如子数组 $[2^3,2^4,2^6]$ 的元素积为 $2^3× 2^4× 2^6 = 2^{3+4+6}$，我们可以先计算幂次 $3+4+6=13$，再计算 $2^{13}$。 $e$ 的子数组和可以用前缀和快速计算，原理见 前缀和讲解。 为了快速计算 $2$ 的幂，可以预处理 $pow_2$ 数组，其中 $pow_2[i] = 2^i\bmod (10^9+7)$。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/89/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;
            private static final int MX = 436;
            private static final int[] pow2 = new int[MX];

            static {
                pow2[0] = 1;
                for (int i = 1; i < MX; i++) {
                    pow2[i] = pow2[i - 1] * 2 % MOD;
                }
            }

            public int[] productQueries(int n, int[][] queries) {
                List<Integer> s = new ArrayList<>();
                s.add(0);
                // 1. 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                for (; n > 0; n &= n - 1) { // n &= n-1 去掉 n 的最低比特 1
                    int e = Integer.numberOfTrailingZeros(n);
                    // 直接计算 e 的前缀和
                    s.add(s.getLast() + e);
                }

                int[] ans = new int[queries.length];
                for (int i = 0; i < queries.length; i++) {
                    int[] q = queries[i];
                    // 2. 样例 1 中，观察本行执行后 sumE 的变化（节选）  1 → 2 → 6。
                    int sumE = s.get(q[1] + 1) - s.get(q[0]);
                    ans[i] = pow2[sumE];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2438, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2438,\"name\":\"productQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[15,[[0,1],[2,2],[0,3]]],\"expected\":[2,4,64]},{\"inputs\":[2,[[0,0]]],\"expected\":[2]}]}";
}
