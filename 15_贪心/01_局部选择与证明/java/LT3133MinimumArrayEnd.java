package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 3133 · 数组最后一个元素的最小值 / Minimum Array End · Medium
 * 配套笔记  ../LT_3133_贪心_数组最后一个元素的最小值.md
 * 手算样例 1（参数列表 → 参考结果）  [3,4] → 6
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1657
 * https://leetcode.cn/problems/minimum-array-end/
 * 贪心 + 位运算、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3133.Minimum%20Array%20End/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-array-end.md
 */
public class LT3133MinimumArrayEnd {
    public long minEnd(int n, int x) {
        return new Method1.Solution().minEnd(n, x);
    }

    public long minEndV2(int n, int x) {
        return new Method2.Solution().minEnd(n, x);
    }

    /**
     * 解法 1 · 贪心 + 位运算
     * 构造长为 $n$ 的严格递增正整数列，使全体按位与为 $x$，并最小化末项。从 $x$ 起逐个试下一个候选会在 $n$ 很大时过慢。 第一项必须是 $x$，其后各项只能在 $x$ 的零位上填入递增二进制，才能保持与值仍为 $x$。忽略这些被占用的一位后，序列恰为 $0,1,2,\ldots,n-1$。 因此把 $n-1$ 的各位依次写入 $x$ 的空位（低位优先），更高位整体接到第 $31$ 位之上。得到的数即为最小末项。
     * 时间复杂度 O(log x)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3133.Minimum%20Array%20End/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minEnd(int n, int x) {
                --n;
                long ans = x;
                for (int i = 0; i < 31; ++i) {
                    if ((x >> i & 1) == 0) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  4 → 6 → 6 → 6。
                        ans |= (n & 1) << i;
                        n >>= 1;
                    }
                }
                ans |= (long) n << 31;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We need to build an array of `n` elements where the AND of all elements equals `x`, and the array is strictly increasing. The smallest such array starts with `x` as the first element. Each subsequent element must be greater than the previous one and still have `x` as a subset of its bits (so the AND remains `x`). To find the next valid number after `res`, we add 1 and then OR with `x`. Adding 1 ensures the number increases,…
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-array-end.md
     */
    public static class Method2 {
        public static class Solution {
            public long minEnd(int n, int x) {
                long res = x;
                for (int i = 0; i < n - 1; i++) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  5 → 6。
                    res = (res + 1) | x;
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · Binary Representation And 位运算
     * The brute force iterates `n - 1` times, which is too slow for large `n`. Instead, we can directly compute the answer using bit manipulation. The key insight is that the answer must have all bits of `x` set, and we need to "count" to `n - 1` using only the bit positions where `x` has 0s. Think of it as embedding the binary representation of `n - 1` into the zero-bit positions of `x`. The bits of `x` stay fixed at 1, while th…
     * 时间: O(log n) 空间: O(log n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-array-end.md
     */
    public static class Method3 {
        public static class Solution {
            public long minEnd(int n, int x) {
                long res = 0;
                n -= 1;

                int[] x_bin = new int[64]; // Binary representation of x
                int[] n_bin = new int[64]; // Binary representation of n-1

                for (int i = 0; i < 32; i++) {
                    x_bin[i] = (x >> i) & 1;
                    n_bin[i] = (n >> i) & 1;
                }

                int i_x = 0;
                int i_n = 0;
                // 1. 边界自测  令 i_x 恰好等于 63，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i_x < 63) {
                    while (i_x < 63 && x_bin[i_x] != 0) {
                        i_x++;
                    }
                    x_bin[i_x] = n_bin[i_n];
                    // 2. 样例 1 中，观察本行执行后 i_x 的变化（节选）  1 → 2 → 4 → 5。
                    i_x++;
                    i_n++;
                }

                for (int i = 0; i < 64; i++) {
                    if (x_bin[i] == 1) {
                        res += (1L << i);
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3133, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3133,\"name\":\"minEnd\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,4],\"expected\":6},{\"inputs\":[2,7],\"expected\":15}]}";
}
