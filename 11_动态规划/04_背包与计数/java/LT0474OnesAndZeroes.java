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
 * LeetCode 474 · 一和零 / Ones and Zeroes · Medium
 * 配套笔记  ../LT_0474_动态规划_一和零.md
 * 手算样例 1（参数列表 → 参考结果）  [["10","0001","111001","1","0"],5,3] → 4
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #584
 * https://leetcode.cn/problems/ones-and-zeroes/
 * 动态规划、动态规划（空间优化）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ones-and-zeroes.md
 */
public class LT0474OnesAndZeroes {
    public int findMaxForm(String[] strs, int m, int n) {
        return new Method1.Solution().findMaxForm(strs, m, n);
    }

    public int findMaxFormV2(String[] strs, int m, int n) {
        return new Method2.Solution().findMaxForm(strs, m, n);
    }

    public int findMaxFormV3(String[] strs, int m, int n) {
        return new Method3.Solution().findMaxForm(strs, m, n);
    }

    /**
     * 解法 1 · 动态规划
     * 在 $0$、 $1$ 个数受限下选最多字符串，是二维费用的 $0$-$1$ 背包。子集枚举不可行。 $f[i][j][k]$：前 $i$ 个串、至多 $j$ 个 $0$、 $k$ 个 $1$ 的最大个数。不选抄上一行，选则加上 $1$（费用够时）。 先统计当前串的 $0/1$ 个数再填表，保证转移用的是这一件物品的费用。 我们定义 $f[i][j][k]$ 表示在前 $i$ 个字符串中，使用 $j$ 个 0 和 $k$ 个 1 的情况下最多可以得到的字符串数量。初始时 $f[i][j][k]=0$，答案为 $f[sz][m][n]$，其中 $sz$ 是数组 $strs$ 的长度。
     * 时间复杂度 O(sz mn)，空间复杂度 O(sz mn)。其中 sz 是数组 strs 的长度；而 m 和 n 分别是字符串中 0 和 1 的数量上限。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMaxForm(String[] strs, int m, int n) {
                // 在 0、 1 个数受限下选最多字符串，是二维费用的 0-1 背包。子集枚举不可行。 f[i][j][k]：前 i 个串、至多 j 个 0、 k 个 1 的最大个数。不选抄上一行，选则加上 1（费用够时）。 先统计当前串的 0/1 个数再填表，保证转移用的是这一件物品的费用。
                int sz = strs.length;
                int[][][] f = new int[sz + 1][m + 1][n + 1];
                for (int i = 1; i <= sz; ++i) {
                    int[] cnt = count(strs[i - 1]);
                    for (int j = 0; j <= m; ++j) {
                        for (int k = 0; k <= n; ++k) {
                            f[i][j][k] = f[i - 1][j][k];
                            if (j >= cnt[0] && k >= cnt[1]) {
                                // 1. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                f[i][j][k] = Math.max(f[i][j][k], f[i - 1][j - cnt[0]][k - cnt[1]] + 1);
                            }
                        }
                    }
                }
                // 2. 需要交出的状态是 f[sz][m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[sz][m][n];
            }

            private int[] count(String s) {
                int[] cnt = new int[2];
                for (int i = 0; i < s.length(); ++i) {
                    ++cnt[s.charAt(i) - '0'];
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * $f[i]$ 只依赖 $f[i-1]$，将 $j,k$ 倒序更新并丢掉第一维，空间降为 $O(mn)$，避免同一字符串被用两次。
     * 我们注意到 f[i][j][k] 的计算只和 f[i-1][j][k] 以及 f[i-1][j-a][k-b] 有关，因此我们可以去掉第一维，将空间复杂度优化到 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMaxForm(String[] strs, int m, int n) {
                // f[i] 只依赖 f[i-1]，将 j,k 倒序更新并丢掉第一维，空间降为 O(mn)，避免同一字符串被用两次。
                int[][] f = new int[m + 1][n + 1];
                for (String s : strs) {
                    int[] cnt = count(s);
                    for (int i = m; i >= cnt[0]; --i) {
                        for (int j = n; j >= cnt[1]; --j) {
                            // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i][j], f[i - cnt[0]][j - cnt[1]] + 1);
                        }
                    }
                }
                // 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n];
            }

            private int[] count(String s) {
                int[] cnt = new int[2];
                for (int i = 0; i < s.length(); ++i) {
                    ++cnt[s.charAt(i) - '0'];
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 3 · 递归
     * This problem is a variant of the 0/1 knapsack problem with two constraints instead of one. For each binary string, we must decide whether to include it in our subset or not. We can try all possible combinations by exploring two branches at each string: include it (if we have enough zeros and ones remaining) or skip it. The goal is to maximize the count of strings we can include while staying within the budget of `m` zeros a…
     * 时间: O(2 ^ N) 空间: O(N) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ones-and-zeroes.md
     */
    public static class Method3 {
        public static class Solution {
            public int findMaxForm(String[] strs, int m, int n) {
                int[][] arr = new int[strs.length][2];
                for (int i = 0; i < strs.length; i++) {
                    for (char c : strs[i].toCharArray()) {
                        arr[i][c - '0']++;
                    }
                }

                return dfs(0, m, n, arr);
            }

            private int dfs(int i, int m, int n, int[][] arr) {
                if (i == arr.length) {
                    return 0;
                }

                // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 0 → 2。
                int res = dfs(i + 1, m, n, arr);
                if (m >= arr[i][0] && n >= arr[i][1]) {
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, 1 + dfs(i + 1, m - arr[i][0], n - arr[i][1], arr));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(474, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":474,\"name\":\"findMaxForm\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"10\",\"0001\",\"111001\",\"1\",\"0\"],5,3],\"expected\":4},{\"inputs\":[[\"10\",\"0\",\"1\"],1,1],\"expected\":2}]}";
}
