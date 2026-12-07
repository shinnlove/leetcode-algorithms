package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 3446 · 按对角线进行矩阵排序 / Sort Matrix by Diagonals · Medium
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1027
 * https://leetcode.cn/problems/sort-matrix-by-diagonals/
 * 模拟 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3446.Sort%20Matrix%20by%20Diagonals/README.md
 */
public class LT3446SortMatrixByDiagonals {
    public int[][] sortMatrix(int[][] grid) {
        return new Method1.Solution().sortMatrix(grid);
    }

    /**
     * 解法 1 · 模拟 + 排序
     * $n≤ 10$，每条对角线独立排序。左下（含主对角）要非增，右上要非减。 把对角元素收集、排序再写回即可，无需更复杂的数据结构。 对左下从主对角以下逐条取出，排序后从大到小写回；右上对称处理。主对角已在第一重循环覆盖。 我们可以按照题目描述的要求，模拟对角线的排序过程。 我们首先对左下角三角形的对角线进行排序，然后对右上角三角形的对角线进行排序。最后返回排序后的矩阵即可。
     * 时间复杂度 O(n^2 log n)，空间复杂度 O(n)。其中 n 是矩阵的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3446.Sort%20Matrix%20by%20Diagonals/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] sortMatrix(int[][] grid) {
                // n\le 10，每条对角线独立排序。左下（含主对角）要非增，右上要非减。 把对角元素收集、排序再写回即可，无需更复杂的数据结构。 对左下从主对角以下逐条取出，排序后从大到小写回；右上对称处理。主对角已在第一重循环覆盖。
                int n = grid.length;
                for (int k = n - 2; k >= 0; --k) {
                    int i = k, j = 0;
                    List<Integer> t = new ArrayList<>();
                    while (i < n && j < n) {
                        t.add(grid[i++][j++]);
                    }
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    Collections.sort(t);
                    for (int x : t) {
                        grid[--i][--j] = x;
                    }
                }
                for (int k = n - 2; k > 0; --k) {
                    int i = k, j = n - 1;
                    List<Integer> t = new ArrayList<>();
                    while (i >= 0 && j >= 0) {
                        t.add(grid[i--][j--]);
                    }
                    Collections.sort(t);
                    for (int x : t) {
                        grid[++i][++j] = x;
                    }
                }
                return grid;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 代码使用二维状态表、散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n^2)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3446.%20Sort%20Matrix%20by%20Diagonals
     */
    public static class Method2 {
        public static class Solution {
          public int[][] sortMatrix(int[][] grid) {
            final int n = grid.length;
            int[][] ans = new int[n][n];
            Map<Integer, List<Integer>> diag = new HashMap<>();

            for (int i = 0; i < n; ++i)
              for (int j = 0; j < n; ++j) {
                final int key = i - j;
                diag.putIfAbsent(key, new ArrayList<>());
                diag.get(key).add(grid[i][j]);
              }

            for (Map.Entry<Integer, List<Integer>> entry : diag.entrySet()) {
              List<Integer> values = entry.getValue();
              if (entry.getKey() < 0)
                Collections.sort(values, Collections.reverseOrder());
              else
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(values);
            }

            for (int i = 0; i < n; i++)
              for (int j = 0; j < n; j++) {
                final int key = i - j;
                ans[i][j] = diag.get(key).remove(diag.get(key).size() - 1);
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3446, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3446,\"name\":\"sortMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,7,3],[9,8,2],[4,5,6]]],\"expected\":[[8,2,3],[9,6,7],[4,5,1]]},{\"inputs\":[[[0,1],[1,2]]],\"expected\":[[2,1],[1,0]]},{\"inputs\":[[[1]]],\"expected\":[[1]]}]}";
}
