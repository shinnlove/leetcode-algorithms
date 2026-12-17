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
 * LeetCode 2529 · 正整数和负整数的最大计数 / Maximum Count of Positive Integer and Negative Integer · Easy
 * 配套笔记  ../LT_2529_二分查找_正整数和负整数的最大计数.md
 * 遍历：求正数个数与负数个数的较大值， 0 不计。 n\le 10^5，一次遍历即可分别累加。
 * 手算样例 1（参数列表 → 参考结果）  [[-2,-1,-1,1,2,3]] → 3
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1033
 * https://leetcode.cn/problems/maximum-count-of-positive-integer-and-negative-integer/
 * 遍历、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2529.Maximum%20Count%20of%20Positive%20Integer%20and%20Negative%20Integer/README.md
 */
public class LT2529MaximumCountOfPositiveIntegerAndNegativeInteger {
    public int maximumCount(int[] nums) {
        return new Method1.Solution().maximumCount(nums);
    }

    public int maximumCountV2(int[] nums) {
        return new Method2.Solution().maximumCount(nums);
    }

    /**
     * 解法 1 · 遍历
     * 求正数个数与负数个数的较大值， $0$ 不计。 $n≤ 10^5$，一次遍历即可分别累加。 我们可以直接遍历数组，统计正整数和负整数的个数 $a$ 和 $b$，返回 $a$ 和 $b$ 中的较大值即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2529.Maximum%20Count%20of%20Positive%20Integer%20and%20Negative%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumCount(int[] nums) {
                int a = 0, b = 0;
                for (int x : nums) {
                    // 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x > 0) {
                        ++a;
                    } else if (x < 0) {
                        ++b;
                    }
                }
                return Math.max(a, b);
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 方法一未利用数组已非递减。正数是 $≥ 1$ 的后缀，负数是 $<0$ 的前缀，即下界分别为 $1$ 与 $0$ 的位置。两次 $bisect\_left$ 即可在对数时间内得到两个计数。 由于数组是按非递减顺序排列的，因此可以使用二分查找找到第一个大于等于 $1$ 的元素的下标 $i$ 以及第一个大于等于 $0$ 的元素的下标 $j$，那么正整数的个数 $a = n - i$，负整数的个数 $b = j$，返回 $a$ 和 $b$ 中的较大值即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2529.Maximum%20Count%20of%20Positive%20Integer%20and%20Negative%20Integer/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumCount(int[] nums) {
                int a = nums.length - search(nums, 1);
                int b = search(nums, 0);
                return Math.max(a, b);
            }

            private int search(int[] nums, int x) {
                int left = 0, right = nums.length;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (nums[mid] >= x) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2529, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2529,\"name\":\"maximumCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-2,-1,-1,1,2,3]],\"expected\":3},{\"inputs\":[[-3,-2,-1,0,0,1,2]],\"expected\":3},{\"inputs\":[[5,20,66,1314]],\"expected\":4}]}";
}
