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
 * LeetCode 1329 · 将矩阵按对角线排序 / Sort the Matrix Diagonally · Medium
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1931
 * https://leetcode.cn/problems/sort-the-matrix-diagonally/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1329.Sort%20the%20Matrix%20Diagonally/README.md
 */
public class LT1329SortTheMatrixDiagonally {
    public int[][] diagonalSort(int[][] mat) {
        return new Method1.Solution().diagonalSort(mat);
    }

    /**
     * 解法 1 · 排序
     * 同一对角线上 $j-i$ 为常量。分别抽出每条对角线排序再写回即可。用 $m-i+j$ 把对角线映到非负下标，收集元素后逆序排序，再按原位置弹出，保证从左上到右下递增。
     * 时间复杂度 O(mn log min(m, n))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1329.Sort%20the%20Matrix%20Diagonally/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] diagonalSort(int[][] mat) {
                int m = mat.length, n = mat[0].length;
                List<Integer>[] g = new List[m + n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        g[m - i + j].add(mat[i][j]);
                    }
                }
                for (var e : g) {
                    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                    Collections.sort(e, (a, b) -> b - a);
                }
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        mat[i][j] = g[m - i + j].removeLast();
                    }
                }
                return mat;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1329.%20Sort%20the%20Matrix%20Diagonally
     */
    public static class Method2 {
        public static class Solution {
          public int[][] diagonalSort(int[][] mat) {
            final int m = mat.length;
            final int n = mat[0].length;

            Map<Integer, Queue<Integer>> count = new HashMap<>();

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                count.computeIfAbsent(i - j, k -> new PriorityQueue<>()).add(mat[i][j]);

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                mat[i][j] = count.get(i - j).poll();

            return mat;
          }
        }
    }

    /**
     * 解法 3 · 计数表
     * 完整实现位于本题的 Java 文件。返回处 `return mat` 给出了这一版最终取值的位置。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1329_sort_the_matrix_diagonally/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int[] count = new int[101];
            private int m;
            private int n;

            public void search(int[][] mat, int i, int j) {
                for (int ti = i, tj = j; ti < m && tj < n; ti++, tj++) {
                    count[mat[ti][tj]]++;
                }
                int c = 0;
                for (int ti = i, tj = j; ti < m && tj < n; ti++, tj++) {
                    while (count[c] == 0) {
                        c++;
                    }
                    mat[ti][tj] = c;
                    count[c]--;
                }
            }

            public int[][] diagonalSort(int[][] mat) {
                m = mat.length;
                n = mat[0].length;
                for (int i = 0; i < m; i++) {
                    search(mat, i, 0);
                }
                for (int i = 1; i < n; i++) {
                    search(mat, 0, i);
                }
                return mat;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1329, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1329,\"name\":\"diagonalSort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,3,1,1],[2,2,1,2],[1,1,1,2]]],\"expected\":[[1,1,1,1],[1,2,2,2],[1,2,3,3]]},{\"inputs\":[[[11,25,66,1,69,7],[23,55,17,45,15,52],[75,31,36,44,58,8],[22,27,33,25,68,4],[84,28,14,11,5,50]]],\"expected\":[[5,17,4,1,52,7],[11,11,25,45,8,69],[14,23,25,44,58,15],[22,27,31,36,50,66],[84,28,75,33,55,68]]}]}";
}
