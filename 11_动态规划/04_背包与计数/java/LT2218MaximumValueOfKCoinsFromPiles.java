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
 * LeetCode 2218 · 从栈中取出 K 个硬币的最大面值和 / Maximum Value of K Coins From Piles · Hard
 * 配套笔记  ../LT_2218_动态规划_从栈中取出_K_个硬币的最大面值和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,100,3],[7,8,9]],2] → 101
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #1988
 * https://leetcode.cn/problems/maximum-value-of-k-coins-from-piles/
 * 动态规划（分组背包）、动态规划（空间优化）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2218.Maximum%20Value%20of%20K%20Coins%20From%20Piles/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-value-of-k-coins-from-piles.md
 */
public class LT2218MaximumValueOfKCoinsFromPiles {
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        return new Method1.Solution().maxValueOfCoins(piles, k);
    }

    public int maxValueOfCoinsV2(List<List<Integer>> piles, int k) {
        return new Method2.Solution().maxValueOfCoins(piles, k);
    }

    public int maxValueOfCoinsV3(int[][] piles, int k) {
        return new Method3.Solution().maxValueOfCoins(piles, k);
    }

    /**
     * 解法 1 · 动态规划（分组背包）
     * 每堆只能从顶部连续取，总共取 $k$ 枚，价值和尽量大。若对取法做搜索，堆数与 $k$ 均可达千、总硬币数 $2000$，会重复计算同一前缀。各堆之间互相独立，属于分组背包：一堆是一组物品，取前 $h$ 枚对应一件体积为 $h$ 的物品。 令 $f[i][j]$ 为前 $i$ 堆取 $j$ 枚的最大价值。对第 $i$ 堆先做前缀和 $s[h]$，再枚举 $j$ 与 $h$，用 $f[i-1][j-h]+s[h]$ 更新。总转移量与「堆大小之和乘 $k$」同阶，可以通过。
     * 时间复杂度 O(k × L)，空间复杂度 O(nk)。其中 L 为所有硬币的数量，而 n 为栈的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2218.Maximum%20Value%20of%20K%20Coins%20From%20Piles/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxValueOfCoins(List<List<Integer>> piles, int k) {
                int n = piles.size();
                int[][] f = new int[n + 1][k + 1];
                for (int i = 1; i <= n; i++) {
                    List<Integer> nums = piles.get(i - 1);
                    int[] s = new int[nums.size() + 1];
                    s[0] = 0;
                    for (int j = 1; j <= nums.size(); j++) {
                        s[j] = s[j - 1] + nums.get(j - 1);
                    }
                    for (int j = 0; j <= k; j++) {
                        for (int h = 0; h < s.length && h <= j; h++) {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i][j], f[i - 1][j - h] + s[h]);
                        }
                    }
                }
                // 2. 需要交出的状态是 f[n][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n][k];
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * 方法一的转移只依赖上一行的 $f[i-1][·]$，二维表中同时存放多行并无必要。把 $f$ 压成一维后，必须从大到小枚举容量 $j$，以免同一堆被取两次。 对每一堆仍先算前缀和，再倒序枚举 $j$ 与 $h$ 做同样的 $max$ 更新。时间不变，额外空间降为 $O(k)$。
     * 时间复杂度 O(k × L)，空间复杂度 O(k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2218.Maximum%20Value%20of%20K%20Coins%20From%20Piles/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxValueOfCoins(List<List<Integer>> piles, int k) {
                int[] f = new int[k + 1];
                for (var nums : piles) {
                    int[] s = new int[nums.size() + 1];
                    for (int j = 1; j <= nums.size(); ++j) {
                        s[j] = s[j - 1] + nums.get(j - 1);
                    }
                    for (int j = k; j >= 0; --j) {
                        for (int h = 0; h < s.length && h <= j; ++h) {
                            // 1. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[j] = Math.max(f[j], f[j - h] + s[h]);
                        }
                    }
                }
                // 2. 需要交出的状态是 f[k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[k];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(0, k, piles) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * We need to pick exactly `k` coins from the tops of various piles to maximize total value. For each pile, we can take zero or more coins from the top, but once we move to the next pile, we cannot return. This naturally suggests a recursive approach: at each pile, try all possible numbers of coins to take (from zero up to the pile size or remaining coins), then recurse on the next pile with fewer coins left to pick. The answe…
     * 时间: O(k ^ n) 空间: O(n) for the recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-value-of-k-coins-from-piles.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxValueOfCoins(int[][] piles, int k) {
                int n = piles.length;
                return dfs(0, k, piles);
            }

            private int dfs(int i, int coins, int[][] piles) {
                if (i == piles.length) {
                    return 0;
                }

                int res = dfs(i + 1, coins, piles);  // skip current pile
                int curPile = 0;
                for (int j = 0; j < Math.min(coins, piles[i].length); j++) {
                    curPile += piles[i][j];
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, curPile + dfs(i + 1, coins - (j + 1), piles));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2218, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2218,\"name\":\"maxValueOfCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,100,3],[7,8,9]],2],\"expected\":101},{\"inputs\":[[[100],[100],[100],[100],[100],[100],[1,1,1,1,1,1,700]],7],\"expected\":706}]}";
}
