package com.shinnlove.springall.algorithm.leetcode.dp_11.schedule;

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
 * LeetCode 3578 · 统计极差最大为 K 的分割方式数 / Count Partitions With Max-Min Difference at Most K · Medium
 * 配套笔记  ../LT_3578_动态规划_统计极差最大为_K_的分割方式数.md
 * 手算样例 1（参数列表 → 参考结果）  [[9,4,1,3,7],4] → 6
 * 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
 * 11_动态规划 / 08_区间选择与分段 · 全局 #756
 * https://leetcode.cn/problems/count-partitions-with-max-min-difference-at-most-k/
 * 动态规划 + 双指针 + 有序集合、单调队列, 双指针, 滑动窗口, 动态规划, 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3578.Count%20Partitions%20With%20Max-Min%20Difference%20at%20Most%20K/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-partitions-with-max-min-difference-at-most-k.cpp
 */
public class LT3578CountPartitionsWithMaxMinDifferenceAtMostK {
    public int countPartitions(int[] nums, int k) {
        return new Method1.Solution().countPartitions(nums, k);
    }

    public int countPartitionsV2(int[] nums, int k) {
        return new Method2.Solution().countPartitions(nums, k);
    }

    /**
     * 解法 1 · 动态规划 + 双指针 + 有序集合
     * 划分的每段最大最小差 $≤ k$，方案数对模取余。 $f[r]$ 为前 $r$ 个元素的划分数，最后一段是某个 $[l,r]$，故 $f[r]=\sum f[j]$（ $j$ 使 $[j+1,r]$ 合法）。 合法左端随 $r$ 单调右移：用有序集合维护窗口最值，差值超过 $k$ 就右移 $l$。前缀和 $g$ 把上述求和降到 $O(1)$。 我们定义 $f[i]$ 表示将前 $i$ 个元素分割的方案数。如果一个数组满足最大值与最小值之差不超过 $k$，那么它的子数组也满足这个条件。因此，我们可以使用双指针来维护一个滑动窗口，表示当前的子数组。 当我们遍历到第 $r$ 个元素时，我们需要找到左指针 $l$，使得从 $l$ 到 $r$ 的子数组满足最大值与最小值之差不超过 $k$。我们可以使用有序集合来维护当前窗口内的元素，以便快速获取最大值和最小值。 每次添加一个新元素时，我们将其添加到有序集合中，并检查当前窗口的最大值和最小值之差。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3578.Count%20Partitions%20With%20Max-Min%20Difference%20at%20Most%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPartitions(int[] nums, int k) {
                // 划分的每段最大最小差 \le k，方案数对模取余。 f[r] 为前 r 个元素的划分数，最后一段是某个 [l,r]，故 f[r]=\sum f[j]（ j 使 [j+1,r] 合法）。 合法左端随 r 单调右移：用有序集合维护窗口最值，差值超过 k 就右移 l。前缀和 g 把上述求和降到 O(1)。
                final int mod = (int) 1e9 + 7;
                TreeMap<Integer, Integer> sl = new TreeMap<>();
                int n = nums.length;
                int[] f = new int[n + 1];
                int[] g = new int[n + 1];
                f[0] = 1;
                g[0] = 1;
                int l = 1;
                for (int r = 1; r <= n; r++) {
                    int x = nums[r - 1];
                    // 1. sl 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    sl.merge(x, 1, Integer::sum);
                    while (sl.lastKey() - sl.firstKey() > k) {
                        if (sl.merge(nums[l - 1], -1, Integer::sum) == 0) {
                            // 2. 样例 1 中，观察本行执行后 sl 的变化（节选）  {4:1} → {1:1,3:1,7:1} → {3:1,7:1}。
                            sl.remove(nums[l - 1]);
                        }
                        ++l;
                    }
                    f[r] = (g[r - 1] - (l >= 2 ? g[l - 2] : 0) + mod) % mod;
                    g[r] = (g[r - 1] + f[r]) % mod;
                }
                // 3. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 2 · 单调队列, 双指针, 滑动窗口, 动态规划, 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3578_count_partitions_with_max_min_difference_at_most_k/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = 1_000_000_007;

            public int countPartitions(int[] nums, int k) {
                int n = nums.length;
                int[] dp = new int[n + 1];
                dp[0] = 1;
                int[] prefix = new int[n + 1];
                prefix[0] = 1;
                int[] maxDeque = new int[n];
                int maxFront = 0;
                int maxBack = 0;
                int[] minDeque = new int[n];
                int minFront = 0;
                int minBack = 0;
                int start = 0;
                for (int end = 0; end < n; end++) {
                    while (maxBack > maxFront && nums[maxDeque[maxBack - 1]] <= nums[end]) {
                        maxBack--;
                    }
                    maxDeque[maxBack++] = end;
                    while (minBack > minFront && nums[minDeque[minBack - 1]] >= nums[end]) {
                        minBack--;
                    }
                    minDeque[minBack++] = end;
                    while (nums[maxDeque[maxFront]] - nums[minDeque[minFront]] > k) {
                        if (maxDeque[maxFront] == start) {
                            maxFront++;
                        }
                        if (minDeque[minFront] == start) {
                            minFront++;
                        }
                        start++;
                    }
                    // 1. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 1 → 2 → 4。
                    int sum = prefix[end] - (start > 0 ? prefix[start - 1] : 0);
                    if (sum < 0) {
                        // 2. 本轮对 sum 的贡献是 MOD。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += MOD;
                    }
                    dp[end + 1] = sum % MOD;
                    prefix[end + 1] = (prefix[end] + dp[end + 1]) % MOD;
                }
                // 3. 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3578, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3578,\"name\":\"countPartitions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9,4,1,3,7],4],\"expected\":6},{\"inputs\":[[3,3,4],0],\"expected\":2}]}";
}
