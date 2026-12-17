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
 * LeetCode 2643 · 一最多的行 / Row With Maximum Ones · Easy
 * 配套笔记  ../LT_2643_矩阵与模拟_一最多的行.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → [0,1]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1115
 * https://leetcode.cn/problems/row-with-maximum-ones/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2643.Row%20With%20Maximum%20Ones/README.md
 */
public class LT2643RowWithMaximumOnes {
    public int[] rowAndMaximumOnes(int[][] mat) {
        return new Method1.Solution().rowAndMaximumOnes(mat);
    }

    /**
     * 解法 1 · 模拟
     * 矩阵只含 $0/1$，求 $1$ 最多的行（并列取最小行号）。行列至多 $100$，逐行求和并维护当前最优即可，无需预处理。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2643.Row%20With%20Maximum%20Ones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] rowAndMaximumOnes(int[][] mat) {
                int[] ans = new int[2];
                for (int i = 0; i < mat.length; ++i) {
                    int cnt = 0;
                    for (int x : mat[i]) {
                        // 本轮对 cnt 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += x;
                    }
                    if (ans[1] < cnt) {
                        ans[0] = i;
                        ans[1] = cnt;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2643, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2643,\"name\":\"rowAndMaximumOnes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,0]]],\"expected\":[0,1]},{\"inputs\":[[[0,0,0],[0,1,1]]],\"expected\":[1,2]},{\"inputs\":[[[0,0],[1,1],[0,0]]],\"expected\":[1,2]}]}";
}
