package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 329 · 矩阵中的最长递增路径 / Longest Increasing Path in a Matrix · Hard
 * 配套笔记  ../LT_0329_图与网格搜索_矩阵中的最长递增路径.md
 * 严格递增保证无环，可记忆化搜索或按出度拓扑。
 * 手算样例 1（参数列表 → 参考结果）  [[[9,9,4],[6,6,8],[2,1,1]]] → 4
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #286
 * https://leetcode.cn/problems/longest-increasing-path-in-a-matrix/
 * 记忆化搜索、动态规划 (自顶向下)、Topological Sort (Kahn's Algorithm)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0329.Longest%20Increasing%20Path%20in%20a%20Matrix/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
 */
public class LT0329LongestIncreasingPathInAMatrix {
    public int longestIncreasingPath(int[][] matrix) {
        return new Method1.Solution().longestIncreasingPath(matrix);
    }

    public int longestIncreasingPathV2(int[][] matrix) {
        return new Method2.Solution().longestIncreasingPath(matrix);
    }

    public int longestIncreasingPathV3(int[][] matrix) {
        return new Method3.Solution().longestIncreasingPath(matrix);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 四向严格递增路径的最长长度。朴素 DFS 会在同一格子重复出发。路径无环（值严格增大），子问题无后效。 $dfs(i,j)$ 取四邻中更大格子的最长路径再加一。记忆化后每个格子只算一次，答案为所有起点的最大值。 我们设计一个函数 $dfs(i, j)$，它表示从矩阵中的坐标 $(i, j)$ 出发，可以得到的最长递增路径的长度。那么答案就是 $max_{i, j} dfs(i, j)$。 函数 $dfs(i, j)$ 的执行逻辑如下： - 如果 $(i, j)$ 已经被访问过，直接返回 $f(i, j)$； - 否则对 $(i, j)$ 进行搜索，搜索四个方向的坐标 $(x, y)$，如果满足 $0 ≤ x < m, 0 ≤ y < n$ 以及 $matrix[x][y] \gt matrix[i][j]$，那么对 $(x, y)$ 进行搜索。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0329.Longest%20Increasing%20Path%20in%20a%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] matrix;
            private int[][] f;

            public int longestIncreasingPath(int[][] matrix) {
                // 四向严格递增路径的最长长度。朴素 DFS 会在同一格子重复出发。路径无环（值严格增大），子问题无后效。 dfs(i,j) 取四邻中更大格子的最长路径再加一。记忆化后每个格子只算一次，答案为所有起点的最大值。
                m = matrix.length;
                n = matrix[0].length;
                f = new int[m][n];
                this.matrix = matrix;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 1. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                        ans = Math.max(ans, dfs(i, j));
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                if (f[i][j] != 0) {
                    return f[i][j];
                }
                // 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k];
                    int y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && matrix[x][y] > matrix[i][j]) {
                        // 3. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = Math.max(f[i][j], dfs(x, y));
                    }
                }
                return ++f[i][j];
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * We want the length of the longest path in a grid where every move goes to a strictly larger value, and we can move in 4 directions (up, down, left, right). A plain `dfs` tries many paths repeatedly. The key improvement is to notice this: If we start from the same cell `(r, c)`, the best (longest) increasing path from that cell is always the same. So instead of recomputing it again and again, we store it in a cache (`dp`). T…
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
     */
    public static class Method2 {
        public static class Solution {
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            int[][] dp;

            private int dfs(int[][] matrix, int r, int c, int prevVal) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                if (r < 0 || r >= ROWS || c < 0 ||
                    c >= COLS || matrix[r][c] <= prevVal) {
                    return 0;
                }
                if (dp[r][c] != -1) return dp[r][c];

                int res = 1;
                for (int[] d : directions) {
                    res = Math.max(res, 1 + dfs(matrix, r + d[0],
                                            c + d[1], matrix[r][c]));
                }
                return dp[r][c] = res;
            }

            public int longestIncreasingPath(int[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                int LIP = 0;
                dp = new int[ROWS][COLS];
                for (int i = 0; i < ROWS; i++) {
                    for (int j = 0; j < COLS; j++) {
                        dp[i][j] = -1;
                    }
                }
                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        // 2. 样例 1 中，观察本行执行后 LIP 的变化（节选）  1 → 1 → 2 → 2。
                        LIP = Math.max(LIP, dfs(matrix, r, c, Integer.MIN_VALUE));
                    }
                }
                return LIP;
            }
        }
    }

    /**
     * 解法 3 · Topological Sort (Kahn's Algorithm)
     * We can think of the matrix as a directed graph: - each cell is a node - we draw a directed edge from a smaller value to a larger value (only for 4-direction neighbors) Because edges always go from smaller to larger, the graph has no cycles (values must strictly increase), so it is a DAG. In a DAG, the longest path length can be found using topological order. Kahn’s algorithm (BFS with indegrees) processes nodes level by level:
     * 时间: O(m * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestIncreasingPath(int[][] matrix) {
                int ROWS = matrix.length, COLS = matrix[0].length;
                int[][] indegree = new int[ROWS][COLS];
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

                for (int r = 0; r < ROWS; ++r) {
                    for (int c = 0; c < COLS; ++c) {
                        for (int[] d : directions) {
                            // 2. 样例 1 中，观察本行执行后 nr 的变化（节选）  -1 → 1 → 0 → 0。
                            int nr = r + d[0], nc = c + d[1];
                            if (nr >= 0 && nr < ROWS && nc >= 0 &&
                                nc < COLS && matrix[nr][nc] < matrix[r][c]) {
                                indegree[r][c]++;
                            }
                        }
                    }
                }

                Queue<int[]> q = new LinkedList<>();
                for (int r = 0; r < ROWS; ++r) {
                    for (int c = 0; c < COLS; ++c) {
                        if (indegree[r][c] == 0) {
                            q.offer(new int[]{r, c});
                        }
                    }
                }

                int LIS = 0;
                while (!q.isEmpty()) {
                    int size = q.size();
                    for (int i = 0; i < size; ++i) {
                        int[] node = q.poll();
                        int r = node[0], c = node[1];
                        for (int[] d : directions) {
                            int nr = r + d[0], nc = c + d[1];
                            if (nr >= 0 && nr < ROWS && nc >= 0 &&
                                nc < COLS && matrix[nr][nc] > matrix[r][c]) {
                                // 3. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                                if (--indegree[nr][nc] == 0) {
                                    q.offer(new int[]{nr, nc});
                                }
                            }
                        }
                    }
                    LIS++;
                }
                return LIS;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(329, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":329,\"name\":\"longestIncreasingPath\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[9,9,4],[6,6,8],[2,1,1]]],\"expected\":4},{\"inputs\":[[[3,4,5],[3,2,6],[2,2,1]]],\"expected\":4},{\"inputs\":[[[1]]],\"expected\":1}]}";
}
