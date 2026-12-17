package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 1351 · 统计有序矩阵中的负数 / Count Negative Numbers in a Sorted Matrix · Easy
 * 配套笔记  ../LT_1351_二分查找_统计有序矩阵中的负数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]] → 8
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #563
 * https://leetcode.cn/problems/count-negative-numbers-in-a-sorted-matrix/
 * 从左下角开始遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1351.Count%20Negative%20Numbers%20in%20a%20Sorted%20Matrix/README.md
 */
public class LT1351CountNegativeNumbersInASortedMatrix {
    public int countNegatives(int[][] grid) {
        return new Method1.Solution().countNegatives(grid);
    }

    /**
     * 解法 1 · 从左下角开始遍历
     * 每行每列非严格递减，统计负数个数。逐格扫描为 $O(mn)$。左下角是「当前行最小、当前列最大」的分界：该格非负则本行左侧皆非负，右移；为负则本行从这里到右端全负，计入 $n-j$ 后上移。行列各走一遍，复杂度 $O(m+n)$。 由于矩阵是按行和按列非严格递减排序的，我们可以从矩阵的左下角开始遍历，记当前位置为 $(i, j)$。 如果当前位置的元素大于等于 $0$，说明该行的前面所有元素也都大于等于 $0$，因此我们将列索引 $j$ 向右移动一位，即 $j = j + 1$。 如果当前位置的元素小于 $0$，说明该列的当前元素以及其右侧的所有元素都是负数，因此我们可以将负数的数量增加 $n - j$（其中 $n$ 是矩阵的列数），然后将行索引 $i$ 向上移动一位，即 $i = i - 1$。 我们重复上述过程，直到行索引 $i$ 小于 $0$ 或列索引 $j$ 大于等于 $n$。最终，负数的数量即为答案。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1351.Count%20Negative%20Numbers%20in%20a%20Sorted%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countNegatives(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                int i = m - 1;
                int j = 0;
                int ans = 0;
                while (i >= 0 && j < n) {
                    if (grid[i][j] >= 0) {
                        j++;
                    } else {
                        // 本轮对 ans 的贡献是 n - j。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += n - j;
                        i--;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1351, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1351,\"name\":\"countNegatives\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]],\"expected\":8},{\"inputs\":[[[3,2],[1,0]]],\"expected\":0}]}";
}
