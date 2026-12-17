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
 * LeetCode 3417 · 跳过交替单元格的之字形遍历 / Zigzag Grid Traversal With Skip · Easy
 * 配套笔记  ../LT_3417_矩阵与模拟_跳过交替单元格的之字形遍历.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]]] → [1,4]
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1677
 * https://leetcode.cn/problems/zigzag-grid-traversal-with-skip/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3417.Zigzag%20Grid%20Traversal%20With%20Skip/README.md
 */
public class LT3417ZigzagGridTraversalWithSkip {
    public List<Integer> zigzagTraversal(int[][] grid) {
        return new Method1.Solution().zigzagTraversal(grid);
    }

    /**
     * 解法 1 · 模拟
     * 网格至多 $50× 50$，按题面模拟走法即可。偶数行走从左到右，奇数行从右到左，并且沿途隔一个格子取一个。 若先生成完整之字形序列再下标取偶数位，需要额外数组；把「是否收取」做成沿途翻转的布尔量，可以在遍历时直接写入答案。 因此按行扫描，奇数行先就地反转，再用 $ok$ 交替决定是否加入。行间连续性由 $ok$ 跨行保持，无需记录全局下标。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是二维数组 grid 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3417.Zigzag%20Grid%20Traversal%20With%20Skip/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> zigzagTraversal(int[][] grid) {
                boolean ok = true;
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < grid.length; ++i) {
                    if (i % 2 == 1) {
                        reverse(grid[i]);
                    }
                    for (int x : grid[i]) {
                        if (ok) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,4]。
                            ans.add(x);
                        }
                        ok = !ok;
                    }
                }
                return ans;
            }

            private void reverse(int[] nums) {
                for (int i = 0, j = nums.length - 1; i < j; ++i, --j) {
                    int t = nums[i];
                    nums[i] = nums[j];
                    nums[j] = t;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3417, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3417,\"name\":\"zigzagTraversal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,4]]],\"expected\":[1,4]},{\"inputs\":[[[2,1],[2,1],[2,1]]],\"expected\":[2,1,2]},{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":[1,3,5,7,9]}]}";
}
