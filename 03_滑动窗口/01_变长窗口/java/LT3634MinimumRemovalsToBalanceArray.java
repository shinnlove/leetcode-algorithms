package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 3634 · 使数组平衡的最少移除数目 / Minimum Removals to Balance Array · Medium
 * 配套笔记  ../LT_3634_滑动窗口_使数组平衡的最少移除数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,5],2] → 1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #804
 * https://leetcode.cn/problems/minimum-removals-to-balance-array/
 * 排序 + 二分查找、排序 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3634.Minimum%20Removals%20to%20Balance%20Array/README.md
 */
public class LT3634MinimumRemovalsToBalanceArray {
    public int minRemoval(int[] nums, int k) {
        return new Method1.Solution().minRemoval(nums, k);
    }

    public int minRemovalV2(int[] nums, int k) {
        return new Method2.Solution().minRemoval(nums, k);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 剩余数组平衡当且仅当最大值不超过最小值的 $k$ 倍。删除等价于保留一段在排序后连续的子数组。 $n≤ 10^5$，枚举保留集合不可行。 排序后，枚举左端 $i$ 作为最小值，则右端不能超过 $k· nums[i]$。二分找出第一个越界位置 $j$，窗口 $[i,j)$ 即可保留。 记录最长窗口，答案为 $n$ 减该长度。排序保证窗口内最值就是两端。 我们首先对数组进行排序，然后我们从小到大枚举每个元素 $nums[i]$ 作为平衡数组的最小值，那么平衡数组的最大值 $max$ 必须满足 $max ≤ nums[i] × k$。因此，我们可以使用二分查找来找到第一个大于 $nums[i] × k$ 的元素的下标 $j$，那么此时平衡数组的长度为 $j - i$，我们记录下最大的长度 $cnt$，最后的答案就是数组长度减去 $cnt$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3634.Minimum%20Removals%20to%20Balance%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minRemoval(int[] nums, int k) {
                // 剩余数组平衡当且仅当最大值不超过最小值的 k 倍。删除等价于保留一段在排序后连续的子数组。 n\le 10^5，枚举保留集合不可行。 排序后，枚举左端 i 作为最小值，则右端不能超过 k\cdot nums[i]。二分找出第一个越界位置 j，窗口 [i,j) 即可保留。 记录最长窗口，答案为 n 减该长度。排序保证窗口内最值就是两端。
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                int cnt = 0;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    int j = n;
                    if (1L * nums[i] * k <= nums[n - 1]) {
                        j = Arrays.binarySearch(nums, nums[i] * k + 1);
                        j = j < 0 ? -j - 1 : j;
                    }
                    // 2. cnt 是滚动维护的历史最大值。新候选 j - i 不能改进时保留原值。
                    cnt = Math.max(cnt, j - i);
                }
                return n - cnt;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 双指针
     * 上一方法对每个左端二分，多出 $log n$ 的常数。右端随左端右移而单调不减，可用双指针一次扫完。 维护 $r$ 使得 $nums[r]≤ nums[l]· k$，左端每进一步只把 $r$ 往右推。答案取 $n-(r-l)$ 的最小值。 排序代价仍在，但扫描变为线性，实现上也避免了乘法溢出时对二分上界的处理。 我们首先对数组进行排序，然后我们使用双指针来维护一个滑动窗口，左指针 $l$ 从左到右枚举每个元素 $nums[l]$ 作为平衡数组的最小值，右指针 $r$ 不断向右移动，直到 $nums[r]$ 大于 $nums[l] × k$，此时平衡数组的长度为 $r - l$，需要移除的元素数量为 $n - (r - l)$，我们记录下最小的移除数量作为答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3634.Minimum%20Removals%20to%20Balance%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minRemoval(int[] nums, int k) {
                // 上一方法对每个左端二分，多出 \log n 的常数。右端随左端右移而单调不减，可用双指针一次扫完。 维护 r 使得 nums[r]\le nums[l]\cdot k，左端每进一步只把 r 往右推。答案取 n-(r-l) 的最小值。 排序代价仍在，但扫描变为线性，实现上也避免了乘法溢出时对二分上界的处理。
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int n = nums.length;
                int ans = n;
                int r = 0;
                for (int l = 0; l < n; l++) {
                    while (r < n && nums[r] <= (long) nums[l] * k) {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 2 → 3。
                        r++;
                    }
                    // 3. ans 是滚动维护的历史最小值。新候选 n - (r - l) 不能改进时保留原值。
                    ans = Math.min(ans, n - (r - l));
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3634, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3634,\"name\":\"minRemoval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,5],2],\"expected\":1},{\"inputs\":[[1,6,2,9],3],\"expected\":2},{\"inputs\":[[4,6],2],\"expected\":0}]}";
}
