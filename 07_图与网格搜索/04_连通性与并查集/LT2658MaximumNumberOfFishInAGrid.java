package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;
import java.util.Queue;
import java.util.LinkedList;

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
 * LeetCode 2658 · 网格图中鱼的最大数目 / Maximum Number of Fish in a Grid · Medium
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1125
 * https://leetcode.cn/problems/maximum-number-of-fish-in-a-grid/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2658.Maximum%20Number%20of%20Fish%20in%20a%20Grid/README.md
 */
public class LT2658MaximumNumberOfFishInAGrid {
    public int findMaxFish(int[][] grid) {
        return new Method1.Solution().findMaxFish(grid);
    }

    /**
     * 解法 1 · DFS
     * 一次出发只能在四连通水域内走遍并累加鱼数。网格至多 $10 × 10$，枚举起点并对每个连通块 DFS/BFS 即可，陆地隔开不同块。 访问过的水域置 $0$ 以免重复，块内和的最大值即答案；没有水域则为 $0$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格图的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2658.Maximum%20Number%20of%20Fish%20in%20a%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[][] grid;
            private int m;
            private int n;

            public int findMaxFish(int[][] grid) {
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] > 0) {
                            ans = Math.max(ans, dfs(i, j));
                        }
                    }
                }
                return ans;
            }

            private int dfs(int i, int j) {
                int cnt = grid[i][j];
                grid[i][j] = 0;
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] > 0) {
                        cnt += dfs(x, y);
                    }
                }
                return cnt;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return fishCount` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2658.java
     */
    public static class Method2 {
        public static class Solution {
        /**
         * DFS again
         */
        public int findMaxFish(int[][] grid) {
            int m = grid.length;
            int n = grid[0].length;
            int maxFish = 0;
            boolean[][] visited = new boolean[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] != 0 && !visited[i][j]) {
                        maxFish = Math.max(maxFish, preorderDfs(grid, i, j, visited));
                    }
                }
            }
            return maxFish;
        }

        private int preorderDfs(int[][] grid, int i, int j, boolean[][] visited) {
            //base case
            if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || visited[i][j] || grid[i][j] == 0) {
                return 0;
            }
            visited[i][j] = true;
            int fishCount = grid[i][j];
            fishCount += preorderDfs(grid, i + 1, j, visited);
            fishCount += preorderDfs(grid, i, j + 1, visited);
            fishCount += preorderDfs(grid, i, j - 1, visited);
            fishCount += preorderDfs(grid, i + 1, j, visited);
            return fishCount;
        }

        }
    }

    /**
     * 解法 3 · 层次、队列
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2658.java
     */
    public static class Method3 {
        public static class Solution {
        /**
         * BFS
         */
        public int findMaxFish(int[][] grid) {
            int m = grid.length;
            int n = grid[0].length;
            int maxFish = 0;
            boolean[][] visited = new boolean[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] != 0 && !visited[i][j]) {
                        int fishCount = bfs(grid, i, j, visited);
                        maxFish = Math.max(maxFish, fishCount);
                    }
                }
            }
            return maxFish;
        }

        private int bfs(int[][] grid, int i, int j, boolean[][] visited) {
            int count = 0;
            Queue<int[]> queue = new LinkedList<>();
            queue.add(new int[]{i, j});
            int[] directions = new int[]{0, 1, 0, -1, 0};
            while (!queue.isEmpty()) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                int[] curr = queue.poll();
                if (!visited[curr[0]][curr[1]]) {
                    count += grid[curr[0]][curr[1]];
                    visited[curr[0]][curr[1]] = true;
                    for (int n = 0; n < directions.length - 1; n++) {
                        int x = curr[0] + directions[n];
                        int y = curr[1] + directions[n + 1];
                        if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && !visited[x][y] && grid[x][y] != 0) {
                            queue.offer(new int[]{x, y});
                        }
                    }
                }
            }
            return count;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2658, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2658,\"name\":\"findMaxFish\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,2,1,0],[4,0,0,3],[1,0,0,4],[0,3,2,0]]],\"expected\":7},{\"inputs\":[[[1,0,0,0],[0,0,0,0],[0,0,0,0],[0,0,0,1]]],\"expected\":1}]}";
}
