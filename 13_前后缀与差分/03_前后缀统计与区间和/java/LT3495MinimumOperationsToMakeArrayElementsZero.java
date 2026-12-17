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
 * LeetCode 3495 · 使数组元素都变为零的最少操作次数 / Minimum Operations to Make Array Elements Zero · Hard
 * 配套笔记  ../LT_3495_前后缀与差分_使数组元素都变为零的最少操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,4]]] → 3
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1891
 * https://leetcode.cn/problems/minimum-operations-to-make-array-elements-zero/
 * 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3495.Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero/README.md
 */
public class LT3495MinimumOperationsToMakeArrayElementsZero {
    public long minOperations(int[][] queries) {
        return new Method1.Solution().minOperations(queries);
    }

    /**
     * 解法 1 · 前缀和
     * 一次操作把范围内两个正数除以 $4$ 向下取整。 $l,r$ 达 $10^9$，询问 $10^5$，不能对区间逐个模拟。 单个 $x$ 变成 $0$ 的次数是满足 $4^p>x$ 的最小 $p$，按 $[4^{i-1},4^i)$ 分段。一次操作处理两个数，故区间总次数约为次数和的一半，但最慢的那个数仍可能单独卡住。 $f(x)$ 为 $[1,x]$ 的次数前缀和。对 $[l,r]$ 取 $max(⌈ s/2⌉,mx)$，其中 $s=f(r)-f(l-1)$， $mx$ 为 $r$ 自己的次数。
     * 时间复杂度 O(q log M)，空间复杂度 O(1)。其中 q 是查询次数，而 M 是查询范围的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3495.Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minOperations(int[][] queries) {
                long ans = 0;
                for (int[] q : queries) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2。
                    int l = q[0], r = q[1];
                    long s = f(r) - f(l - 1);
                    long mx = f(r) - f(r - 1);
                    ans += Math.max((s + 1) / 2, mx);
                }
                return ans;
            }

            private long f(long x) {
                long res = 0;
                long p = 1;
                int i = 1;
                // 2. 边界自测  令 p 恰好等于 x，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (p <= x) {
                    long cnt = Math.min(p * 4 - 1, x) - p + 1;
                    res += cnt * i;
                    i++;
                    p *= 4;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3495, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3495,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,4]]],\"expected\":3},{\"inputs\":[[[2,6]]],\"expected\":4}]}";
}
