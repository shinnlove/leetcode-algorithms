package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 2348 · 全 0 子数组的数目 / Number of Zero-Filled Subarrays · Medium
 * 配套笔记  ../LT_2348_数学与数论_全_0_子数组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,0,0,2,0,0,4]] → 6
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #805
 * https://leetcode.cn/problems/number-of-zero-filled-subarrays/
 * 遍历计数、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2348.Number%20of%20Zero-Filled%20Subarrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-zero-filled-subarrays.md
 */
public class LT2348NumberOfZeroFilledSubarrays {
    public long zeroFilledSubarray(int[] nums) {
        return new Method1.Solution().zeroFilledSubarray(nums);
    }

    public long zeroFilledSubarrayV2(int[] nums) {
        return new Method2.Solution().zeroFilledSubarray(nums);
    }

    /**
     * 解法 1 · 遍历计数
     * 全零子数组由连续零段决定。 $n ≤ 10^5$，应按段统计而非枚举两端。 扫过时维护当前连续零个数 $cnt$：遇到 $0$ 则 $cnt$ 加一并把 $cnt$ 累入答案（以该位置结尾的全零段）；遇到非零则清零。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2348.Number%20of%20Zero-Filled%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long zeroFilledSubarray(int[] nums) {
                long ans = 0;
                int cnt = 0;
                for (int x : nums) {
                    if (x == 0) {
                        // 本轮对 ans 的贡献是 ++cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += ++cnt;
                    } else {
                        cnt = 0;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The most straightforward approach is to check every possible subarray and count those filled entirely with zeros. For each starting index, we extend the subarray as long as we keep seeing zeros, incrementing our count for each valid zero-filled subarray we find.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-zero-filled-subarrays.md
     */
    public static class Method2 {
        public static class Solution {
            public long zeroFilledSubarray(int[] nums) {
                long res = 0;
                for (int i = 0; i < nums.length; i++) {
                    for (int j = i; j < nums.length; j++) {
                        if (nums[j] != 0) break;
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 3 → 4。
                        res++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2348, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2348,\"name\":\"zeroFilledSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,0,0,2,0,0,4]],\"expected\":6},{\"inputs\":[[0,0,0,2,0,0]],\"expected\":9},{\"inputs\":[[2,10,2019]],\"expected\":0}]}";
}
