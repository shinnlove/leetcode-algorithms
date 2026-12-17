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
 * LeetCode 1537 · 最大得分 / Get the Maximum Score · Hard
 * 配套笔记  ../LT_1537_动态规划_最大得分.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,5,8,10],[4,6,8,9]] → 30
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1412
 * https://leetcode.cn/problems/get-the-maximum-score/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1537.Get%20the%20Maximum%20Score/README.md
 */
public class LT1537GetTheMaximumScore {
    public int maxSum(int[] nums1, int[] nums2) {
        return new Method1.Solution().maxSum(nums1, nums2);
    }

    /**
     * 解法 1 · 状态递推
     * 两条递增数组可在相同数值处切换，得分是路径上数值之和（公共值只计一次）。 $n≤ 10^5$，枚举所有切换方案不可行。 公共值把路径切成若干段，两段之间只能走完其中一条。用双指针同步推进：较小的一侧累加到自己的路径和；相等时两边都加上该值并取至此较大的路径和作为新的共同起点。扫完后取两条路径和的较大者。
     * 两条读指针单调前进。时间 O(n+m)，辅助 O(1)，n、m 是两路输入规模。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1537.Get%20the%20Maximum%20Score/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSum(int[] nums1, int[] nums2) {
                final int mod = (int) 1e9 + 7;
                int m = nums1.length, n = nums2.length;
                int i = 0, j = 0;
                long f = 0, g = 0;
                while (i < m || j < n) {
                    if (i == m) {
                        g += nums2[j++];
                    } else if (j == n) {
                        f += nums1[i++];
                    } else if (nums1[i] < nums2[j]) {
                        // 样例 1 中，观察本行执行后 f 的变化（节选）  2 → 11。
                        f += nums1[i++];
                    } else if (nums1[i] > nums2[j]) {
                        g += nums2[j++];
                    } else {
                        f = g = Math.max(f, g) + nums1[i];
                        i++;
                        j++;
                    }
                }
                return (int) (Math.max(f, g) % mod);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1537, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1537,\"name\":\"maxSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,5,8,10],[4,6,8,9]],\"expected\":30},{\"inputs\":[[1,3,5,7,9],[3,5,100]],\"expected\":109},{\"inputs\":[[1,2,3,4,5],[6,7,8,9,10]],\"expected\":40}]}";
}
