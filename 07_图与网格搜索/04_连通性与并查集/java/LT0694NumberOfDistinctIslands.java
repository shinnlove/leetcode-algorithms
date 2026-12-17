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
 * LeetCode 694 · 不同岛屿的数量 / Number of Distinct Islands · Medium
 * 配套笔记  ../LT_0694_图与网格搜索_不同岛屿的数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]] → 1
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #576
 * https://leetcode.cn/problems/number-of-distinct-islands/
 * 哈希表 + DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0694.Number%20of%20Distinct%20Islands/README.md
 */
public class LT0694NumberOfDistinctIslands {
    public int numDistinctIslands(int[][] grid) {
        return new Method1.Solution().numDistinctIslands(grid);
    }

    /**
     * 解法 1 · 哈希表 + DFS
     * 以 dfs(i, j, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 两座岛相同当且仅当平移后重合，旋转镜像不算。记录相对坐标要对齐起点。 DFS 把前进方向与回溯方向都写入路径串，形状不同则序列不同。哈希集合去重后计数。访问过的陆地改成 $0$。 我们遍历网格中的每个位置 $(i, j)$，如果该位置为 $1$，则以其为起始节点开始进行深度优先搜索，过程中将 $1$ 修改为 $0$，并且将搜索的方向记录下来，等搜索结束后将方向序列加入哈希表中，最后返回哈希表中不同方向序列的数量即可。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0694.Number%20of%20Distinct%20Islands/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] grid;
            private StringBuilder path = new StringBuilder();

            public int numDistinctIslands(int[][] grid) {
                // 两座岛相同当且仅当平移后重合，旋转镜像不算。记录相对坐标要对齐起点。 DFS 把前进方向与回溯方向都写入路径串，形状不同则序列不同。哈希集合去重后计数。访问过的陆地改成 0。
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                Set<String> paths = new HashSet<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            dfs(i, j, 0);
                            paths.add(path.toString());
                            path.setLength(0);
                        }
                    }
                }
                return paths.size();
            }

            private void dfs(int i, int j, int k) {
                grid[i][j] = 0;
                path.append(k);
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int h = 1; h < 5; ++h) {
                    int x = i + dirs[h - 1];
                    int y = j + dirs[h];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                        dfs(x, y, h);
                    }
                }
                path.append(k);
            }
        }
    }


    /**
     * 解法 2 · 枚举所有候选
     * Two islands are considered the same if one can be translated (shifted) to match the other. To identify distinct islands, we need a way to represent each island's shape independent of its position. We do this by normalizing each island: recording each cell's position relative to the island's origin (the first cell we encounter). Then we compare each new island against all previously found unique islands.
     * 时间: O(M^2 · N^2) 空间: O(N · M)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-distinct-islands.md
     */
    public static class Method2 {
        public static class Solution {

            private List<List<int[]>> uniqueIslands = new ArrayList<>(); // All known unique islands.
            private List<int[]> currentIsland = new ArrayList<>(); // Current Island
            private int[][] grid; // Input grid
            private boolean[][] seen; // Cells that have been explored.

            public int numDistinctIslands(int[][] grid) {
                this.grid = grid;
                this.seen = new boolean[grid.length][grid[0].length];
                for (int row = 0; row < grid.length; row++) {
                    for (int col = 0; col < grid[0].length; col++) {
                        dfs(row, col);
                        if (currentIsland.isEmpty()) {
                            continue;
                        }
                        // Translate the island we just found to the top left.
                        int minCol = grid[0].length - 1;
                        for (int i = 0; i < currentIsland.size(); i++) {
                            // 1. minCol 是滚动维护的历史最小值。新候选 currentIsland.get(i)[1] 不能改进时保留原值。
                            minCol = Math.min(minCol, currentIsland.get(i)[1]);
                        }
                        for (int[] cell : currentIsland) {
                            cell[0] -= row;
                            cell[1] -= minCol;
                        }
                        // If this island is unique, add it to the list.
                        if (currentIslandUnique()) {
                            uniqueIslands.add(currentIsland);
                        }
                        currentIsland = new ArrayList<>();
                    }
                }
                return uniqueIslands.size();
            }

            private void dfs(int row, int col) {
                if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) return;
                if (seen[row][col] || grid[row][col] == 0) return;
                // 2. 记录已访问的位置 row, col。若其他路径也能到达这里，需要判断标记的有效期。
                seen[row][col] = true;
                currentIsland.add(new int[]{row, col});
                dfs(row + 1, col);
                dfs(row - 1, col);
                dfs(row, col + 1);
                dfs(row, col - 1);
            }

            private boolean currentIslandUnique() {
                for (List<int[]> otherIsland : uniqueIslands) {
                    if (currentIsland.size() != otherIsland.size()) {
                        continue;
                    }
                    if (equalIslands(currentIsland, otherIsland)) {
                        return false;
                    }
                }
                return true;
            }

            private boolean equalIslands(List<int[]> island1, List<int[]> island2) {
                for (int i = 0; i < island1.size(); i++) {
                    if (island1.get(i)[0] != island2.get(i)[0] || island1.get(i)[1] != island2.get(i)[1]) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(694, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":694,\"name\":\"numDistinctIslands\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]],\"expected\":1},{\"inputs\":[[[1,1,0,1,1],[1,0,0,0,0],[0,0,0,0,1],[1,1,0,1,1]]],\"expected\":3}]}";
}
