package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 41 · 缺失的第一个正数 / First Missing Positive · Hard
 * 配套笔记  ../LT_0041_数组与哈希_缺失的第一个正数.md
 * 把值 x 放到下标 x-1，限制在有效范围。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,0]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #170
 * https://leetcode.cn/problems/first-missing-positive/
 * 原地交换、排序、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0041.First%20Missing%20Positive/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-missing-positive.md
 */
public class LT0041FirstMissingPositive {
    public int firstMissingPositive(int[] nums) {
        return new Method1.Solution().firstMissingPositive(nums);
    }

    public int firstMissingPositiveV2(int[] nums) {
        return new Method2.Solution().firstMissingPositive(nums);
    }

    public int firstMissingPositiveV3(int[] nums) {
        return new Method3.Solution().firstMissingPositive(nums);
    }

    /**
     * 解法 1 · 原地交换
     * 题目要求 $O(n)$ 时间且只用常数额外空间。若用哈希集合记下出现过的数，再从 $1$ 起逐个查询缺失值，时间满足，但额外空间为 $O(n)$， $n ≤ 10^5$，无法满足空间约束。 真正需要记录的是 $[1, n]$ 中哪些值出现过：缺失的最小正整数一定落在 $[1, n+1]$，超出该范围的数可以忽略。数组下标本身即可充当这张出现表。 因此，当 $x \in [1, n]$ 时，将 $x$ 交换到下标 $x-1$。原地交换把原数组当作哈希，再线性扫描即可找到第一个空洞。 我们假设数组 $nums$ 长度为 $n$，那么最小的正整数一定在 $[1, .., n + 1]$ 之间。我们可以遍历数组，将数组中的每个数 $x$ 交换到它应该在的位置上，即 $x$ 应该在的位置为 $x - 1$。如果 $x$ 不在 $[1, n + 1]$ 之间，那么我们就不用管它。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0041.First%20Missing%20Positive/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int firstMissingPositive(int[] nums) {
                // 题目要求 O(n) 时间且只用常数额外空间。若用哈希集合记下出现过的数，再从 1 起逐个查询缺失值，时间满足，但额外空间为 O(n)， n \le 10^5，无法满足空间约束。 真正需要记录的是 [1, n] 中哪些值出现过：缺失的最小正整数一定落在 [1, n+1]，超出该范围的数可以忽略。数组下标本身即可充当这张出现表。 因此，当 x \in [1, n] 时，将 x 交换到下标 x-1。原地交换把原数组当作哈希，再线性扫描即可找到第一个空洞。
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    while (nums[i] > 0 && nums[i] <= n && nums[i] != nums[nums[i] - 1]) {
                        swap(nums, i, nums[i] - 1);
                    }
                }
                for (int i = 0; i < n; ++i) {
                    if (nums[i] != i + 1) {
                        return i + 1;
                    }
                }
                return n + 1;
            }

            private void swap(int[] nums, int i, int j) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * If the array is sorted, finding the first missing positive becomes straightforward. We walk through the sorted array while tracking the smallest positive integer we're looking for. Whenever we see that number, we increment our target. The first target we don't find is the answer. We skip negative numbers and zeros since they don't affect our search. Duplicates are also handled naturally since we only increment when we find …
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-missing-positive.md
     */
    public static class Method2 {
        public static class Solution {
            public int firstMissingPositive(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int missing = 1;
                for (int num : nums) {
                    if (num > 0 && missing == num) {
                        // 2. 样例 1 中，观察本行执行后 missing 的变化（节选）  2 → 3。
                        missing++;
                    }
                }
                return missing;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest way to find the first missing positive is to just check each positive integer one by one. We start with `1`, scan the entire array looking for it, and if we find it, move on to `2`, then `3`, and so on. The first number we can't find in the array is our answer. This works because we're guaranteed the answer exists somewhere between `1` and `n + 1` (where `n` is the array size). In the worst case, if the array c…
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-missing-positive.md
     */
    public static class Method3 {
        public static class Solution {
            public int firstMissingPositive(int[] nums) {
                int missing = 1;
                while (true) {
                    boolean flag = true;
                    for (int num : nums) {
                        if (missing == num) {
                            flag = false;
                            break;
                        }
                    }
                    if (flag) return missing;
                    // 样例 1 中，观察本行执行后 missing 的变化（节选）  2 → 3。
                    missing++;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(41, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":41,\"name\":\"firstMissingPositive\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,0]],\"expected\":3},{\"inputs\":[[3,4,-1,1]],\"expected\":2},{\"inputs\":[[7,8,9,11,12]],\"expected\":1},{\"inputs\":[[5,-5,-5]],\"expected\":1},{\"inputs\":[[-5,-1,3]],\"expected\":1},{\"inputs\":[[5,-3,2]],\"expected\":1},{\"inputs\":[[0,0,-1,-5]],\"expected\":1},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":1},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":2},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":1},{\"inputs\":[[-1]],\"expected\":1},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":2},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":1},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":3},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":4},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":1},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":1},{\"inputs\":[[-3,5]],\"expected\":1},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":2},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":3},{\"inputs\":[[1,4,5,5]],\"expected\":2},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":5},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":5},{\"inputs\":[[4,0,0,3]],\"expected\":1},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":2},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":2},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":3},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":1},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":1},{\"inputs\":[[-3,1,1,0]],\"expected\":2},{\"inputs\":[[4,0]],\"expected\":1},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":1},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":1},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":3},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":2}]}";
}
