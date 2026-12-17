package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;
import java.util.List;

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
 * LeetCode 3314 · 构造最小位运算数组 I / Construct the Minimum Bitwise Array I · Easy
 * 配套笔记  ../LT_3314_位运算_构造最小位运算数组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5,7]] → [-1,1,4,3]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1552
 * https://leetcode.cn/problems/construct-the-minimum-bitwise-array-i/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3314.Construct%20the%20Minimum%20Bitwise%20Array%20I/README.md
 */
public class LT3314ConstructTheMinimumBitwiseArrayI {
    public int[] minBitwiseArray(List<Integer> nums) {
        return new Method1.Solution().minBitwiseArray(nums);
    }

    /**
     * 解法 1 · 位运算
     * $a \lor (a+1)$ 总会把 $a$ 最低的 $0$ 置 $1$，结果必为奇数。本题元素为质数，偶数只有 $2$，故 $2$ 无解。 对奇数 $x$，最小的 $a$ 是把 $x$ 中最低 $0$ 的下一位 $1$ 打掉，使 $a \lor (a+1)$ 仍等于 $x$。 从低到高找第一个为 $0$ 的位 $i$，令 $a = x \oplus 2^{i-1}$。 $n ≤ 100$ 且 $x ≤ 10^3$，逐位扫描即可。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3314.Construct%20the%20Minimum%20Bitwise%20Array%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] minBitwiseArray(List<Integer> nums) {
                int n = nums.size();
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    int x = nums.get(i);
                    if (x == 2) {
                        ans[i] = -1;
                    } else {
                        for (int j = 1; j < 32; ++j) {
                            // 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                            if ((x >> j & 1) == 0) {
                                ans[i] = x ^ 1 << (j - 1);
                                break;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3314_construct_the_minimum_bitwise_array_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[] minBitwiseArray(List<Integer> nums) {
                int l = nums.size();
                int[] r = new int[l];
                for (int i = 0; i < l; i++) {
                    r[i] = check(nums.get(i));
                }
                return r;
            }

            private int check(int v) {
                if (v % 2 == 0) {
                    return -1;
                }
                for (int j = 1; j < v; j++) {
                    if ((j | (j + 1)) == v) {
                        return j;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3314, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3314,\"name\":\"minBitwiseArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5,7]],\"expected\":[-1,1,4,3]},{\"inputs\":[[11,13,31]],\"expected\":[9,12,15]}]}";
}
