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
 * LeetCode 33 · 搜索旋转排序数组 / Search in Rotated Sorted Array · Medium
 * 配套笔记  ../LT_0033_二分查找_搜索旋转排序数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,5,6,7,0,1,2],0] → 4
 * 自测  旋转后左右两段各自有序，整体可能不再递增。题目不含重复值，因此至少一侧的顺序可以确定。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #13
 * https://leetcode.cn/problems/search-in-rotated-sorted-array/
 * 二分查找、两次二分、线性扫描作为对拍基线
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0033.Search%20in%20Rotated%20Sorted%20Array/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/33.md
 * 本版依据题面条件独立编写
 */
public class LT0033SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        return new Method1.Solution().search(nums, target);
    }

    public int searchV2(int[] nums, int target) {
        return new Method2.Solution().search(nums, target);
    }

    public int searchV3(int[] nums,int target) {
        return new Method3.Solution().search(nums, target);
    }

    /**
     * 解法 1 · 二分查找
     * 线性扫描的时间复杂度为 $O(n)$。题目要求 $O(log n)$，因此不能逐个比较。 数组被旋转后整体不再有序，普通二分无法直接判断 $target$ 落在哪一半。 注意到，任取中点将区间一分为二，其中至少有一半保持单调。比较 $nums[0]$ 与 $nums[mid]$ 即可判断左半是否有序；若 $target$ 落在该有序区间内，则丢弃另一半，否则在无序半段中继续查找。因此仍可二分：有序半段用来判定去留，无序半段留给下一轮继续分割。 我们使用二分，将数组分割成 $[left,.. mid]$, $[mid + 1,.. right]$ 两部分，这时候可以发现，其中有一部分一定是有序的。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0033.Search%20in%20Rotated%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int search(int[] nums, int target) {
                // 线性扫描的时间复杂度为 O(n)。题目要求 O(\log n)，因此不能逐个比较。 数组被旋转后整体不再有序，普通二分无法直接判断 target 落在哪一半。 注意到，任取中点将区间一分为二，其中至少有一半保持单调。比较 nums[0] 与 nums[mid] 即可判断左半是否有序；若 target 落在该有序区间内，则丢弃另一半，否则在无序半段中继续查找。因此仍可二分：有序半段用来判定去留，无序半段留给下一轮继续分割。
                int n = nums.length;
                int left = 0, right = n - 1;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    // 1. 先定位有序段，只有落在有序段的目标才能用上下界直接判定。
                    if (nums[0] <= nums[mid]) {
                        if (nums[0] <= target && target <= nums[mid]) {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    } else {
                        if (nums[mid] < target && target <= nums[n - 1]) {
                            left = mid + 1;
                        } else {
                            right = mid;
                        }
                    }
                }
                // 2. 区间收敛只确定唯一候选，还要排除目标不存在。
                return nums[left] == target ? left : -1;
            }
        }
    }

    /**
     * 解法 2 · 两次二分
     * 首先 153. 寻找旋转排序数组中的最小值，找到 $nums$ 的最小值的下标 $i$。 根据旋转排序数组的定义，下标在 $[0,i-1]$ 中的元素都比下标在 $[i,n-1]$ 中的元素大（注意题目保证 $nums$ 没有重复元素）。特别地，如果 $i=0$，那么 $nums$ 是严格递增数组，没有发生旋转。 根据这一性质，分类讨论： - 如果 $target > nums[n-1]$，那么 $target$ 只可能在子数组 $[0,i-1]$ 中。由于子数组 $[0,i-1]$ 是递增的，我们可以在 $[0,i-1]$ 中二分查找 $target$。 - 如果 $target ≤ nums[n-1]$，那么 $target$ 只可能在子数组 $[i,n-1]$ 中。由于子数组 $[i,n-1]$ 是递增的，我们可以在 $[i,n-1]$ 中二分查找 $target$。
     * 时间复杂度：O(log n)，其中 n 为 nums 的长度。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/33.md
     */
    public static class Method2 {
        public static class Solution {
            public int search(int[] nums, int target) {
                int n = nums.length;
                int i = findMin(nums);
                if (target > nums[n - 1]) { // target 只可能在第一段
                    return lowerBound(nums, -1, i, target); // 开区间 (-1, i)
                }
                // target 只可能在第二段
                // 由于此时 target <= nums[n-1]，所以 lowerBound 中的循环结束后，right < n 一定成立，无需判断 right == n
                return lowerBound(nums, i - 1, n, target); // 开区间 (i-1, n)
            }

            // 153. 寻找旋转排序数组中的最小值（返回的是下标）
            private int findMin(int[] nums) {
                int n = nums.length;
                int left = -1;
                int right = n - 1; // 开区间 (-1, n-1)
                while (left + 1 < right) { // 开区间不为空
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (nums[mid] < nums[n - 1]) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 样例 1 中，观察本行执行后 left 的变化（节选）  2 → 3。
                        left = mid;
                    }
                }
                return right;
            }

            // 有序数组中找 target 的下标
            private int lowerBound(int[] nums, int left, int right, int target) {
                while (left + 1 < right) { // 开区间不为空
                    // 循环不变量：
                    // nums[right] >= target
                    // nums[left] < target
                    int mid = (left + right) >>> 1;
                    if (nums[mid] >= target) {
                        right = mid; // 范围缩小到 (left, mid)
                    } else {
                        left = mid; // 范围缩小到 (mid, right)
                    }
                }
                return nums[right] == target ? right : -1;
            }
        }
    }

    /**
     * 解法 3 · 线性扫描作为对拍基线
     * 扫描旋转后的原数组，并返回原下标。此方法只用于校验二分边界。原题要求对数时间，正式提交选前两法。
     * 时间 O(n)，辅助 O(1)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public int search(int[] nums,int target) {
                for(int i=0;i<nums.length;i++) if(nums[i]==target)return i;
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(33, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":33,\"name\":\"search\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,5,6,7,0,1,2],0],\"expected\":4},{\"inputs\":[[4,5,6,7,0,1,2],3],\"expected\":-1},{\"inputs\":[[1],0],\"expected\":-1},{\"inputs\":[[1],0],\"expected\":-1}]}";
}
