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
 * LeetCode 1133 · 最大唯一数 / Largest Unique Number · Easy
 * 配套笔记  ../LT_1133_数组与哈希_最大唯一数.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,7,3,9,4,9,8,3,1]] → 8
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1953
 * https://leetcode.cn/problems/largest-unique-number/
 * 计数 + 倒序遍历、排序、Sorted Map
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1133.Largest%20Unique%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
 */
public class LT1133LargestUniqueNumber {
    public int largestUniqueNumber(int[] nums) {
        return new Method1.Solution().largestUniqueNumber(nums);
    }

    public int largestUniqueNumberV2(int[] nums) {
        return new Method2.Solution().largestUniqueNumber(nums);
    }

    public int largestUniqueNumberV3(int[] nums) {
        return new Method3.Solution().largestUniqueNumber(nums);
    }

    /**
     * 解法 1 · 计数 + 倒序遍历
     * 只出现一次的数中取最大，没有则返回 $-1$。计数后筛选频次为 $1$ 的键并取最大即可。值域 $≤ 1000$ 时也可用定长数组从大到小扫，语义相同。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 为数组长度；而 M 为数组中出现的最大数字，本题中 M ≤ 1000。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1133.Largest%20Unique%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestUniqueNumber(int[] nums) {
                int[] cnt = new int[1001];
                for (int x : nums) {
                    // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                for (int x = 1000; x >= 0; --x) {
                    if (cnt[x] == 1) {
                        return x;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * After sorting in descending order, we can scan from largest to smallest. A number is unique if it differs from its neighbors. We skip over groups of duplicates and return the first number that appears exactly once.
     * 时间: O(n · log n) 空间: O(S) Depends on the language of implementation
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
     */
    public static class Method2 {
        public static class Solution {
            public int largestUniqueNumber(int[] nums) {
                int n = nums.length;

                // If there's only one element, it's unique by default
                if (n == 1) {
                    return nums[0];
                }

                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);

                // Start from the end (largest numbers)
                int currentIndex = n - 1;

                while (currentIndex >= 0) {
                    // If it's the first element or different from the previous one, it's unique
                    if (
                        currentIndex == 0 ||
                        nums[currentIndex] != nums[currentIndex - 1]
                    ) {
                        return nums[currentIndex];
                    }

                    // Skip duplicates
                    while (
                        currentIndex > 0 && nums[currentIndex] == nums[currentIndex - 1]
                    ) {
                        currentIndex--;
                    }

                    // Move to the next unique number
                    currentIndex--;
                }

                return -1;
            }
        }
    }

    /**
     * 解法 3 · Sorted Map
     * We can count the frequency of each number using a sorted map (tree map). Since the map maintains keys in sorted order, we iterate from the largest key downward and return the first key with frequency `1`.
     * 时间: O(n · log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
     */
    public static class Method3 {
        public static class Solution {
            public int largestUniqueNumber(int[] nums) {
                // Use a TreeMap to store numbers and their frequencies
                TreeMap<Integer, Integer> frequencyMap = new TreeMap<>();

                // Populate the frequencyMap
                for (int num : nums) {
                    // 查 frequencyMap 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
                }

                // Initialize the result to -1 (default if no unique number is found)
                int largestUnique = -1;

                // Iterate through the map in reverse order (largest to smallest)
                for (Integer num : frequencyMap.descendingKeySet()) {
                    // If the frequency is 1, we've found our largest unique number
                    if (frequencyMap.get(num) == 1) {
                        largestUnique = num;
                        break;
                    }
                }

                return largestUnique;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1133, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1133,\"name\":\"largestUniqueNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,7,3,9,4,9,8,3,1]],\"expected\":8},{\"inputs\":[[9,9,8,8]],\"expected\":-1}]}";
}
