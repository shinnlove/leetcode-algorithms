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
 * LeetCode 697 · 数组的度 / Degree of an Array · Easy
 * 配套笔记  ../LT_0697_数组与哈希_数组的度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,1]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1536
 * https://leetcode.cn/problems/degree-of-an-array/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0697.Degree%20of%20an%20Array/README.md
 */
public class LT0697DegreeOfAnArray {
    public int findShortestSubArray(int[] nums) {
        return new Method1.Solution().findShortestSubArray(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 数组的度是众数出现次数，要最短子数组保持同一度。该子数组必须覆盖某个众数的首次与末次出现。 计数得度，再记每个值的左右端点。只对达到度的值算 $right-left+1$，取最小。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0697.Degree%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findShortestSubArray(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                Map<Integer, Integer> left = new HashMap<>();
                Map<Integer, Integer> right = new HashMap<>();
                int degree = 0;
                for (int i = 0; i < nums.length; ++i) {
                    int v = nums[i];
                    // 1. 查 cnt 时，键 v 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    cnt.put(v, cnt.getOrDefault(v, 0) + 1);
                    degree = Math.max(degree, cnt.get(v));
                    if (!left.containsKey(v)) {
                        // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  {1:0} → {1:0,2:1} → {1:0,2:1,3:3}。
                        left.put(v, i);
                    }
                    right.put(v, i);
                }
                int ans = 1000000;
                for (int v : nums) {
                    if (cnt.get(v) == degree) {
                        int t = right.get(v) - left.get(v) + 1;
                        if (ans > t) {
                            ans = t;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_697.java
     */
    public static class Method2 {
        public static class Solution {
        public int findShortestSubArray(int[] nums) {
            Map<Integer, Integer> frequencyMap = new HashMap<>();
            Map<Integer, List<Integer>> numberToIndicesMap = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                // 1. 查 frequencyMap 时，键 nums[i] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                frequencyMap.put(nums[i], frequencyMap.getOrDefault(nums[i], 0) + 1);
                List<Integer> indices = numberToIndicesMap.getOrDefault(nums[i], new ArrayList<>());
                // 2. 样例 1 中，观察本行执行后 indices 的变化（节选）  [0] → [1] → [1,2] → [3]。
                indices.add(i);
                numberToIndicesMap.put(nums[i], indices);
            }
            int degree = 0;
            Set<Integer> numbersThatOccurTheMost = new HashSet<>();
            for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
                // 3. degree 是滚动维护的历史最大值。新候选 entry.getValue() 不能改进时保留原值。
                degree = Math.max(degree, entry.getValue());
            }
            for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
                if (entry.getValue() == degree) {
                    numbersThatOccurTheMost.add(entry.getKey());
                }
            }
            int result = nums.length;
            for (int num : numbersThatOccurTheMost) {
                List<Integer> indices = numberToIndicesMap.get(num);
                result = Math.min(result, indices.get(indices.size() - 1) - indices.get(0) + 1);
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(697, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":697,\"name\":\"findShortestSubArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,3,1]],\"expected\":2},{\"inputs\":[[1,2,2,3,1,4,2]],\"expected\":6}]}";
}
