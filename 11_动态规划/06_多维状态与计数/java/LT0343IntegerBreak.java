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
 * LeetCode 343 · 整数拆分 / Integer Break · Medium
 * 配套笔记  ../LT_0343_动态规划_整数拆分.md
 * 必须拆出至少两项，比较继续拆与不再拆。
 * 手算样例 1（参数列表 → 参考结果）  [2] → 1
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #480
 * https://leetcode.cn/problems/integer-break/
 * 动态规划、数学、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0343.Integer%20Break/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/integer-break.md
 */
public class LT0343IntegerBreak {
    public int integerBreak(int n) {
        return new Method1.Solution().integerBreak(n);
    }

    public int integerBreakV2(int n) {
        return new Method2.Solution().integerBreak(n);
    }

    public int integerBreakV3(int n) {
        return new Method3.Solution().integerBreak(n);
    }

    /**
     * 解法 1 · 动态规划
     * 把 $n$ 拆成至少两个正整数使乘积最大。枚举有序拆分过多。最后一段为 $j$ 时，其余部分可不再拆或取已算最优。 $f[i]=max_j max(f[i-j]· j,\,(i-j)· j)$。 $f[1]=1$，按 $i$ 递增填表，答案 $f[n]$。 $n≤ 58$ 时 $O(n^2)$ 足够。 我们定义 $f[i]$ 表示正整数 $i$ 拆分后能获得的最大乘积，初始时 $f[1] = 1$。答案即为 $f[n]$。 考虑 $i$ 最后拆分出的数字 $j$，其中 $j \in [1, i)$。对于 $i$ 拆分出的数字 $j$，有两种情况： 1. 将 $i$ 拆分成 $i - j$ 和 $j$ 的和，不继续拆分，此时乘积为 $(i - j) × j$； 2. 将 $i$ 拆分成 $i - j$ 和 $j$ 的和，继续拆分，此时乘积为 $f[i - j] × j$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为给定的正整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0343.Integer%20Break/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int integerBreak(int n) {
                // 把 n 拆成至少两个正整数使乘积最大。枚举有序拆分过多。最后一段为 j 时，其余部分可不再拆或取已算最优。 f[i]=\max_j \max(f[i-j]\cdot j,\,(i-j)\cdot j)。 f[1]=1，按 i 递增填表，答案 f[n]。 n\le 58 时 O(n^2) 足够。
                int[] f = new int[n + 1];
                f[1] = 1;
                for (int i = 2; i <= n; ++i) {
                    for (int j = 1; j < i; ++j) {
                        // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i] = Math.max(Math.max(f[i], f[i - j] * j), (i - j) * j);
                    }
                }
                // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 方法一给出数值，未解释最优拆法。当 $n≥ 4$ 时应尽量拆出 $3$；余数为 $1$ 时改用 $2+2$（避免 $3+1$），余 $2$ 则多一个 $2$。 $n<4$ 只能拆成 $n-1$。闭式 $O(1)$。 当 $n \lt 4$ 时，由于题目要求至少拆分成两个整数，因此 $n - 1$ 是最大乘积。当 $n ≥ 4$ 时，我们尽可能多地拆分 $3$，当剩下的最后一段为 $4$ 时，我们将其拆分为 $2 + 2$，这样乘积最大。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0343.Integer%20Break/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int integerBreak(int n) {
                // 方法一给出数值，未解释最优拆法。当 n\ge 4 时应尽量拆出 3；余数为 1 时改用 2+2（避免 3+1），余 2 则多一个 2。 n<4 只能拆成 n-1。闭式 O(1)。
                // 边界自测  令 n 恰好等于 4，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n < 4) {
                    return n - 1;
                }
                if (n % 3 == 0) {
                    return (int) Math.pow(3, n / 3);
                }
                if (n % 3 == 1) {
                    return (int) Math.pow(3, n / 3 - 1) * 4;
                }
                return (int) Math.pow(3, n / 3) * 2;
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 以 dfs(n, n - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Instead of trying all pairs of splits, we can think of this as a bounded knapsack problem where we repeatedly subtract values from the number. We pick a value `i` (from 1 to n-1) and multiply it with the optimal product of the remaining. By allowing repeated use of the same value, we explore all combinations more efficiently.
     * 时间: O(n ^ 2) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/integer-break.md
     */
    public static class Method3 {
        public static class Solution {
            public int integerBreak(int n) {
                return dfs(n, n - 1);
            }

            private int dfs(int num, int i) {
                if (Math.min(num, i) == 0) {
                    return 1;
                }

                if (i > num) {
                    return dfs(num, num);
                }

                return Math.max(i * dfs(num - i, i), dfs(num, i - 1));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(343, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":343,\"name\":\"integerBreak\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":1},{\"inputs\":[10],\"expected\":36}]}";
}
