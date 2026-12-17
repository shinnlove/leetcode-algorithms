package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 3567 · 子矩阵的最小绝对差 / Minimum Absolute Difference in Sliding Submatrix · Medium
 * 配套笔记  ../LT_3567_矩阵与模拟_子矩阵的最小绝对差.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,8],[3,-2]],2] → [[2]]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1817
 * https://leetcode.cn/problems/minimum-absolute-difference-in-sliding-submatrix/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3567.Minimum%20Absolute%20Difference%20in%20Sliding%20Submatrix/README.md
 */
public class LT3567MinimumAbsoluteDifferenceInSlidingSubmatrix {
    public int[][] minAbsDiff(int[][] grid, int k) {
        return new Method1.Solution().minAbsDiff(grid, k);
    }

    /**
     * 解法 1 · 枚举
     * 每个 $k × k$ 窗口要不同元素的最小绝对差。窗口内元素个数为 $k^2$，排序后相邻不同值之差的最小值即答案。 枚举左上角，收集、排序、扫相邻即可。全相同则差为 $0$。
     * 时间复杂度 O((m - k + 1)(n - k + 1)k^2 log(k))，空间复杂度 O(k^2)。其中 m 和 n 分别是矩阵的行数和列数，而 k 是子矩阵的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3567.Minimum%20Absolute%20Difference%20in%20Sliding%20Submatrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] minAbsDiff(int[][] grid, int k) {
                int m = grid.length, n = grid[0].length;
                int[][] ans = new int[m - k + 1][n - k + 1];
                for (int i = 0; i <= m - k; i++) {
                    for (int j = 0; j <= n - k; j++) {
                        List<Integer> nums = new ArrayList<>();
                        for (int x = i; x < i + k; x++) {
                            for (int y = j; y < j + k; y++) {
                                // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,8] → [1,8,3] → [1,8,3,-2]。
                                nums.add(grid[x][y]);
                            }
                        }
                        Collections.sort(nums);
                        // 2. 给 d 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                        int d = Integer.MAX_VALUE;
                        for (int t = 1; t < nums.size(); t++) {
                            int a = nums.get(t - 1);
                            int b = nums.get(t);
                            if (a != b) {
                                // 3. d 是滚动维护的历史最小值。新候选 Math.abs(a - b) 不能改进时保留原值。
                                d = Math.min(d, Math.abs(a - b));
                            }
                        }
                        ans[i][j] = (d == Integer.MAX_VALUE) ? 0 : d;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3567, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3567,\"name\":\"minAbsDiff\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,8],[3,-2]],2],\"expected\":[[2]]},{\"inputs\":[[[3,-1]],1],\"expected\":[[0,0]]},{\"inputs\":[[[1,-2,3],[2,3,5]],2],\"expected\":[[1,2]]}]}";
}
