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
 * LeetCode 1074 · 元素和为目标值的子矩阵数量 / Number of Submatrices That Sum to Target · Hard
 * 配套笔记  ../LT_1074_前后缀与差分_元素和为目标值的子矩阵数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,0],[1,1,1],[0,1,0]],0] → 4
 * 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
 * 13_前后缀与差分 / 05_二维前缀和 · 全局 #774
 * https://leetcode.cn/problems/number-of-submatrices-that-sum-to-target/
 * 枚举上下边界 + 前缀和 + 哈希表、Two Dimensional 前缀和、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1074.Number%20of%20Submatrices%20That%20Sum%20to%20Target/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-submatrices-that-sum-to-target.md
 */
public class LT1074NumberOfSubmatricesThatSumToTarget {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        return new Method1.Solution().numSubmatrixSumTarget(matrix, target);
    }

    public int numSubmatrixSumTargetV2(int[][] matrix, int target) {
        return new Method2.Solution().numSubmatrixSumTarget(matrix, target);
    }

    public int numSubmatrixSumTargetV3(int[][] matrix, int target) {
        return new Method3.Solution().numSubmatrixSumTarget(matrix, target);
    }

    /**
     * 解法 1 · 枚举上下边界 + 前缀和 + 哈希表
     * 四重枚举子矩阵在 $100× 100$ 上为 $O(n^4)$，偏紧。固定上下边界后，每列压缩成一个数，问题变成「一维数组中和为 $target$ 的子数组个数」。 一维可用前缀和哈希：每加入 $x$ 就查询 $s-target$ 出现次数。上下边界 $O(n^2)$ 对，每对扫描一列。 累加所有边界对上 $f(col)$ 的返回值。 我们可以枚举矩阵的上下边界 $i$ 和 $j$，每次算出当前上下边界内每列的元素和，记为数组 $col$，然后问题就转换为如何在数组 $col$ 中寻找和为目标值 $target$ 的子数组个数。我们累加这些子数组的个数，就是题目要求的答案。 那么题目就变成了：给定一个数组 $nums$ 和目标值 $target$，计算有多少个子数组的和为 $target$，我们可以通过函数 $f(nums, target)$ 来求解。 函数 $f(nums, target)$ 的计算方法如下：
     * 时间复杂度 O(m^2n)，空间复杂度 O(n)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1074.Number%20of%20Submatrices%20That%20Sum%20to%20Target/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSubmatrixSumTarget(int[][] matrix, int target) {
                // 四重枚举子矩阵在 100\times 100 上为 O(n^4)，偏紧。固定上下边界后，每列压缩成一个数，问题变成「一维数组中和为 target 的子数组个数」。 一维可用前缀和哈希：每加入 x 就查询 s-target 出现次数。上下边界 O(n^2) 对，每对扫描一列。 累加所有边界对上 f(col) 的返回值。
                int m = matrix.length, n = matrix[0].length;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    int[] col = new int[n];
                    for (int j = i; j < m; ++j) {
                        for (int k = 0; k < n; ++k) {
                            col[k] += matrix[j][k];
                        }
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 2 → 2 → 2。
                        ans += f(col, target);
                    }
                }
                return ans;
            }

            private int f(int[] nums, int target) {
                Map<Integer, Integer> d = new HashMap<>();
                d.put(0, 1);
                int s = 0, cnt = 0;
                for (int x : nums) {
                    // 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    cnt += d.getOrDefault(s - target, 0);
                    // 3. d 用 s 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    d.merge(s, 1, Integer::sum);
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 2 · Two Dimensional 前缀和
     * By precomputing a 2D prefix sum, any submatrix sum can be calculated in `O(1)` using inclusion-exclusion. We still enumerate all submatrix boundaries, but computing each sum is now constant time instead of proportional to the submatrix size.
     * 时间: O(m ^ 2 * n ^ 2) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-submatrices-that-sum-to-target.md
     */
    public static class Method2 {
        public static class Solution {
            public int numSubmatrixSumTarget(int[][] matrix, int target) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                int[][] subSum = new int[ROWS][COLS];

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        // 样例 1 中，观察本行执行后 top 的变化（节选）  0 → 0 → 0 → 0。
                        int top = (r > 0) ? subSum[r - 1][c] : 0;
                        int left = (c > 0) ? subSum[r][c - 1] : 0;
                        int topLeft = (Math.min(r, c) > 0) ? subSum[r - 1][c - 1] : 0;
                        subSum[r][c] = matrix[r][c] + top + left - topLeft;
                    }
                }

                int res = 0;
                for (int r1 = 0; r1 < ROWS; r1++) {
                    for (int r2 = r1; r2 < ROWS; r2++) {
                        for (int c1 = 0; c1 < COLS; c1++) {
                            for (int c2 = c1; c2 < COLS; c2++) {
                                int top = (r1 > 0) ? subSum[r1 - 1][c2] : 0;
                                int left = (c1 > 0) ? subSum[r2][c1 - 1] : 0;
                                int topLeft = (Math.min(r1, c1) > 0) ? subSum[r1 - 1][c1 - 1] : 0;
                                int curSum = subSum[r2][c2] - top - left + topLeft;
                                if (curSum == target) {
                                    res++;
                                }
                            }
                        }
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We consider every possible submatrix by fixing all four corners (top-left and bottom-right). For each submatrix, we sum all its elements and check if it equals the target. This is the most straightforward approach but very slow.
     * 时间: O(m ^ 3 * n ^ 3) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-submatrices-that-sum-to-target.md
     */
    public static class Method3 {
        public static class Solution {
            public int numSubmatrixSumTarget(int[][] matrix, int target) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                int res = 0;

                for (int r1 = 0; r1 < ROWS; r1++) {
                    for (int r2 = r1; r2 < ROWS; r2++) {
                        for (int c1 = 0; c1 < COLS; c1++) {
                            for (int c2 = c1; c2 < COLS; c2++) {
                                int subSum = 0;
                                for (int r = r1; r <= r2; r++) {
                                    for (int c = c1; c <= c2; c++) {
                                        // 样例 1 中，观察本行执行后 subSum 的变化（节选）  0 → 0 → 1 → 0。
                                        subSum += matrix[r][c];
                                    }
                                }
                                if (subSum == target) {
                                    res++;
                                }
                            }
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1074, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1074,\"name\":\"numSubmatrixSumTarget\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,0],[1,1,1],[0,1,0]],0],\"expected\":4},{\"inputs\":[[[1,-1],[-1,1]],0],\"expected\":5},{\"inputs\":[[[904]],0],\"expected\":0}]}";
}
