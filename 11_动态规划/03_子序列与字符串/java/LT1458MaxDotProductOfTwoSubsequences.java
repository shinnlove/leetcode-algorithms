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
 * LeetCode 1458 · 两个子序列的最大点积 / Max Dot Product of Two Subsequences · Hard
 * 配套笔记  ../LT_1458_动态规划_两个子序列的最大点积.md
 * 动态规划：子序列须非空，元素可正可负， m,n\le 500。若按 LCS 只取正贡献会漏掉「只能选一对负数乘积」的情形。
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,-2,5],[3,0,-6]] → 18
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #791
 * https://leetcode.cn/problems/max-dot-product-of-two-subsequences/
 * 动态规划、三、递归搜索 + 保存递归返回值 = 记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1458.Max%20Dot%20Product%20of%20Two%20Subsequences/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/190/d/1458.md
 */
public class LT1458MaxDotProductOfTwoSubsequences {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        return new Method1.Solution().maxDotProduct(nums1, nums2);
    }

    public int maxDotProductV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().maxDotProduct(nums1, nums2);
    }

    /**
     * 解法 1 · 动态规划
     * 子序列须非空，元素可正可负， $m,n≤ 500$。若按 LCS 只取正贡献会漏掉「只能选一对负数乘积」的情形。 $f[i][j]$ 表示两数组前缀的最大点积：可丢掉 $nums1[i-1]$ 或 $nums2[j-1]$，也可强制配对，并允许丢弃此前的负前缀（ $max(0,f[i-1][j-1])+x· y$）。初值 $-\infty$ 保证至少选一对。 我们定义 $f[i][j]$ 表示 $nums1$ 的前 $i$ 个元素和 $nums2$ 的前 $j$ 个元素构成的两个子序列的最大点积。初始时 $f[i][j] = -\infty$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1458.Max%20Dot%20Product%20of%20Two%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDotProduct(int[] nums1, int[] nums2) {
                // 子序列须非空，元素可正可负， m,n\le 500。若按 LCS 只取正贡献会漏掉「只能选一对负数乘积」的情形。 f[i][j] 表示两数组前缀的最大点积：可丢掉 nums1[i-1] 或 nums2[j-1]，也可强制配对，并允许丢弃此前的负前缀（ \max(0,f[i-1][j-1])+x\cdot y）。初值 -\infty 保证至少选一对。
                int m = nums1.length, n = nums2.length;
                int[][] f = new int[m + 1][n + 1];
                for (int[] g : f) {
                    Arrays.fill(g, Integer.MIN_VALUE);
                }
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        int v = nums1[i - 1] * nums2[j - 1];
                        // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
                        f[i][j] = Math.max(f[i][j], Math.max(f[i - 1][j - 1], 0) + v);
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }
        }
    }

    /**
     * 解法 2 · 三、递归搜索 + 保存递归返回值 = 记忆化搜索
     * 为方便描述，下文把 $nums_1$ 和 $nums_2$ 简称为 $a$ 和 $b$。 在示例 1 中，我们要解决的问题（原问题）是： - 从 $a=[2,1,-2,5]$ 和 $b=[3,0,-6]$ 中选两个长度相等的非空子序列 $c$ 和 $d$，计算 $c$ 和 $d$ 的点积的最大值。 ⚠注意：选出的子序列必须是非空的。 考虑从右往左选数字，用「选或不选」分类讨论： - 选 $a[3]$ 和 $b[2]$，需要解决的子问题为：从 $a=[2,1,-2]$ 和 $b=[3,0]$ 中选两个长度相等的子序列，计算两个子序列点积的最大值。由于我们选了元素，所以子序列可以为空。但这样思考的话，子问题就和原问题不相似了。为了保证子问题和原问题相似，我们可以再细分为两种情况： - 选 $a[3]$ 和 $b[2]$，且前面不再选数字。这意味着点积就是 $a[3]· b[2]$。 - 选 $a[3]$ 和 $b[2]$，且前面还要选数字。
     * 二维状态表各格只处理常数个转移。状态空间 n×m 时，时间与辅助空间 O(nm)，正方形状态表取 m=n。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/190/d/1458.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxDotProduct(int[] nums1, int[] nums2) {
                int n = nums1.length;
                int m = nums2.length;

                int[][] memo = new int[n][m];
                for (int[] row : memo) {
                    Arrays.fill(row, Integer.MAX_VALUE);
                }

                return dfs(n - 1, m - 1, nums1, nums2, memo);
            }

            // 从 nums1[0,i] 和 nums2[0,j] 中选两个长度相同的【非空】子序列的最大点积
            private int dfs(int i, int j, int[] nums1, int[] nums2, int[][] memo) {
                if (i < 0 || j < 0) {
                    // 其中一个数组没有元素，无法选出非空子序列
                    return Integer.MIN_VALUE; // 下面计算 max 不会取到无解情况
                }

                if (memo[i][j] != Integer.MAX_VALUE) { // 之前计算过
                    // 1. 需要交出的状态是 memo[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][j];
                }

                // 选 nums1[i] 和 nums2[j]
                // 和前面的子序列拼起来，或者不拼（作为子序列的第一个数）
                int res1 = Math.max(dfs(i - 1, j - 1, nums1, nums2, memo), 0) + nums1[i] * nums2[j];

                // 不选 nums1[i]
                int res2 = dfs(i - 1, j, nums1, nums2, memo);

                // 不选 nums2[j]
                int res3 = dfs(i, j - 1, nums1, nums2, memo);

                // 2. 写入 memo[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                memo[i][j] = Math.max(res1, Math.max(res2, res3)); // 记忆化
                return memo[i][j];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1458, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1458,\"name\":\"maxDotProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,-2,5],[3,0,-6]],\"expected\":18},{\"inputs\":[[3,-2],[2,-6,7]],\"expected\":21},{\"inputs\":[[-1,-1],[1,1]],\"expected\":-1}]}";
}
