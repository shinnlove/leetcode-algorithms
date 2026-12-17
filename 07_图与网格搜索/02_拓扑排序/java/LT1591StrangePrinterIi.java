package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 1591 · 奇怪的打印机 II / Strange Printer II · Hard
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1984
 * https://leetcode.cn/problems/strange-printer-ii/
 * 哈希集合
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1591.%20Strange%20Printer%20II
 */
public class LT1591StrangePrinterIi {
    public boolean isPrintable(int[][] targetGrid) {
        return new Method1.Solution().isPrintable(targetGrid);
    }

    /**
     * 解法 1 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(60 · mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1591.%20Strange%20Printer%20II
     */
    public static class Method1 {
        public static enum State { INIT, VISITING, VISITED }

        public static class Solution {
          public boolean isPrintable(int[][] targetGrid) {
            final int MAX_COLOR = 60;
            final int m = targetGrid.length;
            final int n = targetGrid[0].length;
            // graph[u] := {v1, v2} means v1 and v2 cover u
            Set<Integer>[] graph = new HashSet[MAX_COLOR + 1];

            for (int color = 1; color <= MAX_COLOR; ++color) {
              // Get the rectangle of the current color.
              int minI = m;
              int minJ = n;
              int maxI = -1;
              int maxJ = -1;
              for (int i = 0; i < m; ++i)
                for (int j = 0; j < n; ++j)
                  if (targetGrid[i][j] == color) {
                    minI = Math.min(minI, i);
                    minJ = Math.min(minJ, j);
                    maxI = Math.max(maxI, i);
                    maxJ = Math.max(maxJ, j);
                  }
              // Add any color covering the current as the children.
              graph[color] = new HashSet<>();
              for (int i = minI; i <= maxI; ++i)
                for (int j = minJ; j <= maxJ; ++j)
                  if (targetGrid[i][j] != color) {
                    graph[color].add(targetGrid[i][j]);
                  }
            }

            State[] states = new State[MAX_COLOR + 1];

            for (int color = 1; color <= MAX_COLOR; ++color)
              if (hasCycle(graph, color, states))
                return false;

            return true;
          }

          private boolean hasCycle(Set<Integer>[] graph, int u, State[] states) {
            if (states[u] == State.VISITING)
              return true;
            if (states[u] == State.VISITED)
              return false;
            states[u] = State.VISITING;
            for (int v : graph[u])
              if (hasCycle(graph, v, states))
                return true;
            states[u] = State.VISITED;
            return false;
          }
        }
    }


    /**
     * 解法 2 · 哈希集合、递归
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1591_strange_printer_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPrintable(int[][] targetGrid) {
                int[][] colorBound = new int[61][4];
                Set<Integer> colors = new HashSet<>();
                // prepare colorBound with Max and Min integer for later compare
                for (int i = 0; i < colorBound.length; i++) {
                    for (int j = 0; j < colorBound[0].length; j++) {
                        if (j == 0 || j == 1) {
                            colorBound[i][j] = Integer.MAX_VALUE;
                        } else {
                            colorBound[i][j] = Integer.MIN_VALUE;
                        }
                    }
                }
                // find the color range for each color
                // each color i has a colorBound[i] with {min_i, min_j, max_i, max_j}
                for (int i = 0; i < targetGrid.length; i++) {
                    for (int j = 0; j < targetGrid[0].length; j++) {
                        colorBound[targetGrid[i][j]][0] = Math.min(colorBound[targetGrid[i][j]][0], i);
                        colorBound[targetGrid[i][j]][1] = Math.min(colorBound[targetGrid[i][j]][1], j);
                        colorBound[targetGrid[i][j]][2] = Math.max(colorBound[targetGrid[i][j]][2], i);
                        colorBound[targetGrid[i][j]][3] = Math.max(colorBound[targetGrid[i][j]][3], j);
                        colors.add(targetGrid[i][j]);
                    }
                }
                boolean[] printed = new boolean[61];
                boolean[][] visited = new boolean[targetGrid.length][targetGrid[0].length];
                // DFS all the colors, skip the color already be printed
                for (Integer color : colors) {
                    if (printed[color]) {
                        continue;
                    }
                    if (!dfs(targetGrid, printed, colorBound, visited, color)) {
                        return false;
                    }
                }
                // if all color has been printed, then return true
                return true;
            }

            private boolean dfs(
                    int[][] targetGrid,
                    boolean[] printed,
                    int[][] colorBound,
                    boolean[][] visited,
                    int color) {
                printed[color] = true;
                for (int i = colorBound[color][0]; i <= colorBound[color][2]; i++) {
                    for (int j = colorBound[color][1]; j <= colorBound[color][3]; j++) {
                        // if i, j is already visited, skip
                        if (visited[i][j]) {
                            continue;
                        }
                        // if we find a different color, then check if the color is already printed, if so,
                        // return false
                        // otherwise, dfs the range of the new color
                        if (targetGrid[i][j] != color) {
                            if (printed[targetGrid[i][j]]) {
                                return false;
                            }
                            if (!dfs(targetGrid, printed, colorBound, visited, targetGrid[i][j])) {
                                return false;
                            }
                        }
                        visited[i][j] = true;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1591, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1591,\"name\":\"isPrintable\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,1,1],[1,2,2,1],[1,2,2,1],[1,1,1,1]]],\"expected\":true},{\"inputs\":[[[1,1,1,1],[1,1,3,3],[1,1,3,4],[5,5,1,4]]],\"expected\":true},{\"inputs\":[[[1,2,1],[2,1,2],[1,2,1]]],\"expected\":false},{\"inputs\":[[[1,1,1],[3,1,3]]],\"expected\":false}]}";
}
