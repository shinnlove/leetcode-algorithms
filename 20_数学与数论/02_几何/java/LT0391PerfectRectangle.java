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
 * LeetCode 391 · 完美矩形 / Perfect Rectangle · Hard
 * 配套笔记  ../LT_0391_数学与数论_完美矩形.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]] → true
 * 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
 * 20_数学与数论 / 02_几何 · 全局 #1518
 * https://leetcode.cn/problems/perfect-rectangle/
 * 题解实现、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0391.Perfect%20Rectangle/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/391.%20Perfect%20Rectangle
 */
public class LT0391PerfectRectangle {
    public boolean isRectangleCover(int[][] rectangles) {
        return new Method1.Solution().isRectangleCover(rectangles);
    }

    public boolean isRectangleCoverV2(int[][] rectangles) {
        return new Method2.Solution().isRectangleCover(rectangles);
    }

    /**
     * 解法 1 · 哈希计数
     * 小矩形能否无重叠、无缝铺成一个大矩形。扫描线或暴力对齐复杂。完美覆盖当且仅当面积相等，且除大矩形四角外每个顶点出现偶数次（ $2$ 或 $4$）。 累加面积并统计顶点出现次数。大矩形四角须恰出现一次，其余顶点次数为 $2$ 或 $4$，面积等于包围盒。
     * n 个矩形，每个处理四个角，通常哈希版期望 O(n) 时间与 O(n) 空间；有序树或排序版 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0391.Perfect%20Rectangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isRectangleCover(int[][] rectangles) {
                long area = 0;
                int minX = rectangles[0][0], minY = rectangles[0][1];
                int maxX = rectangles[0][2], maxY = rectangles[0][3];
                Map<Pair, Integer> cnt = new HashMap<>();

                for (int[] r : rectangles) {
                    // 1. 样例 1 中，观察本行执行后 area 的变化（节选）  4 → 5 → 7 → 8。
                    area += (r[2] - r[0]) * 1L * (r[3] - r[1]);

                    // 2. minX 是滚动维护的历史最小值。新候选 r[0] 不能改进时保留原值。
                    minX = Math.min(minX, r[0]);
                    minY = Math.min(minY, r[1]);
                    // 3. maxX 是滚动维护的历史最大值。新候选 r[2] 不能改进时保留原值。
                    maxX = Math.max(maxX, r[2]);
                    maxY = Math.max(maxY, r[3]);

                    cnt.merge(new Pair(r[0], r[1]), 1, Integer::sum);
                    cnt.merge(new Pair(r[0], r[3]), 1, Integer::sum);
                    cnt.merge(new Pair(r[2], r[3]), 1, Integer::sum);
                    cnt.merge(new Pair(r[2], r[1]), 1, Integer::sum);
                }

                if (area != (long) (maxX - minX) * (maxY - minY)
                    || cnt.getOrDefault(new Pair(minX, minY), 0) != 1
                    || cnt.getOrDefault(new Pair(minX, maxY), 0) != 1
                    || cnt.getOrDefault(new Pair(maxX, maxY), 0) != 1
                    || cnt.getOrDefault(new Pair(maxX, minY), 0) != 1) {
                    return false;
                }

                cnt.remove(new Pair(minX, minY));
                cnt.remove(new Pair(minX, maxY));
                cnt.remove(new Pair(maxX, maxY));
                cnt.remove(new Pair(maxX, minY));

                return cnt.values().stream().allMatch(c -> c == 2 || c == 4);
            }

            private static class Pair {
                final int first;
                final int second;

                Pair(int first, int second) {
                    this.first = first;
                    this.second = second;
                }

                @Override
                public boolean equals(Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null || getClass() != o.getClass()) {
                        return false;
                    }
                    Pair pair = (Pair) o;
                    return first == pair.first && second == pair.second;
                }

                @Override
                public int hashCode() {
                    return Objects.hash(first, second);
                }
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/391.%20Perfect%20Rectangle
     */
    public static class Method2 {
        public static class Solution {
          public boolean isRectangleCover(int[][] rectangles) {
            int area = 0;
            // 1. 给 x1 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int x1 = Integer.MAX_VALUE;
            int y1 = Integer.MAX_VALUE;
            // 2. 给 x2 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int x2 = Integer.MIN_VALUE;
            int y2 = Integer.MIN_VALUE;
            Set<String> corners = new HashSet<>();

            for (int[] r : rectangles) {
              area += (r[2] - r[0]) * (r[3] - r[1]);
              // 3. x1 是滚动维护的历史最小值。新候选 r[0] 不能改进时保留原值。
              x1 = Math.min(x1, r[0]);
              y1 = Math.min(y1, r[1]);
              // 4. 样例 1 中，观察本行执行后 x2 的变化（节选）  3 → 4 → 4 → 4。
              x2 = Math.max(x2, r[2]);
              y2 = Math.max(y2, r[3]);

              // the four points of the current rectangle
              String[] points = new String[] {r[0] + " " + r[1], //
                                              r[0] + " " + r[3], //
                                              r[2] + " " + r[1], //
                                              r[2] + " " + r[3]};
              for (final String point : points)
                if (!corners.add(point))
                  corners.remove(point);
            }

            if (corners.size() != 4)
              return false;
            if (!corners.contains(x1 + " " + y1) || //
                !corners.contains(x1 + " " + y2) || //
                !corners.contains(x2 + " " + y1) || //
                !corners.contains(x2 + " " + y2))
              return false;
            return area == (x2 - x1) * (y2 - y1);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(391, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":391,\"name\":\"isRectangleCover\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]],\"expected\":true},{\"inputs\":[[[1,1,2,3],[1,3,2,4],[3,1,4,2],[3,2,4,4]]],\"expected\":false},{\"inputs\":[[[1,1,3,3],[3,1,4,2],[1,3,2,4],[2,2,4,4]]],\"expected\":false}]}";
}
