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
 * LeetCode 1051 · 高度检查器 / Height Checker · Easy
 * 配套笔记  ../LT_1051_排序与分治_高度检查器.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,4,2,1,3]] → 3
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #987
 * https://leetcode.cn/problems/height-checker/
 * 排序、计数排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1051.Height%20Checker/README.md
 */
public class LT1051HeightChecker {
    public int heightChecker(int[] heights) {
        return new Method1.Solution().heightChecker(heights);
    }

    public int heightCheckerV2(int[] heights) {
        return new Method2.Solution().heightChecker(heights);
    }

    /**
     * 解法 1 · 排序
     * 不在位的学生数等于原序列与非降序排列在对应位置上不同的个数。 $n≤ 100$，排序后逐位比较即可。 复制一份排序得到 $expected$，统计与 $heights$ 不等的下标个数。 我们可以先对学生的高度进行排序，然后比较排序后的高度和原始高度，统计不同的位置即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是学生的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1051.Height%20Checker/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int heightChecker(int[] heights) {
                int[] expected = heights.clone();
                // 直接重排 expected 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(expected);
                int ans = 0;
                for (int i = 0; i < heights.length; ++i) {
                    if (heights[i] != expected[i]) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数排序
     * 比较排序需要 $O(n log n)$ 与额外数组。高度只有 $1$ 到 $100$，计数排序能在线性时间内生成应有序列。 统计每个高度的次数，再按高度从小到大展开，与原数组并行扫描，遇不同则累加。 由于题目中学生高度不超过 $100$，因此可以使用计数排序。这里我们用一个长度 $101$ 的数组 $cnt$ 统计每个高度 $h_i$ 出现的次数。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是学生的数量，而 M 是学生的最大高度，本题中 M = 101。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1051.Height%20Checker/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int heightChecker(int[] heights) {
                int[] cnt = new int[101];
                for (int h : heights) {
                    // 1. cnt 以 h 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[h];
                }
                int ans = 0;
                for (int i = 0, j = 0; i < 101; ++i) {
                    while (cnt[i] > 0) {
                        // 2. cnt 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        --cnt[i];
                        if (heights[j++] != i) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1051, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1051,\"name\":\"heightChecker\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,4,2,1,3]],\"expected\":3},{\"inputs\":[[5,1,2,3,4]],\"expected\":5},{\"inputs\":[[1,2,3,4,5]],\"expected\":0}]}";
}
