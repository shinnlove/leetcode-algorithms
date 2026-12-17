package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;
import java.util.Arrays;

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
 * LeetCode 1893 · 检查是否区域内所有整数都被覆盖 / Check if All the Integers in a Range Are Covered · Easy
 * 配套笔记  ../LT_1893_前后缀与差分_检查是否区域内所有整数都被覆盖.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4],[5,6]],2,5] → true
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1997
 * https://leetcode.cn/problems/check-if-all-the-integers-in-a-range-are-covered/
 * 差分数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1893.Check%20if%20All%20the%20Integers%20in%20a%20Range%20Are%20Covered/README.md
 */
public class LT1893CheckIfAllTheIntegersInARangeAreCovered {
    public boolean isCovered(int[][] ranges, int left, int right) {
        return new Method1.Solution().isCovered(ranges, left, right);
    }

    /**
     * 解法 1 · 差分数组
     * 判断 $[left,right]$ 是否都被给定区间覆盖。值域不超过 $50$，不必用线段树。 差分数组在每个 $[l,r]$ 的左端 $+1$、右端后一位 $-1$，前缀和即该点被覆盖次数。若 $[left,right]$ 中出现前缀和为 $0$ 的点则未完全覆盖。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 ranges 的长度，而 M 是区间的最大值，本题中 M ≤ 50。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1893.Check%20if%20All%20the%20Integers%20in%20a%20Range%20Are%20Covered/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isCovered(int[][] ranges, int left, int right) {
                int[] diff = new int[52];
                for (int[] range : ranges) {
                    int l = range[0], r = range[1];
                    // 1. diff 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++diff[l];
                    --diff[r + 1];
                }
                int s = 0;
                for (int i = 0; i < diff.length; ++i) {
                    // 2. 本轮对 s 的贡献是 diff[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += diff[i];
                    if (s <= 0 && left <= i && i <= right) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1893.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean isCovered(int[][] ranges, int left, int right) {
            Arrays.sort(ranges, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
            int checked = left;
            for (int[] range : ranges) {
                while (checked >= range[0] && checked <= range[1]) {
                    // 样例 1 中，观察本行执行后 checked 的变化（节选）  3 → 4 → 5 → 6。
                    checked++;
                }
            }
            return checked >= (right + 1);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1893, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1893,\"name\":\"isCovered\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,4],[5,6]],2,5],\"expected\":true},{\"inputs\":[[[1,10],[10,20]],21,21],\"expected\":false}]}";
}
