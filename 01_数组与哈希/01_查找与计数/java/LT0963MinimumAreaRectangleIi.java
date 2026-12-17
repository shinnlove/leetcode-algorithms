package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 963 · 最小面积矩形 II / Minimum Area Rectangle II · Medium
 * 配套笔记  ../LT_0963_数组与哈希_最小面积矩形_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,1],[1,0],[0,1]]] → 2.0
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1633
 * https://leetcode.cn/problems/minimum-area-rectangle-ii/
 * 哈希表 + 枚举、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0963.Minimum%20Area%20Rectangle%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/963.%20Minimum%20Area%20Rectangle%20II
 */
public class LT0963MinimumAreaRectangleIi {
    public double minAreaFreeRect(int[][] points) {
        return new Method1.Solution().minAreaFreeRect(points);
    }

    public double minAreaFreeRectV2(int[][] points) {
        return new Method2.Solution().minAreaFreeRect(points);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 求任意方向矩形的最小面积， $n≤ 50$，枚举三个顶点即可。以 $p_1$ 为直角顶点时，第四个顶点由两条边的向量和确定。 打包键 $x × 40001 + y$ 在坐标越出 $[0, 4 × 10^4]$ 后会与范围内的点重合，两条边的平方和也会超过 $2^{31}-1$。 坐标落在这个正方形内时键是唯一的，平方和放进 64 位整数才不会回绕。 因此第四点要同时落在范围内且键已存在，再用 64 位整数累加两条边的平方，最后开方得到面积。
     * 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0963.Minimum%20Area%20Rectangle%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public double minAreaFreeRect(int[][] points) {
                int n = points.length;
                Set<Integer> s = new HashSet<>(n);
                for (int[] p : points) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [40003] → [80003,40003] → [40001,80003,40003] → [40001,1,80003,40003]。
                    s.add(f(p[0], p[1]));
                }
                double ans = Double.MAX_VALUE;
                for (int i = 0; i < n; ++i) {
                    int x1 = points[i][0], y1 = points[i][1];
                    for (int j = 0; j < n; ++j) {
                        if (j != i) {
                            int x2 = points[j][0], y2 = points[j][1];
                            for (int k = j + 1; k < n; ++k) {
                                if (k != i) {
                                    int x3 = points[k][0], y3 = points[k][1];
                                    int x4 = x2 - x1 + x3, y4 = y2 - y1 + y3;
                                    if (x4 >= 0 && x4 <= 40000 && y4 >= 0 && y4 <= 40000
                                        && s.contains(f(x4, y4))) {
                                        if ((x2 - x1) * (x3 - x1) + (y2 - y1) * (y3 - y1) == 0) {
                                            long ww = (long) (x2 - x1) * (x2 - x1)
                                                + (long) (y2 - y1) * (y2 - y1);
                                            long hh = (long) (x3 - x1) * (x3 - x1)
                                                + (long) (y3 - y1) * (y3 - y1);
                                            // 2. ans 是滚动维护的历史最小值。新候选 Math.sqrt(ww * hh) 不能改进时保留原值。
                                            ans = Math.min(ans, Math.sqrt(ww * hh));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return ans == Double.MAX_VALUE ? 0 : ans;
            }

            private int f(int x, int y) {
                return x * 40001 + y;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n^6)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/963.%20Minimum%20Area%20Rectangle%20II
     */
    public static class Method2 {
        public static class Solution {
          public double minAreaFreeRect(int[][] points) {
            long ans = Long.MAX_VALUE;
            // For each A, B pair points, {hash(A, B): (ax, ay, bx, by)}.
            Map<Integer, List<int[]>> centerToPoints = new HashMap<>();

            for (int[] A : points)
              for (int[] B : points) {
                // 1. 样例 1 中，观察本行执行后 center 的变化（节选）  131076 → 196611 → 131074 → 65539。
                int center = hash(A, B);
                if (centerToPoints.get(center) == null)
                  centerToPoints.put(center, new ArrayList<>());
                centerToPoints.get(center).add(new int[] {A[0], A[1], B[0], B[1]});
              }

            // For all pair points "that share the same center".
            for (List<int[]> pointPairs : centerToPoints.values())
              for (int[] ab : pointPairs)
                for (int[] cd : pointPairs) {
                  final int ax = ab[0], ay = ab[1];
                  final int cx = cd[0], cy = cd[1];
                  final int dx = cd[2], dy = cd[3];
                  // AC is perpendicular to AD.
                  // AC dot AD = (cx - ax, cy - ay) dot (dx - ax, dy - ay) == 0.
                  if ((cx - ax) * (dx - ax) + (cy - ay) * (dy - ay) == 0) {
                    final long squaredArea = dist(ax, ay, cx, cy) * dist(ax, ay, dx, dy);
                    if (squaredArea > 0)
                      // 2. ans 是滚动维护的历史最小值。新候选 squaredArea 不能改进时保留原值。
                      ans = Math.min(ans, squaredArea);
                  }
                }

            return ans == Long.MAX_VALUE ? 0 : Math.sqrt(ans);
          }

          private int hash(int[] p, int[] q) {
            return ((p[0] + q[0]) << 16) + (p[1] + q[1]);
          }

          private long dist(long px, long py, long qx, long qy) {
            return (px - qx) * (px - qx) + (py - qy) * (py - qy);
          }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0963_minimum_area_rectangle_ii/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            public double minAreaFreeRect(int[][] points) {
                Map<Integer, Set<Integer>> map = new HashMap<>();
                double area;
                for (int[] point : points) {
                    map.putIfAbsent(point[0], new HashSet<>());
                    map.get(point[0]).add(point[1]);
                }
                double minArea = Double.MAX_VALUE;
                int n = points.length;
                for (int i = 0; i < n - 2; i++) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n - 1; j++) {
                        int dx1 = points[j][0] - points[i][0];
                        // 2. 样例 1 中，观察本行执行后 dy1 的变化（节选）  -1 → -2 → -1。
                        int dy1 = points[j][1] - points[i][1];
                        // get the 3rd point
                        for (int k = j + 1; k < n; k++) {
                            int dx2 = points[k][0] - points[i][0];
                            int dy2 = points[k][1] - points[i][1];
                            if (dx1 * dx2 + dy1 * dy2 != 0) {
                                continue;
                            }
                            // find the 4th point
                            int x = dx1 + points[k][0];
                            int y = dy1 + points[k][1];
                            area = calculateArea(points, i, j, k);
                            if (area >= minArea) {
                                continue;
                            }
                            // 4th point exists
                            if (map.get(x) != null && map.get(x).contains(y)) {
                                minArea = area;
                            }
                        }
                    }
                }
                return minArea == Double.MAX_VALUE ? 0.0 : minArea;
            }

            private double calculateArea(int[][] points, int i, int j, int k) {
                int[] first = points[i];
                int[] second = points[j];
                int[] third = points[k];
                return Math.abs(
                        first[0] * (second[1] - third[1])
                                + second[0] * (third[1] - first[1])
                                + third[0] * (first[1] - second[1]));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(963, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":963,\"name\":\"minAreaFreeRect\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,1],[1,0],[0,1]]],\"expected\":2.0},{\"inputs\":[[[0,1],[2,1],[1,1],[1,0],[2,0]]],\"expected\":1.0},{\"inputs\":[[[0,3],[1,2],[3,1],[1,3],[2,1]]],\"expected\":0}]}";
}
