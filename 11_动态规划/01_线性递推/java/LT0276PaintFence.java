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
 * LeetCode 276 · 栅栏涂色 / Paint Fence · Medium
 * 配套笔记  ../LT_0276_动态规划_栅栏涂色.md
 * 手算样例 1（参数列表 → 参考结果）  [3,2] → 6
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1436
 * https://leetcode.cn/problems/paint-fence/
 * 动态规划、动态规划（空间优化）、自顶向下 动态规划 (递归 + 记忆化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-fence.md
 */
public class LT0276PaintFence {
    public int numWays(int n, int k) {
        return new Method1.Solution().numWays(n, k);
    }

    public int numWaysV2(int n, int k) {
        return new Method2.Solution().numWays(n, k);
    }

    public int numWaysV3(int n, int k) {
        return new Method3.Solution().numWays(n, k);
    }

    /**
     * 解法 1 · 动态规划
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 至多连续两根同色，第 $i$ 根要么与前一根不同色，要么相同但前两根必须不同。 令 $f[i]$ 为末两根不同色的方案， $g[i]$ 为末两根同色： $f[i]=(f[i-1]+g[i-1])(k-1)$， $g[i]=f[i-1]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是栅栏的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numWays(int n, int k) {
                int[] f = new int[n];
                int[] g = new int[n];
                f[0] = k;
                for (int i = 1; i < n; ++i) {
                    f[i] = (f[i - 1] + g[i - 1]) * (k - 1);
                    g[i] = f[i - 1];
                }
                // 需要交出的状态是 f[n - 1] + g[n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n - 1] + g[n - 1];
            }
        }
    }

    /**
     * 解法 2 · 动态规划（空间优化）
     * $f[i],g[i]$ 只依赖前一项，滚动两个变量即可把空间降为常数。
     * 我们发现 f[i] 和 g[i] 只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量 f 和 g 分别记录 f[i - 1] 和 g[i - 1] 的值，从而将空间复杂度优化到 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numWays(int n, int k) {
                int f = k, g = 0;
                for (int i = 1; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ff 的变化（节选）  2 → 4。
                    int ff = (f + g) * (k - 1);
                    g = f;
                    f = ff;
                }
                return f + g;
            }
        }
    }

    /**
     * 解法 3 · 自顶向下 动态规划 (递归 + 记忆化)
     * The constraint is that no more than two consecutive posts can have the same color. For each post, we can either paint it a different color from the previous post, or paint it the same color (but only if the two previous posts are different). This leads to a recurrence: `totalWays(i) = (k - 1) * (totalWays(i - 1) + totalWays(i - 2))`. The first term handles painting post `i` differently from post `i - 1` (k - 1 choices). The…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-fence.md
     */
    public static class Method3 {
        public static class Solution {
            private HashMap<Integer, Integer> memo = new HashMap<Integer, Integer>();

            private int totalWays(int i, int k) {
                if (i == 1) return k;
                if (i == 2) return k * k;

                // Check if we have already calculated totalWays(i)
                if (memo.containsKey(i)) {
                    return memo.get(i);
                }

                // Use the recurrence relation to calculate totalWays(i)
                memo.put(i, (k - 1) * (totalWays(i - 1, k) + totalWays(i - 2, k)));
                return memo.get(i);
            }

            public int numWays(int n, int k) {
                return totalWays(n, k);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(276, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":276,\"name\":\"numWays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,2],\"expected\":6},{\"inputs\":[1,1],\"expected\":1},{\"inputs\":[7,2],\"expected\":42}]}";
}
