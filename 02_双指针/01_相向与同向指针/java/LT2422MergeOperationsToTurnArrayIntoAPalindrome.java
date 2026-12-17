package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 2422 · 使用合并操作将数组转换为回文序列 / Merge Operations to Turn Array Into a Palindrome · Medium
 * 配套笔记  ../LT_2422_双指针_使用合并操作将数组转换为回文序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,2,1,2,3,1]] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1721
 * https://leetcode.cn/problems/merge-operations-to-turn-array-into-a-palindrome/
 * 贪心 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2422.Merge%20Operations%20to%20Turn%20Array%20Into%20a%20Palindrome/README.md
 */
public class LT2422MergeOperationsToTurnArrayIntoAPalindrome {
    public int minimumOperations(int[] nums) {
        return new Method1.Solution().minimumOperations(nums);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * 合并只能把相邻数相加，目标是回文，操作次数应尽量少。两端最终必须相等，因此应从外向内配对：当前左右和谁更小，就在较小一侧继续合并。 双指针维护左右累计和 $a$、 $b$：较小一侧并入下一个元素并计数，相等则同时内收。每个元素至多被并入一次，线性完成。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2422.Merge%20Operations%20to%20Turn%20Array%20Into%20a%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumOperations(int[] nums) {
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = nums.length - 1;
                long a = nums[i], b = nums[j];
                int ans = 0;
                while (i < j) {
                    if (a < b) {
                        a += nums[++i];
                        ++ans;
                    } else if (b < a) {
                        b += nums[--j];
                        ++ans;
                    } else {
                        a = nums[++i];
                        b = nums[--j];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2422, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2422,\"name\":\"minimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,2,1,2,3,1]],\"expected\":2},{\"inputs\":[[1,2,3,4]],\"expected\":3}]}";
}
