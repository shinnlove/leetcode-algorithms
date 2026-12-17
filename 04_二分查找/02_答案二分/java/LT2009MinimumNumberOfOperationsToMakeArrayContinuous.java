package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 2009 · 使数组连续的最少操作数 / Minimum Number of Operations to Make Array Continuous · Hard
 * 配套笔记  ../LT_2009_二分查找_使数组连续的最少操作数.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,5,3]] → 0
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1494
 * https://leetcode.cn/problems/minimum-number-of-operations-to-make-array-continuous/
 * 排序 + 去重 + 二分查找、排序 + 去重 + 双指针、滑动窗口 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2009.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Continuous/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-continuous.md
 */
public class LT2009MinimumNumberOfOperationsToMakeArrayContinuous {
    public int minOperations(int[] nums) {
        return new Method1.Solution().minOperations(nums);
    }

    public int minOperationsV2(int[] nums) {
        return new Method2.Solution().minOperations(nums);
    }

    public int minOperationsV3(int[] nums) {
        return new Method3.Solution().minOperations(nums);
    }

    /**
     * 解法 1 · 排序 + 去重 + 二分查找
     * 连续数组的值域长度为 $n$，重复元素必须改掉。 $n ≤ 10^5$，不能枚举每个目标区间。去重排序后，合法窗口是「最大值与最小值之差 $≤ n-1$」的一段原有数。 枚举窗口左端 $nums[i]$，则右端不得超过 $nums[i]+n-1$。二分找到第一个越界位置 $j$， $j-i$ 即保留个数，操作为 $n-(j-i)$。 排序决定复杂度，查询为 $O(log n)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2009.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Continuous/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums) {
                int n = nums.length;
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int m = 1;
                for (int i = 1; i < n; ++i) {
                    if (nums[i] != nums[i - 1]) {
                        nums[m++] = nums[i];
                    }
                }
                int ans = n;
                for (int i = 0; i < m; ++i) {
                    int j = search(nums, nums[i] + n - 1, i, m);
                    // 2. ans 是滚动维护的历史最小值。新候选 n - (j - i) 不能改进时保留原值。
                    ans = Math.min(ans, n - (j - i));
                }
                return ans;
            }

            private int search(int[] nums, int x, int left, int right) {
                while (left < right) {
                    // 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (nums[mid] > x) {
                        right = mid;
                    } else {
                        // 4. 样例 1 中，观察本行执行后 left 的变化（节选）  3 → 4 → 3 → 4。
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 去重 + 双指针
     * 方法一每次用二分定位右端，窗口随 $i$ 右移时右端也单调右移，不必重复折半。 为此用双指针推进 $j$，在同样 $O(n)$ 扫描内得到所有窗口，省去二分的对数因子。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2009.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Continuous/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(int[] nums) {
                int n = nums.length;
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int m = 1;
                for (int i = 1; i < n; ++i) {
                    if (nums[i] != nums[i - 1]) {
                        nums[m++] = nums[i];
                    }
                }
                int ans = n;
                for (int i = 0, j = 0; i < m; ++i) {
                    while (j < m && nums[j] - nums[i] <= n - 1) {
                        ++j;
                    }
                    // 2. ans 是滚动维护的历史最小值。新候选 n - (j - i) 不能改进时保留原值。
                    ans = Math.min(ans, n - (j - i));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口 (优化)
     * We can optimize space by removing duplicates in-place after sorting. Instead of creating a new array, we overwrite the original array with unique elements. The sliding window logic remains the same, but we avoid allocating extra space for the deduplicated array.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-continuous.md
     */
    public static class Method3 {
        public static class Solution {
            public int minOperations(int[] nums) {
                int length = nums.length;
                // 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int n = 1;

                for (int i = 1; i < length; i++) {
                    if (nums[i] != nums[i - 1]) {
                        nums[n] = nums[i];
                        n++;
                    }
                }

                int l = 0;
                for (int r = 0; r < n; r++) {
                    if (nums[r] - nums[l] > length - 1) {
                        l++;
                    }
                }

                return length - (n - l);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2009, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2009,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5,3]],\"expected\":0},{\"inputs\":[[1,2,3,5,6]],\"expected\":1},{\"inputs\":[[1,10,100,1000]],\"expected\":3}]}";
}
