package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1388 · 3n 块披萨 / Pizza With 3n Slices · Hard
 * 配套笔记  ../LT_1388_动态规划_3n_块披萨.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 10
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1982
 * https://leetcode.cn/problems/pizza-with-3n-slices/
 * 动态规划、better optimized space
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1388.Pizza%20With%203n%20Slices/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/pizza-with-3n-slices.cpp
 */
public class LT1388PizzaWith3nSlices {
    public int maxSizeSlices(int[] slices) {
        return new Method1.Solution().maxSizeSlices(slices);
    }

    public int maxSizeSlicesV2(int[] slices) {
        return new Method2.Solution().maxSizeSlices(slices);
    }

    /**
     * 解法 1 · 动态规划
     * 环形排列中取 $n$ 块，不能取相邻，总和最大。证明可把问题化成「环上取 $n$ 个不相邻」。环的首尾互斥，故拆成去掉首、去掉尾的两段线性问题。线性部分用 $f[i][j]$：前 $i$ 个里选 $j$ 个不相邻的最大和，不选则 $f[i-1][j]$，选则 $f[i-2][j-1]+nums[i-1]$。两段取较大。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 slices 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1388.Pizza%20With%203n%20Slices/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;

            public int maxSizeSlices(int[] slices) {
                n = slices.length / 3;
                int[] nums = new int[slices.length - 1];
                System.arraycopy(slices, 1, nums, 0, nums.length);
                int a = g(nums);
                System.arraycopy(slices, 0, nums, 0, nums.length);
                int b = g(nums);
                return Math.max(a, b);
            }

            private int g(int[] nums) {
                int m = nums.length;
                int[][] f = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = Math.max(f[i - 1][j], (i >= 2 ? f[i - 2][j - 1] : 0) + nums[i - 1]);
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · better optimized space
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1388.java
     */
    public static class Method2 {
        public static class Solution {
        public int maxSizeSlices(int[] slices) {
            int n = slices.length;
            int[] b = Arrays.copyOf(slices, 2 * n);
            for (int i = 0; i < n; i++) {
                b[i + n] = slices[i];
            }
            int[][] dp = new int[2 * n][2 * n];
            for (int len = 3; len <= n; len += 3) {
                for (int i = 0; i + len - 1 < 2 * n; i++) {
                    int j = i + len - 1;
                    for (int k = i + 3; k <= j - 2; k += 3) {
                        // 1. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[i][j] = Math.max(dp[i][j], dp[i][k - 1] + dp[k][j]);
                    }
                    for (int k = i + 1; k < j; k += 3) {
                        dp[i][j] =
                                Math.max(
                                        dp[i][j],
                                        (i + 1 <= k - 1 ? dp[i + 1][k - 1] : 0)
                                                + b[k]
                                                + (k + 1 <= j - 1 ? dp[k + 1][j - 1] : 0));
                    }
                }
            }
            int ans = 0;
            for (int i = 0; i < n; i++) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, dp[i][i + n - 1]);
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1388, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1388,\"name\":\"maxSizeSlices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6]],\"expected\":10},{\"inputs\":[[8,9,8,6,1,1]],\"expected\":16}]}";
}
