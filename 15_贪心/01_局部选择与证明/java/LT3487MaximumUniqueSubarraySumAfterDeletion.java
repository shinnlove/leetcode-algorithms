package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 3487 · 删除后的最大子数组元素和 / Maximum Unique Subarray Sum After Deletion · Easy
 * 15_贪心 / 01_局部选择与证明 · 全局 #905
 * https://leetcode.cn/problems/maximum-unique-subarray-sum-after-deletion/
 * 贪心 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3487.Maximum%20Unique%20Subarray%20Sum%20After%20Deletion/README.md
 */
public class LT3487MaximumUniqueSubarraySumAfterDeletion {
    public int maxSum(int[] nums) {
        return new Method1.Solution().maxSum(nums);
    }

    /**
     * 解法 1 · 贪心 + 哈希表
     * 可删除任意元素，剩下的子序列（题面按子数组但删除后要唯一）须元素互不相同且和最大。负数列里最优是留下最大的那个负数。 若存在正数，负数与重复正数都不会进入最优：负数减小总和，重复则不合法。 先看全局最大，非正则直接返回。否则用集合收集出现过的正数并累加。 我们先找出数组中的最大值 $mx$，如果 $mx ≤ 0$，那么数组中所有元素都小于等于 $0$，由于需要选出一个元素和最大的非空子数组，那么最大元素和就是 $mx$。 如果 $mx > 0$，那么我们需要找出数组中所有不同的正整数，并且这些正整数的和最大。我们可以使用一个哈希表 $s$ 来记录所有不同的正整数，然后遍历数组，将所有不同的正整数加起来即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3487.Maximum%20Unique%20Subarray%20Sum%20After%20Deletion/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSum(int[] nums) {
                int mx = Arrays.stream(nums).max().getAsInt();
                if (mx <= 0) {
                    return mx;
                }
                boolean[] s = new boolean[201];
                int ans = 0;
                for (int x : nums) {
                    if (x < 0 || s[x]) {
                        continue;
                    }
                    ans += x;
                    s[x] = true;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3487_maximum_unique_subarray_sum_after_deletion/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxSum(int[] nums) {
                int sum = 0;
                Set<Integer> st = new HashSet<>();
                int mxNeg = Integer.MIN_VALUE;
                for (int num : nums) {
                    if (num > 0) {
                        st.add(num);
                    } else {
                        mxNeg = Math.max(mxNeg, num);
                    }
                }
                for (int val : st) {
                    sum += val;
                }
                if (!st.isEmpty()) {
                    return sum;
                } else {
                    return mxNeg;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3487, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3487,\"name\":\"maxSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":15},{\"inputs\":[[1,1,0,1,1]],\"expected\":1},{\"inputs\":[[1,2,-1,-2,1,0,-1]],\"expected\":3}]}";
}
