package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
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
 * LeetCode 3625 · 统计梯形的数目 II / Count Number of Trapezoids II · Hard
 * 配套笔记  ../LT_3625_数组与哈希_统计梯形的数目_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[-3,2],[3,0],[2,3],[3,2],[2,-3]]] → 2
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1243
 * https://leetcode.cn/problems/count-number-of-trapezoids-ii/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3625.Count%20Number%20of%20Trapezoids%20II/README.md
 */
public class LT3625CountNumberOfTrapezoidsIi {
    public int countTrapezoids(int[][] points) {
        return new Method1.Solution().countTrapezoids(points);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 一般梯形由两对平行但长度不同的边确定， $n≤ 500$，枚举四点为 $O(n^4)$，而枚举点对为 $O(n^2)$ 可接受。 同一直线由斜率 $k$ 与截距 $b$ 标识。斜率相同、截距不同的线段两两可组成梯形；平行四边形的两组对边会被各计一次，须再减去。 平行四边形的对角线中点重合。用 $cnt1[k][b]$ 统计点对所在直线，用 $cnt2[p][k]$ 统计中点与斜率。对同一 $k$ 下不同 $b$ 的计数两两相乘累加，再对同一中点下不同斜率的计数两两相乘从答案中扣除。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3625.Count%20Number%20of%20Trapezoids%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countTrapezoids(int[][] points) {
                int n = points.length;
                Map<Double, Map<Double, Integer>> cnt1 = new HashMap<>(n * n);
                Map<Integer, Map<Double, Integer>> cnt2 = new HashMap<>(n * n);

                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 x1 的变化（节选）  -3 → 3 → 2 → 3。
                    int x1 = points[i][0], y1 = points[i][1];
                    for (int j = 0; j < i; ++j) {
                        int x2 = points[j][0], y2 = points[j][1];
                        int dx = x2 - x1, dy = y2 - y1;
                        double k = dx == 0 ? Double.MAX_VALUE : 1.0 * dy / dx;
                        double b = dx == 0 ? x1 : 1.0 * (y1 * dx - x1 * dy) / dx;
                        if (k == -0.0) {
                            k = 0.0;
                        }
                        if (b == -0.0) {
                            b = 0.0;
                        }
                        // 2. 只有第一次遇到键 k 才创建并写入 cnt1，后续操作都复用同一份值。
                        cnt1.computeIfAbsent(k, unusedKey -> new HashMap<>()).merge(b, 1, Integer::sum);
                        int p = (x1 + x2 + 2000) * 4001 + (y1 + y2 + 2000);
                        // 3. 只有第一次遇到键 p 才创建并写入 cnt2，后续操作都复用同一份值。
                        cnt2.computeIfAbsent(p, unusedKey -> new HashMap<>()).merge(k, 1, Integer::sum);
                    }
                }

                int ans = 0;
                for (var e : cnt1.values()) {
                    int s = 0;
                    for (int t : e.values()) {
                        ans += s * t;
                        // 4. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += t;
                    }
                }
                for (var e : cnt2.values()) {
                    int s = 0;
                    for (int t : e.values()) {
                        ans -= s * t;
                        s += t;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 位异或、哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3625_count_number_of_trapezoids_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static class Slope {
                int dx;
                int dy;

                Slope(int dx, int dy) {
                    this.dx = dx;
                    this.dy = dy;
                }

                @Override
                public boolean equals(Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (!(o instanceof Slope)) {
                        return false;
                    }
                    Slope s = (Slope) o;
                    return dx == s.dx && dy == s.dy;
                }

                @Override
                public int hashCode() {
                    return dx * 1000003 ^ dy;
                }
            }

            private static class Pair {
                int a;
                int b;

                Pair(int a, int b) {
                    this.a = a;
                    this.b = b;
                }

                @Override
                public boolean equals(Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (!(o instanceof Pair)) {
                        return false;
                    }
                    Pair p = (Pair) o;
                    return a == p.a && b == p.b;
                }

                @Override
                public int hashCode() {
                    return a * 1000003 ^ b;
                }
            }

            public int countTrapezoids(int[][] points) {
                int n = points.length;
                Map<Slope, Map<Long, Integer>> slopeLines = new HashMap<>();
                Map<Pair, Map<Slope, Integer>> midpointSlopes = new HashMap<>();
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 x1 的变化（节选）  -3 → 3 → 2 → 3。
                    int x1 = points[i][0];
                    int y1 = points[i][1];
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        int x2 = points[j][0];
                        int y2 = points[j][1];
                        int dx = x2 - x1;
                        int dy = y2 - y1;
                        int g = gcd(Math.abs(dx), Math.abs(dy));
                        dx /= g;
                        dy /= g;
                        if (dx < 0 || (dx == 0 && dy < 0)) {
                            dx = -dx;
                            dy = -dy;
                        }
                        int nx = -dy;
                        int ny = dx;
                        long lineId = (long) nx * x1 + (long) ny * y1;
                        Slope slopeKey = new Slope(dx, dy);
                        slopeLines
                                .computeIfAbsent(slopeKey, k -> new HashMap<>())
                                .merge(lineId, 1, Integer::sum);
                        int mx = x1 + x2;
                        int my = y1 + y2;
                        Pair mid = new Pair(mx, my);
                        midpointSlopes
                                .computeIfAbsent(mid, k -> new HashMap<>())
                                .merge(slopeKey, 1, Integer::sum);
                    }
                }
                long trapezoidsRaw = 0;
                for (Map<Long, Integer> lines : slopeLines.values()) {
                    if (lines.size() < 2) {
                        continue;
                    }
                    long s = 0;
                    long s2 = 0;
                    for (Integer line : lines.values()) {
                        // 3. 本轮对 s 的贡献是 line。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += line;
                        s2 += (long) line * line;
                    }
                    trapezoidsRaw += (s * s - s2) / 2;
                }
                long parallelograms = 0;
                for (Map<Slope, Integer> mp : midpointSlopes.values()) {
                    if (mp.size() < 2) {
                        continue;
                    }
                    long s = 0;
                    long s2 = 0;
                    for (Integer num : mp.values()) {
                        // 4. 本轮对 s 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += num;
                        s2 += (long) num * num;
                    }
                    parallelograms += (s * s - s2) / 2;
                }
                long res = trapezoidsRaw - parallelograms;
                return res > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) res;
            }

            private int gcd(int a, int b) {
                while (b != 0) {
                    int t = a % b;
                    a = b;
                    b = t;
                }
                return a == 0 ? 1 : a;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3625, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3625,\"name\":\"countTrapezoids\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[-3,2],[3,0],[2,3],[3,2],[2,-3]]],\"expected\":2},{\"inputs\":[[[0,0],[1,0],[0,1],[2,1]]],\"expected\":1}]}";
}
