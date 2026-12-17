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
 * LeetCode 154 · 寻找旋转排序数组中的最小值 II / Find Minimum in Rotated Sorted Array II · Hard
 * 配套笔记  ../LT_0154_二分查找_寻找旋转排序数组中的最小值_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,5]] → 1
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #692
 * https://leetcode.cn/problems/find-minimum-in-rotated-sorted-array-ii/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0154.Find%20Minimum%20in%20Rotated%20Sorted%20Array%20II/README.md
 */
public class LT0154FindMinimumInRotatedSortedArrayII {
    public int findMin(int[] nums) {
        return new Method1.Solution().findMin(nums);
    }

    /**
     * 解法 1 · 二分查找
     * 与上一题相比允许重复。 $nums[mid]=nums[r]$ 时无法判断最小值在哪一侧，只能把 $r$ 减一缩小范围。最坏全相等时退化为 $O(n)$，这是重复元素带来的代价。其余分支仍按旋转数组的二分收缩。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n - 1$。每次计算中间位置 $mid = (l + r) \gg 1$，比较 $nums[mid]$ 和 $nums[r]$ 的大小关系： - 如果 $nums[mid] > nums[r]$，说明最小值在 $mid$ 的右侧，因此将 $l$ 更新为 $mid + 1$。 - 如果 $nums[mid] = nums[r]$，无法确定最小值的位置，但可以将 $r$ 向左移动一位，即 $r = r - 1$，以缩小搜索范围。 - 如果 $nums[mid] < nums[r]$，说明最小值在 $mid$ 的左侧或 $mid$ 本身，因此将 $r$ 更新为 $mid$。
     * 时间复杂度 O(n)，最坏情况下数组中所有元素都相同，需要遍历整个数组。空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0154.Find%20Minimum%20in%20Rotated%20Sorted%20Array%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMin(int[] nums) {
                // 与上一题相比允许重复。 nums[mid]=nums[r] 时无法判断最小值在哪一侧，只能把 r 减一缩小范围。最坏全相等时退化为 O(n)，这是重复元素带来的代价。其余分支仍按旋转数组的二分收缩。
                int l = 0, r = nums.length - 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums[mid] > nums[r]) {
                        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    } else if (nums[mid] == nums[r]) {
                        r--;
                    } else {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    }
                }
                return nums[l];
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 重复元素使二分可能每次只排除一个端点。最坏 O(n)，辅助 O(1)，互异元素时为 O(log n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0154_find_minimum_in_rotated_sorted_array_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findMin(int[] nums) {
                if (nums == null || nums.length == 0) {
                    return 0;
                }
                return find(0, nums.length - 1, nums);
            }

            private int find(int left, int right, int[] nums) {
                if (left + 1 >= right) {
                    return Math.min(nums[left], nums[right]);
                }
                // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                int mid = left + (right - left) / 2;
                if (nums[left] == nums[right] && nums[left] == nums[mid]) {
                    return Math.min(find(left, mid, nums), find(mid, right, nums));
                }
                if (nums[left] >= nums[right]) {
                    if (nums[mid] >= nums[left]) {
                        return find(mid, right, nums);
                    } else {
                        return find(left, mid, nums);
                    }
                } else {
                    return find(left, mid, nums);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(154, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":154,\"name\":\"findMin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5]],\"expected\":1},{\"inputs\":[[2,2,2,0,1]],\"expected\":0}]}";
}
