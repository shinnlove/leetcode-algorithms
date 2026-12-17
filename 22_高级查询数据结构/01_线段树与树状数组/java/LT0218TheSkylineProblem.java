package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeMap;
import java.util.List;
import java.util.PriorityQueue;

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
 * LeetCode 218 · 天际线问题 / The Skyline Problem · Hard
 * 配套笔记  ../LT_0218_高级查询数据结构_天际线问题.md
 * 扫描横坐标事件，维护当前活动建筑最高高度。
 * 手算样例 2（参数列表 → 参考结果）  [[[0,2,3],[2,5,3]]] → [[0,3],[5,0]]
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #446
 * https://leetcode.cn/problems/the-skyline-problem/
 * Merge 排序
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/218.%20The%20Skyline%20Problem
 */
public class LT0218TheSkylineProblem {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        return new Method1.Solution().getSkyline(buildings);
    }

    /**
     * 解法 1 · Merge 排序
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/218.%20The%20Skyline%20Problem
     */
    public static class Method1 {
        public static class Solution {
          public List<List<Integer>> getSkyline(int[][] buildings) {
            final int n = buildings.length;
            if (n == 0)
              return new ArrayList<>();
            if (n == 1) {
              final int left = buildings[0][0];
              final int right = buildings[0][1];
              final int height = buildings[0][2];
              List<List<Integer>> ans = new ArrayList<>();
              // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[2,10]] → [[3,15]] → [[5,12]] → [[15,10]]。
              ans.add(new ArrayList<>(List.of(left, height)));
              ans.add(new ArrayList<>(List.of(right, 0)));
              return ans;
            }

            List<List<Integer>> leftSkyline = getSkyline(Arrays.copyOfRange(buildings, 0, n / 2));
            List<List<Integer>> rightSkyline = getSkyline(Arrays.copyOfRange(buildings, n / 2, n));
            return merge(leftSkyline, rightSkyline);
          }

          private List<List<Integer>> merge(List<List<Integer>> left, List<List<Integer>> right) {
            List<List<Integer>> ans = new ArrayList<>();
            int i = 0; // left's index
            int j = 0; // right's index
            int leftY = 0;
            int rightY = 0;

            while (i < left.size() && j < right.size())
              // Choose the point with the smaller x.
              if (left.get(i).get(0) < right.get(j).get(0)) {
                leftY = left.get(i).get(1); // Update the ongoing `leftY`.
                addPoint(ans, left.get(i).get(0), Math.max(left.get(i++).get(1), rightY));
              } else {
                rightY = right.get(j).get(1); // Update the ongoing `rightY`.
                addPoint(ans, right.get(j).get(0), Math.max(right.get(j++).get(1), leftY));
              }

            // 2. 边界自测  令 i 恰好等于 left.size()，不会进入循环体。若改变比较符号，最小反例是什么？
            while (i < left.size())
              addPoint(ans, left.get(i).get(0), left.get(i++).get(1));

            while (j < right.size())
              addPoint(ans, right.get(j).get(0), right.get(j++).get(1));

            return ans;
          }

          private void addPoint(List<List<Integer>> ans, int x, int y) {
            if (!ans.isEmpty() && ans.get(ans.size() - 1).get(0) == x) {
              ans.get(ans.size() - 1).set(1, y);
              return;
            }
            if (!ans.isEmpty() && ans.get(ans.size() - 1).get(1) == y)
              return;
            ans.add(new ArrayList<>(List.of(x, y)));
          }
        }
    }


    /**
     * 解法 2 · 哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0201_0300/s0218_the_skyline_problem/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> getSkyline(int[][] buildings) {
                List<List<Integer>> list = new ArrayList<>();
                List<int[]> lines = new ArrayList<>();
                for (int[] building : buildings) {
                    lines.add(new int[] {building[0], building[2]});
                    lines.add(new int[] {building[1], -building[2]});
                }
                lines.sort((a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                TreeMap<Integer, Integer> map = new TreeMap<>();
                map.put(0, 1);
                int prev = 0;
                for (int[] line : lines) {
                    if (line[1] > 0) {
                        // 1. 查 map 时，键 line[1] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        map.put(line[1], map.getOrDefault(line[1], 0) + 1);
                    } else {
                        int f = map.get(-line[1]);
                        if (f == 1) {
                            map.remove(-line[1]);
                        } else {
                            map.put(-line[1], f - 1);
                        }
                    }
                    // 2. 样例 1 中，观察本行执行后 curr 的变化（节选）  10 → 15 → 15 → 12。
                    int curr = map.lastKey();
                    if (curr != prev) {
                        list.add(Arrays.asList(line[0], curr));
                        prev = curr;
                    }
                }
                return list;
            }
        }
    }

    /**
     * 解法 3 · 优先队列、排序、队列
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/09-Priority-Queue%28Heap%29/3-Advance/0218-the-skyline-problem/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public List<List<Integer>> getSkyline(int[][] buildings) {
                // 第 1 步：预处理
                List<int[]> buildingPoints = new ArrayList<>();
                for (int[] b : buildings) {
                    // 负号表示左边高度的转折点
                    buildingPoints.add(new int[]{b[0], -b[2]});
                    buildingPoints.add(new int[]{b[1], b[2]});
                }

                // 第 2 步：按照横坐标排序，横坐标相同的时候，高度高的在前面
                buildingPoints.sort((a, b) -> {
                    if (a[0] != b[0]) {
                        return a[0] - b[0];
                    } else {
                        return a[1] - b[1];
                    }
                });

                // 第 3 步：扫描一遍动态计算出结果
                PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
                // 最开始的时候，需要产生高度差，所以需要加上一个高度为 0，宽度为 0 的矩形
                maxHeap.offer(0);
                // 为了计算高度差，需要保存之前最高的高度
                int lastHeight = 0;
                List<List<Integer>> res = new ArrayList<>();
                for (int[] buildingPoint : buildingPoints) {
                    if (buildingPoint[1] < 0) {
                        // 说明此时是「从下到上」，纵坐标参与选拔最大值，请见「规则 1」
                        maxHeap.offer(-buildingPoint[1]);
                    } else {
                        // 说明此时是「从上到到」，纵坐标不参与选拔最大值，请见「规则 2」
                        // 注意：Java 里优先队列的 remove 需要线性扫描到这个元素，然后移除
                        // 时间复杂度为 O(N \log N)，这一步是耗时操作
                        maxHeap.remove(buildingPoint[1]);
                    }

                    // 样例 1 中，观察本行执行后 curHeight 的变化（节选）  10 → 15 → 15 → 12。
                    int curHeight = maxHeap.peek();
                    // 有高度差，才有关键点出现
                    if (curHeight != lastHeight) {
                        // 正在扫过的左端点的值
                        res.add(Arrays.asList(buildingPoint[0], curHeight));
                        // 当前高度成为计算高度差的标准
                        lastHeight = curHeight;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(218, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":218,\"name\":\"getSkyline\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]],\"expected\":[[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]},{\"inputs\":[[[0,2,3],[2,5,3]]],\"expected\":[[0,3],[5,0]]}]}";
}
