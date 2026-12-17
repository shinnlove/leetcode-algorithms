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
 * LeetCode 240 · 搜索二维矩阵 II / Search a 2D Matrix II · Medium
 * 配套笔记  ../LT_0240_二分查找_搜索二维矩阵_II.md
 * 仅行列各自有序，从角落一次排除一行或一列。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]],5] → true
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #114
 * https://leetcode.cn/problems/search-a-2d-matrix-ii/
 * 二分查找、从左下角或右上角搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0240.Search%20a%202D%20Matrix%20II/README.md
 */
public class LT0240SearchA2dMatrixII {
    public boolean searchMatrix(int[][] matrix, int target) {
        return new Method1.Solution().searchMatrix(matrix, target);
    }

    public boolean searchMatrixV2(int[][] matrix, int target) {
        return new Method2.Solution().searchMatrix(matrix, target);
    }

    /**
     * 解法 1 · 二分查找
     * 每行、每列均递增，可对每一行二分查找 $target$。行数为 $m$、列为 $n$ 时时间为 $O(m log n)$，无需额外空间。 由于每一行的所有元素升序排列，因此，对于每一行，我们可以使用二分查找找到第一个大于等于 $target$ 的元素，然后判断该元素是否等于 $target$。如果等于 $target$，说明找到了目标值，直接返回 $true$。如果不等于 $target$，说明这一行的所有元素都小于 $target$，应该继续搜索下一行。 如果所有行都搜索完了，都没有找到目标值，说明目标值不存在，返回 $false$。
     * 时间复杂度 O(m log n)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0240.Search%20a%202D%20Matrix%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean searchMatrix(int[][] matrix, int target) {
                // 每行、每列均递增，可对每一行二分查找 target。行数为 m、列为 n 时时间为 O(m \log n)，无需额外空间。
                for (int[] row : matrix) {
                    int j = Arrays.binarySearch(row, target);
                    // 边界自测  令 j 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (j >= 0) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 从左下角或右上角搜索
     * 逐行二分未同时利用列递增。从左下角出发：当前值过大则上移（排除本列上方），过小则右移（排除本行右侧）。 每步丢掉一行或一列，时间为 $O(m+n)$。 这里我们以左下角或右上角作为起始搜索点，往右上或左下方向开始搜索。比较当前元素 $matrix[i][j]$ 与 $target$ 的大小关系： - 若 $matrix[i][j] = target$，说明找到了目标值，直接返回 $true$。 - 若 $matrix[i][j] > target$，说明这一列从当前位置开始往上的所有元素均大于 $target$，应该让 $i$ 指针往上移动，即 $i ≤ftarrow i - 1$。 - 若 $matrix[i][j] < target$，说明这一行从当前位置开始往右的所有元素均小于 $target$，应该让 $j$ 指针往右移动，即 $j ≤ftarrow j + 1$。 若搜索结束依然找不到 $target$，返回 $false$。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0240.Search%20a%202D%20Matrix%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean searchMatrix(int[][] matrix, int target) {
                // 逐行二分未同时利用列递增。从左下角出发：当前值过大则上移（排除本列上方），过小则右移（排除本行右侧）。 每步丢掉一行或一列，时间为 O(m+n)。
                int m = matrix.length, n = matrix[0].length;
                int i = m - 1, j = 0;
                while (i >= 0 && j < n) {
                    if (matrix[i][j] == target) {
                        return true;
                    }
                    if (matrix[i][j] > target) {
                        --i;
                    } else {
                        ++j;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(240, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":240,\"name\":\"searchMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]],5],\"expected\":true},{\"inputs\":[[[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]],20],\"expected\":false}]}";
}
