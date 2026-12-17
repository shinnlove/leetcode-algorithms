package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 2145 · 统计隐藏数组数目 / Count the Hidden Sequences · Medium
 * 配套笔记  ../LT_2145_前后缀与差分_统计隐藏数组数目.md
 * 增量前缀的最大最小跨度决定可行起始值数目。
 * 手算样例 1（参数列表 → 参考结果）  [[1,-3,4],1,6] → 2
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #468
 * https://leetcode.cn/problems/count-the-hidden-sequences/
 * 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2145.Count%20the%20Hidden%20Sequences/README.md
 */
public class LT2145CountTheHiddenSequences {
    public int numberOfArrays(int[] differences, int lower, int upper) {
        return new Method1.Solution().numberOfArrays(differences, lower, upper);
    }

    /**
     * 解法 1 · 前缀和
     * 相邻差已给定，隐数组在平移意义下形状固定，合法起点必须使全程落在 $[lower,upper]$。若枚举起点再模拟，值域可达 $10^5$ 量级以外的平移，且 $n$ 也大。 设首项为 $0$ 做前缀和，记最小、最大前缀为 $mi$、 $mx$。真实首项 $x$ 需满足 $lower-mi≤ x≤ upper-mx$，个数为区间长度与 $0$ 的较大者。 一遍扫描维护前缀极值即可。 由于数组 $differences$ 已经确定，那么数组 $hidden$ 的元素最大值与最小值之差也是固定的，我们只要确保差值不超过 $upper - lower$ 即可。 我们不妨假设数组 $hidden$ 的第一个元素为 $0$，那么 $hidden[i] = hidden[i - 1] + differences[i - 1]$，其中 $1 ≤ i ≤ n$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 differences 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2145.Count%20the%20Hidden%20Sequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfArrays(int[] differences, int lower, int upper) {
                // 相邻差已给定，隐数组在平移意义下形状固定，合法起点必须使全程落在 [lower,upper]。若枚举起点再模拟，值域可达 10^5 量级以外的平移，且 n 也大。 设首项为 0 做前缀和，记最小、最大前缀为 mi、 mx。真实首项 x 需满足 lower-mi\le x\le upper-mx，个数为区间长度与 0 的较大者。 一遍扫描维护前缀极值即可。
                long x = 0, mi = 0, mx = 0;
                for (int d : differences) {
                    x += d;
                    // mi 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                    mi = Math.min(mi, x);
                    mx = Math.max(mx, x);
                }
                return (int) Math.max(upper - lower - (mx - mi) + 1, 0);
            }
        }
    }


    /**
     * 解法 2 · 1D 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2145.%20Count%20the%20Hidden%20Sequences
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfArrays(int[] differences, int lower, int upper) {
            long prefix = 0;
            long mn = 0; // Starts from 0.
            long mx = 0; // Starts from 0.

            for (final int d : differences) {
              prefix += d;
              // mn 是滚动维护的历史最小值。新候选 prefix 不能改进时保留原值。
              mn = Math.min(mn, prefix);
              mx = Math.max(mx, prefix);
            }

            return (int) Math.max(0L, (upper - lower) - (mx - mn) + 1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2145, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2145,\"name\":\"numberOfArrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,-3,4],1,6],\"expected\":2},{\"inputs\":[[3,-4,5,1,-2],-4,5],\"expected\":4},{\"inputs\":[[4,-7,2],3,6],\"expected\":0}]}";
}
