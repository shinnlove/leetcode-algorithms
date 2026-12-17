package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 2855 · 使数组成为递增数组的最少右移次数 / Minimum Right Shifts to Sort the Array · Easy
 * 配套笔记  ../LT_2855_数组与哈希_使数组成为递增数组的最少右移次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1964
 * https://leetcode.cn/problems/minimum-right-shifts-to-sort-the-array/
 * 直接遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2855.Minimum%20Right%20Shifts%20to%20Sort%20the%20Array/README.md
 */
public class LT2855MinimumRightShiftsToSortTheArray {
    public int minimumRightShifts(List<Integer> nums) {
        return new Method1.Solution().minimumRightShifts(nums);
    }

    /**
     * 解法 1 · 直接遍历
     * 右移若干次后应成为严格递增。至多一处下降，且后半段须小于首元素。找到第一处下降后再扫描后半段，若能走到末尾，右移次数为 $n-i$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2855.Minimum%20Right%20Shifts%20to%20Sort%20the%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumRightShifts(List<Integer> nums) {
                int n = nums.size();
                int i = 1;
                while (i < n && nums.get(i - 1) < nums.get(i)) {
                    ++i;
                }
                int k = i + 1;
                while (k < n && nums.get(k - 1) < nums.get(k) && nums.get(k) < nums.get(0)) {
                    ++k;
                }
                return k < n ? -1 : n - i;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 排序主导，n 个元素的时间 O(n log(n+1))；计数、工作区或返回缓冲保守 O(n)。字符串比较另计字符数。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2855.java
     */
    public static class Method2 {
        public static class Solution {
        public int minimumRightShifts(List<Integer> nums) {
            int shifts = 0;
            do {
                if (sorted(nums)) {
                    return shifts;
                }
                nums = shiftByOne(nums);
                shifts++;
            } while (shifts < nums.size());
            return -1;
        }

        private List<Integer> shiftByOne(List<Integer> list) {
            List<Integer> shifted = new ArrayList<>();
            // 样例 1 中，观察本行执行后 shifted 的变化（节选）  [2] → [1]。
            shifted.add(list.get(list.size() - 1));
            for (int i = 0; i < list.size() - 1; i++) {
                shifted.add(list.get(i));
            }
            return shifted;
        }

        private boolean sorted(List<Integer> nums) {
            for (int i = 0; i < nums.size() - 1; i++) {
                if (nums.get(i) >= nums.get(i + 1)) {
                    return false;
                }
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2855, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2855,\"name\":\"minimumRightShifts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,5,1,2]],\"expected\":2},{\"inputs\":[[1,3,5]],\"expected\":0},{\"inputs\":[[2,1,4]],\"expected\":-1}]}";
}
