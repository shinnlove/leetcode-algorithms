package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 1621 · 大小为 K 的不重叠线段的数目 / Number of Sets of K Non-Overlapping Line Segments · Medium
 * 配套笔记  ../LT_1621_动态规划_大小为_K_的不重叠线段的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [4,2] → 5
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #928
 * https://leetcode.cn/problems/number-of-sets-of-k-non-overlapping-line-segments/
 * 动态规划、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1621.Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1621.%20Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments
 */
public class LT1621NumberOfSetsOfKNonOverlappingLineSegments {
    public int numberOfSets(int n, int k) {
        return new Method1.Solution().numberOfSets(n, k);
    }

    public int numberOfSetsV2(int n, int k) {
        return new Method2.Solution().numberOfSets(n, k);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 题目要求在 $n$ 个点上画出恰好 $k$ 条互不重叠（端点可以重合）的线段。若直接枚举每条线段的两个端点，即使 $n,k≤ 1000$，组合量也会迅速膨胀，还要额外保证线段从左到右有序且不相交。 线段只能沿数轴依次排列，因此可以按点从左到右决策，并把状态按「当前点是不是某条线段的右端点」拆开。记 $f[i][j]$ 为前 $i$ 个点已画 $j$ 条且不以 $i$ 为右端， $g[i][j]$ 为以 $i$ 为右端。 这样转移到 $i$ 只依赖 $i-1$ 的两类状态：不以 $i$ 结束时，直接继承前 $i-1$ 个点上的 $j$ 条方案；以 $i$ 结束时，既可以把停在 $i-1$ 的那条线段再延长一格，也可以在 $i-1$ 与 $i$ 之间新开一条长度为 $1$ 的线段。
     * 时间复杂度 O(nk)，空间复杂度 O(nk)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1621.Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfSets(int n, int k) {
                // 题目要求在 n 个点上画出恰好 k 条互不重叠（端点可以重合）的线段。若直接枚举每条线段的两个端点，即使 n,k\le 1000，组合量也会迅速膨胀，还要额外保证线段从左到右有序且不相交。 线段只能沿数轴依次排列，因此可以按点从左到右决策，并把状态按「当前点是不是某条线段的右端点」拆开。记 f[i][j] 为前 i 个点已画 j 条且不以 i 为右端， g[i][j] 为以 i 为右端。 这样转移到 i 只依赖 i-1 的两类状态：不以 i 结束时，直接继承前 i-1 个点上的 j 条方案；以 i 结束时，既可以把停在 i-1 的那条线段再延长一格，也可以在 i-1 与 i 之间新开一条长度为 1 的线段。
                final int mod = (int) 1e9 + 7;
                int[][] f = new int[n + 1][k + 1];
                int[][] g = new int[n + 1][k + 1];
                f[1][0] = 1;
                for (int i = 2; i <= n; ++i) {
                    for (int j = 0; j <= k; ++j) {
                        f[i][j] = (f[i - 1][j] + g[i - 1][j]) % mod;
                        g[i][j] = g[i - 1][j];
                        if (j > 0) {
                            g[i][j] = (g[i][j] + f[i - 1][j - 1]) % mod;
                            g[i][j] = (g[i][j] + g[i - 1][j - 1]) % mod;
                        }
                    }
                }
                return (f[n][k] + g[n][k]) % mod;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 时间 O(nk)，空间 O(nk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1621.%20Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfSets(int n, int k) {
            Integer[][][] mem = new Integer[n][k + 1][2];
            return numberOfSets(0, k, /*drawing=*/false, n, mem);
          }

          private static final int MOD = 1_000_000_007;

          private int numberOfSets(int i, int k, boolean drawing, int n, Integer[][][] mem) {
            if (k == 0) // Find a way to draw k segments.
              return 1;
            if (i == n) // Reach the end.
              return 0;
            if (mem[i][k][drawing ? 1 : 0] != null)
              return mem[i][k][drawing ? 1 : 0];
            if (drawing)
              // 1. Keep drawing at i and move to i + 1.
              // 2. Stop at i so decrease k. We can start from i for the next segment.
              return mem[i][k][drawing ? 1 : 0] = (numberOfSets(i + 1, k, true, n, mem) + //
                                                   numberOfSets(i, k - 1, false, n, mem)) %
                                                  MOD;
            // 1. Skip i and move to i + 1.
            // 2. Start at i and move to i + 1.
            return mem[i][k][drawing ? 1 : 0] = (numberOfSets(i + 1, k, false, n, mem) + //
                                                 numberOfSets(i + 1, k, true, n, mem)) %
                                                MOD;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1621, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1621,\"name\":\"numberOfSets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,2],\"expected\":5},{\"inputs\":[3,1],\"expected\":3},{\"inputs\":[30,7],\"expected\":796297179}]}";
}
