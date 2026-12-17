package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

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
 * LeetCode 1182 · 与目标颜色间的最短距离 / Shortest Distance to Target Color · Medium
 * 配套笔记  ../LT_1182_二分查找_与目标颜色间的最短距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2,1,3,2,2,3,3],[[1,3],[2,2],[6,1]]] → [3,0,3]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1789
 * https://leetcode.cn/problems/shortest-distance-to-target-color/
 * 预处理
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1182.Shortest%20Distance%20to%20Target%20Color/README.md
 */
public class LT1182ShortestDistanceToTargetColor {
    public List<Integer> shortestDistanceColor(int[] colors, int[][] queries) {
        return new Method1.Solution().shortestDistanceColor(colors, queries);
    }

    /**
     * 解法 1 · 预处理
     * 每次查询若从 $i$ 向两侧找颜色 $c$，总时间与查询次数、数组长度之积成正比。颜色只有三种，可预处理每个位置左侧、右侧最近的 $1/2/3$ 下标，查询时取两侧距离的较小值；哨兵 $\pm\infty$ 使缺失颜色自然大于 $n$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 colors 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1182.Shortest%20Distance%20to%20Target%20Color/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> shortestDistanceColor(int[] colors, int[][] queries) {
                int n = colors.length;
                final int inf = 1 << 30;
                int[][] right = new int[n + 1][3];
                Arrays.fill(right[n], inf);
                for (int i = n - 1; i >= 0; --i) {
                    for (int j = 0; j < 3; ++j) {
                        right[i][j] = right[i + 1][j];
                    }
                    right[i][colors[i] - 1] = i;
                }
                int[][] left = new int[n + 1][3];
                Arrays.fill(left[0], -inf);
                for (int i = 1; i <= n; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        left[i][j] = left[i - 1][j];
                    }
                    left[i][colors[i - 1] - 1] = i - 1;
                }
                List<Integer> ans = new ArrayList<>();
                for (int[] q : queries) {
                    int i = q[0], c = q[1] - 1;
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  3 → 0 → 3。
                    int d = Math.min(i - left[i + 1][c], right[i][c] - i);
                    ans.add(d > n ? -1 : d);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 时间 O(n)，空间
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1182.%20Shortest%20Distance%20to%20Target%20Color
     */
    public static class Method2 {
        public static class Solution {
          public List<Integer> shortestDistanceColor(int[] colors, int[][] queries) {
            final int NUM_COLOR = 3;
            final int n = colors.length;
            List<Integer> ans = new ArrayList<>();
            // left[i][c] := the closest index of color c in index i to the left
            int[][] left = new int[n][NUM_COLOR + 1];
            // right[i][c] := the closest index of color c in index i to the right
            int[][] right = new int[n][NUM_COLOR + 1];

            int[] colorToClosestIndex = {0, -1, -1, -1}; // 0-indexed, -1 := N/A
            for (int i = 0; i < n; ++i) {
              colorToClosestIndex[colors[i]] = i;
              for (int c = 1; c <= NUM_COLOR; ++c)
                left[i][c] = colorToClosestIndex[c];
            }

            colorToClosestIndex = new int[] {0, -1, -1, -1}; // Reset
            for (int i = n - 1; i >= 0; --i) {
              colorToClosestIndex[colors[i]] = i;
              for (int c = 1; c <= NUM_COLOR; ++c)
                right[i][c] = colorToClosestIndex[c];
            }

            for (int[] query : queries) {
              final int i = query[0];
              final int c = query[1];
              final int leftDist = left[i][c] == -1 ? Integer.MAX_VALUE : i - left[i][c];
              final int rightDist = right[i][c] == -1 ? Integer.MAX_VALUE : right[i][c] - i;
              final int minDist = Math.min(leftDist, rightDist);
              // 样例 1 中，观察本行执行后 ans 的变化（节选）  [3] → [3,0] → [3,0,3]。
              ans.add(minDist == Integer.MAX_VALUE ? -1 : minDist);
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 二分查找、哈希表
     * 按操作计，时间 O(L+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1182.java
     */
    public static class Method3 {
        public static class Solution {
        public List<Integer> shortestDistanceColor(int[] colors, int[][] queries) {
            Map<Integer, List<Integer>> map = buildMap(colors);
            List<Integer> result = new ArrayList<>();
            for (int[] query : queries) {
                result.add(binarySearch(query[0], map.get(query[1])));
            }
            return result;
        }

        private Integer binarySearch(int index, List<Integer> indices) {
            if (indices == null) {
                return -1;
            }
            int left = 0;
            // 1. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int right = indices.size() - 1;
            int minDistance = Integer.MAX_VALUE;
            while (left <= right) {
                // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                int mid = left + (right - left) / 2;
                if (indices.get(mid) == index) {
                    return 0;
                } else if (indices.get(mid) > index) {
                    // 3. minDistance 是滚动维护的历史最小值。新候选 indices.get(mid) - index 不能改进时保留原值。
                    minDistance = Math.min(minDistance, indices.get(mid) - index);
                    right = mid - 1;
                } else {
                    minDistance = Math.min(minDistance, index - indices.get(mid));
                    left = mid + 1;
                }
            }
            return minDistance;
        }

        private Map<Integer, List<Integer>> buildMap(int[] colors) {
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < colors.length; i++) {
                if (!map.containsKey(colors[i])) {
                    // 4. 样例 1 中，观察本行执行后 map 的变化（节选）  {1:[]} → {1:[0,1],2:[]} → {1:[0,1,3],2:[2],3:[]}。
                    map.put(colors[i], new ArrayList<>());
                }
                map.get(colors[i]).add(i);
            }
            return map;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1182, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1182,\"name\":\"shortestDistanceColor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2,1,3,2,2,3,3],[[1,3],[2,2],[6,1]]],\"expected\":[3,0,3]},{\"inputs\":[[1,2],[[0,3]]],\"expected\":[-1]}]}";
}
