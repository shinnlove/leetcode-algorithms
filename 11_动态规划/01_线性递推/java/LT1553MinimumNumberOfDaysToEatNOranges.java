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
 * LeetCode 1553 · 吃掉 N 个橘子的最少天数 / Minimum Number of Days to Eat N Oranges · Hard
 * 配套笔记  ../LT_1553_动态规划_吃掉_N_个橘子的最少天数.md
 * 手算样例 1（参数列表 → 参考结果）  [10] → 4
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1701
 * https://leetcode.cn/problems/minimum-number-of-days-to-eat-n-oranges/
 * 记忆化搜索、动态规划 (自顶向下)、贪心 + 动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1553.Minimum%20Number%20of%20Days%20to%20Eat%20N%20Oranges/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-days-to-eat-n-oranges.md
 */
public class LT1553MinimumNumberOfDaysToEatNOranges {
    public int minDays(int n) {
        return new Method1.Solution().minDays(n);
    }

    public int minDaysV2(int n) {
        return new Method2.Solution().minDays(n);
    }

    public int minDaysV3(int n) {
        return new Method3.Solution().minDays(n);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 以 dfs(n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每天可吃 $1$ 个，或在能整除时吃掉一半或三分之二。 $n$ 达 $2× 10^9$，按剩余量递推的数组放不下，一路减一更不可行。 最优策略总是先吃掉 $n\bmod 2$ 或 $n\bmod 3$ 个，以便立刻除以 $2$ 或 $3$。因此 $dfs(n)=1+min(n\bmod 2+dfs(⌊ n/2⌋), n\bmod 3+dfs(⌊ n/3⌋))$。除法使状态沿 $n$ 迅速下降，记忆化后规模约 $O(log^2 n)$。
     * 时间复杂度 O(log^2 n)，空间复杂度 O(log^2 n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1553.Minimum%20Number%20of%20Days%20to%20Eat%20N%20Oranges/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, Integer> f = new HashMap<>();

            public int minDays(int n) {
                return dfs(n);
            }

            private int dfs(int n) {
                if (n < 2) {
                    return n;
                }
                if (f.containsKey(n)) {
                    return f.get(n);
                }
                // 样例 1 中，观察本行执行后 res 的变化（节选）  2 → 4 → 2 → 4。
                int res = 1 + Math.min(n % 2 + dfs(n / 2), n % 3 + dfs(n / 3));
                f.put(n, res);
                return res;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * At each step, we can eat one orange, half the oranges (if divisible by `2`), or two-thirds of the oranges (if divisible by `3`). A naive recursion explores all three options at each state and picks the minimum. The challenge is that `n` can be very large, but memoization helps by caching results for previously computed values. However, this approach still explores too many states because eating one orange at a time creates …
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-days-to-eat-n-oranges.md
     */
    public static class Method2 {
        public static class Solution {
            private Map<Integer, Integer> dp = new HashMap<>();

            public int minDays(int n) {
                return dfs(n);
            }

            private int dfs(int n) {
                if (n == 0) return 0;
                if (dp.containsKey(n)) return dp.get(n);

                int res = 1 + dfs(n - 1);
                // 1. res 是滚动维护的历史最小值。新候选 1 + dfs(n / 3) 不能改进时保留原值。
                if (n % 3 == 0) res = Math.min(res, 1 + dfs(n / 3));
                if (n % 2 == 0) res = Math.min(res, 1 + dfs(n / 2));

                // 2. 样例 1 中，观察本行执行后 dp 的变化（节选）  {1:1} → {1:1,2:2} → {1:1,2:2,3:2} → {1:1,2:2,3:2,4:3}。
                dp.put(n, res);
                return res;
            }
        }
    }

    /**
     * 解法 3 · 贪心 + 动态规划 (自顶向下)
     * The key optimization is recognizing that we should always try to divide rather than subtract one repeatedly. Instead of exploring `n - 1` recursively (which creates exponentially many states), we can directly compute how many subtractions are needed to reach a divisible number. To reach a number divisible by `2`, we need `n % 2` subtractions. To reach a number divisible by `3`, we need `n % 3` subtractions. By adding these …
     * 时间: O(log n) 空间: O(log n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-days-to-eat-n-oranges.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<Integer, Integer> dp = new HashMap<>();

            public int minDays(int n) {
                dp.put(0, 0);
                dp.put(1, 1);
                return dfs(n);
            }

            private int dfs(int n) {
                if (dp.containsKey(n)) return dp.get(n);

                int res = 1 + (n % 2) + dfs(n / 2);
                // 1. res 是滚动维护的历史最小值。新候选 1 + (n % 3) + dfs(n / 3) 不能改进时保留原值。
                res = Math.min(res, 1 + (n % 3) + dfs(n / 3));

                // 2. 样例 1 中，观察本行执行后 dp 的变化（节选）  {0:0,1:1,2:2} → {0:0,1:1,2:2,5:4}。
                dp.put(n, res);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1553, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1553,\"name\":\"minDays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10],\"expected\":4},{\"inputs\":[6],\"expected\":3},{\"inputs\":[1],\"expected\":1},{\"inputs\":[56],\"expected\":6}]}";
}
