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
 * LeetCode 3151 · 特殊数组 I / Special Array I · Easy
 * 配套笔记  ../LT_3151_数组与哈希_特殊数组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1216
 * https://leetcode.cn/problems/special-array-i/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3151.Special%20Array%20I/README.md
 */
public class LT3151SpecialArrayI {
    public boolean isArraySpecial(int[] nums) {
        return new Method1.Solution().isArraySpecial(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 特殊数组要求相邻元素奇偶性不同。任一相等奇偶即失败，不必看更远的元素。 $n$ 很小，一次相邻比较足够。 对 `pairwise(nums)` 检查模 $2$ 是否都不同，全部不同则返回真。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3151.Special%20Array%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isArraySpecial(int[] nums) {
                for (int i = 1; i < nums.length; ++i) {
                    if (nums[i] % 2 == nums[i - 1] % 2) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3151, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3151,\"name\":\"isArraySpecial\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1]],\"expected\":true},{\"inputs\":[[2,1,4]],\"expected\":true},{\"inputs\":[[4,3,1,6]],\"expected\":false}]}";
}
