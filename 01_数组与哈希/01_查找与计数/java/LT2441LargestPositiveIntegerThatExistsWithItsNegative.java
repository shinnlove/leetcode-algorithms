package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Arrays;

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
 * LeetCode 2441 · 与对应负数同时存在的最大正整数 / Largest Positive Integer That Exists With Its Negative · Easy
 * 配套笔记  ../LT_2441_数组与哈希_与对应负数同时存在的最大正整数.md
 * 手算样例 1（参数列表 → 参考结果）  [[-1,2,-3,3]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1256
 * https://leetcode.cn/problems/largest-positive-integer-that-exists-with-its-negative/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2441.Largest%20Positive%20Integer%20That%20Exists%20With%20Its%20Negative/README.md
 */
public class LT2441LargestPositiveIntegerThatExistsWithItsNegative {
    public int findMaxK(int[] nums) {
        return new Method1.Solution().findMaxK(nums);
    }

    /**
     * 解法 1 · 哈希表
     * $n ≤ 1000$，判断 $x$ 与 $-x$ 是否同时出现。放入集合后遍历集合，取同时存在相反数的最大正值；没有则 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2441.Largest%20Positive%20Integer%20That%20Exists%20With%20Its%20Negative/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMaxK(int[] nums) {
                int ans = -1;
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [-1] → [-1,2] → [-1,2,-3] → [-1,2,-3,3]。
                    s.add(x);
                }
                for (int x : s) {
                    if (s.contains(-x)) {
                        // 2. ans 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                        ans = Math.max(ans, x);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2441_largest_positive_integer_that_exists_with_its_negative/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findMaxK(int[] nums) {
                int[] arr = new int[nums.length];
                int j = 0;
                for (int k : nums) {
                    if (k < 0) {
                        arr[j++] = k;
                    }
                }
                // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                Arrays.sort(nums);
                for (int i = 0; i < nums.length; i++) {
                    for (int num : nums) {
                        if ((arr[i] * -1) == num) {
                            return num;
                        }
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2441, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2441,\"name\":\"findMaxK\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-1,2,-3,3]],\"expected\":3},{\"inputs\":[[-1,10,6,7,-7,1]],\"expected\":7},{\"inputs\":[[-10,8,6,7,-2,-3]],\"expected\":-1}]}";
}
