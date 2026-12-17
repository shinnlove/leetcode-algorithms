package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 956 · 最高的广告牌 / Tallest Billboard · Hard
 * 配套笔记  ../LT_0956_动态规划_最高的广告牌.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,6]] → 6
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1894
 * https://leetcode.cn/problems/tallest-billboard/
 * 记忆化搜索、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
 */
public class LT0956TallestBillboard {
    public int tallestBillboard(int[] rods) {
        return new Method1.Solution().tallestBillboard(rods);
    }

    public int tallestBillboardV2(int[] rods) {
        return new Method2.Solution().tallestBillboard(rods);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 三分配钢筋：左柱、右柱或丢弃，使两柱等高且尽量高。 $n$ 不大但子集和较大，枚举 $3^n$ 不可行。状态只需“用到第 $i$ 根、当前高度差 $j$”的最大共同高度。三选一转移，差为 $0$ 时即为可行高度。记忆化避免重复。
     * 时间复杂度 O(n × S)，空间复杂度 O(n × S)。其中 n 和 S 分别为 rods 的长度和 rods 中所有元素的和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[][] f;
            private int[] rods;
            private int n;

            public int tallestBillboard(int[] rods) {
                int s = 0;
                for (int x : rods) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                n = rods.length;
                this.rods = rods;
                f = new Integer[n][s + 1];
                return dfs(0, 0);
            }

            private int dfs(int i, int j) {
                if (i >= n) {
                    return j == 0 ? 0 : -(1 << 30);
                }
                if (f[i][j] != null) {
                    // 2. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                int ans = Math.max(dfs(i + 1, j), dfs(i + 1, j + rods[i]));
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, dfs(i + 1, Math.abs(rods[i] - j)) + Math.min(j, rods[i]));
                return f[i][j] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 搜索可改成自底向上： $f[i][j]$ 为前 $i$ 根、高度差 $j$ 的最大共同高度。转移与搜索相同，避免递归常数，答案为 $f[n][0]$。
     * 时间复杂度 O(n × S)，空间复杂度 O(n × S)。其中 n 和 S 分别为 rods 的长度和 rods 中所有元素的和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int tallestBillboard(int[] rods) {
                int n = rods.length;
                int s = 0;
                for (int x : rods) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                int[][] f = new int[n + 1][s + 1];
                for (var e : f) {
                    Arrays.fill(e, -(1 << 30));
                }
                f[0][0] = 0;
                for (int i = 1, t = 0; i <= n; ++i) {
                    int x = rods[i - 1];
                    t += x;
                    for (int j = 0; j <= t; ++j) {
                        f[i][j] = f[i - 1][j];
                        if (j >= x) {
                            // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.max(f[i][j], f[i - 1][j - x]);
                        }
                        if (j + x <= t) {
                            f[i][j] = Math.max(f[i][j], f[i - 1][j + x] + x);
                        }
                        if (j < x) {
                            f[i][j] = Math.max(f[i][j], f[i - 1][x - j] + x - j);
                        }
                    }
                }
                // 3. 需要交出的状态是 f[n][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n][0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(956, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":956,\"name\":\"tallestBillboard\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,6]],\"expected\":6},{\"inputs\":[[1,2,3,4,5,6]],\"expected\":10},{\"inputs\":[[1,2]],\"expected\":0}]}";
}
