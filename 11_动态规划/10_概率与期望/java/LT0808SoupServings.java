package com.shinnlove.springall.algorithm.leetcode.dp_11.probability;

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
 * LeetCode 808 · 分汤 / Soup Servings · Medium
 * 配套笔记  ../LT_0808_动态规划_分汤.md
 * 手算样例 1（参数列表 → 参考结果）  [50] → 0.625
 * 自测  先列出下一步所有可能分支及各自概率，再检查终止状态是否还会产生后续贡献。
 * 11_动态规划 / 10_概率与期望 · 全局 #994
 * https://leetcode.cn/problems/soup-servings/
 * 记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0808.Soup%20Servings/README.md
 */
public class LT0808SoupServings {
    public double soupServings(int n) {
        return new Method1.Solution().soupServings(n);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 四种操作等概率减少汤量，求 A 先倒完的概率（同时倒完计 $1/2$）。 $n$ 可达 $10^9$，按毫升逐步模拟不可行；注意到每次至少减少 $25\,ml$，可把状态缩到 $⌈ n/25⌉$ 的格点。 记忆化搜索 $dfs(i,j)$ 表示剩余 $(i,j)$ 份时的概率，边界按谁先耗尽返回 $1$、 $0$ 或 $1/2$。 $n$ 很大时 A 几乎必然先空，代码在 $n>4800$ 时直接返回 $1$，避免状态爆炸。 在这道题中，由于每次操作都是 $25$ 的倍数，因此，我们可以将每 $25ml$ 的汤视为一份。这样就能将数据规模缩小到 $≤ft ⌈ \frac{n}{25} \right ⌉$。 我们设计一个函数 $dfs(i, j)$，表示当前剩余 $i$ 份汤 $A$ 和 $j$ 份汤 $B$ 的结果概率。
     * 时间复杂度 O(C^2)，空间复杂度 O(C^2)。本题中 C=200。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0808.Soup%20Servings/README.md
     */
    public static class Method1 {
        public static class Solution {
            private double[][] f = new double[200][200];

            public double soupServings(int n) {
                // 四种操作等概率减少汤量，求 A 先倒完的概率（同时倒完计 1/2）。 n 可达 10^9，按毫升逐步模拟不可行；注意到每次至少减少 25\,ml，可把状态缩到 \lceil n/25\rceil 的格点。 记忆化搜索 dfs(i,j) 表示剩余 (i,j) 份时的概率，边界按谁先耗尽返回 1、 0 或 1/2。 n 很大时 A 几乎必然先空，代码在 n>4800 时直接返回 1，避免状态爆炸。
                return n > 4800 ? 1 : dfs((n + 24) / 25, (n + 24) / 25);
            }

            private double dfs(int i, int j) {
                if (i <= 0 && j <= 0) {
                    return 0.5;
                }
                if (i <= 0) {
                    return 1.0;
                }
                if (j <= 0) {
                    return 0;
                }
                if (f[i][j] > 0) {
                    // 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                double ans
                    = 0.25 * (dfs(i - 4, j) + dfs(i - 3, j - 1) + dfs(i - 2, j - 2) + dfs(i - 1, j - 3));
                f[i][j] = ans;
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0808_soup_servings/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public double soupServings(int n) {
                return solve(n);
            }

            private double solve(int n) {
                n = n / 25 + (n % 25 > 0 ? 1 : 0);
                if (n >= 500) {
                    return 1.0;
                }
                return find(n, n, new Double[n + 1][n + 1]);
            }

            private double find(int a, int b, Double[][] mem) {
                if (a <= 0 && b <= 0) {
                    return 0.5;
                } else if (a <= 0) {
                    return 1;
                } else if (b <= 0) {
                    return 0;
                }
                double prob;
                if (mem[a][b] != null) {
                    // 需要交出的状态是 mem[a][b]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return mem[a][b];
                }
                prob = find(a - 4, b, mem);
                prob += find(a - 3, b - 1, mem);
                prob += find(a - 2, b - 2, mem);
                prob += find(a - 1, b - 3, mem);
                mem[a][b] = 0.25 * prob;
                return mem[a][b];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(808, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":808,\"name\":\"soupServings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[50],\"expected\":0.625},{\"inputs\":[100],\"expected\":0.71875}]}";
}
