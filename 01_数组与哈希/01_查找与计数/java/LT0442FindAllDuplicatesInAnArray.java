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
 * LeetCode 442 · 数组中重复的数据 / Find All Duplicates in an Array · Medium
 * 配套笔记  ../LT_0442_数组与哈希_数组中重复的数据.md
 * 标记第二次访问即可识别重复。
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,2,7,8,2,3,1]] → [2,3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #375
 * https://leetcode.cn/problems/find-all-duplicates-in-an-array/
 * 题解实现、排序、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0442.Find%20All%20Duplicates%20in%20an%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-duplicates-in-an-array.md
 */
public class LT0442FindAllDuplicatesInAnArray {
    public List<Integer> findDuplicates(int[] nums) {
        return new Method1.Solution().findDuplicates(nums);
    }

    public int[] findDuplicatesV2(int[] nums) {
        return new Method2.Solution().findDuplicates(nums);
    }

    public int[] findDuplicatesV3(int[] nums) {
        return new Method3.Solution().findDuplicates(nums);
    }

    /**
     * 解法 1 · 利用原数组标记出现位置
     * 每个值落在 $[1,n]$ 且至多出现两次，进阶要求线性时间、常数额外空间。哈希表能找重复，但多用 $O(n)$ 空间。 把 $v$ 交换到下标 $v-1$（循环排序）。结束后位置 $i$ 上若不是 $i+1$，则该值是多出来的重复。 交换持续到 $nums[i]=nums[nums[i]-1]$，重复值会与已就位的那个撞车而停下，不会死循环。
     * 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0442.Find%20All%20Duplicates%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findDuplicates(int[] nums) {
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    while (nums[i] != nums[nums[i] - 1]) {
                        swap(nums, i, nums[i] - 1);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    if (nums[i] != i + 1) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [3] → [3,2]。
                        ans.add(nums[i]);
                    }
                }
                return ans;
            }

            void swap(int[] nums, int i, int j) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * After sorting, duplicate values will be adjacent to each other. We can simply scan through the sorted array and check if any element equals its neighbor. This is more efficient than the brute force approach since we only need one pass after sorting.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-duplicates-in-an-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findDuplicates(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                List<Integer> res = new ArrayList<>();

                for (int i = 0; i < nums.length - 1; i++) {
                    if (nums[i] == nums[i + 1]) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [2] → [2,3]。
                        res.add(nums[i]);
                    }
                }

                return res.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * We can use a hash set to track which numbers we have already seen. As we iterate through the array, if a number is already in the set, it must be a duplicate. Otherwise, we add it to the set. This gives us `O(1)` lookup time for each element.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-duplicates-in-an-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] findDuplicates(int[] nums) {
                Set<Integer> seen = new HashSet<>();
                List<Integer> res = new ArrayList<>();

                for (int num : nums) {
                    if (seen.contains(num)) {
                        res.add(num);
                    } else {
                        // 样例 1 中，观察本行执行后 seen 的变化（节选）  [4] → [3,4] → [2,3,4] → [2,3,4,7]。
                        seen.add(num);
                    }
                }

                return res.stream().mapToInt(Integer::intValue).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(442, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":442,\"name\":\"findDuplicates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,2,7,8,2,3,1]],\"expected\":[2,3]},{\"inputs\":[[1,1,2]],\"expected\":[1]},{\"inputs\":[[1]],\"expected\":[]}]}";
}
