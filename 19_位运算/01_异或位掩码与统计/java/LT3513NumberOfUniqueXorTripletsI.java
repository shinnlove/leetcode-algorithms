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
 * LeetCode 3513 · 不同 XOR 三元组的数目 I / Number of Unique XOR Triplets I · Medium
 * 配套笔记  ../LT_3513_位运算_不同_XOR_三元组的数目_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2]] → 2
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1613
 * https://leetcode.cn/problems/number-of-unique-xor-triplets-i/
 * 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3513.Number%20of%20Unique%20XOR%20Triplets%20I/README.md
 */
public class LT3513NumberOfUniqueXorTripletsI {
    public int uniqueXorTriplets(int[] nums) {
        return new Method1.Solution().uniqueXorTriplets(nums);
    }

    /**
     * 解法 1 · 位运算
     * $nums$ 是 $[1,n]$ 的排列，下标可重复，三元组异或的取值集合固定。暴力枚举为 $O(n^3)$，与 $n$ 的规模不符。 $n ≤ 2$ 时结果即为 $n$。 $n ≥ 3$ 时三个数的异或恰好铺满 $[0, 2^{⌊ log_2 n ⌋ + 1} - 1]$，因此答案为 $1 \ll bitLength(n)$。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3513.Number%20of%20Unique%20XOR%20Triplets%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int uniqueXorTriplets(int[] nums) {
                int n = nums.length;
                return n <= 2 ? n : 1 << (32 - Integer.numberOfLeadingZeros(n));
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3513_number_of_unique_xor_triplets_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int uniqueXorTriplets(int[] nums) {
                int n = nums.length;
                return n < 3 ? n : Integer.highestOneBit(n) << 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3513, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3513,\"name\":\"uniqueXorTriplets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2]],\"expected\":2},{\"inputs\":[[3,1,2]],\"expected\":4}]}";
}
