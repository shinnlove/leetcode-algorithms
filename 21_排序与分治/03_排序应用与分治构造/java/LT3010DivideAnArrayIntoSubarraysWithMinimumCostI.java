package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.PriorityQueue;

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
 * LeetCode 3010 · 将数组分成最小总代价的子数组 I / Divide an Array Into Subarrays With Minimum Cost I · Easy
 * 配套笔记  ../LT_3010_排序与分治_将数组分成最小总代价的子数组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,12]] → 6
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #816
 * https://leetcode.cn/problems/divide-an-array-into-subarrays-with-minimum-cost-i/
 * 遍历找最小值和次小值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3010.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20I/README.md
 */
public class LT3010DivideAnArrayIntoSubarraysWithMinimumCostI {
    public int minimumCost(int[] nums) {
        return new Method1.Solution().minimumCost(nums);
    }

    /**
     * 解法 1 · 遍历找最小值和次小值
     * $n ≤ 50$，分成三段，代价为各段首元素之和。第一段的首元素固定为 $nums[0]$。 其余两个首元素来自下标 $[1,n)$，且互不相同。要使和最小，应取该区间的最小与次小值。 一遍扫描维护最小、次小即可，无需真正切分数组。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3010.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumCost(int[] nums) {
                int a = nums[0], b = 100, c = 100;
                for (int i = 1; i < nums.length; ++i) {
                    // 边界自测  令 nums[i] 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (nums[i] < b) {
                        c = b;
                        b = nums[i];
                    } else if (nums[i] < c) {
                        c = nums[i];
                    }
                }
                return a + b + c;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3010.java
     */
    public static class Method2 {
        public static class Solution {
        public int minimumCost(int[] nums) {
            PriorityQueue<Integer> minHeap = new PriorityQueue<>();
            for (int i = 1; i < nums.length; i++) {
                // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [2] → [2,3] → [2,3,12]。
                minHeap.offer(nums[i]);
            }
            return nums[0] + minHeap.poll() + minHeap.poll();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3010, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3010,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,12]],\"expected\":6},{\"inputs\":[[5,4,3]],\"expected\":12},{\"inputs\":[[10,3,1,1]],\"expected\":12}]}";
}
