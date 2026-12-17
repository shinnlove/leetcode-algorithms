package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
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
 * LeetCode 939 · 最小面积矩形 / Minimum Area Rectangle · Medium
 * 配套笔记  ../LT_0939_数组与哈希_最小面积矩形.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[1,3],[3,1],[3,3],[2,2]]] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1289
 * https://leetcode.cn/problems/minimum-area-rectangle/
 * 哈希表 + 排序 + 枚举、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0939.Minimum%20Area%20Rectangle/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/939.%20Minimum%20Area%20Rectangle
 */
public class LT0939MinimumAreaRectangle {
    public int minAreaRect(int[][] points) {
        return new Method1.Solution().minAreaRect(points);
    }

    public int minAreaRectV2(int[][] points) {
        return new Method2.Solution().minAreaRect(points);
    }

    /**
     * 解法 1 · 哈希表 + 排序 + 枚举
     * 轴对齐矩形由两对相同纵坐标撑开。 $n≤ 500$，枚举四个点不可行，枚举同一竖线上的点对则可以。按 $x$ 分组并排序，从左向右扫；对当前竖线上的每一对 $(y_1,y_2)$，若该对曾在更左的竖线出现，即可用两次出现的 $x$ 差计算面积。哈希表记下每对纵坐标最近一次的 $x$。
     * 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 是点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0939.Minimum%20Area%20Rectangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minAreaRect(int[][] points) {
                TreeMap<Integer, List<Integer>> d = new TreeMap<>();
                for (var p : points) {
                    int x = p[0], y = p[1];
                    // 1. 只有第一次遇到键 x 才创建并写入 d，后续操作都复用同一份值。
                    d.computeIfAbsent(x, k -> new ArrayList<>()).add(y);
                }
                Map<Integer, Integer> pos = new HashMap<>();
                int ans = 1 << 30;
                for (var e : d.entrySet()) {
                    int x = e.getKey();
                    // 2. 样例 1 中，观察本行执行后 ys 的变化（节选）  [1,3] → [2] → [1,3]。
                    var ys = e.getValue();
                    Collections.sort(ys);
                    int n = ys.size();
                    for (int i = 0; i < n; ++i) {
                        int y1 = ys.get(i);
                        // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                        for (int j = i + 1; j < n; ++j) {
                            int y2 = ys.get(j);
                            int p = y1 * 40001 + y2;
                            if (pos.containsKey(p)) {
                                // 4. ans 是滚动维护的历史最小值。新候选 (x - pos.get(p)) * (y2 - y1) 不能改进时保留原值。
                                ans = Math.min(ans, (x - pos.get(p)) * (y2 - y1));
                            }
                            pos.put(p, x);
                        }
                    }
                }
                return ans == 1 << 30 ? 0 : ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/939.%20Minimum%20Area%20Rectangle
     */
    public static class Method2 {
        public static class Solution {
          public int minAreaRect(int[][] points) {
            // 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;
            Map<Integer, Set<Integer>> xToYs = new HashMap<>();

            for (int[] p : points) {
              xToYs.putIfAbsent(p[0], new HashSet<>());
              xToYs.get(p[0]).add(p[1]);
            }

            for (int i = 1; i < points.length; ++i)
              for (int j = 0; j < i; ++j) {
                int[] p = points[i];
                int[] q = points[j];
                if (p[0] == q[0] || p[1] == q[1])
                  continue;
                if (xToYs.get(p[0]).contains(q[1]) && xToYs.get(q[0]).contains(p[1]))
                  ans = Math.min(ans, Math.abs(p[0] - q[0]) * Math.abs(p[1] - q[1]));
              }

            return ans == Integer.MAX_VALUE ? 0 : ans;
          }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0939_minimum_area_rectangle/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minAreaRect(int[][] points) {
                if (points.length < 4) {
                    return 0;
                }
                Map<Integer, Set<Integer>> map = new HashMap<>();
                for (int[] p : points) {
                    map.putIfAbsent(p[0], new HashSet<>());
                    map.get(p[0]).add(p[1]);
                }
                Arrays.sort(
                        points,
                        (a, b) ->
                                (a[0] == b[0]) ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

                // 1. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int min = Integer.MAX_VALUE;
                for (int i = 0; i < points.length - 2; i++) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < points.length - 1; j++) {
                        int[] p1 = points[i];
                        int[] p2 = points[j];
                        // 3. 样例 1 中，观察本行执行后 area 的变化（节选）  0 → 1 → 0 → 1。
                        int area = Math.abs((p1[0] - p2[0]) * (p1[1] - p2[1]));
                        if (area >= min || area == 0) {
                            continue;
                        }
                        if (map.get(p1[0]).contains(p2[1]) && map.get(p2[0]).contains(p1[1])) {
                            min = area;
                        }
                    }
                }
                return min == Integer.MAX_VALUE ? 0 : min;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(939, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":939,\"name\":\"minAreaRect\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[1,3],[3,1],[3,3],[2,2]]],\"expected\":4},{\"inputs\":[[[1,1],[1,3],[3,1],[3,3],[4,1],[4,3]]],\"expected\":2}]}";
}
