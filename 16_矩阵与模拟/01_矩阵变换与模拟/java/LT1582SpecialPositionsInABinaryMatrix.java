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
 * LeetCode 1582 · 二进制矩阵中的特殊位置 / Special Positions in a Binary Matrix · Easy
 * 配套笔记  ../LT_1582_矩阵与模拟_二进制矩阵中的特殊位置.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,0],[0,0,1],[1,0,0]]] → 1
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1299
 * https://leetcode.cn/problems/special-positions-in-a-binary-matrix/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1582.Special%20Positions%20in%20a%20Binary%20Matrix/README.md
 */
public class LT1582SpecialPositionsInABinaryMatrix {
    public int numSpecial(int[][] mat) {
        return new Method1.Solution().numSpecial(mat);
    }

    /**
     * 解法 1 · 计数
     * 统计值为 $1$ 且其所在行、列再无其它 $1$ 的位置。对每个 $1$ 再扫整行整列会达到 $O(mn(m+n))$，矩阵较大时偏慢。 先用两个数组记下每行、每列的 $1$ 的个数，再扫一遍：格子为 $1$ 且对应行列计数都为 $1$ 时计入答案。
     * 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵 mat 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1582.Special%20Positions%20in%20a%20Binary%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSpecial(int[][] mat) {
                int m = mat.length, n = mat[0].length;
                int[] rows = new int[m];
                int[] cols = new int[n];

                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        rows[i] += mat[i][j];
                        cols[j] += mat[i][j];
                    }
                }

                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (mat[i][j] == 1 && rows[i] == 1 && cols[j] == 1) {
                            ans++;
                        }
                    }
                }

                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1582_special_positions_in_a_binary_matrix/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int numSpecial(int[][] mat) {
                int count = 0;
                for (int i = 0; i < mat.length; i++) {
                    for (int j = 0; j < mat[0].length; j++) {
                        if (mat[i][j] == 1 && isSpecial(mat, i, j)) {
                            count++;
                        }
                    }
                }
                return count;
            }

            private boolean isSpecial(int[][] mat, int row, int col) {
                for (int i = 0; i < mat.length; i++) {
                    if (i != row && mat[i][col] == 1) {
                        return false;
                    }
                }
                for (int j = 0; j < mat[0].length; j++) {
                    if (j != col && mat[row][j] == 1) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1582, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1582,\"name\":\"numSpecial\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,0],[0,0,1],[1,0,0]]],\"expected\":1},{\"inputs\":[[[1,0,0],[0,1,0],[0,0,1]]],\"expected\":3}]}";
}
