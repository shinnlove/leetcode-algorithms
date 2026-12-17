package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 2661 · 找出叠涂元素 / First Completely Painted Row or Column · Medium
 * 配套笔记  ../LT_2661_数组与哈希_找出叠涂元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,4,2],[[1,4],[2,3]]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1378
 * https://leetcode.cn/problems/first-completely-painted-row-or-column/
 * 哈希表 + 数组计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2661.First%20Completely%20Painted%20Row%20or%20Column/README.md
 */
public class LT2661FirstCompletelyPaintedRowOrColumn {
    public int firstCompleteIndex(int[] arr, int[][] mat) {
        return new Method1.Solution().firstCompleteIndex(arr, mat);
    }

    /**
     * 解法 1 · 哈希表 + 数组计数
     * 按 $arr$ 顺序涂色，问何时首次出现整行或整列涂满。每次检查整行整列， $mn ≤ 10^5$ 时会重复扫描。 先把每个值映射到坐标，再用行、列计数：涂到 $(i,j)$ 则对应计数加一，达到列数或行数即完成。第一次满足时的下标即答案。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 mat 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2661.First%20Completely%20Painted%20Row%20or%20Column/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int firstCompleteIndex(int[] arr, int[][] mat) {
                int m = mat.length, n = mat[0].length;
                Map<Integer, int[]> idx = new HashMap<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        idx.put(mat[i][j], new int[] {i, j});
                    }
                }
                int[] row = new int[m];
                int[] col = new int[n];
                for (int k = 0;; ++k) {
                    var x = idx.get(arr[k]);
                    int i = x[0], j = x[1];
                    // row 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++row[i];
                    ++col[j];
                    if (row[i] == n || col[j] == m) {
                        return k;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2661, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2661,\"name\":\"firstCompleteIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4,2],[[1,4],[2,3]]],\"expected\":2},{\"inputs\":[[2,8,7,4,1,3,5,6,9],[[3,2,5],[1,4,6],[8,7,9]]],\"expected\":3}]}";
}
