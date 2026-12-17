package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 1814 · 统计一个数组中好对子的数目 / Count Nice Pairs in an Array · Medium
 * 配套笔记  ../LT_1814_数组与哈希_统计一个数组中好对子的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[42,11,1,97]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1812
 * https://leetcode.cn/problems/count-nice-pairs-in-an-array/
 * 式子变换 + 哈希表、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1814.Count%20Nice%20Pairs%20in%20an%20Array/README.md
 */
public class LT1814CountNicePairsInAnArray {
    public int countNicePairs(int[] nums) {
        return new Method1.Solution().countNicePairs(nums);
    }

    public int countNicePairsV2(int[] nums) {
        return new Method2.Solution().countNicePairs(nums);
    }

    /**
     * 解法 1 · 式子变换 + 哈希表
     * 好数对满足 $nums[i]+rev(nums[j])=nums[j]+rev(nums[i])$。直接枚举 $(i,j)$ 再计算翻转，时间为 $O(n^2 log M)$。 $n≤ 10^5$，无法通过。 移项后条件变为 $nums[i]-rev(nums[i])=nums[j]-rev(nums[j])$。对每个数计算该差值并计数，答案即各差值出现次数的组合数 $C(v,2)$，再对 $10^9+7$ 取模。
     * 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 和 M 分别是数组 nums 的长度和数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1814.Count%20Nice%20Pairs%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countNicePairs(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    int y = x - rev(x);
                    // 1. cnt 用 y 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(y, 1, Integer::sum);
                }
                final int mod = (int) 1e9 + 7;
                long ans = 0;
                for (int v : cnt.values()) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                    ans = (ans + (long) v * (v - 1) / 2) % mod;
                }
                return (int) ans;
            }

            private int rev(int x) {
                int y = 0;
                for (; x > 0; x /= 10) {
                    y = y * 10 + x % 10;
                }
                return y;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 方法一先完整计数再求组合数，需要两次遍历哈希表。本题只需无序对数目，可以在从左到右扫描时，用当前差值已经出现的次数累加答案，再把该差值写入表中，避免事后再算 $C(v,2)$。
     * n 个整数逐位处理，设最大值 M。时间 O(n log₁₀(M+1))，散列表空间 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1814.Count%20Nice%20Pairs%20in%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countNicePairs(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                final int mod = (int) 1e9 + 7;
                int ans = 0;
                for (int x : nums) {
                    int y = x - rev(x);
                    // 查 cnt 时，键 y 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans = (ans + cnt.getOrDefault(y, 0)) % mod;
                    cnt.merge(y, 1, Integer::sum);
                }
                return ans;
            }

            private int rev(int x) {
                int y = 0;
                for (; x > 0; x /= 10) {
                    y = y * 10 + x % 10;
                }
                return y;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 与首解相比，省去递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1814.java
     */
    public static class Method3 {
        public static class Solution {
        public int countNicePairs(int[] nums) {
            long[] reverses = getRev(nums);
            Map<Long, Integer> map = new HashMap<>();
            long nicePairs = 0;
            for (int i = 0; i < nums.length; i++) {
                long diff = nums[i] - reverses[i];
                // 1. 查 map 时，键 diff 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(diff, map.getOrDefault(diff, 0) + 1);
                nicePairs = (nicePairs + map.get(nums[i] - reverses[i]) - 1) % 1000000007;
            }
            return (int) nicePairs;
        }

        private long[] getRev(int[] nums) {
            long[] reverses = new long[nums.length];
            for (int i = 0; i < nums.length; i++) {
                long reverse = 0;
                // 2. 样例 1 中，观察本行执行后 num 的变化（节选）  42 → 11 → 1 → 97。
                int num = nums[i];
                while (num != 0) {
                    reverse = reverse * 10 + num % 10;
                    num /= 10;
                }
                reverses[i] = reverse;
            }
            return reverses;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1814, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1814,\"name\":\"countNicePairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[42,11,1,97]],\"expected\":2},{\"inputs\":[[13,10,35,24,76]],\"expected\":4}]}";
}
