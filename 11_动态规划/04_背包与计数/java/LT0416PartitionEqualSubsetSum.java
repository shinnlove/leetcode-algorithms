package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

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
 * LeetCode 416 · 分割等和子集 / Partition Equal Subset Sum · Medium
 * 配套笔记  ../LT_0416_动态规划_分割等和子集.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,11,5]] → true
 * 自测  两部分和相等意味着总和必须为偶数。找一组恰好达到总和一半的元素时，每个下标最多取一次。
 * 11_动态规划 / 04_背包与计数 · 全局 #50
 * https://leetcode.cn/problems/partition-equal-subset-sum/
 * 动态规划、动态规划（空间优化）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-equal-subset-sum.md
 */
public class LT0416PartitionEqualSubsetSum {
    public boolean canPartition(int[] nums) {
        return new Method1.Solution().canPartition(nums);
    }

    public boolean canPartitionV2(int[] nums) {
        return new Method2.Solution().canPartition(nums);
    }

    public boolean canPartitionV3(int[] nums) {
        return new Method3.Solution().canPartition(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 等和划分即能否选出一个子集，其和为总和的一半。总和为奇数则不可能。子集枚举在 $n≤ 200$ 时不可行。 这是容量为 $m=s/2$ 的 $0$-$1$ 背包：令 $f[i][j]$ 表示前 $i$ 个数能否凑出 $j$，转移为选或不选 $x$。 $n$ 与 $m$ 的乘积可接受。 先判奇偶再填表，空集对应 $f[0][0]=true$，保证转移有起点。 我们先计算出数组的总和 $s$，如果总和是奇数，那么一定不能分割成两个和相等的子集，直接返回 $false$。如果总和是偶数，我们记目标子集的和为 $m = \frac{s}{2}$，那么问题就转化成了：是否存在一个子集，使得其元素的和为 $m$。 我们定义 $f[i][j]$ 表示前 $i$ 个数中选取若干个数，使得其元素的和恰好为 $j$。初始时 $f[0][0] = true$，其余 $f[i][j] = false$。答案为 $f[n][m]$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为数组的总和的一半和数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canPartition(int[] nums) {
                // 等和划分即能否选出一个子集，其和为总和的一半。总和为奇数则不可能。子集枚举在 n\le 200 时不可行。 这是容量为 m=s/2 的 0-1 背包：令 f[i][j] 表示前 i 个数能否凑出 j，转移为选或不选 x。 n 与 m 的乘积可接受。 先判奇偶再填表，空集对应 f[0][0]=true，保证转移有起点。
                // int s = Arrays.stream(nums).sum();
                int s = 0;
                for (int x : nums) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                if (s % 2 == 1) {
                    return false;
                }
                int n = nums.length;
                int m = s >> 1;
                boolean[][] f = new boolean[n + 1][m + 1];
                f[0][0] = true;
                for (int i = 1; i <= n; ++i) {
                    int x = nums[i - 1];
                    for (int j = 0; j <= m; ++j) {
                        f[i][j] = f[i - 1][j] || (j >= x && f[i - 1][j - x]);
                    }
                }
                // 2. 需要交出的状态是 f[n][m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n][m];
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * $f[i][j]$ 只依赖上一行，且同一物品不能用两次，因此将 $j$ 倒序更新并压成一维数组，空间从 $O(nm)$ 降到 $O(m)$。 我们注意到，方法一中 $f[i][j]$ 只与 $f[i - 1][·]$ 有关，因此我们可以将二维数组压缩成一维数组。
     * 时间复杂度 O(nm)，空间复杂度 O(m)。其中 n 是数组的长度，而 m 是数组的总和的一半。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canPartition(int[] nums) {
                // f[i][j] 只依赖上一行，且同一物品不能用两次，因此将 j 倒序更新并压成一维数组，空间从 O(nm) 降到 O(m)。
                // int s = Arrays.stream(nums).sum();
                int s = 0;
                for (int x : nums) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                if (s % 2 == 1) {
                    return false;
                }
                int m = s >> 1;
                boolean[] f = new boolean[m + 1];
                f[0] = true;
                for (int x : nums) {
                    for (int j = m; j >= x; --j) {
                        f[j] |= f[j - x];
                    }
                }
                // 2. 需要交出的状态是 f[m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(nums, 0, sum / 2) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * The problem asks whether we can split the array into two subsets with equal sum. Key observation: - If the total sum is odd, it’s impossible → return `False`. - Otherwise, the problem becomes: > Can we pick a subset whose sum is `totalSum / 2`? This is a classic subset sum decision problem. Using recursion: - At each index, we have two choices: 1. Take the current number into the subset 2. Skip the current number - We keep …
     * 时间: O(2 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-equal-subset-sum.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canPartition(int[] nums) {
                int n = nums.length;
                int sum = 0;
                for (int i = 0; i < n; i++) {
                    // 本轮对 sum 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += nums[i];
                }
                if (sum % 2 != 0) {
                    return false;
                }

                return dfs(nums, 0, sum / 2);
            }

            public boolean dfs(int[] nums, int i, int target) {
                if (i == nums.length) {
                    return target == 0;
                }
                if (target < 0) {
                    return false;
                }

                return dfs(nums, i + 1, target) ||
                       dfs(nums, i + 1, target - nums[i]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(416, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":416,\"name\":\"canPartition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,11,5]],\"expected\":true},{\"inputs\":[[1,2,3,5]],\"expected\":false},{\"inputs\":[[3,8,8]],\"expected\":false},{\"inputs\":[[7,8,7]],\"expected\":false},{\"inputs\":[[6,1,5]],\"expected\":true},{\"inputs\":[[1,8,6,7]],\"expected\":false},{\"inputs\":[[7,4,3,1,3]],\"expected\":false},{\"inputs\":[[6,6,5,5,7,5]],\"expected\":true},{\"inputs\":[[5,6,3,7,2]],\"expected\":false},{\"inputs\":[[1]],\"expected\":false},{\"inputs\":[[1,6,7,5,8,2]],\"expected\":false},{\"inputs\":[[6,2,6,6,7,7,5]],\"expected\":false},{\"inputs\":[[1,7,3,5,4,1,5]],\"expected\":true},{\"inputs\":[[2,5,5,7,3,6,6]],\"expected\":true},{\"inputs\":[[5,2,2,5,2,3,5]],\"expected\":true},{\"inputs\":[[1,3,7,8,3,1,3]],\"expected\":true},{\"inputs\":[[3,8]],\"expected\":false},{\"inputs\":[[1,2,1,5,2,4]],\"expected\":false},{\"inputs\":[[2,8,1,7,2,5,5]],\"expected\":true},{\"inputs\":[[5,7,3,5]],\"expected\":true},{\"inputs\":[[6,8,5,1,4,3,6]],\"expected\":false},{\"inputs\":[[1,8,7,4,1,3]],\"expected\":true},{\"inputs\":[[4,5,6,1]],\"expected\":false},{\"inputs\":[[6,7,2,3,4,4,4]],\"expected\":true},{\"inputs\":[[2,6,2,5,4,8]],\"expected\":false},{\"inputs\":[[8,2,8,5,1,2,8]],\"expected\":true},{\"inputs\":[[7,6,8,6,2]],\"expected\":false},{\"inputs\":[[7,3,5,6,5]],\"expected\":true},{\"inputs\":[[6,5,8,4]],\"expected\":false},{\"inputs\":[[3,8]],\"expected\":false},{\"inputs\":[[4,3,1,4,8,7,8]],\"expected\":false},{\"inputs\":[[3,3,1,2,8,5]],\"expected\":true},{\"inputs\":[[5,4,4,3,8]],\"expected\":true},{\"inputs\":[[2,8,3,4,7,3,1]],\"expected\":true}]}";
}
