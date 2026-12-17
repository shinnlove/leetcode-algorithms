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
 * LeetCode 2917 · 找出数组中的 K-or 值 / Find the K-or of an Array · Easy
 * 配套笔记  ../LT_2917_位运算_找出数组中的_K-or_值.md
 * 手算样例 1（参数列表 → 参考结果）  [[7,12,9,8,9,15],4] → 9
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1905
 * https://leetcode.cn/problems/find-the-k-or-of-an-array/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2917.Find%20the%20K-or%20of%20an%20Array/README.md
 */
public class LT2917FindTheKOrOfAnArray {
    public int findKOr(int[] nums, int k) {
        return new Method1.Solution().findKOr(nums, k);
    }

    /**
     * 解法 1 · 枚举
     * K-or 在第 $i$ 位为 $1$ 当且仅当至少 $k$ 个数该位为 $1$，各位独立。 $nums[i] < 2^{31}$，枚举 $32$ 位即可。 对每一位统计 $1$ 的个数，达到 $k$ 则把该位置入答案。 $n ≤ 50$，无需位运算加速以外的结构。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度以及 nums 的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2917.Find%20the%20K-or%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findKOr(int[] nums, int k) {
                int ans = 0;
                for (int i = 0; i < 32; ++i) {
                    int cnt = 0;
                    for (int x : nums) {
                        // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                        cnt += (x >> i & 1);
                    }
                    if (cnt >= k) {
                        // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        ans |= 1 << i;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 时间 O(30n) = O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2917.%20Find%20the%20K-or%20of%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int findKOr(int[] nums, int k) {
            final int MAX_BIT = 30;
            int ans = 0;

            for (int i = 0; i <= MAX_BIT; ++i) {
              final int finalI = i;
              final int count = (int) Arrays.stream(nums)
                                    // 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                                    .filter(num -> (num >> finalI & 1) == 1) //
                                    .count();
              if (count >= k)
                ans += Math.pow(2, i);
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 位掩码、动态规划
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2917_find_the_k_or_of_an_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int findKOr(int[] nums, int k) {
                int[] dp = new int[31];
                for (int num : nums) {
                    int i = 0;
                    while (num > 0) {
                        if ((num & 1) == 1) {
                            dp[i] += 1;
                        }
                        i += 1;
                        // 1. 样例 1 中，观察本行执行后 num 的变化（节选）  3 → 1 → 0 → 6。
                        num = num >> 1;
                    }
                }
                int ans = 0;
                for (int i = 0; i < 31; i++) {
                    if (dp[i] >= k) {
                        // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        ans += (1 << i);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2917, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2917,\"name\":\"findKOr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,12,9,8,9,15],4],\"expected\":9},{\"inputs\":[[2,12,1,11,4,5],6],\"expected\":0},{\"inputs\":[[10,8,5,9,11,6,8],1],\"expected\":15}]}";
}
