package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 1005 · K 次取反后最大化的数组和 / Maximize Sum Of Array After K Negations · Easy
 * 15_贪心 / 01_局部选择与证明 · 全局 #1825
 * https://leetcode.cn/problems/maximize-sum-of-array-after-k-negations/
 * 贪心 + 计数、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1005.Maximize%20Sum%20Of%20Array%20After%20K%20Negations/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
 */
public class LT1005MaximizeSumOfArrayAfterKNegations {
    public int largestSumAfterKNegations(int[] nums, int k) {
        return new Method1.Solution().largestSumAfterKNegations(nums, k);
    }

    public int largestSumAfterKNegationsV2(int[] nums, int k) {
        return new Method2.Solution().largestSumAfterKNegations(nums, k);
    }

    /**
     * 解法 1 · 贪心 + 计数
     * 每次取当前最小元素取反并重复 $k$ 次可以得到最优解， $n$ 与 $k$ 均不超过 $10^4$，但反复找最小值需要额外的选择结构。元素范围只有 $[-100,100]$，不必在原数组上排序。 为使总和最大，应优先把绝对值最大的负数翻成正数；若次数用尽后仍剩奇数次且没有 $0$，则必须再翻一次最小的正数。 用计数数组按 $-100$ 到 $-1$ 依次消耗翻转次数，再在必要时对最小正数补一次翻转，最后按频次加权求和。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和 nums 的数据范围大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1005.Maximize%20Sum%20Of%20Array%20After%20K%20Negations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestSumAfterKNegations(int[] nums, int k) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    cnt.merge(x, 1, Integer::sum);
                }
                for (int x = -100; x < 0 && k > 0; ++x) {
                    if (cnt.getOrDefault(x, 0) > 0) {
                        int m = Math.min(cnt.get(x), k);
                        cnt.merge(x, -m, Integer::sum);
                        cnt.merge(-x, m, Integer::sum);
                        k -= m;
                    }
                }
                if ((k & 1) == 1 && cnt.getOrDefault(0, 0) == 0) {
                    for (int x = 1; x <= 100; ++x) {
                        if (cnt.getOrDefault(x, 0) > 0) {
                            cnt.merge(x, -1, Integer::sum);
                            cnt.merge(-x, 1, Integer::sum);
                            break;
                        }
                    }
                }
                int ans = 0;
                for (var e : cnt.entrySet()) {
                    ans += e.getKey() * e.getValue();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(sort)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
     */
    public static class Method2 {
        public static class Solution {
          public int largestSumAfterKNegations(int[] nums, int k) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(nums);

            for (int i = 0; i < nums.length; ++i) {
              if (nums[i] > 0 || k == 0)
                break;
              nums[i] = -nums[i];
              --k;
            }

            return Arrays.stream(nums).sum() - (k % 2) * Arrays.stream(nums).min().getAsInt() * 2;
          }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1005.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/discuss/252228/A-very-simple-java-solution
         */
        public int largestSumAfterKNegations(int[] A, int K) {
            PriorityQueue<Integer> minHeap = new PriorityQueue<>();
            for (int num : A) {
                minHeap.offer(num);
            }
            while (K-- > 0) {
                // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                minHeap.offer(-minHeap.poll());
            }
            int sum = 0;
            while (!minHeap.isEmpty()) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                sum += minHeap.poll();
            }
            return sum;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1005, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1005,\"name\":\"largestSumAfterKNegations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,3],1],\"expected\":5},{\"inputs\":[[3,-1,0,2],3],\"expected\":6},{\"inputs\":[[2,-3,-1,5,-4],2],\"expected\":13}]}";
}
