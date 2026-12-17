package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3066 · 超过阈值的最少操作数 II / Minimum Operations to Exceed Threshold Value II · Medium
 * 配套笔记  ../LT_3066_堆与TopK_超过阈值的最少操作数_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,11,10,1,3],10] → 2
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1253
 * https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/
 * 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3066.Minimum%20Operations%20to%20Exceed%20Threshold%20Value%20II/README.md
 */
public class LT3066MinimumOperationsToExceedThresholdValueIi {
    public int minOperations(int[] nums, int k) {
        return new Method1.Solution().minOperations(nums, k);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 每次取最小的两个数 $x ≤ y$，放入 $2x+y$，直到最小值 $≥ k$。 $n ≤ 2 × 10^5$，不能每次线性找最小。 操作总是消耗当前最小的两个，用小根堆即可按定义模拟。 堆化后循环弹出两个、压入 $2x+y$，直到堆顶达到 $k$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3066.Minimum%20Operations%20to%20Exceed%20Threshold%20Value%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums, int k) {
                PriorityQueue<Long> pq = new PriorityQueue<>();
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [2,11] → [2,11,10] → [1,2,10,11]。
                    pq.offer((long) x);
                }
                int ans = 0;
                for (; pq.size() > 1 && pq.peek() < k; ++ans) {
                    long x = pq.poll(), y = pq.poll();
                    pq.offer(x * 2 + y);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3066_minimum_operations_to_exceed_threshold_value_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(int[] nums, int k) {
                int n = nums.length;
                int steps = 0;
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                List<Integer> extra = new ArrayList<>();
                int i = 0;
                int j = 0;
                while ((i < n && nums[i] < k) || (j < extra.size() && extra.get(j) < k)) {
                    int min;
                    int max;
                    if (i < n && (j >= extra.size() || extra.get(j) > nums[i])) {
                        // 2. 样例 1 中，观察本行执行后 min 的变化（节选）  1 → 3。
                        min = nums[i++];
                    } else {
                        min = extra.get(j++);
                    }
                    if (i < n && (j >= extra.size() || extra.get(j) > nums[i])) {
                        max = nums[i++];
                    } else {
                        max = extra.get(j++);
                    }
                    steps++;
                    long res = min;
                    res = 2 * res + max;
                    if (res > Integer.MAX_VALUE) {
                        extra.add(Integer.MAX_VALUE);
                    } else {
                        extra.add((int) res);
                    }
                }
                return steps;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3066, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3066,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,11,10,1,3],10],\"expected\":2},{\"inputs\":[[1,1,2,4,9],20],\"expected\":4}]}";
}
