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
 * LeetCode 2427 · 公因子的数目 / Number of Common Factors · Easy
 * 配套笔记  ../LT_2427_数学与数论_公因子的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [12,6] → 4
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1303
 * https://leetcode.cn/problems/number-of-common-factors/
 * 枚举、枚举优化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
 */
public class LT2427NumberOfCommonFactors {
    public int commonFactors(int a, int b) {
        return new Method1.Solution().commonFactors(a, b);
    }

    public int commonFactorsV2(int a, int b) {
        return new Method2.Solution().commonFactors(a, b);
    }

    /**
     * 解法 1 · 枚举
     * 公因子必整除 $\gcd(a,b)$。 $a,b ≤ 1000$，枚举 $[1,g]$ 判断是否整除 $g$ 即可，不必分别检查 $a$ 与 $b$。
     * 时间复杂度 O(min(a, b))，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int commonFactors(int a, int b) {
                int g = gcd(a, b);
                int ans = 0;
                for (int x = 1; x <= g; ++x) {
                    if (g % x == 0) {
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
     * 解法 2 · 枚举优化
     * 方法一已线性扫到 $g$。因子成对出现，枚举到 $\sqrt{g}$ 即可同时计入 $x$ 与 $g/x$（平方时只计一次），时间降为 $O(\sqrt{g})$。
     * 时间复杂度 O(√{min(a, b)})，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int commonFactors(int a, int b) {
                int g = gcd(a, b);
                int ans = 0;
                for (int x = 1; x * x <= g; ++x) {
                    if (g % x == 0) {
                        ++ans;
                        if (x * x < g) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2427, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2427,\"name\":\"commonFactors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,6],\"expected\":4},{\"inputs\":[25,30],\"expected\":2}]}";
}
