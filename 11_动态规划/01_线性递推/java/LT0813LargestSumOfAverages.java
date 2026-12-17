package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 813 · 最大平均值和的分组 / Largest Sum of Averages · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #1179
 * https://leetcode.cn/problems/largest-sum-of-averages/
 * 前缀和 + 记忆化搜索、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
 */
public class LT0813LargestSumOfAverages {
    public double largestSumOfAverages(int[] nums, int k) {
        return new Method1.Solution().largestSumOfAverages(nums, k);
    }

    public double largestSumOfAveragesV2(int[] nums, int k) {
        return new Method2.Solution().largestSumOfAverages(nums, k);
    }

    /**
     * 解法 1 · 前缀和 + 记忆化搜索
     * 把数组分成至多 $k$ 段、最大化各段平均值之和。段的分界未知，朴素子集划分过多； $n,k≤ 100$，按「从 $i$ 起还剩 $k$ 段」搜索并记忆化即可。 前缀和使一段 $[i,j)$ 的平均值 $O(1)$ 可得。 $k=1$ 时整段只能作为最后一组；否则枚举第一段右端，递归剩余。
     * 时间复杂度 O(n^2k)，空间复杂度 O(nk)。其中 n 表示数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Double[][] f;
            private int[] s;
            private int n;

            public double largestSumOfAverages(int[] nums, int k) {
                n = nums.length;
                s = new int[n + 1];
                f = new Double[n][k + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                return dfs(0, k);
            }

            private double dfs(int i, int k) {
                if (i == n) {
                    return 0;
                }
                if (k == 1) {
                    return (s[n] - s[i]) * 1.0 / (n - i);
                }
                if (f[i][k] != null) {
                    return f[i][k];
                }
                double ans = 0;
                for (int j = i + 1; j < n; ++j) {
                    ans = Math.max(ans, (s[j] - s[i]) * 1.0 / (j - i) + dfs(j, k - 1));
                }
                return f[i][k] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 记忆化搜索的递归深度与枚举顺序可以改写成递推，去掉递归常数。 $f[i][j]$ 表示前 $i$ 个数分成 $j$ 组的最大平均值和，内层枚举上一组分界 $h$。 边界 $f[i][1]$ 即前 $i$ 个数的平均值。答案为 $f[n][k]$，复杂度同为 $O(n^2k)$。
     * 时间复杂度 O(n^2k)，空间复杂度 O(nk)。其中 n 表示数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
     */
    public static class Method2 {
        public static class Solution {
            public double largestSumOfAverages(int[] nums, int k) {
                int n = nums.length;
                double[][] f = new double[n + 1][k + 1];
                int[] s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                for (int i = 1; i <= n; ++i) {
                    f[i][1] = s[i] * 1.0 / i;
                    for (int j = 2; j <= Math.min(i, k); ++j) {
                        for (int h = 0; h < i; ++h) {
                            f[i][j] = Math.max(f[i][j], f[h][j - 1] + (s[i] - s[h]) * 1.0 / (i - h));
                        }
                    }
                }
                return f[n][k];
            }
        }
    }


    /**
     * 解法 3 · 记忆化
     * 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0813_largest_sum_of_averages/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public double largestSumOfAverages(int[] nums, int k) {
                return helper(nums, k, 0, new Double[k + 1][nums.length]);
            }

            private double helper(int[] nums, int k, int idx, Double[][] memo) {
                if (memo[k][idx] != null) {
                    return memo[k][idx];
                }
                double maxAvg = 0;
                double sum = 0;
                for (int i = idx; i <= nums.length - k; i++) {
                    sum += nums[i];
                    if (k - 1 > 0) {
                        maxAvg = Math.max(maxAvg, (sum / (i - idx + 1)) + helper(nums, k - 1, i + 1, memo));
                    } else if (i == nums.length - 1) {
                        maxAvg = Math.max(maxAvg, sum / (i - idx + 1));
                    }
                }
                memo[k][idx] = maxAvg;
                return maxAvg;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(813, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":813,\"name\":\"largestSumOfAverages\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9,1,2,3,9],3],\"expected\":20.0},{\"inputs\":[[1,2,3,4,5,6,7],4],\"expected\":20.5}]}";
}
