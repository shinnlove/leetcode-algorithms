package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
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
 * LeetCode 542 · 01 矩阵 / 01 Matrix · Medium
 * 配套笔记  ../LT_0542_图与网格搜索_01_矩阵.md
 * 所有零同时作为距离零的源。
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0,0],[0,1,0],[0,0,0]]] → [[0,0,0],[0,1,0],[0,0,0]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #429
 * https://leetcode.cn/problems/01-matrix/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0542.01%20Matrix/README.md
 */
public class LT054201Matrix {
    public int[][] updateMatrix(int[][] mat) {
        return new Method1.Solution().updateMatrix(mat);
    }

    /**
     * 解法 1 · BFS
     * 每个 $1$ 要到最近的 $0$ 的距离。从每个 $1$ 单独 BFS 是 $O(mn)$ 次搜索。 多源 BFS：所有 $0$ 同时入队，距离为 $0$，向四向扩展未访问格子，距离加一。第一次到达即为最近 $0$。一次队列扫描覆盖全图。 我们创建一个大小和 $mat$ 一样的矩阵 $ans$，并将所有的元素初始化为 $-1$。 然后我们遍历 $mat$，将所有的 $0$ 元素的坐标 $(i, j)$ 加入队列 $q$，并将 $ans[i][j]$ 设为 $0$。 接下来，我们使用广度优先搜索，从队列中取出一个元素 $(i, j)$，并遍历其四个方向，如果该方向的元素 $(x, y)$ 满足 $0 ≤ x < m$, $0 ≤ y < n$ 且 $ans[x][y] = -1$，则将 $ans[x][y]$ 设为 $ans[i][j] + 1$，并将 $(x, y)$ 加入队列 $q$。 最后返回 $ans$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵 mat 的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0542.01%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] updateMatrix(int[][] mat) {
                // 每个 1 要到最近的 0 的距离。从每个 1 单独 BFS 是 O(mn) 次搜索。 多源 BFS：所有 0 同时入队，距离为 0，向四向扩展未访问格子，距离加一。第一次到达即为最近 0。一次队列扫描覆盖全图。
                int m = mat.length, n = mat[0].length;
                int[][] ans = new int[m][n];
                for (int[] row : ans) {
                    Arrays.fill(row, -1);
                }
                Deque<int[]> q = new ArrayDeque<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (mat[i][j] == 0) {
                            q.offer(new int[] {i, j});
                            ans[i][j] = 0;
                        }
                    }
                }
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    int i = p[0], j = p[1];
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                            ans[x][y] = ans[i][j] + 1;
                            q.offer(new int[] {x, y});
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0542_01_matrix/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[][] updateMatrix(int[][] mat) {
                int[][] dist = new int[mat.length][mat[0].length];
                for (int i = 0; i < mat.length; i++) {
                    Arrays.fill(dist[i], Integer.MAX_VALUE - 100000);
                }
                for (int i = 0; i < mat.length; i++) {
                    for (int j = 0; j < mat[0].length; j++) {
                        if (mat[i][j] == 0) {
                            dist[i][j] = 0;
                        } else {
                            // 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                            if (i > 0) {
                                dist[i][j] = Math.min(dist[i][j], dist[i - 1][j] + 1);
                            }
                            if (j > 0) {
                                dist[i][j] = Math.min(dist[i][j], dist[i][j - 1] + 1);
                            }
                        }
                    }
                }
                for (int i = mat.length - 1; i >= 0; i--) {
                    for (int j = mat[0].length - 1; j >= 0; j--) {
                        if (i < mat.length - 1) {
                            dist[i][j] = Math.min(dist[i][j], dist[i + 1][j] + 1);
                        }
                        if (j < mat[0].length - 1) {
                            dist[i][j] = Math.min(dist[i][j], dist[i][j + 1] + 1);
                        }
                    }
                }
                return dist;
            }
        }
    }


    /**
     * 解法 3 · w/ boolean array
     * 时间 O(mn)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/542.%2001%20Matrix
     */
    public static class Method3 {
        public static class Solution {
          public int[][] updateMatrix(int[][] mat) {
            final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            final int m = mat.length;
            final int n = mat[0].length;
            Queue<Pair<Integer, Integer>> q = new ArrayDeque<>();

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                if (mat[i][j] == 0)
                  q.offer(new Pair<>(i, j));
                else
                  mat[i][j] = Integer.MAX_VALUE;

            while (!q.isEmpty()) {
              final int i = q.peek().getKey();
              final int j = q.poll().getValue();
              for (int[] dir : DIRS) {
                final int x = i + dir[0];
                final int y = j + dir[1];
                if (x < 0 || x == m || y < 0 || y == n)
                  continue;
                if (mat[x][y] <= mat[i][j] + 1)
                  continue;
                q.offer(new Pair<>(x, y));
                mat[x][y] = mat[i][j] + 1;
              }
            }

            return mat;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(542, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":542,\"name\":\"updateMatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,0],[0,1,0],[0,0,0]]],\"expected\":[[0,0,0],[0,1,0],[0,0,0]]},{\"inputs\":[[[0,0,0],[0,1,0],[1,1,1]]],\"expected\":[[0,0,0],[0,1,0],[1,2,1]]}]}";
}
