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
 * LeetCode 2958 · 最多 K 个重复元素的最长子数组 / Length of Longest Subarray With at Most K Frequency · Medium
 * 配套笔记  ../LT_2958_滑动窗口_最多_K_个重复元素的最长子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,2,3,1,2],2] → 6
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1024
 * https://leetcode.cn/problems/length-of-longest-subarray-with-at-most-k-frequency/
 * 双指针、滑动窗口、滑动窗口 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2958.Length%20of%20Longest%20Subarray%20With%20at%20Most%20K%20Frequency/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-longest-subarray-with-at-most-k-frequency.md
 */
public class LT2958LengthOfLongestSubarrayWithAtMostKFrequency {
    public int maxSubarrayLength(int[] nums, int k) {
        return new Method1.Solution().maxSubarrayLength(nums, k);
    }

    public int maxSubarrayLengthV2(int[] nums, int k) {
        return new Method2.Solution().maxSubarrayLength(nums, k);
    }

    public int maxSubarrayLengthV3(int[] nums, int k) {
        return new Method3.Solution().maxSubarrayLength(nums, k);
    }

    /**
     * 解法 1 · 双指针
     * 求每个值出现次数均 $≤ k$ 的最长子数组。 $n ≤ 10^5$，不能枚举端点。频率约束对右端单调：右端右移只可能违约，左端右移只可能修复。 哈希表计数，右指针纳入 $x$ 后若 $cnt[x]>k$ 则收缩左端。窗口合法时更新长度。 我们可以用两个指针 $l$ 和 $r$ 分别表示子数组的左右端点，初始时两个指针都指向数组的第一个元素。 接下来，我们遍历数组 $nums$ 中的每个元素 $x$，对于每个元素 $x$，我们将 $x$ 的出现次数加一，然后判断当前子数组是否满足要求。如果当前子数组不满足要求，我们就将指针 $l$ 右移一位，并将 $nums[l]$ 的出现次数减一，直到当前子数组满足要求为止。然后我们更新答案 $ans = max(ans, r - l + 1)$。继续遍历，直到 $r$ 到达数组的末尾。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2958.Length%20of%20Longest%20Subarray%20With%20at%20Most%20K%20Frequency/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSubarrayLength(int[] nums, int k) {
                // 求每个值出现次数均 \le k 的最长子数组。 n \le 10^5，不能枚举端点。频率约束对右端单调：右端右移只可能违约，左端右移只可能修复。 哈希表计数，右指针纳入 x 后若 cnt[x]>k 则收缩左端。窗口合法时更新长度。
                int ans = 0;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int l = 0, r = 0; r < nums.length; ++r) {
                    // 1. cnt 用 nums[r] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(nums[r], 1, Integer::sum);
                    while (cnt.get(nums[r]) > k) {
                        cnt.merge(nums[l++], -1, Integer::sum);
                    }
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans = Math.max(ans, r - l + 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * Instead of restarting from scratch for each position, we can maintain a sliding window that always represents a valid subarray. When adding an element causes a frequency violation, we shrink the window from the left until the constraint is satisfied again. This way, we only process each element twice at most: once when entering and once when leaving the window.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-longest-subarray-with-at-most-k-frequency.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxSubarrayLength(int[] nums, int k) {
                int res = 0;
                Map<Integer, Integer> count = new HashMap<>();
                int l = 0;

                for (int r = 0; r < nums.length; r++) {
                    // 1. 查 count 时，键 nums[r] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(nums[r], count.getOrDefault(nums[r], 0) + 1);
                    while (count.get(nums[r]) > k) {
                        count.put(nums[l], count.get(nums[l]) - 1);
                        // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2。
                        l++;
                    }
                    // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    res = Math.max(res, r - l + 1);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口 (优化)
     * We can optimize further by observing that we only care about finding the maximum window size. Once we find a valid window of size `w`, we never need a smaller one. So instead of shrinking the window completely when invalid, we just slide it: move both left and right pointers by one. The window size either stays the same or grows, never shrinks. This guarantees we find the maximum valid window.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-longest-subarray-with-at-most-k-frequency.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxSubarrayLength(int[] nums, int k) {
                HashMap<Integer, Integer> count = new HashMap<>();
                int l = 0, cnt = 0; // count of numbers with freq > k
                for (int r = 0; r < nums.length; r++) {
                    // 1. 查 count 时，键 nums[r] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(nums[r], count.getOrDefault(nums[r], 0) + 1);
                    if (count.get(nums[r]) > k) cnt++;
                    if (cnt > 0) {
                        if (count.get(nums[l]) > k) cnt--;
                        count.put(nums[l], count.get(nums[l]) - 1);
                        // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2。
                        l++;
                    }
                }
                return nums.length - l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2958, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2958,\"name\":\"maxSubarrayLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1,2,3,1,2],2],\"expected\":6},{\"inputs\":[[1,2,1,2,1,2,1,2],1],\"expected\":2},{\"inputs\":[[5,5,5,5,5,5,5],4],\"expected\":4}]}";
}
