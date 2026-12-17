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
 * LeetCode 896 · 单调数列 / Monotonic Array · Easy
 * 配套笔记  ../LT_0896_数组与哈希_单调数列.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #647
 * https://leetcode.cn/problems/monotonic-array/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0896.Monotonic%20Array/README.md
 */
public class LT0896MonotonicArray {
    public boolean isMonotonic(int[] nums) {
        return new Method1.Solution().isMonotonic(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 判断数组是否单调不降或不升。 $n≤ 10^5$，一次遍历同时检查两种方向即可。 相邻两两比较，分别验证是否全 $≤$ 或全 $≥$，满足其一即为单调。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0896.Monotonic%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isMonotonic(int[] nums) {
                boolean asc = false, desc = false;
                for (int i = 1; i < nums.length; ++i) {
                    if (nums[i - 1] < nums[i]) {
                        asc = true;
                    } else if (nums[i - 1] > nums[i]) {
                        desc = true;
                    }
                    if (asc && desc) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(896, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":896,\"name\":\"isMonotonic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,3]],\"expected\":true},{\"inputs\":[[6,5,4,4]],\"expected\":true},{\"inputs\":[[1,3,2]],\"expected\":false}]}";
}
