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
 * LeetCode 2057 · 值相等的最小索引 / Smallest Index With Equal Value · Easy
 * 配套笔记  ../LT_2057_数组与哈希_值相等的最小索引.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2]] → 0
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1469
 * https://leetcode.cn/problems/smallest-index-with-equal-value/
 * 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2057.Smallest%20Index%20With%20Equal%20Value/README.md
 */
public class LT2057SmallestIndexWithEqualValue {
    public int smallestEqual(int[] nums) {
        return new Method1.Solution().smallestEqual(nums);
    }

    /**
     * 解法 1 · 遍历
     * $n ≤ 100$，从左到右找最小 $i$ 满足 $i \bmod 10 = nums[i]$。不存在则 $-1$。 一次遍历即可，无需预处理。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2057.Smallest%20Index%20With%20Equal%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestEqual(int[] nums) {
                for (int i = 0; i < nums.length; ++i) {
                    if (i % 10 == nums[i]) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2057, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2057,\"name\":\"smallestEqual\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2]],\"expected\":0},{\"inputs\":[[4,3,2,1]],\"expected\":2},{\"inputs\":[[1,2,3,4,5,6,7,8,9,0]],\"expected\":-1},{\"inputs\":[[2,1,3,5,2]],\"expected\":1}]}";
}
