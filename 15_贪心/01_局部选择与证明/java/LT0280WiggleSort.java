package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 280 · 摆动排序 / Wiggle Sort · Medium
 * 配套笔记  ../LT_0280_贪心_摆动排序.md
 * 相邻比较修正摆动：按位置奇偶检查相邻大小关系，不符合时交换相邻元素。修正当前边不会破坏上一条已经成立的边，因为两条边的不等号方向相反。
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,2,1,6,4]] → [3,5,1,6,2,4]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1007
 * https://leetcode.cn/problems/wiggle-sort/
 * 题解实现、Max-堆、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0280.Wiggle%20Sort/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/wiggle-sort.md
 */
public class LT0280WiggleSort {
    public void wiggleSort(int[] nums) {
        new Method1.Solution().wiggleSort(nums);
    }

    public void wiggleSortV2(int[] nums) {
        new Method2.Solution().wiggleSort(nums);
    }

    public void wiggleSortV3(int[] nums) {
        new Method3.Solution().wiggleSort(nums);
    }

    /**
     * 解法 1 · 按相邻奇偶位约束交换
     * 摆动只需相邻满足 $a_0≤ a_1≥ a_2≤ a_3…$，不必全局排序。从左扫到每个位置，若与前一项关系不符则交换。 奇数位应不小于前一项，偶数位应不大于前一项；局部交换不会破坏更早已经摆好的相邻对。
     * 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0280.Wiggle%20Sort/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void wiggleSort(int[] nums) {
                for (int i = 1; i < nums.length; ++i) {
                    if ((i % 2 == 1 && nums[i] < nums[i - 1]) || (i % 2 == 0 && nums[i] > nums[i - 1])) {
                        swap(nums, i, i - 1);
                    }
                }
            }

            private void swap(int[] nums, int i, int j) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
    }

    /**
     * 解法 2 · Max-堆
     * For a wiggle sorted array, odd indices should hold larger values and even indices should hold smaller values relative to their neighbors. Using a max-heap, we can extract elements in descending order and strategically place the largest values at odd indices first, then fill even indices with the remaining values. This ensures the wiggle property is maintained.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/wiggle-sort.md
     */
    public static class Method2 {
        public static class Solution {
            public void wiggleSort(int[] nums) {
                PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
                for (int num : nums) {
                    // 样例 1 中，观察本行执行后 maxHeap 的变化（节选）  [3] → [5,3] → [5,3,2] → [5,3,2,1]。
                    maxHeap.add(num);
                }

                for (int i = 1; i < nums.length; i += 2) {
                    nums[i] = maxHeap.poll();
                }
                for (int i = 0; i < nums.length; i += 2) {
                    nums[i] = maxHeap.poll();
                }
            }
        }
    }

    /**
     * 解法 3 · 排序
     * After sorting the array, we can create the wiggle pattern by swapping adjacent pairs starting from index 1. When we swap elements at positions 1 and 2, then 3 and 4, and so on, we create local peaks at odd indices. This works because after sorting, swapping pushes the slightly larger element to the odd index position.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/wiggle-sort.md
     */
    public static class Method3 {
        public static class Solution {
            public void wiggleSort(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int i = 1; i < nums.length - 1; i += 2) {
                    int temp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(280, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":280,\"name\":\"wiggleSort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,2,1,6,4]],\"expected\":[3,5,1,6,2,4]},{\"inputs\":[[6,6,5,6,3,8]],\"expected\":[6,6,5,6,3,8]}]}";
}
