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
 * LeetCode 1901 · 寻找峰值 II / Find a Peak Element II · Medium
 * 配套笔记  ../LT_1901_二分查找_寻找峰值_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4],[3,2]]] → [0,1]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #534
 * https://leetcode.cn/problems/find-a-peak-element-ii/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1901.Find%20a%20Peak%20Element%20II/README.md
 */
public class LT1901FindAPeakElementII {
    public int[] findPeakGrid(int[][] mat) {
        return new Method1.Solution().findPeakGrid(mat);
    }

    /**
     * 解法 1 · 二分查找
     * 逐格比较四邻可在 $O(mn)$ 内找出峰值，但题目要求 $O(n log m)$ 或 $O(m log n)$，全表扫描不满足时间限制。 若只看某一行的最大值 $mat[i][j]$，其与下一行使该列单调上升或下降，峰值必落在对应的半侧：向上则上半部分必有峰，向下则下半部分必有峰。反证可知，若该半侧无峰，边界处的行最大值将与外围 $-1$ 矛盾。 因此对行下标二分，每次在中行求最大值列 $j$，再与 $mat[mid+1][j]$ 比较以收缩区间。行数按对数收缩，每步扫描一列宽为 $n$ 的行，总时间为 $O(n log m)$。 记 $m$ 和 $n$ 分别为矩阵的行数和列数。 我们考虑第 $i$ 行的最大值，不妨将其下标记为 $j$。 如果 $mat[i][j] \gt mat[i + 1][j]$，那么第 $[0,..i]$ 行中必然存在一个峰值，我们只需要在第 $[0,..i]$ 行中找到最大值即可。
     * 题目要求我们寻找峰值，并且时间复杂度为 O(m log n) 或 O(n log m)，那么我们可以考虑使用二分查找。 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。二分查找的时间复杂度为 O(log m)，每次二分查找时，我们需要遍历第 mid 行的所有元素，时间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1901.Find%20a%20Peak%20Element%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findPeakGrid(int[][] mat) {
                // 逐格比较四邻可在 O(mn) 内找出峰值，但题目要求 O(n \log m) 或 O(m \log n)，全表扫描不满足时间限制。 若只看某一行的最大值 mat[i][j]，其与下一行使该列单调上升或下降，峰值必落在对应的半侧：向上则上半部分必有峰，向下则下半部分必有峰。反证可知，若该半侧无峰，边界处的行最大值将与外围 -1 矛盾。 因此对行下标二分，每次在中行求最大值列 j，再与 mat[mid+1][j] 比较以收缩区间。行数按对数收缩，每步扫描一列宽为 n 的行，总时间为 O(n \log m)。
                int l = 0, r = mat.length - 1;
                int n = mat[0].length;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    int j = maxPos(mat[mid]);
                    if (mat[mid][j] > mat[mid + 1][j]) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return new int[] {l, maxPos(mat[l])};
            }

            private int maxPos(int[] arr) {
                int j = 0;
                for (int i = 1; i < arr.length; ++i) {
                    if (arr[j] < arr[i]) {
                        j = i;
                    }
                }
                return j;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1901, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1901,\"name\":\"findPeakGrid\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4],[3,2]]],\"expected\":[0,1]},{\"inputs\":[[[10,20,15],[21,30,14],[7,16,32]]],\"expected\":[1,1]}]}";
}
