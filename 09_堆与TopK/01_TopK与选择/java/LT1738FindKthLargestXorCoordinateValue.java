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
 * LeetCode 1738 · 找出第 K 大的异或坐标值 / Find Kth Largest XOR Coordinate Value · Medium
 * 配套笔记  ../LT_1738_堆与TopK_找出第_K_大的异或坐标值.md
 * 手算样例 1（参数列表 → 参考结果）  [[[5,2],[1,6]],1] → 7
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1739
 * https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/
 * 二维前缀异或 + 排序或快速选择
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1738.Find%20Kth%20Largest%20XOR%20Coordinate%20Value/README.md
 */
public class LT1738FindKthLargestXorCoordinateValue {
    public int kthLargestValue(int[][] matrix, int k) {
        return new Method1.Solution().kthLargestValue(matrix, k);
    }

    /**
     * 解法 1 · 二维前缀异或 + 排序或快速选择
     * 坐标 $(i,j)$ 的值是左上矩形的异或。直接对每个矩形重算是 $O(m^2n^2)$， $m,n≤ 1000$ 不可行。 二维前缀异或满足 $s[i][j]=s[i-1][j]\oplus s[i][j-1]\oplus s[i-1][j-1]\oplus matrix[i-1][j-1]$，可 $O(mn)$ 列出全部值。 在列表上取第 $k$ 大（排序或堆选择）即可。
     * 时间复杂度 O(mn log (mn)) 或 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1738.Find%20Kth%20Largest%20XOR%20Coordinate%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kthLargestValue(int[][] matrix, int k) {
                int m = matrix.length, n = matrix[0].length;
                int[][] s = new int[m + 1][n + 1];
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        s[i + 1][j + 1] = s[i + 1][j] ^ s[i][j + 1] ^ s[i][j] ^ matrix[i][j];
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [5] → [5,7] → [5,7,4] → [5,7,4,0]。
                        ans.add(s[i + 1][j + 1]);
                    }
                }
                Collections.sort(ans);
                return ans.get(ans.size() - k);
            }
        }
    }


    /**
     * 解法 2 · 位异或、分治、前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1738_find_kth_largest_xor_coordinate_value/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int kthLargestValue(int[][] matrix, int k) {
                int t = 0;
                int rows = matrix.length;
                int cols = matrix[0].length;
                int[][] prefixXor = new int[rows + 1][cols + 1];
                int[] array = new int[rows * cols];

                for (int r = 1; r <= rows; r++) {
                    for (int c = 1; c <= cols; c++) {
                        prefixXor[r][c] =
                                matrix[r - 1][c - 1]
                                        ^ prefixXor[r - 1][c]
                                        ^ prefixXor[r][c - 1]
                                        ^ prefixXor[r - 1][c - 1];
                        array[t++] = prefixXor[r][c];
                    }
                }

                int target = array.length - k;
                quickSelect(array, 0, array.length - 1, target);
                return array[target];
            }

            private int quickSelect(int[] array, int left, int right, int target) {
                if (left == right) {
                    return left;
                }

                // 1. 样例 1 中，观察本行执行后 pivot 的变化（节选）  0 → 5。
                int pivot = array[right];
                int j = left;
                int k = right - 1;
                // 2. 边界自测  令 j 恰好等于 k，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (j <= k) {
                    if (array[j] < pivot) {
                        j++;
                    } else if (array[k] > pivot) {
                        k--;
                    } else {
                        swap(array, j++, k--);
                    }
                }
                swap(array, j, right);
                if (j == target) {
                    return j;
                } else if (j > target) {
                    return quickSelect(array, left, j - 1, target);
                } else {
                    return quickSelect(array, j + 1, right, target);
                }
            }

            private void swap(int[] array, int i, int j) {
                int tmp = array[i];
                array[i] = array[j];
                array[j] = tmp;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1738, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1738,\"name\":\"kthLargestValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[5,2],[1,6]],1],\"expected\":7},{\"inputs\":[[[5,2],[1,6]],2],\"expected\":5},{\"inputs\":[[[5,2],[1,6]],3],\"expected\":4},{\"inputs\":[[[5,2],[1,6]],4],\"expected\":0}]}";
}
