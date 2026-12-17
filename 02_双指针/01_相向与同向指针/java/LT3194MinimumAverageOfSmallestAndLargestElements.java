package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;
import java.util.Arrays;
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
 * LeetCode 3194 · 最小元素和最大元素的最小平均值 / Minimum Average of Smallest and Largest Elements · Easy
 * 02_双指针 / 01_相向与同向指针 · 全局 #1969
 * https://leetcode.cn/problems/minimum-average-of-smallest-and-largest-elements/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3194.Minimum%20Average%20of%20Smallest%20and%20Largest%20Elements/README.md
 */
public class LT3194MinimumAverageOfSmallestAndLargestElements {
    public double minimumAverage(int[] nums) {
        return new Method1.Solution().minimumAverage(nums);
    }

    /**
     * 解法 1 · 排序
     * 每次取当前最小与最大求平均，重复 $n/2$ 次后取这些平均的最小者。 multiset 模拟是对的，但每次取端点等价于排序后的配对。 排序后第 $i$ 小与第 $i$ 大配成一对，平均为 $(nums[i]+nums[n-1-i])/2$。 对 $i=0..n/2-1$ 取这些和的最小再除以 $2$。排序一次即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3194.Minimum%20Average%20of%20Smallest%20and%20Largest%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double minimumAverage(int[] nums) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                int n = nums.length;
                int ans = 1 << 30;
                for (int i = 0; i < n / 2; ++i) {
                    ans = Math.min(ans, nums[i] + nums[n - i - 1]);
                }
                return ans / 2.0;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、双指针、排序、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3194.java
     */
    public static class Method2 {
        public static class Solution {
        public double minimumAverage(int[] nums) {
            PriorityQueue<Double> minHeap = new PriorityQueue<>();
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(nums);
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                double ave = ((double) nums[left] + nums[right]) / 2;
                minHeap.offer(ave);
                left++;
                right--;
            }
            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
            return minHeap.poll();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3194, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3194,\"name\":\"minimumAverage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,8,3,4,15,13,4,1]],\"expected\":5.5},{\"inputs\":[[1,9,8,3,10,5]],\"expected\":5.5},{\"inputs\":[[1,2,3,7,8,9]],\"expected\":5.0}]}";
}
