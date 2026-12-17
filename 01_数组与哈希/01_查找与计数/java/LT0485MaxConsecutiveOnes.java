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
 * LeetCode 485 · 最大连续 1 的个数 / Max Consecutive Ones · Easy
 * 配套笔记  ../LT_0485_数组与哈希_最大连续_1_的个数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,0,1,1,1]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #356
 * https://leetcode.cn/problems/max-consecutive-ones/
 * 一次遍历、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0485.Max%20Consecutive%20Ones/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones.md
 */
public class LT0485MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        return new Method1.Solution().findMaxConsecutiveOnes(nums);
    }

    public int findMaxConsecutiveOnesV2(int[] nums) {
        return new Method2.Solution().findMaxConsecutiveOnes(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 最长连续 $1$。枚举左右端点再检查是 $O(n^2)$，一次扫描即可。 遇 $1$ 则当前长度加一并更新答案，遇 $0$ 则清零。 段与段被 $0$ 隔开，计数器复位后不会把两段接在一起。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0485.Max%20Consecutive%20Ones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMaxConsecutiveOnes(int[] nums) {
                int ans = 0, cnt = 0;
                for (int x : nums) {
                    if (x == 1) {
                        // ans 是滚动维护的历史最大值。新候选 ++cnt 不能改进时保留原值。
                        ans = Math.max(ans, ++cnt);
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
     * For each position in the array, we count how many consecutive `1`s start from that position. We scan forward until we hit a `0` or the end of the array, then track the maximum count seen. This straightforward approach checks every possible starting position.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMaxConsecutiveOnes(int[] nums) {
                int n = nums.length, res = 0;
                for (int i = 0; i < n; i++) {
                    int cnt = 0;
                    for (int j = i; j < n; j++) {
                        if (nums[j] == 0) break;
                        // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 1 → 1。
                        cnt++;
                    }
                    // 2. res 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                    res = Math.max(res, cnt);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(485, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":485,\"name\":\"findMaxConsecutiveOnes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,0,1,1,1]],\"expected\":3},{\"inputs\":[[1,0,1,1,0,1]],\"expected\":2}]}";
}
