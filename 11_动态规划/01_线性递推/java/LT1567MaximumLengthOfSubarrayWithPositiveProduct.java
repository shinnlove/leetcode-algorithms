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
 * LeetCode 1567 · 乘积为正数的最长子数组长度 / Maximum Length of Subarray With Positive Product · Medium
 * 配套笔记  ../LT_1567_动态规划_乘积为正数的最长子数组长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,-2,-3,4]] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1392
 * https://leetcode.cn/problems/maximum-length-of-subarray-with-positive-product/
 * 动态规划、动态规划（空间优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1567.Maximum%20Length%20of%20Subarray%20With%20Positive%20Product/README.md
 */
public class LT1567MaximumLengthOfSubarrayWithPositiveProduct {
    public int getMaxLen(int[] nums) {
        return new Method1.Solution().getMaxLen(nums);
    }

    public int getMaxLenV2(int[] nums) {
        return new Method2.Solution().getMaxLen(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 求乘积为正的最长子数组。 $n≤ 10^5$，枚举两端再求积会溢出且超时。零把数组切开，负号只改变符号，适合按结尾位置记录正、负两种长度。 令 $f[i]$、 $g[i]$ 分别为以 $i$ 结尾的最长正积、负积长度。正数延续原符号；负数把正负对调；零则两长度皆断。答案取所有 $f[i]$ 的最大者。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1567.Maximum%20Length%20of%20Subarray%20With%20Positive%20Product/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getMaxLen(int[] nums) {
                int n = nums.length;
                int[] f = new int[n];
                int[] g = new int[n];
                f[0] = nums[0] > 0 ? 1 : 0;
                g[0] = nums[0] < 0 ? 1 : 0;
                int ans = f[0];
                for (int i = 1; i < n; ++i) {
                    if (nums[i] > 0) {
                        f[i] = f[i - 1] + 1;
                        g[i] = g[i - 1] > 0 ? g[i - 1] + 1 : 0;
                    } else if (nums[i] < 0) {
                        f[i] = g[i - 1] > 0 ? g[i - 1] + 1 : 0;
                        g[i] = f[i - 1] + 1;
                    }
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * 每个状态只依赖前一位置的 $f,g$，数组可以压成两个变量。时间仍是线性，额外空间降为常数。
     * 我们发现，对于每个 i， f[i] 和 g[i] 的值只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量 f 和 g 分别记录 f[i - 1] 和 g[i - 1] 的值，从而将空间复杂度优化至 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1567.Maximum%20Length%20of%20Subarray%20With%20Positive%20Product/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int getMaxLen(int[] nums) {
                int n = nums.length;
                int f = nums[0] > 0 ? 1 : 0;
                int g = nums[0] < 0 ? 1 : 0;
                int ans = f;

                for (int i = 1; i < n; i++) {
                    int ff = 0, gg = 0;
                    if (nums[i] > 0) {
                        ff = f + 1;
                        gg = g == 0 ? 0 : g + 1;
                    } else if (nums[i] < 0) {
                        // 1. 样例 1 中，观察本行执行后 ff 的变化（节选）  0 → 3。
                        ff = g == 0 ? 0 : g + 1;
                        gg = f + 1;
                    }
                    f = ff;
                    g = gg;
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f);
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1567, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1567,\"name\":\"getMaxLen\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-2,-3,4]],\"expected\":4},{\"inputs\":[[0,1,-2,-3,-4]],\"expected\":3},{\"inputs\":[[-1,-2,-3,0,1]],\"expected\":2}]}";
}
