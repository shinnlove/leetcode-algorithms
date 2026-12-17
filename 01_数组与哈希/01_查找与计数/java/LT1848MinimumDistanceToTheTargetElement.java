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
 * LeetCode 1848 · 到目标元素的最小距离 / Minimum Distance to the Target Element · Easy
 * 配套笔记  ../LT_1848_数组与哈希_到目标元素的最小距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],5,3] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1513
 * https://leetcode.cn/problems/minimum-distance-to-the-target-element/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1848.Minimum%20Distance%20to%20the%20Target%20Element/README.md
 */
public class LT1848MinimumDistanceToTheTargetElement {
    public int getMinDistance(int[] nums, int target, int start) {
        return new Method1.Solution().getMinDistance(nums, target, start);
    }

    /**
     * 解法 1 · 一次遍历
     * 目标值保证出现，求与 $start$ 下标距离最小的出现位置。不必构造额外结构。 一次遍历所有等于 $target$ 的下标，取 $|i-start|$ 的最小值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1848.Minimum%20Distance%20to%20the%20Target%20Element/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getMinDistance(int[] nums, int target, int start) {
                int n = nums.length;
                int ans = n;
                for (int i = 0; i < n; ++i) {
                    if (nums[i] == target) {
                        // ans 是滚动维护的历史最小值。新候选 Math.abs(i - start) 不能改进时保留原值。
                        ans = Math.min(ans, Math.abs(i - start));
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1848, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1848,\"name\":\"getMinDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],5,3],\"expected\":1},{\"inputs\":[[1],1,0],\"expected\":0},{\"inputs\":[[1,1,1,1,1,1,1,1,1,1],1,0],\"expected\":0}]}";
}
