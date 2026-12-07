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
 * LeetCode 3047 · 求交集区域内的最大正方形面积 / Find the Largest Area of Square Inside Two Rectangles · Medium
 * 20_数学与数论 / 02_几何 · 全局 #1296
 * https://leetcode.cn/problems/find-the-largest-area-of-square-inside-two-rectangles/
 * 枚举、优化前
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3047.Find%20the%20Largest%20Area%20of%20Square%20Inside%20Two%20Rectangles/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/386/b/README.md
 */
public class LT3047FindTheLargestAreaOfSquareInsideTwoRectangles {
    public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
        return new Method1.Solution().largestSquareArea(bottomLeft, topRight);
    }

    public long largestSquareAreaV2(int[][] bottomLeft, int[][] topRight) {
        return new Method2.Solution().largestSquareArea(bottomLeft, topRight);
    }

    /**
     * 解法 1 · 枚举
     * $n ≤ 10^3$ 个矩形，正方形必须完全落在某两个矩形的交集内。边长受交集宽高的较小者限制。 两矩形交集的宽高可 $O(1)$ 算出，枚举所有矩形对并取 $min(w,h)^2$ 的最大值即可。 无正面积交集时贡献为 $0$。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩形的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3047.Find%20the%20Largest%20Area%20of%20Square%20Inside%20Two%20Rectangles/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
                long ans = 0;
                for (int i = 0; i < bottomLeft.length; ++i) {
                    int x1 = bottomLeft[i][0], y1 = bottomLeft[i][1];
                    int x2 = topRight[i][0], y2 = topRight[i][1];
                    for (int j = i + 1; j < bottomLeft.length; ++j) {
                        int x3 = bottomLeft[j][0], y3 = bottomLeft[j][1];
                        int x4 = topRight[j][0], y4 = topRight[j][1];
                        int w = Math.min(x2, x4) - Math.max(x1, x3);
                        int h = Math.min(y2, y4) - Math.max(y1, y3);
                        int e = Math.min(w, h);
                        if (e > 0) {
                            ans = Math.max(ans, 1L * e * e);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 枚举从 $n$ 个矩形中选出两个矩形。 如果两个矩形有交集，那么交集也是矩形。 求出这个交集矩形的左下角和右上角，就可以算出交集矩形的长和宽。 - 左下角横坐标：两个矩形左下角横坐标的最大值。 - 左下角纵坐标：两个矩形左下角纵坐标的最大值。 - 右上角横坐标：两个矩形右上角横坐标的最小值。 - 右上角纵坐标：两个矩形右上角纵坐标的最小值。 长和宽的最小值，就是能放入交集区域的正方形的最大边长 $side$。 最大的 $side$ 的平方（正方形面积）即为答案。
     * n 个矩形枚举 O(n²) 对，逐对计算交集只需 O(1)，辅助 O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/386/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
                int maxSide = 0;
                for (int i = 0; i < bottomLeft.length; i++) {
                    int[] b1 = bottomLeft[i];
                    int[] t1 = topRight[i];
                    for (int j = 0; j < i; j++) {
                        int[] b2 = bottomLeft[j];
                        int[] t2 = topRight[j];
                        int width = Math.min(t1[0], t2[0]) - Math.max(b1[0], b2[0]);
                        int height = Math.min(t1[1], t2[1]) - Math.max(b1[1], b2[1]);
                        int side = Math.min(width, height);
                        maxSide = Math.max(maxSide, side);
                    }
                }
                return (long) maxSide * maxSide;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3047, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3047,\"name\":\"largestSquareArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,2],[3,1]],[[3,3],[4,4],[6,6]]],\"expected\":1},{\"inputs\":[[[1,1],[2,2],[1,2]],[[3,3],[4,4],[3,4]]],\"expected\":1},{\"inputs\":[[[1,1],[3,3],[3,1]],[[2,2],[4,4],[4,2]]],\"expected\":0}]}";
}
