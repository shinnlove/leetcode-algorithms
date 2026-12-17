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
 * LeetCode 1035 · 不相交的线 / Uncrossed Lines · Medium
 * 配套笔记  ../LT_1035_动态规划_不相交的线.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,2],[1,2,4]] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1460
 * https://leetcode.cn/problems/uncrossed-lines/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1035.Uncrossed%20Lines/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/uncrossed-lines.md
 */
public class LT1035UncrossedLines {
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        return new Method1.Solution().maxUncrossedLines(nums1, nums2);
    }

    public int maxUncrossedLinesV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().maxUncrossedLines(nums1, nums2);
    }

    public int maxUncrossedLinesV3(int[] nums1, int[] nums2) {
        return new Method3.Solution().maxUncrossedLines(nums1, nums2);
    }

    /**
     * 解法 1 · 动态规划
     * 连线不能交叉，等价于在两序列中取一组下标严格递增的相等对，即最长公共子序列。 $m,n≤ 500$，适合 $O(mn)$ 的二维 DP。 令 $f[i][j]$ 为两序列前缀的最大连线数：末元素相等则来自 $f[i-1][j-1]+1$，否则取少用一侧的较优值。 填完表格后 $f[m][n]$ 即为答案。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1035.Uncrossed%20Lines/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxUncrossedLines(int[] nums1, int[] nums2) {
                int m = nums1.length, n = nums2.length;
                int[][] f = new int[m + 1][n + 1];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (nums1[i - 1] == nums2[j - 1]) {
                            f[i][j] = f[i - 1][j - 1] + 1;
                        } else {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                        }
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(nums1, nums2, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This problem is essentially finding the longest common subsequence (LCS) between two arrays. We can draw a line between `nums1[i]` and `nums2[j]` only if they have the same value. Lines cannot cross, which means if we connect `nums1[i]` to `nums2[j]`, we can only connect elements after index `i` in `nums1` to elements after index `j` in `nums2`. At each position, we have two choices: if the current elements match, we draw a…
     * 时间: O(2 ^ {n + m}) 空间: O(n + m) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/uncrossed-lines.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxUncrossedLines(int[] nums1, int[] nums2) {
                int n1 = nums1.length, n2 = nums2.length;

                return dfs(nums1, nums2, 0, 0);
            }

            private int dfs(int[] nums1, int[] nums2, int i, int j) {
                if (i == nums1.length || j == nums2.length) return 0;

                if (nums1[i] == nums2[j]) {
                    return 1 + dfs(nums1, nums2, i + 1, j + 1);
                }
                return Math.max(dfs(nums1, nums2, i, j + 1), dfs(nums1, nums2, i + 1, j));
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution recomputes many subproblems. For example, `dfs(2, 3)` might be called multiple times through different paths. We can use memoization to store results of subproblems and avoid redundant calculations.
     * 时间: O(n * m) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/uncrossed-lines.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxUncrossedLines(int[] nums1, int[] nums2) {
                int n = nums1.length, m = nums2.length;
                int[][] dp = new int[n][m];

                for (int[] row : dp) {
                    Arrays.fill(row, -1);
                }

                return dfs(0, 0, nums1, nums2, dp);
            }

            private int dfs(int i, int j, int[] nums1, int[] nums2, int[][] dp) {
                if (i == nums1.length || j == nums2.length) {
                    return 0;
                }

                if (dp[i][j] != -1) {
                    // 1. 需要交出的状态是 dp[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[i][j];
                }

                if (nums1[i] == nums2[j]) {
                    dp[i][j] = 1 + dfs(i + 1, j + 1, nums1, nums2, dp);
                } else {
                    // 2. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i][j] = Math.max(dfs(i, j + 1, nums1, nums2, dp), dfs(i + 1, j, nums1, nums2, dp));
                }

                return dp[i][j];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1035, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1035,\"name\":\"maxUncrossedLines\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,2],[1,2,4]],\"expected\":2},{\"inputs\":[[2,5,1,2,5],[10,5,2,1,5,2]],\"expected\":3},{\"inputs\":[[1,3,7,1,7,5],[1,9,2,5,1]],\"expected\":2}]}";
}
