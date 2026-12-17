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
 * LeetCode 2206 · 将数组划分成相等数对 / Divide Array Into Equal Pairs · Easy
 * 配套笔记  ../LT_2206_数组与哈希_将数组划分成相等数对.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,3,2,2,2]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1637
 * https://leetcode.cn/problems/divide-array-into-equal-pairs/
 * 计数、排序、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2206.Divide%20Array%20Into%20Equal%20Pairs/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
 */
public class LT2206DivideArrayIntoEqualPairs {
    public boolean divideArray(int[] nums) {
        return new Method1.Solution().divideArray(nums);
    }

    public boolean divideArrayV2(int[] nums) {
        return new Method2.Solution().divideArray(nums);
    }

    public boolean divideArrayV3(int[] nums) {
        return new Method3.Solution().divideArray(nums);
    }

    /**
     * 解法 1 · 计数
     * 长度为 $2n$ 的数组要分成 $n$ 对相等元素。配对方案不必输出，只需判断是否存在。若枚举所有配对， $n ≤ 500$ 仍会陷入组合搜索。 一对相等元素会消耗该值两次，因此每个值的出现次数必须为偶数。用计数器统计频率，检查是否全部为偶数即可。 $n$ 很小，哈希表一次遍历足够。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2206.Divide%20Array%20Into%20Equal%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean divideArray(int[] nums) {
                int[] cnt = new int[510];
                for (int v : nums) {
                    // cnt 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[v];
                }
                for (int v : cnt) {
                    if (v % 2 != 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * For an array to be divisible into pairs of equal elements, every distinct value must appear an even number of times. By sorting the array, identical elements become adjacent. We can then scan through and count consecutive runs of equal values. If any run has an odd length, we cannot form valid pairs.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean divideArray(int[] nums) {
                int N = nums.length;
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);

                int i = 0;
                while (i < N) {
                    int j = i;
                    while (j < N && nums[i] == nums[j]) {
                        j++;
                    }

                    if ((j - i) % 2 != 0) {
                        return false;
                    }

                    i = j;
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * We can count the frequency of each element using a hash map. After counting, we check if every element appears an even number of times. If any element has an odd count, it cannot be fully paired, so we return `false`.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean divideArray(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    // 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                for (int cnt : count.values()) {
                    if (cnt % 2 == 1) {
                        return false;
                    }
                }

                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2206, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2206,\"name\":\"divideArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,3,2,2,2]],\"expected\":true},{\"inputs\":[[1,2,3,4]],\"expected\":false}]}";
}
