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
 * 配套笔记  ../LT_1005_贪心_K_次取反后最大化的数组和.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,3],1] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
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
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                for (int x = -100; x < 0 && k > 0; ++x) {
                    // 2. 查 cnt 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if (cnt.getOrDefault(x, 0) > 0) {
                        int m = Math.min(cnt.get(x), k);
                        cnt.merge(x, -m, Integer::sum);
                        cnt.merge(-x, m, Integer::sum);
                        k -= m;
                    }
                }
                // 3. 查 cnt 时，键 0 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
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
                    // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  -2 → -2 → 1 → 5。
                    ans += e.getKey() * e.getValue();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(sort)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
     */
    public static class Method2 {
        public static class Solution {
          public int largestSumAfterKNegations(int[] nums, int k) {
            // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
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
                // 1. 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [4] → [2,4] → [2,4,3]。
                minHeap.offer(num);
            }
            while (K-- > 0) {
                minHeap.offer(-minHeap.poll());
            }
            int sum = 0;
            while (!minHeap.isEmpty()) {
                // 2. 本轮对 sum 的贡献是 minHeap.poll()。手推时保留累加前后的两个值，检查是否多算了一次。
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
