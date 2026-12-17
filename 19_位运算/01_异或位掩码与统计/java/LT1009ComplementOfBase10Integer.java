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
 * LeetCode 1009 · 十进制整数的反码 / Complement of Base 10 Integer · Easy
 * 配套笔记  ../LT_1009_位运算_十进制整数的反码.md
 * 手算样例 1（参数列表 → 参考结果）  [5] → 2
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #687
 * https://leetcode.cn/problems/complement-of-base-10-integer/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1009.Complement%20of%20Base%2010%20Integer/README.md
 */
public class LT1009ComplementOfBase10Integer {
    public int bitwiseComplement(int n) {
        return new Method1.Solution().bitwiseComplement(n);
    }

    /**
     * 解法 1 · 位运算
     * 写成二进制再按位取反可以得到补数，但 $n$ 可达 $10^9$，且补数不含前导零对应的高位翻转， $n=0$ 还需单独得到 $1$。 从低到高逐位处理时，只需对 $n$ 中实际出现过的位取反并写入答案，处理完后 $n$ 右移为空即停，自然不会碰到更高的零位。 用 $i$ 记录当前位数，将 $(n\bmod 2)$ 取反后或入 $ans$ 的第 $i$ 位，直到 $n$ 变为 $0$。 我们首先判断 $n$ 是否为 $0$，如果是，则返回 $1$。 接着我们定义两个变量 $ans$ 和 $i$，初始化为 $0$。然后我们遍历 $n$，在每次遍历中，我们将 $ans$ 的第 $i$ 位设置为 $n$ 的第 $i$ 位取反，然后将 $i$ 加 $1$，并且 $n$ 右移 $1$ 位。 最后返回 $ans$ 即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为给定的十进制数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1009.Complement%20of%20Base%2010%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int bitwiseComplement(int n) {
                if (n == 0) {
                    return 1;
                }
                int ans = 0, i = 0;
                while (n != 0) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 2。
                    ans |= (n & 1 ^ 1) << (i++);
                    n >>= 1;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1009, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1009,\"name\":\"bitwiseComplement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":2},{\"inputs\":[7],\"expected\":0},{\"inputs\":[10],\"expected\":5}]}";
}
