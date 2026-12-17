package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 231 · 2 的幂 / Power of Two · Easy
 * 配套笔记  ../LT_0231_位运算_2_的幂.md
 * 正数且只有一个有效位。
 * 手算样例 1（参数列表 → 参考结果）  [1] → true
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #261
 * https://leetcode.cn/problems/power-of-two/
 * 位运算、Lowbit、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0231.Power%20of%20Two/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/power-of-two.md
 */
public class LT0231PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        return new Method1.Solution().isPowerOfTwo(n);
    }

    public boolean isPowerOfTwoV2(int n) {
        return new Method2.Solution().isPowerOfTwo(n);
    }

    public boolean isPowerOfTwoV3(int n) {
        return new Method3.Solution().isPowerOfTwo(n);
    }

    /**
     * 解法 1 · 位运算
     * 循环除以 $2$ 可判定，但位运算一步即可。2 的幂在二进制中恰有一个 $1$，因此 $n>0$ 且 $n\mathrel{\&}(n-1)=0$。 根据位运算的性质，执行 $n\&(n-1)$ 可以消去二进制形式的 $n$ 的最后一位 $1$。因此，如果 $n \gt 0$，并且满足 $n\&(n-1)$ 结果为 $0$，则说明 $n$ 是 $2$ 的幂。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0231.Power%20of%20Two/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPowerOfTwo(int n) {
                return n > 0 && (n & (n - 1)) == 0;
            }
        }
    }

    /**
     * 解法 2 · Lowbit
     * 消去最低位 $1$ 与取 $lowbit$ 等价。若 $n>0$ 且 $n=n\mathrel{\&}(-n)$，则 $n$ 只有这一位 $1$，同为 2 的幂。 根据 $lowbit$ 的定义，我们知道 $lowbit(x) = x \& (-x)$，可以得到 $n$ 的最后一位 $1$ 表示的十进制数。因此，如果 $n > 0$，并且满足 $lowbit(n)$ 等于 $n$，则说明 $n$ 是 $2$ 的幂。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0231.Power%20of%20Two/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPowerOfTwo(int n) {
                return n > 0 && n == (n & (-n));
            }
        }
    }

    /**
     * 解法 3 · 位运算
     * The same logic as recursion, but implemented with a loop. We keep dividing by `2` (or right-shifting by `1`) as long as the number is even. If we end up with `1`, the original number was a power of two.
     * 时间: O(log n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/power-of-two.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isPowerOfTwo(int n) {
                if (n <= 0) return false;

                while (n % 2 == 0) {
                    n >>= 1;
                }
                return n == 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(231, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":231,\"name\":\"isPowerOfTwo\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":true},{\"inputs\":[16],\"expected\":true},{\"inputs\":[3],\"expected\":false}]}";
}
