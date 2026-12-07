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
 * LeetCode 2500 · 删除每行中的最大值 / Delete Greatest Value in Each Row · Easy
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1755
 * https://leetcode.cn/problems/delete-greatest-value-in-each-row/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2500.Delete%20Greatest%20Value%20in%20Each%20Row/README.md
 */
public class LT2500DeleteGreatestValueInEachRow {
    public int deleteGreatestValue(int[][] grid) {
        return new Method1.Solution().deleteGreatestValue(grid);
    }

    /**
     * 解法 1 · 排序
     * 每次操作要从每一行删去当前最大值，再把这些被删值中的最大者累加到答案。若按题意逐轮扫描，则每轮在各行找最大值需 $O(mn)$，共 $n$ 轮，在 $m,n≤ 50$ 时尚可接受，但同一行被删去的序列其实就是该行降序排列的结果。 因此先将每一行升序排序，第 $j$ 次操作对应各行的第 $j$ 个元素（从右往左），答案即为按列取最大值之和。排序后用 $zip$ 按列聚合即可，无需再模拟删除。
     * 时间复杂度 O(mn log n)，空间复杂度 O(log n)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2500.Delete%20Greatest%20Value%20in%20Each%20Row/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int deleteGreatestValue(int[][] grid) {
                for (var row : grid) {
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    Arrays.sort(row);
                }
                int ans = 0;
                for (int j = 0; j < grid[0].length; ++j) {
                    int t = 0;
                    for (int i = 0; i < grid.length; ++i) {
                        t = Math.max(t, grid[i][j]);
                    }
                    ans += t;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2500, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2500,\"name\":\"deleteGreatestValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,4],[3,3,1]]],\"expected\":8},{\"inputs\":[[[10]]],\"expected\":10}]}";
}
