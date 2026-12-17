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
 * LeetCode 746 · 使用最小花费爬楼梯 / Min Cost Climbing Stairs · Easy
 * 配套笔记  ../LT_0746_动态规划_使用最小花费爬楼梯.md
 * 到达当前位置的最小成本，可从前一或前二位置转移。
 * 手算样例 1（参数列表 → 参考结果）  [[10,15,20]] → 15
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #168
 * https://leetcode.cn/problems/min-cost-climbing-stairs/
 * 记忆化搜索、动态规划、动态规划（空间优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0746.Min%20Cost%20Climbing%20Stairs/README.md
 */
public class LT0746MinCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost) {
        return new Method1.Solution().minCostClimbingStairs(cost);
    }

    public int minCostClimbingStairsV2(int[] cost) {
        return new Method2.Solution().minCostClimbingStairs(cost);
    }

    public int minCostClimbingStairsV3(int[] cost) {
        return new Method3.Solution().minCostClimbingStairs(cost);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 可从下标 $0$ 或 $1$ 出发，每步跨一或两级并支付当前阶费用。 $n≤ 1000$，朴素递归会重复计算同一台阶。 从 $i$ 出发的最小花费只依赖 $i+1$ 与 $i+2$，越过顶端代价为 $0$。记忆化后每个下标算一次。 答案为 $min(dfs(0), dfs(1))$。时间与空间 $O(n)$。 我们设计一个函数 $dfs(i)$，表示从第 $i$ 个阶梯开始爬楼梯所需要的最小花费。那么答案为 $min(dfs(0), dfs(1))$。 函数 $dfs(i)$ 的执行过程如下： - 如果 $i ≥ len(cost)$，表示当前位置已经超过了楼梯顶部，不需要再爬楼梯，返回 $0$； - 否则，我们可以选择爬 $1$ 级楼梯，花费为 $cost[i]$，然后递归调用 $dfs(i + 1)$；也可以选择爬 $2$ 级楼梯，花费为 $cost[i]$，然后递归调用 $dfs(i + 2)$； - 返回两种方案中的最小花费。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 cost 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0746.Min%20Cost%20Climbing%20Stairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[] f;
            private int[] cost;

            public int minCostClimbingStairs(int[] cost) {
                this.cost = cost;
                f = new Integer[cost.length];
                return Math.min(dfs(0), dfs(1));
            }

            private int dfs(int i) {
                if (i >= cost.length) {
                    return 0;
                }
                if (f[i] == null) {
                    // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = cost[i] + Math.min(dfs(i + 1), dfs(i + 2));
                }
                // 2. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i];
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 方法一已经从楼顶向下填好离开每一级的花费。这里的 $f[i]$ 改成到达位置 $i$ 的最小花费，只依赖 $i-1$ 与 $i-2$，因此按 $i$ 从小到大填写， $f[n]$ 就是楼顶。 我们定义 $f[i]$ 表示到达第 $i$ 个阶梯所需要的最小花费，初始时 $f[0] = f[1] = 0$，答案即为 $f[n]$。 当 $i ≥ 2$ 时，我们可以从第 $i - 1$ 个阶梯使用 $1$ 步直接到达第 $i$ 个阶梯，或者从第 $i - 2$ 个阶梯使用 $2$ 步到达第 $i$ 个阶梯，因此我们有状态转移方程： $$ f[i] = min(f[i - 1] + cost[i - 1], f[i - 2] + cost[i - 2]) $$ 最终的答案即为 $f[n]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 cost 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0746.Min%20Cost%20Climbing%20Stairs/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minCostClimbingStairs(int[] cost) {
                int n = cost.length;
                int[] f = new int[n + 1];
                for (int i = 2; i <= n; ++i) {
                    // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.min(f[i - 2] + cost[i - 2], f[i - 1] + cost[i - 1]);
                }
                // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 3 · 动态规划（空间优化）
     * $f[i]$ 只依赖前两项，两个变量滚动即可，空间 $O(1)$。
     * 我们注意到，状态转移方程中的 f[i] 只和 f[i - 1] 与 f[i - 2] 有关，因此我们可以使用两个变量 f 和 g 交替地记录 f[i - 2] 和 f[i - 1] 的值，这样空间复杂度可以优化到 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0746.Min%20Cost%20Climbing%20Stairs/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minCostClimbingStairs(int[] cost) {
                int f = 0, g = 0;
                for (int i = 2; i <= cost.length; ++i) {
                    // 样例 1 中，观察本行执行后 gg 的变化（节选）  10 → 15。
                    int gg = Math.min(f + cost[i - 2], g + cost[i - 1]);
                    f = g;
                    g = gg;
                }
                return g;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(746, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":746,\"name\":\"minCostClimbingStairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,15,20]],\"expected\":15},{\"inputs\":[[1,100,1,1,1,100,1,1,100,1]],\"expected\":6}]}";
}
