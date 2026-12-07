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
 * LeetCode 2170 · 使数组变成交替数组的最少操作数 / Minimum Operations to Make the Array Alternating · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1527
 * https://leetcode.cn/problems/minimum-operations-to-make-the-array-alternating/
 * 维护奇偶位置的计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2170.Minimum%20Operations%20to%20Make%20the%20Array%20Alternating/README.md
 */
public class LT2170MinimumOperationsToMakeTheArrayAlternating {
    public int minimumOperations(int[] nums) {
        return new Method1.Solution().minimumOperations(nums);
    }

    /**
     * 解法 1 · 维护奇偶位置的计数
     * 交替数组要求奇偶下标各自恒等且两值不同。一次操作改一个位置，最少修改等于「该奇偶位上不选目标值的个数」。需为偶数位、奇数位各选一个出现最多的值，且二者不能相同。 分别统计偶、奇下标的最高频与次高频。若二者众数不同，保留它们；若相同，则在「偶位众数 + 奇位次众数」与相反组合中取保留更多的那种。 函数 $f$ 扫一遍计数并维护前两名，答案为 $n$ 减去所选频次之和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2170.Minimum%20Operations%20to%20Make%20the%20Array%20Alternating/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumOperations(int[] nums) {
                int[] a = f(nums, 0);
                int[] b = f(nums, 1);
                int n = nums.length;
                if (a[0] != b[0]) {
                    return n - (a[1] + b[1]);
                }
                return n - Math.max(a[1] + b[3], a[3] + b[1]);
            }

            private int[] f(int[] nums, int i) {
                int k1 = 0, k2 = 0;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (; i < nums.length; i += 2) {
                    cnt.merge(nums[i], 1, Integer::sum);
                }
                for (var e : cnt.entrySet()) {
                    int k = e.getKey(), v = e.getValue();
                    if (cnt.getOrDefault(k1, 0) < v) {
                        k2 = k1;
                        k1 = k;
                    } else if (cnt.getOrDefault(k2, 0) < v) {
                        k2 = k;
                    }
                }
                return new int[] {k1, cnt.getOrDefault(k1, 0), k2, cnt.getOrDefault(k2, 0)};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2170, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2170,\"name\":\"minimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,3,2,4,3]],\"expected\":3},{\"inputs\":[[1,2,2,2,2]],\"expected\":2}]}";
}
