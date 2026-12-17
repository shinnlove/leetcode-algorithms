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
 * LeetCode 201 · 数字范围按位与 / Bitwise AND of Numbers Range · Medium
 * 配套笔记  ../LT_0201_位运算_数字范围按位与.md
 * 区间按位与等于两端共同高位前缀。
 * 手算样例 1（参数列表 → 参考结果）  [5,7] → 4
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #340
 * https://leetcode.cn/problems/bitwise-and-of-numbers-range/
 * 位运算、位运算 - I、位运算 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0201.Bitwise%20AND%20of%20Numbers%20Range/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/bitwise-and-of-numbers-range.md
 */
public class LT0201BitwiseAndOfNumbersRange {
    public int rangeBitwiseAnd(int left, int right) {
        return new Method1.Solution().rangeBitwiseAnd(left, right);
    }

    public int rangeBitwiseAndV2(int left, int right) {
        return new Method2.Solution().rangeBitwiseAnd(left, right);
    }

    public int rangeBitwiseAndV3(int left, int right) {
        return new Method3.Solution().rangeBitwiseAnd(left, right);
    }

    /**
     * 解法 1 · 位运算
     * 将 $[left,right]$ 中每个整数依次做按位与，在 $right-left$ 接近 $2^{31}$ 时不可行。连续整数的按位与等于它们的公共二进制前缀：更低的位会在某个数上被清零。 为此当 $left < right$ 时，反复将 $right$ 的最低位 $1$ 清掉（即 $right \mathrel{\&}= right-1$），直到 $right ≤ left$。此时 $right$ 即为该公共前缀。 题目可以转换为求数字的公共二进制前缀。 当 $left \lt right$ 时，我们循环将 $right$ 的最后一个二进制位 $1$ 变成 $0$，直到 $left = right$，此时 $right$ 即为数字的公共二进制前缀，返回 $right$ 即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0201.Bitwise%20AND%20of%20Numbers%20Range/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int rangeBitwiseAnd(int left, int right) {
                // 将 [left,right] 中每个整数依次做按位与，在 right-left 接近 2^{31} 时不可行。连续整数的按位与等于它们的公共二进制前缀：更低的位会在某个数上被清零。 为此当 left < right 时，反复将 right 的最低位 1 清掉（即 right \mathrel{\&}= right-1），直到 right \le left。此时 right 即为该公共前缀。
                // 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (left < right) {
                    right &= (right - 1);
                }
                return right;
            }
        }
    }

    /**
     * 解法 2 · 位运算 - I
     * For any bit position in the result to be `1`, that bit must be `1` in all numbers from `left` to `right`. If a bit is `1` in `left`, we need to check if it will flip to `0` at some point in the range. A bit at position `i` flips when we reach the next multiple of `2^(i+1)`. So we calculate how far `left` is from that flip point and check if `right` is still before it.
     * 时间: O(1) since we iterate 32 times. 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/bitwise-and-of-numbers-range.md
     */
    public static class Method2 {
        public static class Solution {
            public int rangeBitwiseAnd(int left, int right) {
                int res = 0;
                for (int i = 0; i < 32; i++) {
                    // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                    int bit = (left >> i) & 1;
                    if (bit == 0) {
                        continue;
                    }

                    // 2. 样例 1 中，观察本行执行后 remain 的变化（节选）  1 → 5。
                    int remain = left % (1 << (i + 1));
                    int diff = (1 << (i + 1)) - remain;
                    if (right - left < diff) {
                        // 3. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        res |= (1 << i);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 位运算 - II
     * The result is the common prefix of the binary representations of `left` and `right`. When `left` and `right` differ, the differing bits and all bits to the right will become `0` in the AND result (since there will be at least one `0` in each of those positions across the range). We find this common prefix by right-shifting both numbers until they are equal.
     * 时间: O(1) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/bitwise-and-of-numbers-range.md
     */
    public static class Method3 {
        public static class Solution {
            public int rangeBitwiseAnd(int left, int right) {
                int i = 0;
                while (left != right) {
                    left >>= 1;
                    right >>= 1;
                    i++;
                }
                return left << i;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(201, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":201,\"name\":\"rangeBitwiseAnd\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,7],\"expected\":4},{\"inputs\":[0,0],\"expected\":0},{\"inputs\":[1,2147483647],\"expected\":0}]}";
}
