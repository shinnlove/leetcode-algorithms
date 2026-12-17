package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1559 · 二维网格图中探测环 / Detect Cycles in 2D Grid · Medium
 * 配套笔记  ../LT_1559_图与网格搜索_二维网格图中探测环.md
 * 手算样例 1（参数列表 → 参考结果）  [[["a","a","a","a"],["a","b","b","a"],["a","b","b","a"],["a","a","a","a"]]] → true
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #884
 * https://leetcode.cn/problems/detect-cycles-in-2d-grid/
 * BFS、DFS、并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1559.Detect%20Cycles%20in%202D%20Grid/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/detect-cycles-in-2d-grid.cpp
 */
public class LT1559DetectCyclesIn2dGrid {
    public boolean containsCycle(char[][] grid) {
        return new Method1.Solution().containsCycle(grid);
    }

    public boolean containsCycleV2(char[][] grid) {
        return new Method2.Solution().containsCycle(grid);
    }

    public boolean containsCycleV3(char[][] grid) {
        return new Method3.Solution().containsCycle(grid);
    }

    /**
     * 解法 1 · BFS
     * 判断网格中是否存在长度至少为 $4$、字符相同的环。 $m,n$ 不大，一次图搜索即可，但必须排除立刻走回父格造成的假环。 对每个未访问格做广度优先：只走向同字符邻居，并记下父坐标。若邻居已被访问且不是父格，则找到环。同一连通块只搜一次。 我们可以遍历二维网格中的每一个格子，对于每一个格子，如果格子 $grid[i][j]$ 未被访问过，我们就从该格子开始进行广度优先搜索，搜索过程中，我们需要记录每一个格子的父节点，以及上一个格子的坐标，如果下一个格子的值与当前格子的值相同，且不是上一个格子，并且已经被访问过，那么就说明存在环，返回 $true$。遍历完所有格子后，如果没有找到环，返回 $false$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1559.Detect%20Cycles%20in%202D%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean containsCycle(char[][] grid) {
                // 判断网格中是否存在长度至少为 4、字符相同的环。 m,n 不大，一次图搜索即可，但必须排除立刻走回父格造成的假环。 对每个未访问格做广度优先：只走向同字符邻居，并记下父坐标。若邻居已被访问且不是父格，则找到环。同一连通块只搜一次。
                int m = grid.length, n = grid[0].length;
                boolean[][] vis = new boolean[m][n];
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                final int[] dirs = {-1, 0, 1, 0, -1};
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (!vis[i][j]) {
                            Deque<int[]> q = new ArrayDeque<>();
                            q.offer(new int[] {i, j, -1, -1});
                            // 2. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[i][j] = true;
                            while (!q.isEmpty()) {
                                int[] p = q.poll();
                                int x = p[0], y = p[1], px = p[2], py = p[3];
                                for (int k = 0; k < 4; ++k) {
                                    // 3. 样例 1 中，观察本行执行后 nx 的变化（节选）  -1 → 0 → 1 → 0。
                                    int nx = x + dirs[k], ny = y + dirs[k + 1];
                                    if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                                        if (grid[nx][ny] != grid[x][y] || (nx == px && ny == py)) {
                                            continue;
                                        }
                                        if (vis[nx][ny]) {
                                            return true;
                                        }
                                        q.offer(new int[] {nx, ny, x, y});
                                        // 4. 记录已访问的位置 nx, ny。若其他路径也能到达这里，需要判断标记的有效期。
                                        vis[nx][ny] = true;
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 广度优先需要显式队列，深度优先用递归栈表达同一父指针判定，代码更短。访问标记与「非父且已访问则为环」的规则不变，只是遍历次序不同。 我们可以遍历二维网格中的每一个格子，对于每一个格子，如果格子 $grid[i][j]$ 未被访问过，我们就从该格子开始进行深度优先搜索，搜索过程中，我们需要记录每一个格子的父节点，以及上一个格子的坐标，如果下一个格子的值与当前格子的值相同，且不是上一个格子，并且已经被访问过，那么就说明存在环，返回 $true$。遍历完所有格子后，如果没有找到环，返回 $false$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1559.Detect%20Cycles%20in%202D%20Grid/README.md
     */
    public static class Method2 {
        public static class Solution {
            private char[][] grid;
            private boolean[][] vis;
            // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            private final int[] dirs = {-1, 0, 1, 0, -1};
            private int m;
            private int n;

            public boolean containsCycle(char[][] grid) {
                // 广度优先需要显式队列，深度优先用递归栈表达同一父指针判定，代码更短。访问标记与「非父且已访问则为环」的规则不变，只是遍历次序不同。
                this.grid = grid;
                m = grid.length;
                n = grid[0].length;
                vis = new boolean[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (!vis[i][j] && dfs(i, j, -1, -1)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            private boolean dfs(int x, int y, int px, int py) {
                // 2. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                vis[x][y] = true;
                for (int k = 0; k < 4; ++k) {
                    // 3. 样例 1 中，观察本行执行后 nx 的变化（节选）  -1 → 0 → -1 → 0。
                    int nx = x + dirs[k], ny = y + dirs[k + 1];
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                        if (grid[nx][ny] != grid[x][y] || (nx == px && ny == py)) {
                            continue;
                        }
                        if (vis[nx][ny] || dfs(nx, ny, x, y)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 并查集
     * 时间 O(m * n * α(n)) ~= O(m * n)，空间 O(m * n)
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/10-Union-Find/2-Advance/1559-detect-cycles-in-2d-grid/src/Solution2.java
     */
    public static class Method3 {
        public static class Solution {

            private int rows;
            private int cols;

            // 方法二：并查集

            public boolean containsCycle(char[][] grid) {
                rows = grid.length;
                cols = grid[0].length;
                // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[][] directions = new int[][]{{1, 0}, {0, 1}};
                UnionFind unionFind = new UnionFind(cols * rows);
                for (int i = 0; i < rows; ++i) {
                    for (int j = 0; j < cols; ++j) {
                        // 2. 样例 1 中，观察本行执行后 current 的变化（节选）  a → a → a → a。
                        char current = grid[i][j];
                        for (int[] direction : directions) {
                            int newX = i + direction[0];
                            int newY = j + direction[1];
                            if (inArea(newX, newY) && current == grid[newX][newY]) {
                                if (unionFind.union(getIndex(i, j), getIndex(newX, newY))) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }

            private boolean inArea(int x, int y) {
                return 0 <= x && x < rows && 0 <= y && y < cols;
            }

            private int getIndex(int x, int y) {
                return x * cols + y;
            }

            private class UnionFind {

                private int[] parent;

                public UnionFind(int N) {
                    parent = new int[N];
                    for (int i = 0; i < N; ++i) {
                        parent[i] = i;
                    }
                }

                private int find(int x) {
                    if (parent[x] != x) {
                        // 完全压缩
                        parent[x] = find(parent[x]);
                    }
                    return parent[x];
                }

                /**
                 * @param x
                 * @param y
                 * @return 如果在同一个集合中，返回 true
                 */
                public boolean union(int x, int y) {
                    int parentX = find(x);
                    int parentY = find(y);
                    if (parentX == parentY) {
                        return true;
                    }
                    if (parentX < parentY) {
                        parent[parentY] = parentX;
                    } else {
                        parent[parentX] = parentY;
                    }
                    return false;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1559, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1559,\"name\":\"containsCycle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"a\",\"a\",\"a\",\"a\"],[\"a\",\"b\",\"b\",\"a\"],[\"a\",\"b\",\"b\",\"a\"],[\"a\",\"a\",\"a\",\"a\"]]],\"expected\":true},{\"inputs\":[[[\"c\",\"c\",\"c\",\"a\"],[\"c\",\"d\",\"c\",\"c\"],[\"c\",\"c\",\"e\",\"c\"],[\"f\",\"c\",\"c\",\"c\"]]],\"expected\":true},{\"inputs\":[[[\"a\",\"b\",\"b\"],[\"b\",\"z\",\"b\"],[\"b\",\"b\",\"a\"]]],\"expected\":false}]}";
}
