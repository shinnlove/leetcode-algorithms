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
 * LeetCode 509 · 斐波那契数 / Fibonacci Number · Easy
 * 配套笔记  ../LT_0509_动态规划_斐波那契数.md
 * 相同递推但初值定义不同。
 * 手算样例 1（参数列表 → 参考结果）  [2] → 1
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #307
 * https://leetcode.cn/problems/fibonacci-number/
 * 递推、矩阵快速幂加速递推、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0509.Fibonacci%20Number/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/509.%20Fibonacci%20Number
 */
public class LT0509FibonacciNumber {
    public int fib(int n) {
        return new Method1.Solution().fib(n);
    }

    public int fibV2(int n) {
        return new Method2.Solution().fib(n);
    }

    public int fibV3(int n) {
        return new Method3.Solution().fib(n);
    }

    /**
     * 解法 1 · 递推
     * 斐波那契满足 $F_n = F_{n-1} + F_{n-2}$。直接递归会重复计算同一子问题； $n ≤ 30$ 虽小，仍宜改成递推。 用两个变量滚动保存相邻两项，迭代 $n$ 次即可得到 $F_n$，时间和空间均为线性与常数。 我们定义两个变量 $a$ 和 $b$，初始时 $a = 0$, $b = 1$。 接下来，我们进行 $n$ 次循环，每次循环中，我们将 $a$ 和 $b$ 的值分别更新为 $b$ 和 $a + b$。 最后，返回 $a$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为题目给定的整数 n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0509.Fibonacci%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int fib(int n) {
                int a = 0, b = 1;
                while (n-- > 0) {
                    int c = a + b;
                    a = b;
                    b = c;
                }
                return a;
            }
        }
    }

    /**
     * 解法 2 · 矩阵快速幂加速递推
     * 方法一已是 $O(n)$，对本题足够，但同一线性递推在 $n$ 更大时仍想压到对数级。 $F_n$ 可由固定的 $2 × 2$ 转移矩阵连乘得到。矩阵快速幂把 $n$ 次转移降为 $O(log n)$ 次乘法，常数略大，适合需要加速同一递推的场景。 我们设 $Fib(n)$ 表示一个 $1 × 2$ 的矩阵 $\begin{bmatrix} F_n & F_{n - 1} \end{bmatrix}$，其中 $F_n$ 和 $F_{n - 1}$ 分别是第 $n$ 个和第 $n - 1$ 个斐波那契数。 我们希望根据 $Fib(n - 1) = \begin{bmatrix} F_{n - 1} & F_{n - 2} \end{bmatrix}$ 推出 $Fib(n)$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0509.Fibonacci%20Number/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int fib(int n) {
                int[][] a = {{1, 1}, {1, 0}};
                return pow(a, n)[0][1];
            }

            private int[][] mul(int[][] a, int[][] b) {
                int m = a.length, n = b[0].length;
                int[][] c = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k = 0; k < b.length; ++k) {
                            c[i][j] = c[i][j] + a[i][k] * b[k][j];
                        }
                    }
                }
                return c;
            }

            private int[][] pow(int[][] a, int n) {
                int[][] res = {{1, 0}};
                // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n > 0) {
                    if ((n & 1) == 1) {
                        res = mul(res, a);
                    }
                    a = mul(a, a);
                    n >>= 1;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/509.%20Fibonacci%20Number
     */
    public static class Method3 {
        public static class Solution {
          public int fib(int n) {
            if (n < 2)
              return n;

            int[] dp = {0, 0, 1};

            for (int i = 2; i <= n; ++i) {
              dp[0] = dp[1];
              dp[1] = dp[2];
              dp[2] = dp[0] + dp[1];
            }

            // 需要交出的状态是 dp[2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[2];
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(509, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":509,\"name\":\"fib\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":1},{\"inputs\":[3],\"expected\":2},{\"inputs\":[4],\"expected\":3}]}";
}
