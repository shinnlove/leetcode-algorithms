package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 3202 · 找出有效子序列的最大长度 II / Find the Maximum Length of Valid Subsequence II · Medium
 * 配套笔记  ../LT_3202_动态规划_找出有效子序列的最大长度_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2] → 5
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #862
 * https://leetcode.cn/problems/find-the-maximum-length-of-valid-subsequence-ii/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3202.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20II/README.md
 */
public class LT3202FindTheMaximumLengthOfValidSubsequenceII {
    public int maximumLength(int[] nums, int k) {
        return new Method1.Solution().maximumLength(nums, k);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[x][y] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 本题将模数从 $2$ 推广到任意 $k≤ 10^3$，且 $n≤ 10^3$。枚举子序列仍不可行，但相邻和同余同样推出奇数位残量相同、偶数位残量相同，状态仍只需最后两项的残量。 $n× k≤ 10^6$，足以对每个数枚举目标和 $j\in[0,k)$，由 $y=(j-x+k)\bmod k$ 更新 $f[x][y]=f[y][x]+1$。与 $k=2$ 时同一套转移，只是表的边长改为 $k$。 根据题目描述，我们可以得知，对于子序列 $a_1, a_2, a_3, …, a_x$，如果满足 $(a_1 + a_2) \bmod k = (a_2 + a_3) \bmod k$。那么 $a_1 \bmod k = a_3 \bmod k$。也即是说，所有奇数项元素对 $k$ 取模的结果相同，所有偶数项元素对 $k$ 取模的结果相同。 我们可以使用动态规划的方法解决这个问题。
     * 时间复杂度 O(nk)，空间复杂度 O(k^2)。其中 n 为数组 nums 的长度，而 k 为给定的正整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3202.Find%20the%20Maximum%20Length%20of%20Valid%20Subsequence%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumLength(int[] nums, int k) {
                // 本题将模数从 2 推广到任意 k\le 10^3，且 n\le 10^3。枚举子序列仍不可行，但相邻和同余同样推出奇数位残量相同、偶数位残量相同，状态仍只需最后两项的残量。 n\times k\le 10^6，足以对每个数枚举目标和 j\in[0,k)，由 y=(j-x+k)\bmod k 更新 f[x][y]=f[y][x]+1。与 k=2 时同一套转移，只是表的边长改为 k。
                int[][] f = new int[k][k];
                int ans = 0;
                for (int x : nums) {
                    x %= k;
                    for (int j = 0; j < k; ++j) {
                        int y = (j - x + k) % k;
                        f[x][y] = f[y][x] + 1;
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, f[x][y]);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3202, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3202,\"name\":\"maximumLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],2],\"expected\":5},{\"inputs\":[[1,4,2,3,1,4],3],\"expected\":4}]}";
}
