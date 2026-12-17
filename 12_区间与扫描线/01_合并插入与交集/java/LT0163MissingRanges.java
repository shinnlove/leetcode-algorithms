package com.shinnlove.springall.algorithm.leetcode.interval_12.merge;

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
 * LeetCode 163 · 缺失的区间 / Missing Ranges · Easy
 * 12_区间与扫描线 / 01_合并插入与交集 · 全局 #681
 * https://leetcode.cn/problems/missing-ranges/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0163.Missing%20Ranges/README.md
 */
public class LT0163MissingRanges {
    public List<List<Integer>> findMissingRanges(int[] nums, int lower, int upper) {
        return new Method1.Solution().findMissingRanges(nums, lower, upper);
    }

    /**
     * 解法 1 · 模拟
     * 在 $[lower,upper]$ 中找出 $nums$ 没覆盖的区间。数组有序、互不相同且长度不超过 $100$，按相邻元素的空隙模拟即可：开头、中间、结尾三段分别处理，相邻差大于 $1$ 就记下一截缺失。 我们直接按照题意模拟即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0163.Missing%20Ranges/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> findMissingRanges(int[] nums, int lower, int upper) {
                int n = nums.length;
                if (n == 0) {
                    return Arrays.asList(Arrays.asList(lower, upper));
                }
                List<List<Integer>> ans = new ArrayList<>();
                if (nums[0] > lower) {
                    ans.add(Arrays.asList(lower, nums[0] - 1));
                }
                for (int i = 1; i < n; ++i) {
                    if (nums[i] - nums[i - 1] > 1) {
                        ans.add(Arrays.asList(nums[i - 1] + 1, nums[i] - 1));
                    }
                }
                if (nums[n - 1] < upper) {
                    ans.add(Arrays.asList(nums[n - 1] + 1, upper));
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(163, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":163,\"name\":\"findMissingRanges\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,3,50,75],0,99],\"expected\":[[2,2],[4,49],[51,74],[76,99]]},{\"inputs\":[[-1],-1,-1],\"expected\":[]}]}";
}
