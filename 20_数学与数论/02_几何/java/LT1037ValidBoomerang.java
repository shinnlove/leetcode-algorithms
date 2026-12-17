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
 * LeetCode 1037 · 有效的回旋镖 / Valid Boomerang · Easy
 * 配套笔记  ../LT_1037_数学与数论_有效的回旋镖.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,3],[3,2]]] → true
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1914
 * https://leetcode.cn/problems/valid-boomerang/
 * 斜率比较
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1037.Valid%20Boomerang/README.md
 */
public class LT1037ValidBoomerang {
    public boolean isBoomerang(int[][] points) {
        return new Method1.Solution().isBoomerang(points);
    }

    /**
     * 解法 1 · 斜率比较
     * 三点构成回旋镖当且仅当互不重合且不共线。斜率相减会遇到竖直边与浮点误差。 两段斜率不等写成叉积 $(y_2-y_1)(x_3-x_2)\neq(y_3-y_2)(x_2-x_1)$，竖直边与重合点都包含在该式中。 对三个坐标做一次乘法比较即可。
     * 时间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1037.Valid%20Boomerang/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isBoomerang(int[][] points) {
                int x1 = points[0][0], y1 = points[0][1];
                int x2 = points[1][0], y2 = points[1][1];
                int x3 = points[2][0], y3 = points[2][1];
                return (y2 - y1) * (x3 - x2) != (y3 - y2) * (x2 - x1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1037, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1037,\"name\":\"isBoomerang\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,3],[3,2]]],\"expected\":true},{\"inputs\":[[[1,1],[2,2],[3,3]]],\"expected\":false}]}";
}
