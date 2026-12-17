package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3942 · 排序排列的最少操作数 / Minimum Operations to Sort a Permutation · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1844
 * https://leetcode.cn/problems/minimum-operations-to-sort-a-permutation/
 * 分类讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3942.Minimum%20Operations%20to%20Sort%20a%20Permutation/README.md
 */
public class LT3942MinimumOperationsToSortAPermutation {
    public int minOperations(int[] nums) {
        return new Method1.Solution().minOperations(nums);
    }

    /**
     * 解法 1 · 分类讨论
     * 允许的操作是旋转与翻转的组合，并不能任意重排。排列若能排序，从 $0$ 出发沿环看必须是单调递增或沿反方向单调递增。 找到 $0$ 的位置 $zero$，检查步长 $+1$ 与 $-1$ 两种环序是否递增。对每种合法方向，旋转次数与「先翻再旋再翻」的次数可直接由 $zero$ 与 $n$ 算出，取最小；两种方向都不成立则无法排序。 验证为 $O(n)$，无需模拟每一步操作。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3942.Minimum%20Operations%20to%20Sort%20a%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums) {
                int n = nums.length;

                int zero = 0;
                for (int i = 0; i < n; i++) {
                    if (nums[i] == 0) {
                        zero = i;
                        break;
                    }
                }

                int finalZero = zero;

                IntPredicate check = step -> {
                    for (int i = 1; i < n; i++) {
                        int prev = (finalZero + (i - 1) * step + n) % n;
                        int curr = (finalZero + i * step + n) % n;

                        if (nums[prev] > nums[curr]) {
                            return false;
                        }
                    }

                    return true;
                };

                int ans = Integer.MAX_VALUE;

                if (check.test(1)) {
                    ans = Math.min(ans, zero);
                    ans = Math.min(ans, n - zero + 2);
                }

                if (check.test(-1)) {
                    ans = Math.min(ans, zero + 2);
                    ans = Math.min(ans, n - zero);
                }

                return ans == Integer.MAX_VALUE ? -1 : ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3942, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3942,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,2,1]],\"expected\":2},{\"inputs\":[[1,0,2]],\"expected\":2},{\"inputs\":[[2,0,1,3]],\"expected\":-1}]}";
}
