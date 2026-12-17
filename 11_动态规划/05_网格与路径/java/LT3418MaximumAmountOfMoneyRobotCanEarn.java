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
 * LeetCode 3418 · 机器人可以获得的最大金币数 / Maximum Amount of Money Robot Can Earn · Medium
 * 配套笔记  ../LT_3418_动态规划_机器人可以获得的最大金币数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,-1],[1,-2,3],[2,-3,4]]] → 8
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1697
 * https://leetcode.cn/problems/maximum-amount-of-money-robot-can-earn/
 * 记忆化搜索、动态规划、二、1:1 翻译成递推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3418.Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3418.%20Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/b/README.md
 */
public class LT3418MaximumAmountOfMoneyRobotCanEarn {
    public int maximumAmount(int[][] coins) {
        return new Method1.Solution().maximumAmount(coins);
    }

    public int maximumAmountV2(int[][] coins) {
        return new Method2.Solution().maximumAmount(coins);
    }

    public int maximumAmountV3(int[][] coins) {
        return new Method3.Solution().maximumAmount(coins);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 机器人从左上走到右下，只能向右或向下，并至多感化两次强盗（把负格当作 $0$）。网格 $500× 500$，若再乘上感化次数，状态量约为 $500× 500× 3$，记忆化可行。 朴素路径计数不含「在此格是否动用一次感化」这一维，会把不同剩余次数的最优混在一起。 状态 $(i,j,k)$ 表示从该格出发、仍可感化 $k$ 次的最大收益。转移先加上本格金币再走向下或右；若本格为负且 $k>0$，还可不取本格金币并消耗一次感化。终点按剩余次数决定是否把负数抬成 $0$。
     * 时间复杂度 O(mnk)，空间复杂度 O(mnk)。其中 m 和 n 分别是二维数组 coins 的行数和列数，而 k 是感化机会的状态数，本题中 k = 3。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3418.Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][][] f;
            private int[][] coins;
            private int m;
            private int n;

            public int maximumAmount(int[][] coins) {
                m = coins.length;
                n = coins[0].length;
                this.coins = coins;
                f = new Integer[m][n][3];
                return dfs(0, 0, 2);
            }

            private int dfs(int i, int j, int k) {
                if (i >= m || j >= n) {
                    return Integer.MIN_VALUE / 2;
                }
                if (f[i][j][k] != null) {
                    // 1. 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                if (i == m - 1 && j == n - 1) {
                    return k > 0 ? Math.max(0, coins[i][j]) : coins[i][j];
                }
                // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 6 → 7 → 5。
                int ans = coins[i][j] + Math.max(dfs(i + 1, j, k), dfs(i, j + 1, k));
                if (coins[i][j] < 0 && k > 0) {
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, Math.max(dfs(i + 1, j, k - 1), dfs(i, j + 1, k - 1)));
                }
                return f[i][j][k] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 dp[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3418.%20Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn
     */
    public static class Method2 {
        public static class Solution {
          public int maximumAmount(int[][] coins) {
            final int m = coins.length;
            final int n = coins[0].length;
            // dp[i][j][k] := the maximum profit at position (i, j) with k remaining neutralizations
            int[][][] dp = new int[m][n][4];
            Arrays.stream(dp).forEach(
                A -> Arrays.stream(A).forEach(B -> Arrays.fill(B, Integer.MIN_VALUE / 2)));

            // Base case: the robot starts at the top-left corner.
            dp[0][0][2] = coins[0][0];
            if (coins[0][0] < 0)
              dp[0][0][1] = 0; // Neutralize the robber.

            for (int i = 0; i < m; i++)
              for (int j = 0; j < n; j++)
                for (int k = 0; k < 3; k++) {
                  if (i > 0)
                    dp[i][j][k] =
                        Math.max(dp[i][j][k], Math.max(dp[i - 1][j][k] + coins[i][j], dp[i - 1][j][k + 1]));
                  if (j > 0)
                    dp[i][j][k] =
                        Math.max(dp[i][j][k], Math.max(dp[i][j - 1][k] + coins[i][j], dp[i][j - 1][k + 1]));
                }

            return Arrays.stream(dp[m - 1][n - 1]).max().getAsInt();
          }
        }
    }

    /**
     * 解法 3 · 二、1:1 翻译成递推
     * - 时间复杂度：$O(mn)$，其中 $m$ 和 $n$ 分别为 $coins$ 的行数和列数。由于每个状态只会计算一次，动态规划的时间复杂度 $=$ 状态个数 $×$ 单个状态的计算时间。本题状态个数等于 $O(mn)$，单个状态的计算时间为 $O(1)$，所以总的时间复杂度为 $O(mn)$。 - 空间复杂度：$O(mn)$。保存多少状态，就需要多少空间。 1:1 地把记忆化搜索翻译成递推，见 讲解。 代码实现时，可以把 $f[0][1][k]$ 初始化成 $0$，这样我们无需单独计算 $f[1][1]$。
     * 时间复杂度：O(mn)，其中 m 和 n 分别为 coins 的行数和列数。 空间复杂度：O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumAmount(int[][] coins) {
                int m = coins.length;
                int n = coins[0].length;
                int[][][] f = new int[m + 1][n + 1][3];
                for (int[] row : f[0]) {
                    Arrays.fill(row, Integer.MIN_VALUE);
                }
                Arrays.fill(f[0][1], 0);
                for (int i = 0; i < m; i++) {
                    Arrays.fill(f[i + 1][0], Integer.MIN_VALUE);
                    for (int j = 0; j < n; j++) {
                        int x = coins[i][j];
                        // 1. 写入 f[i + 1][j + 1][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i + 1][j + 1][0] = Math.max(f[i + 1][j][0], f[i][j + 1][0]) + x;
                        f[i + 1][j + 1][1] = Math.max(
                                Math.max(f[i + 1][j][1], f[i][j + 1][1]) + x,
                                Math.max(f[i + 1][j][0], f[i][j + 1][0])
                        );
                        // 2. 写入 f[i + 1][j + 1][2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i + 1][j + 1][2] = Math.max(
                                Math.max(f[i + 1][j][2], f[i][j + 1][2]) + x,
                                Math.max(f[i + 1][j][1], f[i][j + 1][1])
                        );
                    }
                }
                // 3. 需要交出的状态是 f[m][n][2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m][n][2];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3418, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3418,\"name\":\"maximumAmount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,-1],[1,-2,3],[2,-3,4]]],\"expected\":8},{\"inputs\":[[[10,10,10],[10,10,10]]],\"expected\":40}]}";
}
