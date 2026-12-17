package com.shinnlove.springall.algorithm.leetcode.prefix_13.matrix;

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
 * LeetCode 3546 · 等和矩阵分割 I / Equal Sum Grid Partition I · Medium
 * 配套笔记  ../LT_3546_前后缀与差分_等和矩阵分割_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4],[2,3]]] → true
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #1761
 * https://leetcode.cn/problems/equal-sum-grid-partition-i/
 * 枚举 + 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3546.Equal%20Sum%20Grid%20Partition%20I/README.md
 */
public class LT3546EqualSumGridPartitionI {
    public boolean canPartitionGrid(int[][] grid) {
        return new Method1.Solution().canPartitionGrid(grid);
    }

    /**
     * 解法 1 · 枚举 + 前缀和
     * 只能沿一条水平或垂直分割线把矩阵分成两块，且两块元素和相等。总和为奇数则不可能。 扫行前缀和，若某行之后恰好为总和一半且不是最后一行，则可横切；对列做同样检查。一遍累加即可，不必存完整前缀矩阵。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3546.Equal%20Sum%20Grid%20Partition%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canPartitionGrid(int[][] grid) {
                long s = 0;
                for (var row : grid) {
                    for (int x : row) {
                        // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += x;
                    }
                }
                if (s % 2 != 0) {
                    return false;
                }
                int m = grid.length, n = grid[0].length;
                long pre = 0;
                for (int i = 0; i < m; ++i) {
                    for (int x : grid[i]) {
                        // 2. 样例 1 中，观察本行执行后 pre 的变化（节选）  1 → 5。
                        pre += x;
                    }
                    if (pre * 2 == s && i < m - 1) {
                        return true;
                    }
                }
                pre = 0;
                for (int j = 0; j < n; ++j) {
                    for (int i = 0; i < m; ++i) {
                        pre += grid[i][j];
                    }
                    if (pre * 2 == s && j < n - 1) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3546_equal_sum_grid_partition_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean canPartitionGrid(int[][] grid) {
                int n = grid.length;
                int m = grid[0].length;
                long totalRowSum = 0L;
                long totalColSum;
                long[] prefixRowWise = new long[n];
                long[] prefixColWise = new long[m];
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < m; j++) {
                        int v = grid[i][j];
                        prefixRowWise[i] += v;
                        prefixColWise[j] += v;
                    }
                }
                for (long r : prefixRowWise) {
                    // 样例 1 中，观察本行执行后 totalRowSum 的变化（节选）  5 → 10。
                    totalRowSum += r;
                }
                totalColSum = totalRowSum;
                long currentRowUpperSum = 0L;
                for (int i = 0; i < n - 1; i++) {
                    currentRowUpperSum += prefixRowWise[i];
                    long lowerSegmentSum = totalRowSum - currentRowUpperSum;
                    if (currentRowUpperSum == lowerSegmentSum) {
                        return true;
                    }
                }
                long currentColLeftSum = 0L;
                for (int j = 0; j < m - 1; j++) {
                    currentColLeftSum += prefixColWise[j];
                    long rightSegmentSum = totalColSum - currentColLeftSum;
                    if (currentColLeftSum == rightSegmentSum) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3546, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3546,\"name\":\"canPartitionGrid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4],[2,3]]],\"expected\":true},{\"inputs\":[[[1,3],[2,4]]],\"expected\":false}]}";
}
