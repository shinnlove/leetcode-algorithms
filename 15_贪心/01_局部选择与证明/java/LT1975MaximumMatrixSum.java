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
 * LeetCode 1975 · 最大方阵和 / Maximum Matrix Sum · Medium
 * 配套笔记  ../LT_1975_贪心_最大方阵和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,-1],[-1,1]]] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #648
 * https://leetcode.cn/problems/maximum-matrix-sum/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1975.Maximum%20Matrix%20Sum/README.md
 */
public class LT1975MaximumMatrixSum {
    public long maxMatrixSum(int[][] matrix) {
        return new Method1.Solution().maxMatrixSum(matrix);
    }

    /**
     * 解法 1 · 贪心
     * 相邻两格可同时变号，等价于把负号在网格上移动。零或偶数个负号可全部消掉；奇数个负号必然剩一个。 答案为绝对值之和，奇数负号时再减去两倍最小绝对值，把负号留在绝对值最小的格子上。 如果矩阵中存在零，或者矩阵中负数的个数为偶数，那么最大和就是矩阵中所有元素的绝对值之和。 否则，说明矩阵中有奇数个负数，最终一定会剩下一个负数，我们选择绝对值最小的数，将其变为负数，这样可以使得最终的和最大。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1975.Maximum%20Matrix%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxMatrixSum(int[][] matrix) {
                // 相邻两格可同时变号，等价于把负号在网格上移动。零或偶数个负号可全部消掉；奇数个负号必然剩一个。 答案为绝对值之和，奇数负号时再减去两倍最小绝对值，把负号留在绝对值最小的格子上。
                long s = 0;
                int mi = 1 << 30, cnt = 0;
                for (int[] row : matrix) {
                    for (int x : row) {
                        // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  0 → 1 → 2 → 2。
                        cnt += x < 0 ? 1 : 0;
                        int y = Math.abs(x);
                        // 2. mi 是滚动维护的历史最小值。新候选 y 不能改进时保留原值。
                        mi = Math.min(mi, y);
                        s += y;
                    }
                }
                return cnt % 2 == 0 ? s : s - mi * 2;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1975.%20Maximum%20Matrix%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public long maxMatrixSum(int[][] matrix) {
            long absSum = 0;
            // 1. 给 minAbs 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int minAbs = Integer.MAX_VALUE;
            // 0 := even number of negatives
            // 1 := odd number of negatives
            int oddNeg = 0;

            for (int[] row : matrix)
              for (final int num : row) {
                absSum += Math.abs(num);
                // 2. minAbs 是滚动维护的历史最小值。新候选 Math.abs(num) 不能改进时保留原值。
                minAbs = Math.min(minAbs, Math.abs(num));
                if (num < 0)
                  oddNeg ^= 1;
              }

            return absSum - oddNeg * minAbs * 2;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1975, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1975,\"name\":\"maxMatrixSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,-1],[-1,1]]],\"expected\":4},{\"inputs\":[[[1,2,3],[-1,-2,-3],[1,2,3]]],\"expected\":16}]}";
}
