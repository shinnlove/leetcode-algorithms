package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;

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
 * LeetCode 3225 · 网格图操作后的最大分数 / Maximum Score From Grid Operations · Hard
 * 11_动态规划 / 05_网格与路径 · 全局 #1226
 * https://leetcode.cn/problems/maximum-score-from-grid-operations/
 * 动态规划 + 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3225.Maximum%20Score%20From%20Grid%20Operations/README.md
 */
public class LT3225MaximumScoreFromGridOperations {
    public long maximumScore(int[][] grid) {
        return new Method1.Solution().maximumScore(grid);
    }

    /**
     * 解法 1 · 动态规划 + 前缀和
     * 每列自上而下连续染黑，白格仅当左右邻列有黑格时计分。 $n≤ 100$，若枚举全部高度序列则 $(n+1)^n$ 不可行。第 $j$ 列贡献只依赖本列高度与左右高度，可用列间 DP。 $f[h_1][h_2]$ 表示当前列高度 $h_1$、前一列高度 $h_2$ 的最大分。转移枚举下一列高度时， $max(h_2,h_p)$ 使加成分段，用 $h_2$ 的前缀/后缀最大值把每列从 $O(n^3)$ 降到 $O(n^2)$。列前缀和预先算出白格区间和。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为网格边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3225.Maximum%20Score%20From%20Grid%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumScore(int[][] grid) {
                int n = grid.length;
                final long inf = Long.MIN_VALUE / 2;
                long[][] s = new long[n][n + 1];
                for (int j = 0; j < n; ++j) {
                    for (int i = 0; i < n; ++i) {
                        s[j][i + 1] = s[j][i] + grid[i][j];
                    }
                }
                long[][] f = new long[n + 1][n + 1];
                for (long[] row : f) {
                    Arrays.fill(row, inf);
                }
                for (int h = 0; h <= n; ++h) {
                    f[h][0] = 0;
                }
                for (int j = 0; j < n - 1; ++j) {
                    long[][] g = new long[n + 1][n + 1];
                    for (long[] row : g) {
                        Arrays.fill(row, inf);
                    }
                    for (int h1 = 0; h1 <= n; ++h1) {
                        long[] pre = new long[n + 2];
                        pre[0] = f[h1][0];
                        for (int h2 = 1; h2 <= n; ++h2) {
                            pre[h2] = Math.max(pre[h2 - 1], f[h1][h2]);
                        }
                        long[] suf = new long[n + 2];
                        Arrays.fill(suf, inf);
                        for (int h2 = n; h2 >= 0; --h2) {
                            long v = f[h1][h2] == inf ? inf : f[h1][h2] + Math.max(0, s[j][h2] - s[j][h1]);
                            suf[h2] = Math.max(suf[h2 + 1], v);
                        }
                        for (int hp = 0; hp <= n; ++hp) {
                            long add = Math.max(0, s[j][hp] - s[j][h1]);
                            long v1 = pre[hp] == inf ? inf : pre[hp] + add;
                            g[hp][h1] = Math.max(v1, suf[hp + 1]);
                        }
                    }
                    f = g;
                }
                long ans = 0;
                for (int h1 = 0; h1 <= n; ++h1) {
                    for (int h2 = 0; h2 <= n; ++h2) {
                        if (f[h1][h2] != inf) {
                            ans = Math.max(ans, f[h1][h2] + Math.max(0, s[n - 1][h2] - s[n - 1][h1]));
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 完整实现位于本题的 Java 文件。返回处 `return Arrays.stream(prevPick).max().getAsLong()` 给出了这一版最终取值的位置。
     * 时间 O(n^3)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3225.%20Maximum%20Score%20From%20Grid%20Operations
     */
    public static class Method2 {
        public static class Solution {
          public long maximumScore(int[][] grid) {
            final int n = grid.length;
            // prefix[j][i] := the sum of the first i elements in the j-th column
            long[][] prefix = new long[n][n + 1];
            // prevPick[i] := the maximum achievable score up to the previous column,
            // where the bottommost selected element in that column is in row (i - 1)
            long[] prevPick = new long[n + 1];
            // prevSkip[i] := the maximum achievable score up to the previous column,
            // where the bottommost selected element in the column before the previous
            // one is in row (i - 1)
            long[] prevSkip = new long[n + 1];

            for (int j = 0; j < n; ++j)
              for (int i = 0; i < n; ++i)
                prefix[j][i + 1] = prefix[j][i] + grid[i][j];

            for (int j = 1; j < n; ++j) {
              long[] currPick = new long[n + 1];
              long[] currSkip = new long[n + 1];
              // Consider all possible combinations of the number of current and
              // previous selected elements.
              for (int curr = 0; curr <= n; ++curr)
                for (int prev = 0; prev <= n; ++prev)
                  if (curr > prev) {
                    // 1. The current bottom is deeper than the previous bottom.
                    // Get the score of grid[prev..curr)[j - 1] for pick and skip.
                    final long score = prefix[j - 1][curr] - prefix[j - 1][prev];
                    currPick[curr] = Math.max(currPick[curr], prevSkip[prev] + score);
                    currSkip[curr] = Math.max(currSkip[curr], prevSkip[prev] + score);
                  } else {
                    // 2. The previous bottom is deeper than the current bottom.
                    // Get the score of grid[curr..prev)[j] for pick only.
                    final long score = prefix[j][prev] - prefix[j][curr];
                    currPick[curr] = Math.max(currPick[curr], prevPick[prev] + score);
                    currSkip[curr] = Math.max(currSkip[curr], prevPick[prev]);
                  }
              prevPick = currPick;
              prevSkip = currSkip;
            }

            return Arrays.stream(prevPick).max().getAsLong();
          }
        }
    }

    /**
     * 解法 3 · 动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return res` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3201_3300/s3225_maximum_score_from_grid_operations/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public long maximumScore(int[][] grid) {
                final int n = grid.length;
                long[] dp1 = new long[n];
                long[] dp2 = new long[n + 1];
                long[] dp3 = new long[n + 1];
                long[] dp12 = new long[n];
                long[] dp22 = new long[n + 1];
                long[] dp32 = new long[n + 1];
                long res = 0;
                for (int i = 0; i < n; ++i) {
                    long sum = 0;
                    long pre = 0;
                    for (int[] ints : grid) {
                        sum += ints[i];
                    }
                    for (int j = n - 1; j >= 0; --j) {
                        long s2 = sum;
                        dp12[j] = s2 + dp3[n];
                        for (int k = 0; k <= j; ++k) {
                            s2 -= grid[k][i];
                            long v = Math.max(dp1[k] + s2, dp3[j] + s2);
                            v = Math.max(v, pre + s2);
                            dp12[j] = Math.max(dp12[j], v);
                            if (k == j) {
                                dp22[j] = dp32[j] = v;
                                res = Math.max(res, v);
                            }
                        }
                        if (i > 0) {
                            pre = Math.max(pre + grid[j][i], dp2[j] + grid[j][i]);
                        }
                        sum -= grid[j][i];
                    }
                    dp22[n] = dp32[n] = pre;
                    res = Math.max(res, pre);
                    for (int j = 1; j <= n; ++j) {
                        dp32[j] = Math.max(dp32[j], dp32[j - 1]);
                    }
                    long[] tem = dp1;
                    dp1 = dp12;
                    dp12 = tem;
                    tem = dp2;
                    dp2 = dp22;
                    dp22 = tem;
                    tem = dp3;
                    dp3 = dp32;
                    dp32 = tem;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3225, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3225,\"name\":\"maximumScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,0,0,0],[0,0,3,0,0],[0,1,0,0,0],[5,0,0,3,0],[0,0,0,0,2]]],\"expected\":11},{\"inputs\":[[[10,9,0,0,15],[7,1,0,8,0],[5,20,0,11,0],[0,0,0,1,2],[8,12,1,10,3]]],\"expected\":94}]}";
}
