package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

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
 * LeetCode 377 · 组合总和 Ⅳ / Combination Sum IV · Medium
 * 配套笔记  ../LT_0377_动态规划_组合总和_Ⅳ.md
 * 求排列数，总金额在外层让不同顺序分别计数。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],4] → 7
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #448
 * https://leetcode.cn/problems/combination-sum-iv/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0377.Combination%20Sum%20IV/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-sum-iv.md
 */
public class LT0377CombinationSumIV {
    public int combinationSum4(int[] nums, int target) {
        return new Method1.Solution().combinationSum4(nums, target);
    }

    public int combinationSum4V2(int[] nums, int target) {
        return new Method2.Solution().combinationSum4(nums, target);
    }

    public int combinationSum4V3(int[] nums, int target) {
        return new Method3.Solution().combinationSum4(nums, target);
    }

    /**
     * 解法 1 · 动态规划
     * 排列（顺序不同算不同）凑出 $target$ 的方案数。若按组合背包外层物品，会漏掉不同顺序。须先枚举和、再枚举末项。 $f[i]$ 为和为 $i$ 的排列数， $f[0]=1$。对每个 $i$ 枚举 $x$，若 $i≥ x$ 则加上 $f[i-x]$。与 322 同形，目标从最少枚数改为计数。 我们定义 $f[i]$ 表示总和为 $i$ 的元素组合的个数，初始时 $f[0] = 1$，其余 $f[i] = 0$。最终答案即为 $f[target]$。 对于 $f[i]$，我们可以枚举数组中的每个元素 $x$，如果 $i ≥ x$，则 $f[i] = f[i] + f[i - x]$。 最后返回 $f[target]$ 即可。
     * 时间复杂度 O(n target)，空间复杂度 O(target)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0377.Combination%20Sum%20IV/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int combinationSum4(int[] nums, int target) {
                // 排列（顺序不同算不同）凑出 target 的方案数。若按组合背包外层物品，会漏掉不同顺序。须先枚举和、再枚举末项。 f[i] 为和为 i 的排列数， f[0]=1。对每个 i 枚举 x，若 i\ge x 则加上 f[i-x]。与 322 同形，目标从最少枚数改为计数。
                int[] f = new int[target + 1];
                f[0] = 1;
                for (int i = 1; i <= target; ++i) {
                    for (int x : nums) {
                        if (i >= x) {
                            f[i] += f[i - x];
                        }
                    }
                }
                // 需要交出的状态是 f[target]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[target];
            }
        }
    }

    /**
     * 解法 2 · 递归
     * We need to count all possible combinations (with different orderings counted separately) that sum to the target. At each step, we can pick any number from the array and subtract it from our remaining sum. This naturally leads to a recursive approach where we try every number at each position.
     * 时间: O(n ^ t) 空间: O(t)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-sum-iv.md
     */
    public static class Method2 {
        public static class Solution {
            public int combinationSum4(int[] nums, int target) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);

                return dfs(nums, target);
            }

            private int dfs(int[] nums, int total) {
                if (total == 0) {
                    return 1;
                }

                int res = 0;
                for (int num : nums) {
                    if (total < num) {
                        break;
                    }
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 1 → 2 → 2。
                    res += dfs(nums, total - num);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems since the same remaining total can be reached through different paths. By caching results for each total value, we avoid redundant computations. This memoization transforms exponential time complexity into polynomial.
     * 时间: O(n * t) 空间: O(t)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-sum-iv.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<Integer, Integer> memo;

            public int combinationSum4(int[] nums, int target) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                memo = new HashMap<>();
                memo.put(0, 1);
                return dfs(nums, target);
            }

            private int dfs(int[] nums, int total) {
                if (memo.containsKey(total)) {
                    return memo.get(total);
                }

                int res = 0;
                for (int num : nums) {
                    if (total < num) {
                        break;
                    }
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 1 → 2 → 2。
                    res += dfs(nums, total - num);
                }
                memo.put(total, res);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(377, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":377,\"name\":\"combinationSum4\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],4],\"expected\":7},{\"inputs\":[[9],3],\"expected\":0}]}";
}
