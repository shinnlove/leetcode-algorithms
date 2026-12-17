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
 * LeetCode 740 · 删除并获得点数 / Delete and Earn · Medium
 * 配套笔记  ../LT_0740_动态规划_删除并获得点数.md
 * 按值聚合收益，再做相邻数不可同时选的打家劫舍。
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,2]] → 6
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #388
 * https://leetcode.cn/problems/delete-and-earn/
 * 题解实现、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0740.Delete%20and%20Earn/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-and-earn.md
 */
public class LT0740DeleteAndEarn {
    public int deleteAndEarn(int[] nums) {
        return new Method1.Solution().deleteAndEarn(nums);
    }

    public int deleteAndEarnV2(int[] nums) {
        return new Method2.Solution().deleteAndEarn(nums);
    }

    public int deleteAndEarnV3(int[] nums) {
        return new Method3.Solution().deleteAndEarn(nums);
    }

    /**
     * 解法 1 · 按数值聚合后做相邻互斥递推
     * 删除一个值 $x$ 会同时删掉所有 $x-1$ 与 $x+1$，并得到所有 $x$ 的总和。 $n≤ 2× 10^4$、值域 $≤ 10^4$，按每次选择枚举会重复子问题。 同一数值要么全拿要么全不拿，相邻数值互斥，这与打家劫舍相同：把每个值的得分预加到 $total[x]$，再在值域上做「偷或不偷」。 滚动两个变量表示处理到 $i-2$、 $i-1$ 的最优， $i$ 取 $first+total[i]$ 与 $second$ 的较大者。时间与值域成正比。
     * M=max(nums)。预聚合 O(n)，沿值域递推 O(M)，存储 O(M)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0740.Delete%20and%20Earn/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int deleteAndEarn(int[] nums) {
                if (nums.length == 0) {
                    return 0;
                }

                int[] sums = new int[10010];
                int[] select = new int[10010];
                int[] nonSelect = new int[10010];

                int maxV = 0;
                for (int x : nums) {
                    sums[x] += x;
                    // maxV 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    maxV = Math.max(maxV, x);
                }

                for (int i = 1; i <= maxV; i++) {
                    select[i] = nonSelect[i - 1] + sums[i];
                    nonSelect[i] = Math.max(select[i - 1], nonSelect[i - 1]);
                }
                return Math.max(select[maxV], nonSelect[maxV]);
            }
        }
    }

    /**
     * 解法 2 · 递归
     * When you pick a number `x`, you earn all points from every occurrence of `x`, but you must delete all instances of `x - 1` and `x + 1`. This creates a choice at each distinct value: either take it (and skip the next consecutive value) or skip it. Sorting helps group identical values together, making it easy to sum all occurrences. We recursively explore both choices at each group of identical numbers.
     * 时间: O(2 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-and-earn.md
     */
    public static class Method2 {
        public static class Solution {
            public int deleteAndEarn(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                return dfs(nums, 0);
            }

            private int dfs(int[] nums, int i) {
                if (i >= nums.length) return 0;

                // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  2 → 3 → 4 → 4。
                int cur = nums[i], pick = 0;
                while (i < nums.length && nums[i] == cur) {
                    pick += nums[i];
                    i++;
                }

                int res = dfs(nums, i);
                while (i < nums.length && nums[i] == cur + 1) {
                    i++;
                }

                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = Math.max(res, pick + dfs(nums, i));
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * The recursive solution has overlapping subproblems since we may revisit the same index multiple times. By precomputing the total value for each unique number (sum of all occurrences) and using memoization, we avoid redundant calculations. The problem reduces to: for each unique number, decide whether to take it (earning its total value but skipping the next consecutive number) or skip it.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-and-earn.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<Integer, Integer> val;
            private int[] memo;

            public int deleteAndEarn(int[] nums) {
                val = new HashMap<>();
                for (int num : nums) {
                    // 1. 查 val 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    val.put(num, val.getOrDefault(num, 0) + num);
                }

                List<Integer> uniqueNums = new ArrayList<>(val.keySet());
                Collections.sort(uniqueNums);
                memo = new int[uniqueNums.size()];
                Arrays.fill(memo, -1);

                return dfs(uniqueNums, 0);
            }

            private int dfs(List<Integer> nums, int i) {
                if (i >= nums.size()) return 0;
                if (memo[i] != -1) return memo[i];

                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  2 → 4 → 3。
                int res = val.get(nums.get(i));
                if (i + 1 < nums.size() && nums.get(i) + 1 == nums.get(i + 1)) {
                    res += dfs(nums, i + 2);
                } else {
                    res += dfs(nums, i + 1);
                }

                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = Math.max(res, dfs(nums, i + 1));
                memo[i] = res;
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(740, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":740,\"name\":\"deleteAndEarn\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,2]],\"expected\":6},{\"inputs\":[[2,2,3,3,3,4]],\"expected\":9}]}";
}
