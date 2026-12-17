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
 * LeetCode 70 · 爬楼梯 / Climbing Stairs · Easy
 * 配套笔记  ../LT_0070_动态规划_爬楼梯.md
 * 手算样例 1（参数列表 → 参考结果）  [2] → 2
 * 自测  最后一步只可能跨 1 或 2 阶。两种落脚点不同，计数时可以直接相加。
 * 11_动态规划 / 01_线性递推 · 全局 #36
 * https://leetcode.cn/problems/climbing-stairs/
 * 递推、矩阵快速幂加速递推、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0070.Climbing%20Stairs/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/climbing-stairs.md
 */
public class LT0070ClimbingStairs {
    public int climbStairs(int n) {
        return new Method1.Solution().climbStairs(n);
    }

    public int climbStairsV2(int n) {
        return new Method2.Solution().climbStairs(n);
    }

    public int climbStairsV3(int n) {
        return new Method3.Solution().climbStairs(n);
    }

    /**
     * 解法 1 · 递推
     * 到达第 $n$ 阶的最后一步只能是爬 $1$ 阶或 $2$ 阶，因此方案数满足 $f(n) = f(n-1) + f(n-2)$。若直接按此递归， $n ≤ 45$ 时同一子问题会被反复展开，时间无法接受。 这与斐波那契数列相同，自底向上递推即可避免重复计算。 $f[i]$ 只依赖于前两项，用两个变量滚动维护，即可在 $O(n)$ 时间、 $O(1)$ 额外空间内得到答案。 我们定义 $f[i]$ 表示爬到第 $i$ 阶楼梯的方法数，那么 $f[i]$ 可以由 $f[i - 1]$ 和 $f[i - 2]$ 转移而来，即： $$ f[i] = f[i - 1] + f[i - 2] $$ 初始条件为 $f[0] = 1$， $f[1] = 1$，即爬到第 0 阶楼梯的方法数为 1，爬到第 1 阶楼梯的方法数也为 1。 答案即为 $f[n]$。
     * 由于 f[i] 只与 f[i - 1] 和 f[i - 2] 有关，因此我们可以只用两个变量 a 和 b 来维护当前的方法数，空间复杂度降低为 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0070.Climbing%20Stairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int climbStairs(int n) {
                int a = 0, b = 1;
                for (int i = 0; i < n; ++i) {
                    int c = a + b;
                    a = b;
                    b = c;
                }
                return b;
            }
        }
    }

    /**
     * 解法 2 · 矩阵快速幂加速递推
     * 方法一已经是 $O(n)$，对本题 $n ≤ 45$ 足够，但线性递推在 $n$ 更大时仍偏慢。 线性齐次递推可以写成矩阵乘法： $F_n$ 由 $F_{n-1}$ 乘上固定的 $2 × 2$ 转移矩阵得到。矩阵快速幂把 $n$ 次转移压到 $O(log n)$，常数略大，适合需要加速同一递推的场景。 我们设 $Fib(n)$ 表示一个 $1 × 2$ 的矩阵 $\begin{bmatrix} F_n & F_{n - 1} \end{bmatrix}$，其中 $F_n$ 和 $F_{n - 1}$ 分别是第 $n$ 个和第 $n - 1$ 个斐波那契数。 我们希望根据 $Fib(n-1) = \begin{bmatrix} F_{n - 1} & F_{n - 2} \end{bmatrix}$ 推出 $Fib(n)$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0070.Climbing%20Stairs/README.md
     */
    public static class Method2 {
        public static class Solution {
            private final int[][] a = {{1, 1}, {1, 0}};

            public int climbStairs(int n) {
                return pow(a, n - 1)[0][0];
            }

            private int[][] mul(int[][] a, int[][] b) {
                int m = a.length, n = b[0].length;
                int[][] c = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k = 0; k < a[0].length; ++k) {
                            c[i][j] += a[i][k] * b[k][j];
                        }
                    }
                }
                return c;
            }

            private int[][] pow(int[][] a, int n) {
                int[][] res = {{1, 1}, {0, 0}};
                // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    if ((n & 1) == 1) {
                        res = mul(res, a);
                    }
                    n >>= 1;
                    a = mul(a, a);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(n, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * At every step, you have two choices: - climb 1 step - climb 2 steps So from any step `i`, the number of ways to reach the top is: - ways from `i + 1` - plus ways from `i + 2` This naturally forms a binary recursion tree where we try all possible paths. - If we land exactly on step `n`, that path counts as 1 valid way - If we cross `n`, it’s an invalid path This is a classic example of exploring all possibilities using recur…
     * 时间: O(2 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/climbing-stairs.md
     */
    public static class Method3 {
        public static class Solution {
            public int climbStairs(int n) {
                return dfs(n, 0);
            }

            public int dfs(int n, int i) {
                if (i >= n) return i == n ? 1 : 0;
                return dfs(n, i + 1) + dfs(n, i + 2);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(70, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":70,\"name\":\"climbStairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":2},{\"inputs\":[3],\"expected\":3}]}";
}
