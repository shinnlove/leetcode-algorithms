package com.shinnlove.springall.algorithm.leetcode.math_20.geometry;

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
 * LeetCode 223 · 矩形面积 / Rectangle Area · Medium
 * 配套笔记  ../LT_0223_数学与数论_矩形面积.md
 * 两个矩形面积之和减交集，边界不交时交集为零。
 * 手算样例 1（参数列表 → 参考结果）  [-3,0,3,4,0,-1,9,2] → 45
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #502
 * https://leetcode.cn/problems/rectangle-area/
 * 计算重叠面积
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0223.Rectangle%20Area/README.md
 */
public class LT0223RectangleArea {
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        return new Method1.Solution().computeArea(ax1, ay1, ax2, ay2, bx1, by1, bx2, by2);
    }

    /**
     * 解法 1 · 计算重叠面积
     * 两矩形并面积等于各自面积之和减去重叠。重叠宽度为右边界较小者减去左边界较大者，高度同理；若为负则不相交。 为此先算两面积，再用 $max(width,0)×max(height,0)$ 扣掉重叠。 我们先计算出两个矩形各自的面积，记为 $a$ 和 $b$，然后计算重叠的宽度 $width$ 和高度 $height$，那么重叠的面积为 $max(width, 0) × max(height, 0)$，最后将 $a$, $b$ 和重叠面积相减即可。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0223.Rectangle%20Area/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
                // 两矩形并面积等于各自面积之和减去重叠。重叠宽度为右边界较小者减去左边界较大者，高度同理；若为负则不相交。 为此先算两面积，再用 \max(width,0)\times\max(height,0) 扣掉重叠。
                int a = (ax2 - ax1) * (ay2 - ay1);
                int b = (bx2 - bx1) * (by2 - by1);
                int width = Math.min(ax2, bx2) - Math.max(ax1, bx1);
                int height = Math.min(ay2, by2) - Math.max(ay1, by1);
                return a + b - Math.max(height, 0) * Math.max(width, 0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(223, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":223,\"name\":\"computeArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[-3,0,3,4,0,-1,9,2],\"expected\":45},{\"inputs\":[-2,-2,2,2,-2,-2,2,2],\"expected\":16}]}";
}
