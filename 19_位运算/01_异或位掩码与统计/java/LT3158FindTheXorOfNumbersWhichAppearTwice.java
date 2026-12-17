package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3158 · 求出出现两次数字的 XOR 值 / Find the XOR of Numbers Which Appear Twice · Easy
 * 配套笔记  ../LT_3158_位运算_求出出现两次数字的_XOR_值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1,3]] → 1
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1535
 * https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/
 * 计数、位运算、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-xor-of-numbers-which-appear-twice.cpp
 */
public class LT3158FindTheXorOfNumbersWhichAppearTwice {
    public int duplicateNumbersXOR(int[] nums) {
        return new Method1.Solution().duplicateNumbersXOR(nums);
    }

    public int duplicateNumbersXORV2(int[] nums) {
        return new Method2.Solution().duplicateNumbersXOR(nums);
    }

    public int duplicateNumbersXORV3(int[] nums) {
        return new Method3.Solution().duplicateNumbersXOR(nums);
    }

    /**
     * 解法 1 · 计数
     * 只把出现恰好两次的数异或起来。值域很小，计数后筛选即可。 一次遍历统计频次，再把频次为 $2$ 的键异或。空则得到 $0$。 用 `Counter` 后 `reduce(xor, ...)` 得到答案，时间为线性。
     * 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值或数组 nums 不同数字的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int duplicateNumbersXOR(int[] nums) {
                int[] cnt = new int[51];
                int ans = 0;
                for (int x : nums) {
                    if (++cnt[x] == 2) {
                        // 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                        ans ^= x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 方法一使用哈希表，在 $1≤ nums[i]≤ 50$ 时空间可再压到常数。 一个 $64$ 位掩码足以标记每个值是否出现过；第二次见到便异或进答案。 遍历时若 $mask$ 第 $x$ 位已立则 $ans\oplus=x$，否则置位。无需额外数组。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int duplicateNumbersXOR(int[] nums) {
                int ans = 0;
                long mask = 0;
                for (int x : nums) {
                    // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                    if ((mask >> x & 1) == 1) {
                        ans ^= x;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 mask 的变化（节选）  2 → 6 → 14。
                        mask |= 1L << x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3158.java
     */
    public static class Method3 {
        public static class Solution {
        public int duplicateNumbersXOR(int[] nums) {
            int ans = 0;
            Set<Integer> met = new HashSet<>();
            for (int num : nums) {
                if (!met.add(num)) {
                    // 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                    ans ^= num;
                }
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3158, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3158,\"name\":\"duplicateNumbersXOR\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,3]],\"expected\":1},{\"inputs\":[[1,2,3]],\"expected\":0},{\"inputs\":[[1,2,2,1]],\"expected\":3}]}";
}
