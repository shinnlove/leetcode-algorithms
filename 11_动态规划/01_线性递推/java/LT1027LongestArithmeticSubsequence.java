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
 * LeetCode 1027 · 最长等差数列 / Longest Arithmetic Subsequence · Medium
 * 配套笔记  ../LT_1027_动态规划_最长等差数列.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,9,12]] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1098
 * https://leetcode.cn/problems/longest-arithmetic-subsequence/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1027.Longest%20Arithmetic%20Subsequence/README.md
 */
public class LT1027LongestArithmeticSubsequence {
    public int longestArithSeqLength(int[] nums) {
        return new Method1.Solution().longestArithSeqLength(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 枚举公差再对每个公差求最长子序列， $n≤ 1000$ 且值域在 $[0,500]$，公差种类约 $10^3$，双重枚举下标即可在时限内完成。子序列不必连续，状态应落在「以某下标结尾、某公差」。 定义 $f[i][j]$ 为以 $i$ 结尾、公差为 $j$ 的最长长度。因公差可负，将 $j$ 平移 $500$ 后落在 $[0,1000]$。转移枚举 $k<i$，用 $f[k][j]+1$ 更新。 每个下标对更新一次，答案取所有 $f[i][j]$ 的最大者。
     * 时间复杂度 O(n(d + n))，空间复杂度 O(nd)。其中 n 和 d 分别是数组 nums 的长度以及数组 nums 中元素的最大值与最小值的差值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1027.Longest%20Arithmetic%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestArithSeqLength(int[] nums) {
                int n = nums.length;
                int ans = 0;
                int[][] f = new int[n][1001];
                for (int i = 1; i < n; ++i) {
                    for (int k = 0; k < i; ++k) {
                        int j = nums[i] - nums[k] + 500;
                        // 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = Math.max(f[i][j], f[k][j] + 1);
                        ans = Math.max(ans, f[i][j]);
                    }
                }
                return ans + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1027, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1027,\"name\":\"longestArithSeqLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,9,12]],\"expected\":4},{\"inputs\":[[9,4,7,2,10]],\"expected\":3},{\"inputs\":[[20,1,15,3,10,5,8]],\"expected\":4}]}";
}
