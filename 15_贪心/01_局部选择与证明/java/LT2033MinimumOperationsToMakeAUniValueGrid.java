package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2033 · 获取单值网格的最小操作数 / Minimum Operations to Make a Uni-Value Grid · Medium
 * 配套笔记  ../LT_2033_贪心_获取单值网格的最小操作数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,4],[6,8]],2] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1703
 * https://leetcode.cn/problems/minimum-operations-to-make-a-uni-value-grid/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2033.Minimum%20Operations%20to%20Make%20a%20Uni-Value%20Grid/README.md
 */
public class LT2033MinimumOperationsToMakeAUniValueGrid {
    public int minOperations(int[][] grid, int x) {
        return new Method1.Solution().minOperations(grid, x);
    }

    /**
     * 解法 1 · 贪心
     * 每次只能加减 $x$，故所有格子模 $x$ 必须相同，否则无解。格子数 $≤ 10^5$，要把它们改成同一值 $t$，操作次数为 $\sum |a_i-t|/x$。 该和在中位数处最小。摊平后排序取中位，再累加绝对差除以 $x$。
     * 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2033.Minimum%20Operations%20to%20Make%20a%20Uni-Value%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[][] grid, int x) {
                int m = grid.length, n = grid[0].length;
                int[] nums = new int[m * n];
                int mod = grid[0][0] % x;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] % x != mod) {
                            return -1;
                        }
                        nums[i * n + j] = grid[i][j];
                    }
                }
                // 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(nums);
                int mid = nums[nums.length >> 1];
                int ans = 0;
                for (int v : nums) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 3 → 4。
                    ans += Math.abs(v - mid) / x;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2033, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2033,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,4],[6,8]],2],\"expected\":4},{\"inputs\":[[[1,5],[2,3]],1],\"expected\":5},{\"inputs\":[[[1,2],[3,4]],2],\"expected\":-1}]}";
}
