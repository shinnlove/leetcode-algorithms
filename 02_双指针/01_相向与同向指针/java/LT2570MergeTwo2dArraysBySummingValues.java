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
 * LeetCode 2570 · 合并两个二维数组 - 求和法 / Merge Two 2D Arrays by Summing Values · Easy
 * 配套笔记  ../LT_2570_双指针_合并两个二维数组_-_求和法.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[4,5]],[[1,4],[3,2],[4,1]]] → [[1,6],[2,3],[3,2],[4,6]]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1069
 * https://leetcode.cn/problems/merge-two-2d-arrays-by-summing-values/
 * 计数 + 枚举、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2570.Merge%20Two%202D%20Arrays%20by%20Summing%20Values/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2570.%20Merge%20Two%202D%20Arrays%20by%20Summing%20Values
 */
public class LT2570MergeTwo2dArraysBySummingValues {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        return new Method1.Solution().mergeArrays(nums1, nums2);
    }

    public int[][] mergeArraysV2(int[][] nums1, int[][] nums2) {
        return new Method2.Solution().mergeArrays(nums1, nums2);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 两个已按 $id$ 升序的二元组数组合并，相同 $id$ 的值相加。双指针归并可行，但 $id≤ 1000$，用计数器累加后再按键排序更直接。
     * 时间复杂度 O(n + m)，空间复杂度 O(M)。其中 n 和 m 分别是两个数组的长度；而 M 是两个数组中数字的最大值，本题中 M = 1000。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2570.Merge%20Two%202D%20Arrays%20by%20Summing%20Values/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
                int[] cnt = new int[1001];
                for (var x : nums1) {
                    cnt[x[0]] += x[1];
                }
                for (var x : nums2) {
                    cnt[x[0]] += x[1];
                }
                int n = 0;
                for (int i = 0; i < 1001; ++i) {
                    if (cnt[i] > 0) {
                        ++n;
                    }
                }
                int[][] ans = new int[n][2];
                for (int i = 0, j = 0; i < 1001; ++i) {
                    if (cnt[i] > 0) {
                        ans[j++] = new int[] {i, cnt[i]};
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(／nums1／ + ／nums2／)，空间 O(1000) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2570.%20Merge%20Two%202D%20Arrays%20by%20Summing%20Values
     */
    public static class Method2 {
        public static class Solution {
          public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
            final int MAX = 1000;
            List<int[]> ans = new ArrayList<>();
            int[] count = new int[MAX + 1];

            addCount(nums1, count);
            addCount(nums2, count);

            for (int i = 1; i <= MAX; ++i)
              if (count[i] > 0)
                ans.add(new int[] {i, count[i]});

            return ans.stream().toArray(int[][] ::new);
          }

          private void addCount(int[][] nums, int[] count) {
            for (int[] idAndVal : nums) {
              final int id = idAndVal[0];
              final int val = idAndVal[1];
              count[id] += val;
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2570, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2570,\"name\":\"mergeArrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,3],[4,5]],[[1,4],[3,2],[4,1]]],\"expected\":[[1,6],[2,3],[3,2],[4,6]]},{\"inputs\":[[[2,4],[3,6],[5,5]],[[1,3],[4,3]]],\"expected\":[[1,3],[2,4],[3,6],[4,3],[5,5]]}]}";
}
