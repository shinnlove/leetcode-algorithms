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
 * LeetCode 1406 · 石子游戏 III / Stone Game III · Hard
 * 11_动态规划 / 09_博弈状态 · 全局 #743
 * https://leetcode.cn/problems/stone-game-iii/
 * 记忆化搜索、动态规划、动态规划 (自顶向下) - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-iii.md
 */
public class LT1406StoneGameIII {
    public String stoneGameIII(int[] stoneValue) {
        return new Method1.Solution().stoneGameIII(stoneValue);
    }

    public String stoneGameIIIV2(int[] stoneValue) {
        return new Method2.Solution().stoneGameIII(stoneValue);
    }

    public String stoneGameIIIV3(int[] stoneValue) {
        return new Method3.Solution().stoneGameIII(stoneValue);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 双方每次取 $1$～ $3$ 堆，若直接递归所有取法，状态树随 $n≤ 5× 10^4$ 迅速膨胀，同一后缀会被反复计算。 对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。定义 $dfs(i)$ 为从下标 $i$ 起的最优得分差，枚举取到 $i,i+1,i+2$ 即可。 对 $dfs(i)$ 记忆化后每个起点只计算一次。 $dfs(0)$ 的正负决定 Alice、Bob 或平局。 我们设计一个函数 $dfs(i)$，表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $dfs(0) \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $dfs(0) \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。 函数 $dfs(i)$ 的执行逻辑如下：
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子的堆数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] stoneValue;
            private Integer[] f;
            private int n;

            public String stoneGameIII(int[] stoneValue) {
                // 双方每次取 1～ 3 堆，若直接递归所有取法，状态树随 n\le 5\times 10^4 迅速膨胀，同一后缀会被反复计算。 对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。定义 dfs(i) 为从下标 i 起的最优得分差，枚举取到 i,i+1,i+2 即可。 对 dfs(i) 记忆化后每个起点只计算一次。 dfs(0) 的正负决定 Alice、Bob 或平局。
                this.stoneValue = stoneValue;
                this.n = stoneValue.length;
                this.f = new Integer[n];

                int res = dfs(0);

                if (res == 0) {
                    return "Tie";
                }
                return res > 0 ? "Alice" : "Bob";
            }

            private int dfs(int i) {
                if (i >= n) {
                    return 0;
                }

                if (f[i] != null) {
                    return f[i];
                }

                int ans = Integer.MIN_VALUE;
                int s = 0;

                for (int j = i; j < i + 3 && j < n; j++) {
                    s += stoneValue[j];
                    ans = Math.max(ans, s - dfs(j + 1));
                }

                return f[i] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 双方每次取 $1$～ $3$ 堆。枚举整条对局是指数级的，而 $n≤ 5× 10^4$。 当前玩家要最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。从下标 $i$ 出发的差值只依赖 $i+1$、 $i+2$ 与 $i+3$ 三个更靠后的起点。 按这个递推搜索时仍会先调用下一堆再返回，调用链深度为 $n$，栈会溢出。 从末尾往前走时，更靠后的差值已经就绪。令 $f[i]$ 为从 $i$ 起的最优得分差，我们从 $i=n-1$ 填到 $0$，再看 $f[0]$ 的正负。 我们定义 $f[i]$ 表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $f[0] \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $f[0] \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。 $f[i]$ 的计算方式如下：
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子堆的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String stoneGameIII(int[] stoneValue) {
                // 双方每次取 1～ 3 堆。枚举整条对局是指数级的，而 n\le 5\times 10^4。 当前玩家要最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。从下标 i 出发的差值只依赖 i+1、 i+2 与 i+3 三个更靠后的起点。 按这个递推搜索时仍会先调用下一堆再返回，调用链深度为 n，栈会溢出。 从末尾往前走时，更靠后的差值已经就绪。令 f[i] 为从 i 起的最优得分差，我们从 i=n-1 填到 0，再看 f[0] 的正负。
                int n = stoneValue.length;
                int[] f = new int[n + 1];
                for (int i = n - 1; i >= 0; --i) {
                    int ans = Integer.MIN_VALUE;
                    int s = 0;
                    for (int j = i; j < i + 3 && j < n; ++j) {
                        s += stoneValue[j];
                        ans = Math.max(ans, s - f[j + 1]);
                    }
                    f[i] = ans;
                }
                int res = f[0];
                if (res == 0) {
                    return "Tie";
                }
                return res > 0 ? "Alice" : "Bob";
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下) - I
     * Alice and Bob take turns picking `1`, `2`, or `3` stones from the front. Both play optimally: Alice maximizes her score while Bob minimizes Alice's score. We track the score difference (Alice minus Bob) throughout the game. At each state, we know whose turn it is and the current position. Alice adds stone values to the running score, while Bob subtracts them. The final result tells us who wins based on whether the differenc…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-iii.md
     */
    public static class Method3 {
        public static class Solution {
            private Integer[][] dp;
            private int n;

            public String stoneGameIII(int[] stoneValue) {
                n = stoneValue.length;
                dp = new Integer[n][2];

                int result = dfs(0, 1, stoneValue);
                if (result == 0) return "Tie";
                return result > 0 ? "Alice" : "Bob";
            }

            private int dfs(int i, int alice, int[] stoneValue) {
                if (i >= n) return 0;
                if (dp[i][alice] != null) return dp[i][alice];

                int res = alice == 1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                int score = 0;
                for (int j = i; j < Math.min(i + 3, n); j++) {
                    if (alice == 1) {
                        score += stoneValue[j];
                        res = Math.max(res, score + dfs(j + 1, 0, stoneValue));
                    } else {
                        score -= stoneValue[j];
                        res = Math.min(res, score + dfs(j + 1, 1, stoneValue));
                    }
                }

                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[i][alice] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1406, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1406,\"name\":\"stoneGameIII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,7]],\"expected\":\"Bob\"},{\"inputs\":[[1,2,3,-9]],\"expected\":\"Alice\"},{\"inputs\":[[1,2,3,6]],\"expected\":\"Tie\"}]}";
}
