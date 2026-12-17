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
 * LeetCode 812 · 最大三角形面积 / Largest Triangle Area · Easy
 * 配套笔记  ../LT_0812_数学与数论_最大三角形面积.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0],[0,1],[1,0],[0,2],[2,0]]] → 2.0
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1174
 * https://leetcode.cn/problems/largest-triangle-area/
 * 枚举三点面积公式
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0812.Largest%20Triangle%20Area/README.md
 */
public class LT0812LargestTriangleArea {
    public double largestTriangleArea(int[][] points) {
        return new Method1.Solution().largestTriangleArea(points);
    }

    /**
     * 解法 1 · 枚举三点面积公式
     * 最大三角形面积由三点叉积的一半给出。点数至多 $50$，三重枚举约 $10^5$ 次可接受。 对每组三点用向量叉积取绝对值的一半，维护全局最大值。共线三点面积为 $0$，不会干扰答案。
     * 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 是点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0812.Largest%20Triangle%20Area/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double largestTriangleArea(int[][] points) {
                double ans = 0;
                for (int[] p1 : points) {
                    // 1. 样例 1 中，观察本行执行后 x1 的变化（节选）  0 → 0 → 1 → 0。
                    int x1 = p1[0], y1 = p1[1];
                    for (int[] p2 : points) {
                        int x2 = p2[0], y2 = p2[1];
                        for (int[] p3 : points) {
                            int x3 = p3[0], y3 = p3[1];
                            int u1 = x2 - x1, v1 = y2 - y1;
                            int u2 = x3 - x1, v2 = y3 - y1;
                            double t = Math.abs(u1 * v2 - u2 * v1) / 2.0;
                            // 2. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                            ans = Math.max(ans, t);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0812_largest_triangle_area/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public double largestTriangleArea(int[][] points) {
                int n = points.length;
                double max = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        for (int k = j + 1; k < n; k++) {
                            double area;
                            int[] a = points[i];
                            int[] b = points[j];
                            int[] c = points[k];
                            area = Math.abs(area(a, b) + area(b, c) + area(c, a));
                            if (area > max) {
                                max = area;
                            }
                        }
                    }
                }
                return max;
            }

            private double area(int[] a, int[] b) {
                // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → -1 → 0。
                int l = b[0] - a[0];
                double h = (a[1] + b[1] + 200) / 2.0;
                return l * h;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(812, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":812,\"name\":\"largestTriangleArea\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0],[0,1],[1,0],[0,2],[2,0]]],\"expected\":2.0},{\"inputs\":[[[1,0],[0,0],[0,1]]],\"expected\":0.5}]}";
}
