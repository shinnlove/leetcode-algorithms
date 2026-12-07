package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 2465 · 不同的平均值数目 / Number of Distinct Averages · Easy
 * 02_双指针 / 01_相向与同向指针 · 全局 #1181
 * https://leetcode.cn/problems/number-of-distinct-averages/
 * 排序、题解实现、排序, 双指针, 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-distinct-averages.cpp
 */
public class LT2465NumberOfDistinctAverages {
    public int distinctAverages(int[] nums) {
        return new Method1.Solution().distinctAverages(nums);
    }

    public int distinctAveragesV2(int[] nums) {
        return new Method2.Solution().distinctAverages(nums);
    }

    public int distinctAveragesV3(int[] nums) {
        return new Method3.Solution().distinctAverages(nums);
    }

    /**
     * 解法 1 · 排序
     * 每次取当前最小与最大，平均值种类数即不同的 $(min+max)$ 个数（差 $2$ 倍只是常数）。 $n ≤ 100$，排序后首尾配对，用集合去重。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int distinctAverages(int[] nums) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                Set<Integer> s = new HashSet<>();
                int n = nums.length;
                for (int i = 0; i < n >> 1; ++i) {
                    s.add(nums[i] + nums[n - i - 1]);
                }
                return s.size();
            }
        }
    }

    /**
     * 解法 2 · 排序与位运算
     * 方法一用集合长度。改为哈希计数，第一次出现某和时答案加一，种类数相同。
     * 排序 O(n log n)，对称两端构造 n/2 个和，去重期望 O(n) 时间与 O(n) 空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int distinctAverages(int[] nums) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                int[] cnt = new int[201];
                int n = nums.length;
                int ans = 0;
                for (int i = 0; i < n >> 1; ++i) {
                    if (++cnt[nums[i] + nums[n - i - 1]] == 1) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 排序, 双指针, 哈希表
     * 更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(nlogn)，空间 O(n)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2465_number_of_distinct_averages/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int distinctAverages(int[] nums) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                Set<Integer> set = new HashSet<>();
                int l = 0;
                int r = nums.length - 1;
                while (l < r) {
                    set.add(nums[l++] + nums[r--]);
                }
                return set.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2465, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2465,\"name\":\"distinctAverages\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,1,4,0,3,5]],\"expected\":2},{\"inputs\":[[1,100]],\"expected\":1}]}";
}
