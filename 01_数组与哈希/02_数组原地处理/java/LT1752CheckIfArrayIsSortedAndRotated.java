package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 1752 · 检查数组是否经排序和轮转得到 / Check if Array Is Sorted and Rotated · Easy
 * 配套笔记  ../LT_1752_数组与哈希_检查数组是否经排序和轮转得到.md
 * 环形数组最多允许一次下降。
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2]] → true
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #313
 * https://leetcode.cn/problems/check-if-array-is-sorted-and-rotated/
 * 一次遍历、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1752.Check%20if%20Array%20Is%20Sorted%20and%20Rotated/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-array-is-sorted-and-rotated.md
 */
public class LT1752CheckIfArrayIsSortedAndRotated {
    public boolean check(int[] nums) {
        return new Method1.Solution().check(nums);
    }

    public boolean checkV2(int[] nums) {
        return new Method2.Solution().check(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 非降序数组至多轮转一次。环上下降点（ $nums[i-1]>nums[i]$，下标模 $n$）至多一个。 一次遍历统计这样的下降，个数不超过 $1$ 则合法。 要满足题目要求，那么数组 $nums$ 中最多只能存在一个元素，其值大于下一个元素，即 $nums[i] \gt nums[i + 1]$。如果存在多个这样的元素，那么数组 $nums$ 无法通过轮转得到。 注意，数组 $nums$ 最后一个元素的下一个元素是数组 $nums$ 的第一个元素。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1752.Check%20if%20Array%20Is%20Sorted%20and%20Rotated/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean check(int[] nums) {
                int cnt = 0;
                for (int i = 0, n = nums.length; i < n; ++i) {
                    if (nums[i] > nums[(i + 1) % n]) {
                        ++cnt;
                    }
                }
                return cnt <= 1;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A sorted and rotated array can be thought of as taking a sorted array and moving some elements from the end to the beginning. For example, `[3,4,5,1,2]` is `[1,2,3,4,5]` rotated. We can verify this by sorting the array and checking if our original array matches some rotation of the sorted version.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-array-is-sorted-and-rotated.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean check(int[] nums) {
                int n = nums.length;
                int[] sortedNums = nums.clone();
                // 1. 直接重排 sortedNums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(sortedNums);

                for (int i = 0; i < n; i++) {
                    boolean match = true;
                    int idx = 0;
                    for (int j = n - i; j < n && match; j++) {
                        if (nums[idx] != sortedNums[j]) {
                            match = false;
                        }
                        idx += 1;
                    }

                    for (int j = 0; j < n - i && match; j++) {
                        if (nums[idx] != sortedNums[j]) {
                            match = false;
                        }
                        // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  1 → 4 → 5。
                        idx += 1;
                    }

                    if (match) return true;
                }

                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1752, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1752,\"name\":\"check\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,5,1,2]],\"expected\":true},{\"inputs\":[[2,1,3,4]],\"expected\":false},{\"inputs\":[[1,2,3]],\"expected\":true}]}";
}
