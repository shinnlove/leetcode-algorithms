package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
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
 * LeetCode 3462 · 提取至多 K 个元素的最大总和 / Maximum Sum With at Most K Elements · Medium
 * 配套笔记  ../LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]],[1,2],2] → 7
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1464
 * https://leetcode.cn/problems/maximum-sum-with-at-most-k-elements/
 * 贪心 + 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md
 */
public class LT3462MaximumSumWithAtMostKElements {
    public long maxSum(int[][] grid, int[] limits, int k) {
        return new Method1.Solution().maxSum(grid, limits, k);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（小根堆）
     * 每行至多取 $limits[i]$ 个，总共至多 $k$ 个，求和最大。应优先取全局最大的合法格子。 先在行内排序，只保留该行最大的 $limit$ 个，再在这些候选里选 $k$ 个最大。 小根堆维持当前选中的 $k$ 个数：行内从大到小入堆，堆超过 $k$ 就弹出最小值。堆内之和即答案。
     * 时间复杂度 O(nm(log m + log k))，空间复杂度 O(k)。其中 n 和 m 分别为矩阵 grid 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxSum(int[][] grid, int[] limits, int k) {
                PriorityQueue<Integer> pq = new PriorityQueue<>();
                int n = grid.length;
                for (int i = 0; i < n; ++i) {
                    int[] nums = grid[i];
                    // 1. 样例 1 中，观察本行执行后 limit 的变化（节选）  1 → 2。
                    int limit = limits[i];
                    // 2. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                    Arrays.sort(nums);
                    for (int j = 0; j < limit; ++j) {
                        pq.offer(nums[nums.length - j - 1]);
                        // 3. 先允许第 k+1 个候选进入，再按堆顶的优先级淘汰一项，新加入的也可能马上出局。
                        if (pq.size() > k) {
                            pq.poll();
                        }
                    }
                }
                long ans = 0;
                for (int x : pq) {
                    // 4. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += x;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3462_maximum_sum_with_at_most_k_elements/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maxSum(int[][] grid, int[] limits, int k) {
                int l = 0;
                for (int limit : limits) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 3。
                    l += limit;
                }
                int[] dp = new int[l];
                int a = 0;
                for (int i = 0; i < grid.length; i++) {
                    int lim = limits[i];
                    Arrays.sort(grid[i]);
                    for (int j = grid[i].length - lim; j < grid[i].length; j++) {
                        dp[a] = grid[i][j];
                        a++;
                    }
                }
                // 2. 直接重排 dp 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(dp);
                long sum = 0L;
                for (int i = l - 1; i >= l - k; i--) {
                    // 3. 本轮对 sum 的贡献是 dp[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += dp[i];
                }
                return sum;
            }
        }
    }


    /**
     * 解法 3 · 堆、排序
     * 时间 O(nmlog nm)，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3462.%20Maximum%20Sum%20With%20at%20Most%20K%20Elements
     */
    public static class Method3 {
        public static class Solution {
          public long maxSum(int[][] grid, int[] limits, int k) {
            long ans = 0;
            Queue<Integer> minHeap = new PriorityQueue<>();

            for (int i = 0; i < grid.length; ++i) {
              Arrays.sort(grid[i]);
              for (int j = grid[i].length - 1; j >= grid[i].length - limits[i]; --j) {
                // 1. 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [2] → [2,4] → [2,4,3]。
                minHeap.offer(grid[i][j]);
                if (minHeap.size() == k + 1)
                  minHeap.poll();
              }
            }

            while (!minHeap.isEmpty())
              // 2. 本轮对 ans 的贡献是 minHeap.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += minHeap.poll();

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3462, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3462,\"name\":\"maxSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,4]],[1,2],2],\"expected\":7},{\"inputs\":[[[5,3,7],[8,2,6]],[2,2],3],\"expected\":21}]}";
}
