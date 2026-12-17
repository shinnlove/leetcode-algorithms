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
 * LeetCode 1508 · 子数组和排序后的区间和 / Range Sum of Sorted Subarray Sums · Medium
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1737
 * https://leetcode.cn/problems/range-sum-of-sorted-subarray-sums/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1508.Range%20Sum%20of%20Sorted%20Subarray%20Sums/README.md
 */
public class LT1508RangeSumOfSortedSubarraySums {
    public int rangeSum(int[] nums, int n, int left, int right) {
        return new Method1.Solution().rangeSum(nums, n, left, right);
    }

    /**
     * 解法 1 · 模拟
     * 需要把所有子数组和排序后，求第 $left$ 到第 $right$ 项之和。子数组有 $O(n^2)$ 个， $n≤ 10^3$，若再对每个询问区间重新求和会重复劳动，但本题只询问一次。 枚举左端点并维护向右延伸的前缀和，即可在 $O(n^2)$ 内列出全部子数组和；排序后对指定闭区间求和并对 $10^9+7$ 取模。 $n^2log n$ 的量级可以接受。
     * 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 为题目给定的数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1508.Range%20Sum%20of%20Sorted%20Subarray%20Sums/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int rangeSum(int[] nums, int n, int left, int right) {
                int[] arr = new int[n * (n + 1) / 2];
                for (int i = 0, k = 0; i < n; ++i) {
                    int s = 0;
                    for (int j = i; j < n; ++j) {
                        s += nums[j];
                        arr[k++] = s;
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr);
                int ans = 0;
                final int mod = (int) 1e9 + 7;
                for (int i = left - 1; i < right; ++i) {
                    ans = (ans + arr[i]) % mod;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1508, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1508,\"name\":\"rangeSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],4,1,5],\"expected\":13},{\"inputs\":[[1,2,3,4],4,3,4],\"expected\":6},{\"inputs\":[[1,2,3,4],4,1,10],\"expected\":50}]}";
}
