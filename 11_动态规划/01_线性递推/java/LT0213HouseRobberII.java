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
 * LeetCode 213 · 打家劫舍 II / House Robber II · Medium
 * 配套笔记  ../LT_0213_动态规划_打家劫舍_II.md
 * 环使首尾冲突，拆成两个线性区间。
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,2]] → 3
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #233
 * https://leetcode.cn/problems/house-robber-ii/
 * 动态规划、递归、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0213.House%20Robber%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-ii.md
 */
public class LT0213HouseRobberII {
    public int rob(int[] nums) {
        return new Method1.Solution().rob(nums);
    }

    public int robV2(int[] nums) {
        return new Method2.Solution().rob(nums);
    }

    public int robV3(int[] nums) {
        return new Method3.Solution().rob(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 房屋围成环，第一间与最后一间相邻，不能同时偷，线性打家劫舍不能直接套用。 为此拆成两段：不偷第一间、或不偷最后一间，分别做线性 DP，再取较大者；仅一间时直接返回该值。 环状排列意味着第一个房屋和最后一个房屋中最多只能选择一个偷窃，因此可以把此环状排列房间问题约化为两个单排排列房屋子问题。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0213.House%20Robber%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int rob(int[] nums) {
                // 房屋围成环，第一间与最后一间相邻，不能同时偷，线性打家劫舍不能直接套用。 为此拆成两段：不偷第一间、或不偷最后一间，分别做线性 DP，再取较大者；仅一间时直接返回该值。
                int n = nums.length;
                if (n == 1) {
                    // 1. 需要交出的状态是 nums[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return nums[0];
                }
                return Math.max(rob(nums, 0, n - 2), rob(nums, 1, n - 1));
            }

            private int rob(int[] nums, int l, int r) {
                int f = 0, g = 0;
                for (; l <= r; ++l) {
                    // 2. 样例 1 中，观察本行执行后 ff 的变化（节选）  0 → 2 → 0 → 3。
                    int ff = Math.max(f, g);
                    g = f + nums[l];
                    f = ff;
                }
                return Math.max(f, g);
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 以 dfs(0, true, nums) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This is House Robber II, where houses are in a circle. So the first and last house cannot both be robbed. To handle the circular constraint, we split the problem into two linear cases: 1. Rob from house `0` to `n-2` (exclude last house) 2. Rob from house `1` to `n-1` (exclude first house) The recursive function explores: - Skip the current house - Rob the current house and jump two steps ahead A flag is used to ensure that …
     * 时间: O(2 ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public int rob(int[] nums) {
                if (nums.length == 1) return nums[0];
                return Math.max(dfs(0, true, nums), dfs(1, false, nums));
            }

            private int dfs(int i, boolean flag, int[] nums) {
                if (i >= nums.length || (flag && i == nums.length - 1))
                    return 0;

                return Math.max(dfs(i + 1, flag, nums),
                                nums[i] + dfs(i + 2, flag || i == 0, nums));
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下)
     * 以 dfs(0, 1, nums) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * This is House Robber II (circular houses) with Top-Down DP. Because houses form a circle, the first and last houses cannot both be robbed. We handle this by tracking a flag that tells us whether the first house was robbed. At each house, we have two choices: - Skip the house - Rob the house (then skip the next one) Memoization is used so each state `(index, flag)` is solved only once.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private int[][] memo;

            public int rob(int[] nums) {
                if (nums.length == 1) return nums[0];

                memo = new int[nums.length][2];
                for (int i = 0; i < nums.length; i++) {
                    memo[i][0] = -1;
                    memo[i][1] = -1;
                }

                return Math.max(dfs(0, 1, nums), dfs(1, 0, nums));
            }

            private int dfs(int i, int flag, int[] nums) {
                if (i >= nums.length || (flag == 1 && i == nums.length - 1))
                    return 0;
                if (memo[i][flag] != -1)
                    // 需要交出的状态是 memo[i][flag]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][flag];
                memo[i][flag] = Math.max(dfs(i + 1, flag, nums),
                                nums[i] + dfs(i + 2, flag | (i == 0 ? 1 : 0), nums));
                return memo[i][flag];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(213, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":213,\"name\":\"rob\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,2]],\"expected\":3},{\"inputs\":[[1,2,3,1]],\"expected\":4},{\"inputs\":[[1,2,3]],\"expected\":3}]}";
}
