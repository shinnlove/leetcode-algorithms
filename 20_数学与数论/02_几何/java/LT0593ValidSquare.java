package com.shinnlove.springall.algorithm.leetcode.math_20.geometry;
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
 * LeetCode 593 · 有效的正方形 / Valid Square · Medium
 * 配套笔记  ../LT_0593_数学与数论_有效的正方形.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,0],[1,1],[1,0],[0,1]] → true
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #868
 * https://leetcode.cn/problems/valid-square/
 * 数学、哈希集合、回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0593.Valid%20Square/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/593.%20Valid%20Square
 */
public class LT0593ValidSquare {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        return new Method1.Solution().validSquare(p1, p2, p3, p4);
    }

    public boolean validSquareV2(int[] p1, int[] p2, int[] p3, int[] p4) {
        return new Method2.Solution().validSquare(p1, p2, p3, p4);
    }

    /**
     * 解法 1 · 数学
     * 四点能否构成正方形：四边相等且邻边垂直，或等价地任意三点都是等腰直角三角形。枚举排列再判断 quadrilateral 较繁。 对每三个点检查三条边是否满足两边相等且勾股（并排除零边长）。四个三点组都成立则四点构成正方形。用平方距离避免开方。 若任选三个点，都能构成等腰直角三角形，说明是有效的正方形。
     * 时间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0593.Valid%20Square/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
                // 四点能否构成正方形：四边相等且邻边垂直，或等价地任意三点都是等腰直角三角形。枚举排列再判断 quadrilateral 较繁。 对每三个点检查三条边是否满足两边相等且勾股（并排除零边长）。四个三点组都成立则四点构成正方形。用平方距离避免开方。
                return check(p1, p2, p3) && check(p1, p3, p4) && check(p1, p2, p4) && check(p2, p3, p4);
            }

            private boolean check(int[] a, int[] b, int[] c) {
                // 样例 1 中，观察本行执行后 x1 的变化（节选）  0 → 0 → 0 → 1。
                int x1 = a[0], y1 = a[1];
                int x2 = b[0], y2 = b[1];
                int x3 = c[0], y3 = c[1];
                int d1 = (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2);
                int d2 = (x1 - x3) * (x1 - x3) + (y1 - y3) * (y1 - y3);
                int d3 = (x2 - x3) * (x2 - x3) + (y2 - y3) * (y2 - y3);
                if (d1 == d2 && d1 + d2 == d3 && d1 > 0) {
                    return true;
                }
                if (d1 == d3 && d1 + d3 == d2 && d1 > 0) {
                    return true;
                }
                if (d2 == d3 && d2 + d3 == d1 && d2 > 0) {
                    return true;
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合、回溯
     * 时间 O(4^2) = O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/593.%20Valid%20Square
     */
    public static class Method2 {
        public static class Solution {
          public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
            Set<Integer> distSet = new HashSet<>();
            int[][] points = {p1, p2, p3, p4};

            for (int i = 0; i < 4; ++i)
              // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
              for (int j = i + 1; j < 4; ++j)
                distSet.add(dist(points[i], points[j]));

            return !distSet.contains(0) && distSet.size() == 2;
          }

          private int dist(int[] p1, int[] p2) {
            return (p1[0] - p2[0]) * (p1[0] - p2[0]) + (p1[1] - p2[1]) * (p1[1] - p2[1]);
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0593_valid_square/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
                int[] distancesSquared = new int[6];
                distancesSquared[0] = getDistanceSquared(p1, p2);
                distancesSquared[1] = getDistanceSquared(p1, p3);
                distancesSquared[2] = getDistanceSquared(p1, p4);
                distancesSquared[3] = getDistanceSquared(p2, p3);
                distancesSquared[4] = getDistanceSquared(p2, p4);
                distancesSquared[5] = getDistanceSquared(p3, p4);
                // 1. 直接重排 distancesSquared 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(distancesSquared);
                if (distancesSquared[0] == 0) {
                    return false;
                }
                if (distancesSquared[0] != distancesSquared[3]) {
                    return false;
                }
                if (distancesSquared[4] != distancesSquared[5]) {
                    return false;
                }
                return distancesSquared[5] == 2 * distancesSquared[0];
            }

            private int getDistanceSquared(int[] p1, int[] p2) {
                // 2. 样例 1 中，观察本行执行后 deltaX 的变化（节选）  1 → 1 → 0 → 0。
                int deltaX = p2[0] - p1[0];
                int deltaY = p2[1] - p1[1];
                return deltaX * deltaX + deltaY * deltaY;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(593, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":593,\"name\":\"validSquare\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,0],[1,1],[1,0],[0,1]],\"expected\":true},{\"inputs\":[[0,0],[1,1],[1,0],[0,12]],\"expected\":false},{\"inputs\":[[1,0],[-1,0],[0,1],[0,-1]],\"expected\":true}]}";
}
