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
 * LeetCode 149 · 直线上最多的点数 / Max Points on a Line · Hard
 * 配套笔记  ../LT_0149_数学与数论_直线上最多的点数.md
 * 用约分后的斜率对计数，处理垂直线与符号。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,3]]] → 3
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #232
 * https://leetcode.cn/problems/max-points-on-a-line/
 * 暴力枚举、枚举 + 哈希表、数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0149.Max%20Points%20on%20a%20Line/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-points-on-a-line.md
 */
public class LT0149MaxPointsOnALine {
    public int maxPoints(int[][] points) {
        return new Method1.Solution().maxPoints(points);
    }

    public int maxPointsV2(int[][] points) {
        return new Method2.Solution().maxPoints(points);
    }

    public int maxPointsV3(int[][] points) {
        return new Method3.Solution().maxPoints(points);
    }

    /**
     * 解法 1 · 暴力枚举
     * 求共线点的最大个数。点互不相同， $n$ 较小，枚举两点确定直线再扫其余点是否共线，用叉积避免除法，时间 $O(n^3)$ 可以过。 我们可以枚举任意两个点 $(x_1, y_1), (x_2, y_2)$，把这两个点连成一条直线，那么此时这条直线上的点的个数就是 2，接下来我们再枚举其他点 $(x_3, y_3)$，判断它们是否在同一条直线上，如果在，那么直线上的点的个数就加 1，如果不在，那么直线上的点的个数不变。找出所有直线上的点的个数的最大值，即为答案。
     * 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 是数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0149.Max%20Points%20on%20a%20Line/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxPoints(int[][] points) {
                // 求共线点的最大个数。点互不相同， n 较小，枚举两点确定直线再扫其余点是否共线，用叉积避免除法，时间 O(n^3) 可以过。
                int n = points.length;
                int ans = 1;
                for (int i = 0; i < n; ++i) {
                    int x1 = points[i][0], y1 = points[i][1];
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        int x2 = points[j][0], y2 = points[j][1];
                        int cnt = 2;
                        for (int k = j + 1; k < n; ++k) {
                            int x3 = points[k][0], y3 = points[k][1];
                            int a = (y2 - y1) * (x3 - x1);
                            int b = (y3 - y1) * (x2 - x1);
                            if (a == b) {
                                ++cnt;
                            }
                        }
                        // 2. ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                        ans = Math.max(ans, cnt);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举 + 哈希表
     * 方法一是 $O(n^3)$。固定一点后，其余点按与它的斜率分组，同一斜率即共线。斜率用约分后的 $(\Delta y,\Delta x)$ 作键，避免浮点误差。对每个点 $O(n)$ 统计，总时间 $O(n^2)$。 我们可以枚举一个点 $(x_1, y_1)$，把其他所有点 $(x_2, y_2)$ 与 $(x_1, y_1)$ 连成的直线的斜率存入哈希表中，斜率相同的点在同一条直线上，哈希表的键为斜率，值为直线上的点的个数。找出哈希表中的最大值，即为答案。为了避免精度问题，我们可以将斜率 $\frac{y_2 - y_1}{x_2 - x_1}$ 进行约分，约分的方法是求最大公约数，然后分子分母同时除以最大公约数，将求得的分子分母作为哈希表的键。 相似题目： - 面试题 16.14. 最佳直线
     * 时间复杂度 O(n^2 log m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 points 的长度和数组 points 所有横纵坐标差的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0149.Max%20Points%20on%20a%20Line/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxPoints(int[][] points) {
                // 方法一是 O(n^3)。固定一点后，其余点按与它的斜率分组，同一斜率即共线。斜率用约分后的 (\Delta y,\Delta x) 作键，避免浮点误差。对每个点 O(n) 统计，总时间 O(n^2)。
                int n = points.length;
                int ans = 1;
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 x1 的变化（节选）  1 → 2 → 3。
                    int x1 = points[i][0], y1 = points[i][1];
                    Map<String, Integer> cnt = new HashMap<>();
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        int x2 = points[j][0], y2 = points[j][1];
                        int dx = x2 - x1, dy = y2 - y1;
                        int g = gcd(dx, dy);
                        String k = (dx / g) + "." + (dy / g);
                        // 3. 查 cnt 时，键 k 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        cnt.put(k, cnt.getOrDefault(k, 0) + 1);
                        ans = Math.max(ans, cnt.get(k) + 1);
                    }
                }
                return ans;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 3 · 数学
     * Points are collinear if they share the same slope when measured from a common reference point. For each pair of points, we compute the slope and then check how many other points lie on that same line. By fixing two points and iterating through all remaining points to count matches, we can find the maximum number of collinear points. This triple nested loop is simple but has cubic time complexity.
     * 时间: O(n ^ 3) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-points-on-a-line.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxPoints(int[][] points) {
                int n = points.length;
                if (n <= 2) {
                    return n;
                }

                int res = 1;
                for (int i = 0; i < n; i++) {
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        double slope = getSlope(points[i], points[j]);
                        int cnt = 2;
                        for (int k = j + 1; k < n; k++) {
                            if (slope == getSlope(points[i], points[k])) {
                                cnt++;
                            }
                        }
                        // 2. res 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                        res = Math.max(res, cnt);
                    }
                }

                return res;
            }

            private double getSlope(int[] p1, int[] p2) {
                if (p1[0] == p2[0]) {
                    return Double.POSITIVE_INFINITY;
                }
                return (double) (p2[1] - p1[1]) / (p2[0] - p1[0]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(149, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":149,\"name\":\"maxPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[2,2],[3,3]]],\"expected\":3},{\"inputs\":[[[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]],\"expected\":4}]}";
}
