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
 * LeetCode 1727 · 重新排列后的最大子矩阵 / Largest Submatrix With Rearrangements · Medium
 * 配套笔记  ../LT_1727_贪心_重新排列后的最大子矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0,1],[1,1,1],[1,0,1]]] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #887
 * https://leetcode.cn/problems/largest-submatrix-with-rearrangements/
 * 预处理 + 排序、贪心、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1727.Largest%20Submatrix%20With%20Rearrangements/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-submatrix-with-rearrangements.md
 */
public class LT1727LargestSubmatrixWithRearrangements {
    public int largestSubmatrix(int[][] matrix) {
        return new Method1.Solution().largestSubmatrix(matrix);
    }

    public int largestSubmatrixV2(int[][] matrix) {
        return new Method2.Solution().largestSubmatrix(matrix);
    }

    public int largestSubmatrixV3(int[][] matrix) {
        return new Method3.Solution().largestSubmatrix(matrix);
    }

    /**
     * 解法 1 · 预处理 + 排序
     * 列可任意重排，求全 $1$ 子矩阵的最大面积。 $m· n≤ 10^5$，不能对每种排列枚举。 重排只改列序，不改一列里向上连续 $1$ 的高度。把每个 $1$ 改写成向上高度后，同一行的高度可当作柱状图。 每行降序排序，第 $k$ 大高度 $v$ 可与前 $k$ 列组成高为 $v$ 的全 $1$ 矩阵，面积 $k· v$。对所有行取最大。 由于题目中矩阵是按列进行重排，因此，我们可以先对矩阵的每一列进行预处理。 对于每个值为 $1$ 的元素，我们更新其值为该元素向上的最大连续的 $1$ 的个数，即 $matrix[i][j]=matrix[i-1][j]+1$。 接下来，我们可以对更新后的矩阵的每一行进行排序。然后遍历每一行，计算以该行作为底边的最大全 $1$ 子矩阵的面积。
     * 时间复杂度 O(mn log n)，空间复杂度 O(log n)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1727.Largest%20Submatrix%20With%20Rearrangements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestSubmatrix(int[][] matrix) {
                // 列可任意重排，求全 1 子矩阵的最大面积。 m\cdot n\le 10^5，不能对每种排列枚举。 重排只改列序，不改一列里向上连续 1 的高度。把每个 1 改写成向上高度后，同一行的高度可当作柱状图。 每行降序排序，第 k 大高度 v 可与前 k 列组成高为 v 的全 1 矩阵，面积 k\cdot v。对所有行取最大。
                int m = matrix.length, n = matrix[0].length;
                for (int i = 1; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (matrix[i][j] == 1) {
                            matrix[i][j] = matrix[i - 1][j] + 1;
                        }
                    }
                }
                int ans = 0;
                for (int[] row : matrix) {
                    // 1. 直接重排 row 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(row);
                    for (int j = n - 1, k = 1; j >= 0 && row[j] > 0; --j, ++k) {
                        int s = row[j] * k;
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, s);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 贪心
     * We can avoid sorting entirely by maintaining a sorted order implicitly. Track the column indices that had continuous `1`s from the previous row. For the current row, first process columns from the previous list (they have taller heights), then add new columns that just started with a `1`. This naturally keeps columns ordered by height in descending order.
     * 时间: O(m * n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-submatrix-with-rearrangements.md
     */
    public static class Method2 {
        public static class Solution {
            public int largestSubmatrix(int[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                int res = 0;
                List<Integer> prevHeights = new ArrayList<>();

                for (int r = 0; r < ROWS; r++) {
                    List<Integer> heights = new ArrayList<>();

                    for (int c : prevHeights) {
                        if (matrix[r][c] == 1) {
                            matrix[r][c] += matrix[r - 1][c];
                            heights.add(c);
                        }
                    }

                    for (int c = 0; c < COLS; c++) {
                        if (matrix[r][c] == 1) {
                            // 1. 样例 1 中，观察本行执行后 heights 的变化（节选）  [2] → [2,0] → [2,0,1]。
                            heights.add(c);
                        }
                    }

                    for (int i = 0; i < heights.size(); i++) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, (i + 1) * matrix[r][heights.get(i)]);
                    }

                    prevHeights = heights;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We can rearrange columns in any order, so the key is to find which columns can form a rectangle of all `1`s. For each starting row, we track which columns have continuous `1`s from that row downward. As we extend the rectangle row by row, columns with a `0` are eliminated. The area at each step is the number of surviving columns multiplied by the current height.
     * 时间: O(m * n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-submatrix-with-rearrangements.md
     */
    public static class Method3 {
        public static class Solution {
            public int largestSubmatrix(int[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                int res = 0;

                for (int startRow = 0; startRow < ROWS; startRow++) {
                    Queue<Integer> ones = new LinkedList<>();
                    for (int c = 0; c < COLS; c++) {
                        // 1. 样例 1 中，观察本行执行后 ones 的变化（节选）  [0] → [0,1] → [0,1,2] → [0]。
                        ones.add(c);
                    }

                    for (int r = startRow; r < ROWS; r++) {
                        if (ones.isEmpty()) break;

                        for (int i = ones.size(); i > 0; i--) {
                            int c = ones.poll();
                            if (matrix[r][c] == 1) {
                                ones.add(c);
                            }
                        }

                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, ones.size() * (r - startRow + 1));
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1727, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1727,\"name\":\"largestSubmatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,1],[1,1,1],[1,0,1]]],\"expected\":4},{\"inputs\":[[[1,0,1,0,1]]],\"expected\":3},{\"inputs\":[[[1,1,0],[1,0,1]]],\"expected\":2}]}";
}
