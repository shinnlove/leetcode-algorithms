package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 2352 · 相等行列对 / Equal Row and Column Pairs · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #478
 * https://leetcode.cn/problems/equal-row-and-column-pairs/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2352.Equal%20Row%20and%20Column%20Pairs/README.md
 */
public class LT2352EqualRowAndColumnPairs {
    public int equalPairs(int[][] grid) {
        return new Method1.Solution().equalPairs(grid);
    }

    /**
     * 解法 1 · 模拟
     * 统计与某行完全相同的列的对数。 $n ≤ 200$，三重循环比较一行与一列的 $n$ 个位置可以接受。 枚举行 $i$、列 $j$，用 $all$ 判断 $grid[i][k]=grid[k][j]$。无需先哈希整行，实现与题意一致。 我们直接将矩阵 $grid$ 的每一行和每一列进行比较，如果相等，那么就是一对相等行列对，答案加一。
     * 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 为矩阵 grid 的行数或列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2352.Equal%20Row%20and%20Column%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int equalPairs(int[][] grid) {
                // 统计与某行完全相同的列的对数。 n \le 200，三重循环比较一行与一列的 n 个位置可以接受。 枚举行 i、列 j，用 all 判断 grid[i][k]=grid[k][j]。无需先哈希整行，实现与题意一致。
                int n = grid.length;
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int ok = 1;
                        for (int k = 0; k < n; ++k) {
                            if (grid[i][k] != grid[k][j]) {
                                ok = 0;
                                break;
                            }
                        }
                        ans += ok;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 代码使用散列表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2301_2400/s2352_equal_row_and_column_pairs/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int equalPairs(int[][] grid) {
                int[] tmpCol = new int[grid.length];
                Map<Integer, Integer> pairsMap = new HashMap<>();
                int pairsCounter = 0;
                for (int col = 0; col < grid[0].length; col++) {
                    for (int row = 0; row < grid.length; row++) {
                        tmpCol[row] = grid[row][col];
                    }
                    int hashCode = Arrays.hashCode(tmpCol);
                    pairsMap.put(hashCode, pairsMap.getOrDefault(hashCode, 0) + 1);
                }
                for (int[] row : grid) {
                    int hashCode = Arrays.hashCode(row);
                    if (pairsMap.containsKey(hashCode)) {
                        pairsCounter += pairsMap.get(hashCode);
                    }
                }
                return pairsCounter;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2352, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2352,\"name\":\"equalPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,2,1],[1,7,6],[2,7,7]]],\"expected\":1},{\"inputs\":[[[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]],\"expected\":3}]}";
}
