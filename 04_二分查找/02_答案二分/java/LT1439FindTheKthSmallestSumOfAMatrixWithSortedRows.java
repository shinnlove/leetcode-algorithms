package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.Objects;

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
 * LeetCode 1439 · 有序矩阵中的第 k 个最小数组和 / Find the Kth Smallest Sum of a Matrix With Sorted Rows · Hard
 * 配套笔记  ../LT_1439_二分查找_有序矩阵中的第_k_个最小数组和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3,11],[2,4,6]],5] → 7
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1325
 * https://leetcode.cn/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/
 * 逐行遍历 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1439.Find%20the%20Kth%20Smallest%20Sum%20of%20a%20Matrix%20With%20Sorted%20Rows/README.md
 */
public class LT1439FindTheKthSmallestSumOfAMatrixWithSortedRows {
    public int kthSmallest(int[][] mat, int k) {
        return new Method1.Solution().kthSmallest(mat, k);
    }

    /**
     * 解法 1 · 逐行遍历 + 排序
     * 每行选一个数求和， $n^m$ 种组合而 $k≤ 200$。只需保留前 $k$ 小的部分和。行已有序，与下一行相加时只需用到该行前 $k$ 个元素。 设 $pre$ 为已处理行的前 $k$ 小和，与当前行做笛卡尔加后排序截断前 $k$ 项。处理完所有行后 $pre[k-1]$ 即为答案。
     * 时间复杂度 O(mnk log (nk))，空间复杂度 O(nk)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1439.Find%20the%20Kth%20Smallest%20Sum%20of%20a%20Matrix%20With%20Sorted%20Rows/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kthSmallest(int[][] mat, int k) {
                int m = mat.length, n = mat[0].length;
                List<Integer> pre = new ArrayList<>(k);
                List<Integer> cur = new ArrayList<>(n * k);
                pre.add(0);
                for (int[] row : mat) {
                    cur.clear();
                    for (int a : pre) {
                        for (int b : row) {
                            // 样例 1 中，观察本行执行后 cur 的变化（节选）  [1] → [1,3] → [1,3,11] → [3]。
                            cur.add(a + b);
                        }
                    }
                    Collections.sort(cur);
                    pre.clear();
                    for (int i = 0; i < Math.min(k, cur.size()); ++i) {
                        pre.add(cur.get(i));
                    }
                }
                return pre.get(k - 1);
            }
        }
    }


    /**
     * 解法 2 · 有序集合
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1439_find_the_kth_smallest_sum_of_a_matrix_with_sorted_rows/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int kthSmallest(int[][] mat, int k) {
                TreeSet<int[]> treeSet =
                        new TreeSet<>(
                                (o1, o2) -> {
                                    if (o1[0] != o2[0]) {
                                        return Integer.compare(o1[0], o2[0]);
                                    } else {
                                        for (int i = 1; i < o1.length; i++) {
                                            if (o1[i] != o2[i]) {
                                                return Integer.compare(o1[i], o2[i]);
                                            }
                                        }
                                        return 0;
                                    }
                                });
                int m = mat.length;
                int n = mat[0].length;
                int sum = 0;
                int[] entry = new int[m + 1];
                for (int[] ints : mat) {
                    // 1. 本轮对 sum 的贡献是 ints[0]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += ints[0];
                }
                entry[0] = sum;
                treeSet.add(entry);
                int count = 0;
                while (count < k) {
                    int[] curr = treeSet.pollFirst();
                    // 2. 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2 → 3 → 4。
                    count++;
                    if (count == k) {
                        return Objects.requireNonNull(curr)[0];
                    }
                    for (int i = 0; i < m; i++) {
                        int[] next = Arrays.copyOf(Objects.requireNonNull(curr), curr.length);
                        if (curr[i + 1] + 1 < n) {
                            next[0] -= mat[i][curr[i + 1]];
                            next[0] += mat[i][curr[i + 1] + 1];
                            next[i + 1]++;
                            treeSet.add(next);
                        }
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1439, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1439,\"name\":\"kthSmallest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3,11],[2,4,6]],5],\"expected\":7},{\"inputs\":[[[1,3,11],[2,4,6]],9],\"expected\":17},{\"inputs\":[[[1,10,10],[1,4,5],[2,3,6]],7],\"expected\":9},{\"inputs\":[[[1,1,10],[2,2,9]],7],\"expected\":12}]}";
}
