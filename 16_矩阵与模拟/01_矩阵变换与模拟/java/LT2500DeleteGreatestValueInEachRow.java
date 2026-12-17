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
 * 配套笔记  ../LT_2500_矩阵与模拟_删除每行中的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,4],[3,3,1]]] → 8
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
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
                    // 1. 直接重排 row 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(row);
                }
                int ans = 0;
                for (int j = 0; j < grid[0].length; ++j) {
                    int t = 0;
                    for (int i = 0; i < grid.length; ++i) {
                        // 2. t 是滚动维护的历史最大值。新候选 grid[i][j] 不能改进时保留原值。
                        t = Math.max(t, grid[i][j]);
                    }
                    // 3. 本轮对 ans 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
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
