package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 372 · 超级次方 / Super Pow · Medium
 * 配套笔记  ../LT_0372_数组与哈希_超级次方.md
 * 手算样例 1（参数列表 → 参考结果）  [2,[3]] → 8
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1484
 * https://leetcode.cn/problems/super-pow/
 * 快速幂
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0372.Super%20Pow/README.md
 */
public class LT0372SuperPow {
    public int superPow(int a, int[] b) {
        return new Method1.Solution().superPow(a, b);
    }

    /**
     * 解法 1 · 快速幂
     * $a$ 的指数是大整数 $b$ 的十进制数组，求 $a^b \bmod 1337$。直接把 $b$ 拼成整数再幂在语言限制下不便。按位展开 $b=…+e_i· 10^i$。 自低位向高位：答案乘 $a^{e}$，再把底数换成 $a^{10}$。快速幂取模保证每步 $O(log e)$。
     * 时间复杂度 O(Σ_{i=0}^{n-1} log b_i)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0372.Super%20Pow/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int mod = 1337;

            public int superPow(int a, int[] b) {
                long ans = 1;
                for (int i = b.length - 1; i >= 0; --i) {
                    ans = ans * qpow(a, b[i]) % mod;
                    a = (int) qpow(a, 10);
                }
                return (int) ans;
            }

            private long qpow(long a, int n) {
                long ans = 1;
                for (; n > 0; n >>= 1) {
                    if ((n & 1) == 1) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 8 → 4 → 1024。
                        ans = ans * a % mod;
                    }
                    a = a * a % mod;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(372, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":372,\"name\":\"superPow\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,[3]],\"expected\":8},{\"inputs\":[2,[1,0]],\"expected\":1024},{\"inputs\":[1,[4,3,3,8,5,2]],\"expected\":1}]}";
}
