package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 1337 · 矩阵中战斗力最弱的 K 行 / The K Weakest Rows in a Matrix · Easy
 * 09_堆与TopK / 01_TopK与选择 · 全局 #694
 * https://leetcode.cn/problems/the-k-weakest-rows-in-a-matrix/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1337.The%20K%20Weakest%20Rows%20in%20a%20Matrix/README.md
 */
public class LT1337TheKWeakestRowsInAMatrix {
    public int[] kWeakestRows(int[][] mat, int k) {
        return new Method1.Solution().kWeakestRows(mat, k);
    }

    /**
     * 解法 1 · 按行强度排序
     * 行按军人数量升序、行号升序取前 $k$ 行。每行 $1$ 在左、 $0$ 在右，军人个数等于首次 $0$ 的位置。将行反转后二分 $0$ 的右界，得到军人数量；再按该数量对行号排序，截取前 $k$ 个。
     * m 行、每行 n 列。二分定位每行边界并给 m 行排序，时间 O(m log(n+1)+m log(m+1))，辅助 O(m)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1337.The%20K%20Weakest%20Rows%20in%20a%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] kWeakestRows(int[][] mat, int k) {
                int m = mat.length, n = mat[0].length;
                int[] res = new int[m];
                List<Integer> idx = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    idx.add(i);
                    int[] row = mat[i];
                    int left = 0, right = n;
                    while (left < right) {
                        int mid = (left + right) >> 1;
                        if (row[mid] == 0) {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    res[i] = left;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                idx.sort(Comparator.comparingInt(a -> res[a]));
                int[] ans = new int[k];
                for (int i = 0; i < k; ++i) {
                    ans[i] = idx.get(i);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1337.%20The%20K%20Weakest%20Rows%20in%20a%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public int[] kWeakestRows(int[][] mat, int k) {
            int[] ans = new int[k];
            Pair<Integer, Integer>[] rowSums = new Pair[mat.length];

            for (int i = 0; i < mat.length; ++i)
              rowSums[i] = new Pair<>(Arrays.stream(mat[i]).sum(), i);

            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(rowSums, Comparator.comparingInt(Pair<Integer, Integer>::getKey)
                                     .thenComparingInt(Pair<Integer, Integer>::getValue));

            for (int i = 0; i < k; ++i)
              ans[i] = rowSums[i].getValue();

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 二分查找
     * 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1337_the_k_weakest_rows_in_a_matrix/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] kWeakestRows(int[][] mat, int k) {
                int[] result = new int[mat.length];
                for (int i = 0; i < mat.length; i++) {
                    int index = binarySearch(mat, i, mat[i].length - 1);
                    result[i] = index;
                }
                int minValue = 101;
                int[] resultK = new int[k];
                int index = -1;
                for (int i = 0; i < k; i++) {
                    for (int j = 0; j < result.length; j++) {
                        if (result[j] < minValue) {
                            minValue = result[j];
                            index = j;
                        }
                    }
                    result[index] = 110;
                    resultK[i] = index;
                    index = -1;
                    minValue = 101;
                }
                return resultK;
            }

            private int binarySearch(int[][] mat, int row, int end) {
                int start = 0;
                while (start <= end) {
                    int mid = start + (end - start) / 2;
                    if (mat[row][mid] == 1) {
                        start = mid + 1;
                    } else if (mat[row][mid] == 0) {
                        end = mid - 1;
                    }
                }
                return start;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1337, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1337,\"name\":\"kWeakestRows\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0,0,0],[1,1,1,1,0],[1,0,0,0,0],[1,1,0,0,0],[1,1,1,1,1]],3],\"expected\":[2,0,3]},{\"inputs\":[[[1,0,0,0],[1,1,1,1],[1,0,0,0],[1,0,0,0]],2],\"expected\":[0,2]}]}";
}
