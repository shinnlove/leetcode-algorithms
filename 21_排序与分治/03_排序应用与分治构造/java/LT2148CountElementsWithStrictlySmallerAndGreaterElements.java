package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.TreeMap;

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
 * LeetCode 2148 · 元素计数 / Count Elements With Strictly Smaller and Greater Elements  · Easy
 * 配套笔记  ../LT_2148_排序与分治_元素计数.md
 * 手算样例 1（参数列表 → 参考结果）  [[11,7,2,15]] → 2
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1753
 * https://leetcode.cn/problems/count-elements-with-strictly-smaller-and-greater-elements/
 * 求最小值和最大值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2148.Count%20Elements%20With%20Strictly%20Smaller%20and%20Greater%20Elements/README.md
 */
public class LT2148CountElementsWithStrictlySmallerAndGreaterElements {
    public int countElements(int[] nums) {
        return new Method1.Solution().countElements(nums);
    }

    /**
     * 解法 1 · 求最小值和最大值
     * 一个元素要同时存在严格更小与严格更大者，当且仅当它不是全局最小或最大。统计不等于两端极值的个数即可。 先求 $mi$、 $mx$，再数满足 $mi<x<mx$ 的元素。 两遍线性扫描，常数空间。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2148.Count%20Elements%20With%20Strictly%20Smaller%20and%20Greater%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countElements(int[] nums) {
                int mi = Arrays.stream(nums).min().getAsInt();
                int mx = Arrays.stream(nums).max().getAsInt();
                int ans = 0;
                for (int x : nums) {
                    if (mi < x && x < mx) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                        ans++;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2148.java
     */
    public static class Method2 {
        public static class Solution {
        public int countElements(int[] nums) {
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            for (int num : nums) {
                // 1. 查 treeMap 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                treeMap.put(num, treeMap.getOrDefault(num, 0) + 1);
            }
            int ans = 0;
            int i = 0;
            int len = treeMap.size();
            for (int key : treeMap.keySet()) {
                if (i != 0 && i != len - 1) {
                    // 2. 本轮对 ans 的贡献是 treeMap.get(key)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += treeMap.get(key);
                }
                i++;
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2148, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2148,\"name\":\"countElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[11,7,2,15]],\"expected\":2},{\"inputs\":[[-3,3,3,90]],\"expected\":2}]}";
}
