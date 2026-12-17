package com.shinnlove.springall.algorithm.leetcode.dp_11.game;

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
 * LeetCode 877 · 石子游戏 / Stone Game · Medium
 * 配套笔记  ../LT_0877_动态规划_石子游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,3,4,5]] → true
 * 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
 * 11_动态规划 / 09_博弈状态 · 全局 #554
 * https://leetcode.cn/problems/stone-game/
 * 记忆化搜索、动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0877.Stone%20Game/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game.md
 */
public class LT0877StoneGame {
    public boolean stoneGame(int[] piles) {
        return new Method1.Solution().stoneGame(piles);
    }

    public boolean stoneGameV2(int[] piles) {
        return new Method2.Solution().stoneGame(piles);
    }

    public boolean stoneGameV3(int[] piles) {
        return new Method3.Solution().stoneGame(piles);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 两端取石子的零和博弈，求先手是否得分更高。堆数 $≤ 500$，状态可用区间 $[i,j]$ 上「当前手相对对手的净收益」表示。 $dfs(i,j)$ 取 $piles[i]-dfs(i+1,j)$ 与 $piles[j]-dfs(i,j-1)$ 的较大者。先手净收益为正即获胜。题目条件下先手必胜，但代码仍按区间 DP 写出。 我们设计一个函数 $dfs(i, j)$，表示从第 $i$ 堆石子到第 $j$ 堆石子，当前玩家与另一个玩家的石子数量之差的最大值。那么答案就是 $dfs(0, n - 1) \gt 0$。 函数 $dfs(i, j)$ 的计算方法如下： - 如果 $i \gt j$，说明当前没有石子了，所以当前玩家没有石子可以拿，差值为 $0$，即 $dfs(i, j) = 0$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的堆数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0877.Stone%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] piles;
            private int[][] f;

            public boolean stoneGame(int[] piles) {
                // 两端取石子的零和博弈，求先手是否得分更高。堆数 \le 500，状态可用区间 [i,j] 上「当前手相对对手的净收益」表示。 dfs(i,j) 取 piles[i]-dfs(i+1,j) 与 piles[j]-dfs(i,j-1) 的较大者。先手净收益为正即获胜。题目条件下先手必胜，但代码仍按区间 DP 写出。
                this.piles = piles;
                int n = piles.length;
                f = new int[n][n];
                return dfs(0, n - 1) > 0;
            }

            private int dfs(int i, int j) {
                if (i > j) {
                    return 0;
                }
                if (f[i][j] != 0) {
                    // 1. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                return f[i][j] = Math.max(piles[i] - dfs(i + 1, j), piles[j] - dfs(i, j - 1));
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 记忆化搜索的区间转移可改成递推，去掉递归。 $f[i][j]$ 表示区间 $[i,j]$ 上当前手的净收益，由长度为 $1$ 的对角线向外填。 转移式与方法一相同。答案看 $f[0][n-1]$ 是否为正。 我们也可以使用动态规划的方法，定义 $f[i][j]$ 表示当前玩家在 $piles[i..j]$ 这部分石子中能够获得的最大石子数的差值。那么最后答案就是 $f[0][n - 1] \gt 0$。 初始时 $f[i][i]=piles[i]$，因为只有一堆石子，所以当前玩家只能拿取这堆石子，差值为 $piles[i]$。 考虑 $f[i][j]$，其中 $i \lt j$，有两种情况： - 如果当前玩家拿走了石子堆 $piles[i]$，那么剩下的石子堆为 $piles[i + 1..j]$，此时轮到另一个玩家进行游戏，所以 $f[i][j] = piles[i] - f[i + 1][j]$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的堆数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0877.Stone%20Game/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean stoneGame(int[] piles) {
                // 记忆化搜索的区间转移可改成递推，去掉递归。 f[i][j] 表示区间 [i,j] 上当前手的净收益，由长度为 1 的对角线向外填。 转移式与方法一相同。答案看 f[0][n-1] 是否为正。
                int n = piles.length;
                int[][] f = new int[n][n];
                for (int i = 0; i < n; ++i) {
                    f[i][i] = piles[i];
                }
                for (int i = n - 2; i >= 0; --i) {
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        f[i][j] = Math.max(piles[i] - f[i + 1][j], piles[j] - f[i][j - 1]);
                    }
                }
                return f[0][n - 1] > 0;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems since the same `(l, r)` range can be reached through different sequences of moves. By memoizing results for each `(l, r)` pair, we avoid recomputing the same states and achieve polynomial time complexity.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] dp;

            public boolean stoneGame(int[] piles) {
                int n = piles.length;
                dp = new int[n][n];
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        dp[i][j] = -1;
                    }
                }

                int total = 0;
                for (int pile : piles) {
                    // 1. 本轮对 total 的贡献是 pile。手推时保留累加前后的两个值，检查是否多算了一次。
                    total += pile;
                }

                int aliceScore = dfs(0, n - 1, piles);
                return aliceScore > total - aliceScore;
            }

            private int dfs(int l, int r, int[] piles) {
                if (l > r) {
                    return 0;
                }
                if (dp[l][r] != -1) {
                    // 2. 需要交出的状态是 dp[l][r]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[l][r];
                }
                // 3. 样例 1 中，观察本行执行后 even 的变化（节选）  false → true → false → true。
                boolean even = (r - l) % 2 == 0;
                int left = even ? piles[l] : 0;
                int right = even ? piles[r] : 0;
                // 4. 写入 dp[l][r] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[l][r] = Math.max(dfs(l + 1, r, piles) + left, dfs(l, r - 1, piles) + right);
                return dp[l][r];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(877, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":877,\"name\":\"stoneGame\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,3,4,5]],\"expected\":true},{\"inputs\":[[3,7,2,3]],\"expected\":true}]}";
}
