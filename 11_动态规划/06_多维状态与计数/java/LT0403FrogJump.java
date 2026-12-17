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
 * LeetCode 403 · 青蛙过河 / Frog Jump · Hard
 * 配套笔记  ../LT_0403_动态规划_青蛙过河.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,3,5,6,8,12,17]] → true
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #549
 * https://leetcode.cn/problems/frog-jump/
 * 哈希表 + 记忆化搜索、动态规划、Jump to
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/403.%20Frog%20Jump
 */
public class LT0403FrogJump {
    public boolean canCross(int[] stones) {
        return new Method1.Solution().canCross(stones);
    }

    public boolean canCrossV2(int[] stones) {
        return new Method2.Solution().canCross(stones);
    }

    public boolean canCrossV3(int[] stones) {
        return new Method3.Solution().canCross(stones);
    }

    /**
     * 解法 1 · 哈希表 + 记忆化搜索
     * 从每个石子尝试步长 $k-1,k,k+1$，同一「石子 + 上一步距」会被反复走到。 $n≤ 1100$，状态 $(i,k)$ 至多 $O(n^2)$ 个。 用哈希表把坐标映射到下标，记忆化 $dfs(i,k)$，只向确实存在的下一石子扩展。先建 $pos$，落点查询才是常数时间。 我们用哈希表 $pos$ 记录每个石子的下标，接下来设计一个函数 $dfs(i, k)$，表示青蛙从第 $i$ 个石子跳跃且上一次跳跃距离为 $k$，如果青蛙能够到达终点，那么函数返回 `true`，否则返回 `false`。 函数 $dfs(i, k)$ 的计算过程如下： 如果 $i$ 是最后一个石子的下标，那么青蛙已经到达终点，返回 `true`； 否则，我们需要枚举青蛙接下来的跳跃距离 $j$，其中 $j \in [k-1, k, k+1]$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Boolean[][] f;
            private Map<Integer, Integer> pos = new HashMap<>();
            private int[] stones;
            private int n;

            public boolean canCross(int[] stones) {
                // 从每个石子尝试步长 k-1,k,k+1，同一「石子 + 上一步距」会被反复走到。 n\le 1100，状态 (i,k) 至多 O(n^2) 个。 用哈希表把坐标映射到下标，记忆化 dfs(i,k)，只向确实存在的下一石子扩展。先建 pos，落点查询才是常数时间。
                n = stones.length;
                f = new Boolean[n][n];
                this.stones = stones;
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 pos 的变化（节选）  {0:0} → {0:0,1:1} → {0:0,1:1,3:2} → {0:0,1:1,3:2,5:3}。
                    pos.put(stones[i], i);
                }
                return dfs(0, 0);
            }

            private boolean dfs(int i, int k) {
                if (i == n - 1) {
                    return true;
                }
                if (f[i][k] != null) {
                    // 2. 需要交出的状态是 f[i][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][k];
                }
                for (int j = k - 1; j <= k + 1; ++j) {
                    if (j > 0) {
                        int h = stones[i] + j;
                        if (pos.containsKey(h) && dfs(pos.get(h), j)) {
                            return f[i][k] = true;
                        }
                    }
                }
                return f[i][k] = false;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一的递归深度随路径增长。改为 $f[i][k]$ 表示能否以步长 $k$ 落到第 $i$ 块石子，由更早的 $j$ 转移， $k=stones[i]-stones[j]$。 若 $k-1>j$，更远的 $j$ 步长更大而中间石子更少，可以提前结束内层循环。自底向上填表，避免递归栈。 我们定义 $f[i][k]$ 表示青蛙能否达到「现在所处的石子编号」为 $i$，「上一次跳跃距离」为 $k$ 的状态。初始时 $f[0][0] = true$，其余均为 `false`。 考虑 $f[i]$，我们可以枚举上一块石子的编号 $j$，那么上一次跳跃的距离 $k=stones[i]-stones[j]$。如果 $k-1 \gt j$，那么青蛙无法从第 $j$ 块石子跳跃到第 $i$ 块石子，我们可以直接跳过这种情况。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canCross(int[] stones) {
                // 方法一的递归深度随路径增长。改为 f[i][k] 表示能否以步长 k 落到第 i 块石子，由更早的 j 转移， k=stones[i]-stones[j]。 若 k-1>j，更远的 j 步长更大而中间石子更少，可以提前结束内层循环。自底向上填表，避免递归栈。
                int n = stones.length;
                boolean[][] f = new boolean[n][n];
                f[0][0] = true;
                for (int i = 1; i < n; ++i) {
                    for (int j = i - 1; j >= 0; --j) {
                        int k = stones[i] - stones[j];
                        if (k - 1 > j) {
                            break;
                        }
                        f[i][k] = f[j][k - 1] || f[j][k] || f[j][k + 1];
                        if (i == n - 1 && f[i][k]) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · Jump to
     * 推演 dp[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 时间 O(n^2)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/403.%20Frog%20Jump
     */
    public static class Method3 {
        public static class Solution {
          public boolean canCross(int[] stones) {
            final int n = stones.length;
            // dp[i][j] := 1 if a frog can make a size j jump from stones[i]
            int[][] dp = new int[n][n + 1];
            dp[0][1] = 1;

            for (int i = 1; i < n; ++i)
              for (int j = 0; j < i; ++j) {
                final int k = stones[i] - stones[j];
                if (k <= n && dp[j][k] == 1) {
                  dp[i][k - 1] = 1;
                  dp[i][k] = 1;
                  dp[i][k + 1] = 1;
                }
              }

            return Arrays.stream(dp[n - 1]).anyMatch(a -> a == 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(403, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":403,\"name\":\"canCross\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,3,5,6,8,12,17]],\"expected\":true},{\"inputs\":[[0,1,2,3,4,8,9,11]],\"expected\":false}]}";
}
