package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 832 · 翻转图像 / Flipping an Image · Easy
 * 配套笔记  ../LT_0832_双指针_翻转图像.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[1,0,1],[0,0,0]]] → [[1,0,0],[0,1,0],[1,1,1]]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #644
 * https://leetcode.cn/problems/flipping-an-image/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0832.Flipping%20an%20Image/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/832.%20Flipping%20an%20Image
 */
public class LT0832FlippingAnImage {
    public int[][] flipAndInvertImage(int[][] image) {
        return new Method1.Solution().flipAndInvertImage(image);
    }

    public int[][] flipAndInvertImageV2(int[][] A) {
        return new Method2.Solution().flipAndInvertImage(A);
    }

    /**
     * 解法 1 · 双指针
     * 每行先水平翻转再取反。 $n≤ 20$，可在原数组上用首尾双指针同时完成两步。 若两端相等，翻转后仍相等，取反使它们同时变号；若两端不等，翻转加取反恰好互换，无需改值。中间单独一格只取反。 我们可以遍历矩阵，对于遍历到的每一行 $row$，我们使用双指针 $i$ 和 $j$ 分别指向该行的首尾元素，如果 $row[i] = row[j]$，交换后两者的值仍然保持不变，因此，我们只需要对 $row[i]$ 和 $row[j]$ 进行异或反转即可，然后将 $i$ 和 $j$ 分别向中间移动一位，直到 $i ≥ j$。如果 $row[i] \neq row[j]$，此时交换后再反转两者的值，仍然保持不变，因此，可以不进行任何操作。 最后，如果 $i = j$，我们直接对 $row[i]$ 进行反转即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的行数或列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0832.Flipping%20an%20Image/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] flipAndInvertImage(int[][] image) {
                for (int[] row : image) {
                    // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                    int i = 0, j = row.length - 1;
                    for (; i < j; ++i, --j) {
                        if (row[i] == row[j]) {
                            row[i] ^= 1;
                            row[j] ^= 1;
                        }
                    }
                    if (i == j) {
                        row[i] ^= 1;
                    }
                }
                return image;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/832.%20Flipping%20an%20Image
     */
    public static class Method2 {
        public static class Solution {
          public int[][] flipAndInvertImage(int[][] A) {
            final int n = A.length;

            for (int i = 0; i < n; ++i)
              for (int j = 0; j < (n + 1) / 2; ++j) {
                final int temp = A[i][j];
                A[i][j] = A[i][n - j - 1] ^ 1;
                A[i][n - j - 1] = temp ^ 1;
              }

            return A;
          }
        }
    }


    /**
     * 解法 3 · 二维状态表、反转顺序实现
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0832_flipping_an_image/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[][] flipAndInvertImage(int[][] image) {
                int m = image.length;
                int n = image[0].length;
                int[][] result = new int[m][n];
                for (int i = 0; i < m; i++) {
                    int[] flipped = (reverse(image[i]));
                    result[i] = invert(flipped);
                }
                return result;
            }

            private int[] invert(int[] flipped) {
                int[] result = new int[flipped.length];
                for (int i = 0; i < flipped.length; i++) {
                    if (flipped[i] == 0) {
                        result[i] = 1;
                    } else {
                        result[i] = 0;
                    }
                }
                return result;
            }

            private int[] reverse(int[] nums) {
                for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
                    int tmp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = tmp;
                }
                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(832, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":832,\"name\":\"flipAndInvertImage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0],[1,0,1],[0,0,0]]],\"expected\":[[1,0,0],[0,1,0],[1,1,1]]},{\"inputs\":[[[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]],\"expected\":[[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]}]}";
}
