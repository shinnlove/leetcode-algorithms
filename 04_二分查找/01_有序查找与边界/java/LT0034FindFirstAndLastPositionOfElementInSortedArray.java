package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 34 · 在排序数组中查找元素的第一个和最后一个位置 / Find First and Last Position of Element in Sorted Array · Medium
 * 配套笔记  ../LT_0034_二分查找_在排序数组中查找元素的第一个和最后一个位置.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,7,7,8,8,10],8] → [3,4]
 * 自测  用 [2,2,2] 和不存在的值自测。要找的是最早、最晚两个命中位置，任意一次命中还不够。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #31
 * https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/
 * 两次边界二分、先定位目标再追踪左右边界、线性记录首次和末次出现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0034.Find%20First%20and%20Last%20Position%20of%20Element%20in%20Sorted%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-first-and-last-position-of-element-in-sorted-array.md
 */
public class LT0034FindFirstAndLastPositionOfElementInSortedArray {
    public int[] searchRange(int[] nums, int target) {
        return new Method1.Solution().searchRange(nums, target);
    }

    public int[] searchRangeV2(int[] nums, int target) {
        return new Method2.Solution().searchRange(nums, target);
    }

    public int[] searchRangeV3(int[] nums, int target) {
        return new Method3.Solution().searchRange(nums, target);
    }

    /**
     * 解法 1 · 两次边界二分
     * 扫描一遍记下 $target$ 的首次与末次出现，时间复杂度为 $O(n)$。 $n ≤ 10^5$ 且题目要求 $O(log n)$；即便先找到一个命中再向两侧扩展，最坏仍是线性。 数组非递减，左右边界各自是一个二分问题，不必在同一轮里同时寻找两端。左边界即第一个不小于 $target$ 的位置，右边界即第一个不小于 $target+1$ 的位置减一。两次下界查找即可；若两次结果相同，说明 $target$ 不存在。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0034.Find%20First%20and%20Last%20Position%20of%20Element%20in%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] searchRange(int[] nums, int target) {
                int l = search(nums, target);
                int r = search(nums, target + 1);
                return l == r ? new int[] {-1, -1} : new int[] {l, r - 1};
            }

            private int search(int[] nums, int x) {
                int left = 0, right = nums.length;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (nums[mid] >= x) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    /**
     * 解法 2 · 先定位目标再追踪左右边界
     * Binary search can find any occurrence of the target in O(log n) time, but we need both the first and last occurrences. The key insight is that when we find the target, instead of returning immediately, we continue searching. For the leftmost occurrence, we search the left half after finding a match. For the rightmost, we search the right half. This gives us two separate binary searches with a bias parameter.
     * 时间: O(log n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-first-and-last-position-of-element-in-sorted-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] searchRange(int[] nums, int target) {
                int left = binarySearch(nums, target, true);
                int right = binarySearch(nums, target, false);
                return new int[]{left, right};
            }

            private int binarySearch(int[] nums, int target, boolean leftBias) {
                int l = 0, r = nums.length - 1, i = -1;
                while (l <= r) {
                    int m = (l + r) / 2;
                    if (target > nums[m]) {
                        // 1. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = m + 1;
                    } else if (target < nums[m]) {
                        r = m - 1;
                    } else {
                        i = m;
                        if (leftBias) {
                            // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  3 → 2。
                            r = m - 1;
                        } else {
                            l = m + 1;
                        }
                    }
                }
                return i;
            }
        }
    }

    /**
     * 解法 3 · 线性记录首次和末次出现
     * Since the array is sorted, all occurrences of the target will be consecutive. We can scan through the array once, recording the first and last positions where we encounter the target. The first time we see the target, we set both the start and end to that index. For subsequent matches, we only update the end position.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-first-and-last-position-of-element-in-sorted-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] searchRange(int[] nums, int target) {
                int[] res = {-1, -1};

                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] == target) {
                        if (res[0] == -1) {
                            res[0] = res[1] = i;
                        } else {
                            res[1] = i;
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(34, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":34,\"name\":\"searchRange\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,7,7,8,8,10],8],\"expected\":[3,4]},{\"inputs\":[[5,7,7,8,8,10],6],\"expected\":[-1,-1]},{\"inputs\":[[],0],\"expected\":[-1,-1]},{\"inputs\":[[2,2,2],2],\"expected\":[0,2]}]}";
}
