package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 2536 · 子矩阵元素加 1 / Increment Submatrices by One · Medium
 * 配套笔记  ../LT_2536_前后缀与差分_子矩阵元素加_1.md
 * 手算样例 1（参数列表 → 参考结果）  [3,[[1,1,2,2],[0,0,1,1]]] → [[1,1,0],[1,2,1],[0,1,1]]
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1471
 * https://leetcode.cn/problems/increment-submatrices-by-one/
 * 二维差分
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2536.Increment%20Submatrices%20by%20One/README.md
 */
public class LT2536IncrementSubmatricesByOne {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        return new Method1.Solution().rangeAddQueries(n, queries);
    }

    /**
     * 解法 1 · 二维差分
     * 要对若干子矩阵统一加一。若对每个查询遍历矩形内部， $q$ 与 $n$ 达 $500$ 时偏慢。 二维差分把一次矩形加一变成四个角上的 $O(1)$ 修改：左上 $+1$，右下外侧对角 $+1$，另外两角 $-1$。全部查询处理完后再做二维前缀和还原矩阵。
     * 时间复杂度 O(m + n^2)，空间复杂度 O(1)。其中 m 和 n 分别是 queries 的长度和给定的 n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2536.Increment%20Submatrices%20by%20One/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] rangeAddQueries(int n, int[][] queries) {
                int[][] mat = new int[n][n];
                for (var q : queries) {
                    int x1 = q[0], y1 = q[1], x2 = q[2], y2 = q[3];
                    // 1. mat 以 x1][y1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    mat[x1][y1]++;
                    if (x2 + 1 < n) {
                        // 2. mat 以 x2 + 1][y1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        mat[x2 + 1][y1]--;
                    }
                    if (y2 + 1 < n) {
                        // 3. mat 以 x1][y2 + 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        mat[x1][y2 + 1]--;
                    }
                    if (x2 + 1 < n && y2 + 1 < n) {
                        mat[x2 + 1][y2 + 1]++;
                    }
                }
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i > 0) {
                            mat[i][j] += mat[i - 1][j];
                        }
                        if (j > 0) {
                            mat[i][j] += mat[i][j - 1];
                        }
                        if (i > 0 && j > 0) {
                            mat[i][j] -= mat[i - 1][j - 1];
                        }
                    }
                }
                return mat;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2536, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2536,\"name\":\"rangeAddQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[[1,1,2,2],[0,0,1,1]]],\"expected\":[[1,1,0],[1,2,1],[0,1,1]]},{\"inputs\":[2,[[0,0,1,1]]],\"expected\":[[1,1],[1,1]]}]}";
}
