package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 2123 · 使矩阵中的 1 互不相邻的最小操作数 / Minimum Operations to Remove Adjacent Ones in Matrix · Hard
 * 配套笔记  ../LT_2123_图与网格搜索_使矩阵中的_1_互不相邻的最小操作数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[0,1,1],[1,1,1]]] → 3
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1962
 * https://leetcode.cn/problems/minimum-operations-to-remove-adjacent-ones-in-matrix/
 * 匈牙利算法、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2123.Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2123.%20Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix
 */
public class LT2123MinimumOperationsToRemoveAdjacentOnesInMatrix {
    public int minimumOperations(int[][] grid) {
        return new Method1.Solution().minimumOperations(grid);
    }

    public int minimumOperationsV2(int[][] grid) {
        return new Method2.Solution().minimumOperations(grid);
    }

    /**
     * 解法 1 · 匈牙利算法
     * 每次操作去掉一个 $1$，目标是消灭所有相邻的 $1$ 对，即覆盖全部「相邻 $1$」边的最小点数。网格是二分图：按 $i+j$ 的奇偶分部，相邻格必分属两侧。 二分图最小点覆盖等于最大匹配。 $1$ 的个数与边数在网格规模下可用匈牙利算法求匹配。 将奇数格上的 $1$ 连向相邻的 $1$，对每个左侧点寻找增广路，匹配数即为最少操作次数。
     * 时间复杂度 O(mn)。其中 n 和 m 分别是矩阵中 1 的数目以及边的数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2123.Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, List<Integer>> g = new HashMap<>();
            private Set<Integer> vis = new HashSet<>();
            private int[] match;

            public int minimumOperations(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if ((i + j) % 2 == 1 && grid[i][j] == 1) {
                            int x = i * n + j;
                            if (i < m - 1 && grid[i + 1][j] == 1) {
                                // 1. 只有第一次遇到键 x 才创建并写入 g，后续操作都复用同一份值。
                                g.computeIfAbsent(x, z -> new ArrayList<>()).add(x + n);
                            }
                            if (i > 0 && grid[i - 1][j] == 1) {
                                g.computeIfAbsent(x, z -> new ArrayList<>()).add(x - n);
                            }
                            if (j < n - 1 && grid[i][j + 1] == 1) {
                                g.computeIfAbsent(x, z -> new ArrayList<>()).add(x + 1);
                            }
                            if (j > 0 && grid[i][j - 1] == 1) {
                                g.computeIfAbsent(x, z -> new ArrayList<>()).add(x - 1);
                            }
                        }
                    }
                }
                match = new int[m * n];
                Arrays.fill(match, -1);
                int ans = 0;
                for (int i : g.keySet()) {
                    // 2. 本轮对 ans 的贡献是 find(i)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += find(i);
                    vis.clear();
                }
                return ans;
            }

            private int find(int i) {
                for (int j : g.get(i)) {
                    if (vis.add(j)) {
                        if (match[j] == -1 || find(match[j]) == 1) {
                            match[j] = i;
                            return 1;
                        }
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 时间 O(／V／／E／) = O(m^2n^2)，空间 O(mn)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2123.%20Minimum%20Operations%20to%20Remove%20Adjacent%20Ones%20in%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public int minimumOperations(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            int ans = 0;
            int[][] seen = new int[m][n];
            int[][] match = new int[m][n];
            Arrays.stream(match).forEach(A -> Arrays.fill(A, -1));

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                if (grid[i][j] == 1 && match[i][j] == -1) {
                  final int sessionId = i * n + j;
                  seen[i][j] = sessionId;
                  if (dfs(grid, i, j, sessionId, seen, match))
                    ++ans;
                }

            return ans;
          }

          private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

          private boolean dfs(final int[][] grid, int i, int j, int sessionId, int[][] seen,
                              int[][] match) {
            final int m = grid.length;
            final int n = grid[0].length;

            for (int[] dir : DIRS) {
              final int x = i + dir[0];
              final int y = j + dir[1];
              if (x < 0 || x == m || y < 0 || y == n)
                continue;
              if (grid[x][y] == 0 || seen[x][y] == sessionId)
                continue;
              seen[x][y] = sessionId;
              if (match[x][y] == -1 ||
                  dfs(grid, match[x][y] / n, match[x][y] % n, sessionId, seen, match)) {
                match[x][y] = i * n + j;
                match[i][j] = x * n + y;
                return true;
              }
            }

            return false;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2123, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2123,\"name\":\"minimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0],[0,1,1],[1,1,1]]],\"expected\":3},{\"inputs\":[[[0,0,0],[0,0,0],[0,0,0]]],\"expected\":0},{\"inputs\":[[[0,1],[1,0]]],\"expected\":0}]}";
}
