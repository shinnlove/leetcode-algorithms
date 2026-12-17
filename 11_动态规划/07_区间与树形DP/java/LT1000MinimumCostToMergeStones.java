package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;
import java.util.Arrays;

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
 * LeetCode 1000 · 合并石头的最低成本 / Minimum Cost to Merge Stones · Hard
 * 配套笔记  ../LT_1000_动态规划_合并石头的最低成本.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,4,1],2] → 20
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #821
 * https://leetcode.cn/problems/minimum-cost-to-merge-stones/
 * 动态规划（区间 DP）+ 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1000.Minimum%20Cost%20to%20Merge%20Stones/README.md
 */
public class LT1000MinimumCostToMergeStones {
    public int mergeStones(int[] stones, int K) {
        return new Method1.Solution().mergeStones(stones, K);
    }

    /**
     * 解法 1 · 动态规划（区间 DP）+ 前缀和
     * 枚举所有合并顺序可以给出答案，但 $n ≤ 30$ 时合法划分的数量随区间长度迅速增长，无法在时限内穷尽。任意一次操作只作用于连续 $K$ 堆，因此真正决定代价的是「某一段最终并成若干堆」这一子问题，而同一区间会被许多顺序重复计算。 注意到每次把 $K$ 堆合成一堆，堆数减少 $K-1$，故仅当 $(n-1)\bmod (K-1)=0$ 时才能并成一堆，否则直接返回 $-1$。可行时，将 $[i,j]$ 并成 $k$ 堆，等价于先把某一前缀并成 $1$ 堆、后缀并成 $k-1$ 堆；若要并成 $1$ 堆，则须先得到 $K$ 堆再付出该区间石子总和。 为此按区间长度递推 $f[i][j][k]$，并用前缀和 $s$ 在 $O(1)$ 内取出区间和。枚举断点 $h$ 时只取左段的 $f[i][h][1]$，与「一次只能合并连续堆」的约束一致，最终答案为 $f[1][n][1]$。 我们不妨记题目中的 $k$ 为 $K$，石头的堆数为 $n$。
     * 时间复杂度 O(n^3k)，空间复杂度 O(n^2k)。其中 n 为石头的堆数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1000.Minimum%20Cost%20to%20Merge%20Stones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int mergeStones(int[] stones, int K) {
                // 枚举所有合并顺序可以给出答案，但 n \le 30 时合法划分的数量随区间长度迅速增长，无法在时限内穷尽。任意一次操作只作用于连续 K 堆，因此真正决定代价的是「某一段最终并成若干堆」这一子问题，而同一区间会被许多顺序重复计算。 注意到每次把 K 堆合成一堆，堆数减少 K-1，故仅当 (n-1)\bmod (K-1)=0 时才能并成一堆，否则直接返回 -1。可行时，将 [i,j] 并成 k 堆，等价于先把某一前缀并成 1 堆、后缀并成 k-1 堆；若要并成 1 堆，则须先得到 K 堆再付出该区间石子总和。 为此按区间长度递推 f[i][j][k]，并用前缀和 s 在 O(1) 内取出区间和。
                int n = stones.length;
                if ((n - 1) % (K - 1) != 0) {
                    return -1;
                }
                int[] s = new int[n + 1];
                for (int i = 1; i <= n; ++i) {
                    s[i] = s[i - 1] + stones[i - 1];
                }
                int[][][] f = new int[n + 1][n + 1][K + 1];
                final int inf = 1 << 20;
                for (int[][] g : f) {
                    for (int[] e : g) {
                        Arrays.fill(e, inf);
                    }
                }
                for (int i = 1; i <= n; ++i) {
                    f[i][i][1] = 0;
                }
                for (int l = 2; l <= n; ++l) {
                    for (int i = 1; i + l - 1 <= n; ++i) {
                        int j = i + l - 1;
                        for (int k = 1; k <= K; ++k) {
                            for (int h = i; h < j; ++h) {
                                // 1. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                f[i][j][k] = Math.min(f[i][j][k], f[i][h][1] + f[h + 1][j][k - 1]);
                            }
                        }
                        f[i][j][1] = f[i][j][K] + s[j] - s[i - 1];
                    }
                }
                // 2. 需要交出的状态是 f[1][n][1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[1][n][1];
            }
        }
    }


    /**
     * 解法 2 · 前后缀、动态规划、记忆化
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s1000_minimum_cost_to_merge_stones/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int[][] memo;
            private int[] prefixSum;

            public int mergeStones(int[] stones, int k) {
                int n = stones.length;
                if ((n - 1) % (k - 1) != 0) {
                    return -1;
                }
                memo = new int[n][n];
                for (int[] arr : memo) {
                    Arrays.fill(arr, -1);
                }
                prefixSum = new int[n + 1];
                for (int i = 1; i < n + 1; i++) {
                    prefixSum[i] = prefixSum[i - 1] + stones[i - 1];
                }
                return dp(0, n - 1, k);
            }

            // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            private int dp(int left, int right, int k) {
                if (memo[left][right] > 0) {
                    // 2. 需要交出的状态是 memo[left][right]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[left][right];
                }
                if (right - left + 1 < k) {
                    memo[left][right] = 0;
                    return memo[left][right];
                }
                if (right - left + 1 == k) {
                    memo[left][right] = prefixSum[right + 1] - prefixSum[left];
                    return memo[left][right];
                }
                // 3. 给 val 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int val = Integer.MAX_VALUE;
                for (int i = 0; left + i + 1 <= right; i += k - 1) {
                    // 4. 样例 1 中，观察本行执行后 val 的变化（节选）  5 → 5 → 12 → 10。
                    val = Math.min(val, dp(left, left + i, k) + dp(left + i + 1, right, k));
                }
                if ((right - left) % (k - 1) == 0) {
                    val += prefixSum[right + 1] - prefixSum[left];
                }
                memo[left][right] = val;
                return val;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1000, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1000,\"name\":\"mergeStones\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,4,1],2],\"expected\":20},{\"inputs\":[[3,2,4,1],3],\"expected\":-1},{\"inputs\":[[3,5,1,2,6],3],\"expected\":25}]}";
}
