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
 * LeetCode 378 · 有序矩阵中第 K 小的元素 / Kth Smallest Element in a Sorted Matrix · Medium
 * 配套笔记  ../LT_0378_二分查找_有序矩阵中第_K_小的元素.md
 * 值域二分，通过矩阵计数判断第 K 小。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,5,9],[10,11,13],[12,13,15]],8] → 13
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #302
 * https://leetcode.cn/problems/kth-smallest-element-in-a-sorted-matrix/
 * 题解实现、堆、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0378.Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
 */
public class LT0378KthSmallestElementInASortedMatrix {
    public int kthSmallest(int[][] matrix, int k) {
        return new Method1.Solution().kthSmallest(matrix, k);
    }

    public int kthSmallestV2(int[][] matrix, int k) {
        return new Method2.Solution().kthSmallest(matrix, k);
    }

    public int kthSmallestV3(int[][] matrix, int k) {
        return new Method3.Solution().kthSmallest(matrix, k);
    }

    /**
     * 解法 1 · 按值二分并统计矩阵秩
     * 每行每列递增，求第 $k$ 小。展开排序为 $O(n^2 log n)$。第 $k$ 小必在 $[matrix[0][0], matrix[n-1][n-1]]$，可对值二分。 `check(mid)` 从左下（或右上）统计 $≤ mid$ 的个数，利用单调性 $O(n)$。个数 $≥ k$ 则收缩右界。答案为最小可行 $mid$。
     * 若矩阵边长为 n，值域跨度为 R，阶梯计数一次 O(n)，总时间 O(n log(R+1))，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0378.Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kthSmallest(int[][] matrix, int k) {
                int n = matrix.length;
                int left = matrix[0][0], right = matrix[n - 1][n - 1];
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (check(matrix, mid, k, n)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }

            private boolean check(int[][] matrix, int mid, int k, int n) {
                int count = 0;
                int i = n - 1, j = 0;
                while (i >= 0 && j < n) {
                    if (matrix[i][j] <= mid) {
                        // 4. 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2 → 3 → 5。
                        count += (i + 1);
                        ++j;
                    } else {
                        --i;
                    }
                }
                return count >= k;
            }
        }
    }

    /**
     * 解法 2 · 堆
     * 时间 O(x + klog x), 其中 x = min(n, k)，空间 O(x), 其中 x = min(n, k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public int kthSmallest(int[][] matrix, int k) {
            int l = matrix[0][0];
            int r = matrix[matrix.length - 1][matrix.length - 1];

            while (l < r) {
              final int m = l + (r - l) / 2;
              if (numsNoGreaterThan(matrix, m) >= k)
                r = m;
              else
                // 1. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }

          private int numsNoGreaterThan(int[][] matrix, int m) {
            int count = 0;
            int j = matrix[0].length - 1;
            // For each row, find the first index j s.t. row[j] <= m s.t. the number of
            // numbers <= m for this row will be j + 1.
            for (int[] row : matrix) {
              while (j >= 0 && row[j] > m)
                --j;
              // 2. 本轮对 count 的贡献是 j + 1。手推时保留累加前后的两个值，检查是否多算了一次。
              count += j + 1;
            }
            return count;
          }
        }
    }

    /**
     * 解法 3 · 二分查找
     * 时间 O(nlog(max - min))，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
     */
    public static class Method3 {
        public static class Solution {
          public int kthSmallest(int[][] matrix, int k) {
            record T(int i, int j, int num) {}
            Queue<T> minHeap = new PriorityQueue<>(Comparator.comparingInt(T::num));

            for (int i = 0; i < k && i < matrix.length; ++i)
              minHeap.offer(new T(i, 0, matrix[i][0]));

            while (k-- > 1) {
              final int i = minHeap.peek().i;
              final int j = minHeap.poll().j;
              if (j + 1 < matrix[0].length)
                minHeap.offer(new T(i, j + 1, matrix[i][j + 1]));
            }

            return minHeap.peek().num;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(378, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":378,\"name\":\"kthSmallest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,5,9],[10,11,13],[12,13,15]],8],\"expected\":13},{\"inputs\":[[[-5]],1],\"expected\":-5}]}";
}
