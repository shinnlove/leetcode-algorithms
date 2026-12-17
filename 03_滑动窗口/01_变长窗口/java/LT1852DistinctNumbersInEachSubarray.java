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
 * LeetCode 1852 · 每个子数组的数字种类数 / Distinct Numbers in Each Subarray · Medium
 * 配套笔记  ../LT_1852_滑动窗口_每个子数组的数字种类数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,2,1,3],3] → [3,2,2,2,3]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1716
 * https://leetcode.cn/problems/distinct-numbers-in-each-subarray/
 * 滑动窗口 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
 */
public class LT1852DistinctNumbersInEachSubarray {
    public int[] distinctNumbers(int[] nums, int k) {
        return new Method1.Solution().distinctNumbers(nums, k);
    }

    /**
     * 解法 1 · 滑动窗口 + 哈希表
     * 对每个长为 $k$ 的窗口统计不同数字个数。 $n≤ 10^5$，每个窗口单独用集合去重会超时。 维护窗口内的频次表：右端进入加一，左端离开减一至 $0$ 则删除。表的大小即当前窗口的不同个数，窗口滑动一遍即可。
     * 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度，而 k 为题目给定的参数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] distinctNumbers(int[] nums, int k) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int i = 0; i < k; ++i) {
                    // 1. cnt 用 nums[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(nums[i], 1, Integer::sum);
                }
                int n = nums.length;
                int[] ans = new int[n - k + 1];
                ans[0] = cnt.size();
                for (int i = k; i < n; ++i) {
                    // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  {1:1,2:2,3:1} → {2:3,3:1} → {1:1,2:2,3:1} → {1:1,2:2,3:1}。
                    cnt.merge(nums[i], 1, Integer::sum);
                    if (cnt.merge(nums[i - k], -1, Integer::sum) == 0) {
                        cnt.remove(nums[i - k]);
                    }
                    ans[i - k + 1] = cnt.size();
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 滑动窗口 + 数组
     * 方法一用哈希表，常数与哈希开销较大。数值范围不超过 $10^5$，可用数组代替映射。窗口逻辑不变，只是把计数下标换成数值本身。
     * 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的最大值，本题中 M ≤ 10^5。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] distinctNumbers(int[] nums, int k) {
                int m = 0;
                for (int x : nums) {
                    // m 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    m = Math.max(m, x);
                }
                int[] cnt = new int[m + 1];
                int v = 0;
                for (int i = 0; i < k; ++i) {
                    if (++cnt[nums[i]] == 1) {
                        ++v;
                    }
                }
                int n = nums.length;
                int[] ans = new int[n - k + 1];
                ans[0] = v;
                for (int i = k; i < n; ++i) {
                    if (++cnt[nums[i]] == 1) {
                        ++v;
                    }
                    if (--cnt[nums[i - k]] == 0) {
                        --v;
                    }
                    ans[i - k + 1] = v;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1852, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1852,\"name\":\"distinctNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,2,2,1,3],3],\"expected\":[3,2,2,2,3]},{\"inputs\":[[1,1,1,1,2,3,4],4],\"expected\":[1,2,3,4]}]}";
}
