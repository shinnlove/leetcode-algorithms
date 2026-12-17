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
 * LeetCode 807 · 保持城市天际线 / Max Increase to Keep City Skyline · Medium
 * 配套笔记  ../LT_0807_贪心_保持城市天际线.md
 * 手算样例 1（参数列表 → 参考结果）  [[[3,0,8,4],[2,4,5,7],[9,2,6,3],[0,3,1,0]]] → 35
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1811
 * https://leetcode.cn/problems/max-increase-to-keep-city-skyline/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0807.Max%20Increase%20to%20Keep%20City%20Skyline/README.md
 */
public class LT0807MaxIncreaseToKeepCitySkyline {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        return new Method1.Solution().maxIncreaseKeepingSkyline(grid);
    }

    /**
     * 解法 1 · 贪心
     * 天际线由每行、每列的最大值决定，升高某格不能超过其所在行、列的天际线。 $n≤ 50$，先扫出各行列最大值再逐格计算即可。 格子 $(i,j)$ 最多升到 $min(rowMax[i],colMax[j])$，与原高度之差即为该格贡献。对所有格子求和得到总增高。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为矩阵 grid 的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0807.Max%20Increase%20to%20Keep%20City%20Skyline/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxIncreaseKeepingSkyline(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                int[] rowMax = new int[m];
                int[] colMax = new int[n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        rowMax[i] = Math.max(rowMax[i], grid[i][j]);
                        colMax[j] = Math.max(colMax[j], grid[i][j]);
                    }
                }
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  5 → 9 → 9 → 12。
                        ans += Math.min(rowMax[i], colMax[j]) - grid[i][j];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(807, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":807,\"name\":\"maxIncreaseKeepingSkyline\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,0,8,4],[2,4,5,7],[9,2,6,3],[0,3,1,0]]],\"expected\":35},{\"inputs\":[[[0,0,0],[0,0,0],[0,0,0]]],\"expected\":0}]}";
}
