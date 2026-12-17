package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 2771 · 构造最长非递减子数组 / Longest Non-decreasing Subarray From Two Arrays · Medium
 * 配套笔记  ../LT_2771_动态规划_构造最长非递减子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,1],[1,2,1]] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1853
 * https://leetcode.cn/problems/longest-non-decreasing-subarray-from-two-arrays/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2771.Longest%20Non-decreasing%20Subarray%20From%20Two%20Arrays/README.md
 */
public class LT2771LongestNonDecreasingSubarrayFromTwoArrays {
    public int maxNonDecreasingLength(int[] nums1, int[] nums2) {
        return new Method1.Solution().maxNonDecreasingLength(nums1, nums2);
    }

    /**
     * 解法 1 · 动态规划
     * 每个下标从 $nums1$ 或 $nums2$ 取一个值，求最长非递减连续段。枚举选取序列是指数级，但段必须连续，只需看相邻两列如何衔接。 用 $f,g$ 分别表示以本列 $nums1$、 $nums2$ 结尾的最长长度，由上一列两个选择中能接上的那些转移。滚动更新并维护全局最大。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2771.Longest%20Non-decreasing%20Subarray%20From%20Two%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxNonDecreasingLength(int[] nums1, int[] nums2) {
                int n = nums1.length;
                int f = 1, g = 1;
                int ans = 1;
                for (int i = 1; i < n; ++i) {
                    int ff = 1, gg = 1;
                    if (nums1[i] >= nums1[i - 1]) {
                        // 1. ff 是滚动维护的历史最大值。新候选 f + 1 不能改进时保留原值。
                        ff = Math.max(ff, f + 1);
                    }
                    if (nums1[i] >= nums2[i - 1]) {
                        // 2. ff 是滚动维护的历史最大值。新候选 g + 1 不能改进时保留原值。
                        ff = Math.max(ff, g + 1);
                    }
                    if (nums2[i] >= nums1[i - 1]) {
                        // 3. gg 是滚动维护的历史最大值。新候选 f + 1 不能改进时保留原值。
                        gg = Math.max(gg, f + 1);
                    }
                    if (nums2[i] >= nums2[i - 1]) {
                        gg = Math.max(gg, g + 1);
                    }
                    // 4. 样例 1 中，观察本行执行后 f 的变化（节选）  2 → 1。
                    f = ff;
                    g = gg;
                    ans = Math.max(ans, Math.max(f, g));
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2771, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2771,\"name\":\"maxNonDecreasingLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,1],[1,2,1]],\"expected\":2},{\"inputs\":[[1,3,2,1],[2,2,3,4]],\"expected\":4},{\"inputs\":[[1,1],[2,2]],\"expected\":2}]}";
}
