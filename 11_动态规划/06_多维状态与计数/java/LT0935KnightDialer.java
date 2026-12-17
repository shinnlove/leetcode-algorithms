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
 * LeetCode 935 · 骑士拨号器 / Knight Dialer · Medium
 * 配套笔记  ../LT_0935_动态规划_骑士拨号器.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → 10
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #850
 * https://leetcode.cn/problems/knight-dialer/
 * 递推、矩阵快速幂加速递推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
 */
public class LT0935KnightDialer {
    public int knightDialer(int n) {
        return new Method1.Solution().knightDialer(n);
    }

    public int knightDialerV2(int n) {
        return new Method2.Solution().knightDialer(n);
    }

    /**
     * 解法 1 · 递推
     * 骑士在电话键盘上跳 $n-1$ 步， $n≤ 5000$。每格的前驱固定，长度为 $i$ 且落在数字 $d$ 的方案只依赖上一跳的前驱。用长度为 $10$ 的数组递推 $n-1$ 轮，最后求和取模。 根据题目描述，我们需要计算出长度为 $n$ 的不同电话号码的数量。其中，每个数字的上一个数字只有固定的几个，我们可以列出每个数字的上一个数字： | 当前数字 | 上一个数字 | | -------- | ---------- | | 0 | 4, 6 | | 1 | 6, 8 | | 2 | 7, 9 | | 3 | 4, 8 | | 4 | 0, 3, 9 | | 5 | | | 6 | 0, 1, 7 | | 7 | 2, 6 | | 8 | 1, 3 | | 9 | 2, 4 | 我们可以通过递推的方式，计算出长度为 $n$ 的不同电话号码的数量。设 $f[i]$ 表示长度为 $i$ 的不同电话号码的数量，初始时 $f[1] = 1$。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为电话号码的长度，而 \Sigma 为数字集合，本题中 ／\Sigma／ = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int knightDialer(int n) {
                // 骑士在电话键盘上跳 n-1 步， n\le 5000。每格的前驱固定，长度为 i 且落在数字 d 的方案只依赖上一跳的前驱。用长度为 10 的数组递推 n-1 轮，最后求和取模。
                final int mod = (int) 1e9 + 7;
                long[] f = new long[10];
                Arrays.fill(f, 1);
                while (--n > 0) {
                    long[] g = new long[10];
                    g[0] = (f[4] + f[6]) % mod;
                    g[1] = (f[6] + f[8]) % mod;
                    g[2] = (f[7] + f[9]) % mod;
                    g[3] = (f[4] + f[8]) % mod;
                    g[4] = (f[0] + f[3] + f[9]) % mod;
                    g[6] = (f[0] + f[1] + f[7]) % mod;
                    g[7] = (f[2] + f[6]) % mod;
                    g[8] = (f[1] + f[3]) % mod;
                    g[9] = (f[2] + f[4]) % mod;
                    f = g;
                }
                return (int) (Arrays.stream(f).sum() % mod);
            }
        }
    }

    /**
     * 解法 2 · 矩阵快速幂加速递推
     * 方法一为线性于 $n$ 的递推。该转移是常系数线性，可写成 $10× 10$ 矩阵，用快速幂在 $O(log n)$ 次矩阵乘内得到 $T(n)$。 我们假设 $T(n)$ 表示一个 $1 × 10$ 的矩阵 $\begin{bmatrix} F_0 & F_1 & F_2 … F_9 \end{bmatrix}$，其中 $F_i$ 表示第 $i$ 个电话号码的数量。我们希望根据 $T(n - 1)$ 推出 $T(n)$。
     * 我们定义初始矩阵 res = \begin{bmatrix} 1 & 1 & 1 … 1 \end{bmatrix}，与 n - 1 个 base 矩阵相乘，即可得到 T(n)。最后，我们将 T(n) 中所有元素相加，取模 10^9 + 7，即为答案。求 base^{n - 1}，可以通过矩阵快速幂的方式，时间复杂度为 O(log n)。 时间复杂度 O(log n)，空间复杂度 O(／\Sigma／^2)。其中 \Sigma 为数字集合，本题中 ／\Sigma／ = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
     */
    public static class Method2 {
        public static class Solution {
            private final int mod = (int) 1e9 + 7;
            private final int[][] base = {{0, 0, 0, 0, 1, 0, 1, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 1, 0, 1, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 0, 1}, {0, 0, 0, 0, 1, 0, 0, 0, 1, 0},
                {1, 0, 0, 1, 0, 0, 0, 0, 0, 1}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {1, 1, 0, 0, 0, 0, 0, 1, 0, 0}, {0, 0, 1, 0, 0, 0, 1, 0, 0, 0},
                {0, 1, 0, 1, 0, 0, 0, 0, 0, 0}, {0, 0, 1, 0, 1, 0, 0, 0, 0, 0}};

            public int knightDialer(int n) {
                // 方法一为线性于 n 的递推。该转移是常系数线性，可写成 10\times 10 矩阵，用快速幂在 O(\log n) 次矩阵乘内得到 T(n)。
                int[][] res = pow(base, n - 1);
                int ans = 0;
                for (int x : res[0]) {
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3 → 4。
                    ans = (ans + x) % mod;
                }
                return ans;
            }

            private int[][] mul(int[][] a, int[][] b) {
                int m = a.length, n = b[0].length;
                int[][] c = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        for (int k = 0; k < b.length; ++k) {
                            c[i][j] = (int) ((c[i][j] + 1L * a[i][k] * b[k][j] % mod) % mod);
                        }
                    }
                }
                return c;
            }

            private int[][] pow(int[][] a, int n) {
                int[][] res = new int[1][a.length];
                Arrays.fill(res[0], 1);
                // 2. 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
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

    public static void main(String[] args) {
        ExampleRunner.run(935, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":935,\"name\":\"knightDialer\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":10},{\"inputs\":[2],\"expected\":20},{\"inputs\":[3131],\"expected\":136006598}]}";
}
