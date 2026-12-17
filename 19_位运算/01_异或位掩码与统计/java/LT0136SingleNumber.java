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
 * LeetCode 136 · 只出现一次的数字 / Single Number · Easy
 * 配套笔记  ../LT_0136_位运算_只出现一次的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,1]] → 1
 * 自测  同一个数异或两次抵消，0 与任何数异或都不改变它，因此只出现一次的数会保留下来。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #49
 * https://leetcode.cn/problems/single-number/
 * 位运算、哈希集合、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0136.Single%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number.md
 */
public class LT0136SingleNumber {
    public int singleNumber(int[] nums) {
        return new Method1.Solution().singleNumber(nums);
    }

    public int singleNumberV2(int[] nums) {
        return new Method2.Solution().singleNumber(nums);
    }

    public int singleNumberV3(int[] nums) {
        return new Method3.Solution().singleNumber(nums);
    }

    /**
     * 解法 1 · 位运算
     * 其余数出现两次、一个出现一次，要求线性时间、常数空间。哈希计数空间是 $O(n)$。异或满足 $x\oplus x=0$、 $x\oplus 0=x$ 且可交换，全部异或后成对的数消掉，剩下即只出现一次的那个。 异或运算的性质： - 任何数和 $0$ 做异或运算，结果仍然是原来的数，即 $x \oplus 0 = x$； - 任何数和其自身做异或运算，结果是 $0$，即 $x \oplus x = 0$； 我们对该数组所有元素进行异或运算，结果就是那个只出现一次的数字。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0136.Single%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int singleNumber(int[] nums) {
                int ans = 0;
                for (int v : nums) {
                    // 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                    ans ^= v;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * We are given an array where every number appears exactly twice except one, and we need to find that single number. A convenient way to solve this is by using a hash set to track numbers as we iterate: - when we see a number for the first time, we add it to the set - when we see the same number again, we remove it from the set Because: - duplicates are added once and removed once - only the number that appears exactly once w…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number.md
     */
    public static class Method2 {
        public static class Solution {
            public int singleNumber(int[] nums) {
                Set<Integer> seen = new HashSet<>();
                for (int num : nums) {
                    if (seen.contains(num)) {
                        seen.remove(num);
                    } else {
                        // 样例 1 中，观察本行执行后 seen 的变化（节选）  [2] → [1]。
                        seen.add(num);
                    }
                }
                return seen.iterator().next();
            }
        }
    }

    /**
     * 解法 3 · 排序
     * We are given an array where every element appears exactly twice except one, and we need to find that unique element. Sorting helps simplify the problem: - after sorting, duplicate numbers appear next to each other - the single number will be the only element that does not have an identical neighbor So we can scan the array in steps of two: - if `nums[i] == nums[i + 1]`, they form a valid pair → skip both - if they are not e…
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number.md
     */
    public static class Method3 {
        public static class Solution {
            public int singleNumber(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int i = 0;
                while (i < nums.length - 1) {
                    if (nums[i] == nums[i + 1]) {
                        i += 2;
                    } else {
                        return nums[i];
                    }
                }
                return nums[i];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(136, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":136,\"name\":\"singleNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,1]],\"expected\":1},{\"inputs\":[[4,1,2,1,2]],\"expected\":4},{\"inputs\":[[1]],\"expected\":1}]}";
}
