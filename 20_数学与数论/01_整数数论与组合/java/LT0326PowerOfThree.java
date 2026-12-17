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
 * LeetCode 326 · 3 的幂 / Power of Three · Easy
 * 配套笔记  ../LT_0326_数学与数论_3_的幂.md
 * 三的幂可反复整除或使用上限常量性质。
 * 手算样例 1（参数列表 → 参考结果）  [27] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #373
 * https://leetcode.cn/problems/power-of-three/
 * 试除法、数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0326.Power%20of%20Three/README.md
 */
public class LT0326PowerOfThree {
    public boolean isPowerOfThree(int n) {
        return new Method1.Solution().isPowerOfThree(n);
    }

    public boolean isPowerOfThreeV2(int n) {
        return new Method2.Solution().isPowerOfThree(n);
    }

    /**
     * 解法 1 · 试除法
     * 判断 $n$ 是否为 $3$ 的幂。连乘直到溢出再比较亦可，但试除更直接：在 $n>2$ 时若不能被 $3$ 整除则否，否则除以 $3$。最终只剩 $1$ 则为是。 $n≤ 1$ 的情况自然落到最后的相等判断。 如果 $n \gt 2$，我们可以不断地将 $n$ 除以 $3$，如果不能整除，说明 $n$ 不是 $3$ 的幂，否则继续除以 $3$，直到 $n$ 小于等于 $2$。如果 $n$ 等于 $1$，说明 $n$ 是 $3$ 的幂，否则不是 $3$ 的幂。
     * 时间复杂度 O(log_3n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0326.Power%20of%20Three/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPowerOfThree(int n) {
                // 边界自测  令 n 恰好等于 2，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 2) {
                    if (n % 3 != 0) {
                        return false;
                    }
                    n /= 3;
                }
                return n == 1;
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 试除需 $O(log n)$ 次除法。 $32$ 位内最大 $3$ 的幂为 $3^{19}=1162261467$，正整数 $n$ 为 $3$ 的幂当且仅当它整除该值。一次取模即可。 如果 $n$ 是 $3$ 的幂，那么 $n$ 最大是 $3^{19} = 1162261467$，因此我们只需要判断 $n$ 是否是 $3^{19}$ 的约数即可。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0326.Power%20of%20Three/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPowerOfThree(int n) {
                return n > 0 && 1162261467 % n == 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(326, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":326,\"name\":\"isPowerOfThree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[27],\"expected\":true},{\"inputs\":[0],\"expected\":false},{\"inputs\":[-1],\"expected\":false}]}";
}
