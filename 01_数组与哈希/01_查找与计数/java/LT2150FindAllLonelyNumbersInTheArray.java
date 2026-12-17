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
 * LeetCode 2150 · 找出数组中的所有孤独数字 / Find All Lonely Numbers in the Array · Medium
 * 配套笔记  ../LT_2150_数组与哈希_找出数组中的所有孤独数字.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,6,5,8]] → [10,8]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1892
 * https://leetcode.cn/problems/find-all-lonely-numbers-in-the-array/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2150.Find%20All%20Lonely%20Numbers%20in%20the%20Array/README.md
 */
public class LT2150FindAllLonelyNumbersInTheArray {
    public List<Integer> findLonely(int[] nums) {
        return new Method1.Solution().findLonely(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 孤独数字出现恰好一次，且相邻整数都不在数组中。排序后看左右邻居需要处理重复与边界，哈希计数可一次完成三项条件。 先统计频次，再筛选 $v=1$ 且 $x-1$、 $x+1$ 均未出现的键。 时间和空间均为 $O(n)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2150.Find%20All%20Lonely%20Numbers%20in%20the%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findLonely(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                List<Integer> ans = new ArrayList<>();
                for (var e : cnt.entrySet()) {
                    int x = e.getKey(), v = e.getValue();
                    if (v == 1 && !cnt.containsKey(x - 1) && !cnt.containsKey(x + 1)) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [8] → [8,10]。
                        ans.add(x);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2150, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2150,\"name\":\"findLonely\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,6,5,8]],\"expected\":[10,8]},{\"inputs\":[[1,3,5,3]],\"expected\":[1,5]}]}";
}
