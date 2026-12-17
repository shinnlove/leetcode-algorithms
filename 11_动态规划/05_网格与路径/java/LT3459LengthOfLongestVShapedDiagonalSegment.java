package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;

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
 * LeetCode 3459 · 最长 V 形对角线段的长度 / Length of Longest V-Shaped Diagonal Segment · Hard
 * 配套笔记  ../LT_3459_动态规划_最长_V_形对角线段的长度.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,2,1,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]] → 5
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1524
 * https://leetcode.cn/problems/length-of-longest-v-shaped-diagonal-segment/
 * 记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3459.Length%20of%20Longest%20V-Shaped%20Diagonal%20Segment/README.md
 */
public class LT3459LengthOfLongestVShapedDiagonalSegment {
    public int lenOfVDiagonal(int[][] grid) {
        return new Method1.Solution().lenOfVDiagonal(grid);
    }

    /**
     * 解法 1 · 记忆化搜索
     * V 形对角线从 $1$ 出发，沿对角走 $2,0,2,0,\ldots$，至多顺时针转一次。网格 $500× 500$，搜索所有折线会重复经过同一状态。 状态由「上一格、方向、是否还能转」决定，记忆化后每个格子四个方向两种折次，总量线性。 $dfs(i,j,k,cnt)$ 尝试沿 $k$ 继续，或在 $cnt>0$ 时转到 $(k+1)\bmod 4$。从每个 $1$ 出发四向搜索，加一得到含起点的长度。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3459.Length%20of%20Longest%20V-Shaped%20Diagonal%20Segment/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m, n;
            private final int[] dirs = {1, 1, -1, -1, 1};
            private Integer[][][][] f;

            public int lenOfVDiagonal(int[][] grid) {
                m = grid.length;
                n = grid[0].length;
                f = new Integer[m][n][4][2];
                int ans = 0;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        if (grid[i][j] == 1) {
                            for (int k = 0; k < 4; k++) {
                                // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                                ans = Math.max(ans, dfs(grid, i, j, k, 1) + 1);
                            }
                        }
                    }
                }
                return ans;
            }

            private int dfs(int[][] grid, int i, int j, int k, int cnt) {
                if (f[i][j][k][cnt] != null) {
                    // 2. 需要交出的状态是 f[i][j][k][cnt]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k][cnt];
                }
                int x = i + dirs[k];
                int y = j + dirs[k + 1];
                // 3. 样例 1 中，观察本行执行后 target 的变化（节选）  2 → 0 → 2 → 2。
                int target = grid[i][j] == 1 ? 2 : (2 - grid[i][j]);
                if (x < 0 || x >= m || y < 0 || y >= n || grid[x][y] != target) {
                    f[i][j][k][cnt] = 0;
                    return 0;
                }
                int res = dfs(grid, x, y, k, cnt);
                if (cnt > 0) {
                    res = Math.max(res, dfs(grid, x, y, (k + 1) % 4, 0));
                }
                f[i][j][k][cnt] = 1 + res;
                return 1 + res;
            }
        }
    }


    /**
     * 解法 2 · 优化前
     * 想象有一个人在网格图上移动，按照题目要求，移动经过的值必须为 $1,2,0,2,0,\dots$ 由于至多转弯一次，所以移动路径不会形成环，可以写一个记忆化搜索，模拟人在网格图上的移动。 定义 $dfs(i,j,k,canTurn,target)$ 表示在如下约束下的最长移动步数。 - 上一步的位置在 $(i,j)$。（定义成上一步，方便编程实现） - 移动方向为 $DIRS[k]$，其中 $DIRS$ 是一个长为 $4$ 的方向数组。 - 是否可以右转，用布尔值 $canTurn$ 表示。 - 当前位置的目标值必须等于 $target$。 转移： - 设 $(i',j')$ 是从 $(i,j)$ 向 $DIRS[k]$ 方向移动一步后的位置。 - 直行：递归到 $dfs(i',j',k,canTurn, 2-target)$。这里用 $2-target$ 来实现 $2$ 和 $0$ 的切换。也可以写成 $target\oplus 2$。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/437/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int[][] DIRS = {{1, 1}, {1, -1}, {-1, -1}, {-1, 1}};

            public int lenOfVDiagonal(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                // 数组维度太多影响效率，这里把 k 和 canTurn 压缩成一个 int
                int[][][] memo = new int[m][n][1 << 3];
                int ans = 0;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        if (grid[i][j] == 1) {
                            for (int k = 0; k < 4; k++) { // 枚举起始方向
                                // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                                ans = Math.max(ans, dfs(i, j, k, 1, 2, grid, memo) + 1);
                            }
                        }
                    }
                }
                return ans;
            }

            // 上一步在 (i,j)，移动方向为 DIRS[k]，是否可以右转，当前位置目标值
            private int dfs(int i, int j, int k, int canTurn, int target, int[][] grid, int[][][] memo) {
                i += DIRS[k][0];
                j += DIRS[k][1];
                if (i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] != target) {
                    return 0;
                }
                // 2. 样例 1 中，观察本行执行后 mask 的变化（节选）  1 → 1 → 2 → 2。
                int mask = k << 1 | canTurn;
                if (memo[i][j][mask] > 0) { // 之前计算过
                    // 3. 需要交出的状态是 memo[i][j][mask]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][j][mask];
                }
                int res = dfs(i, j, k, canTurn, 2 - target, grid, memo) + 1; // 直行
                if (canTurn == 1) {
                    res = Math.max(res, dfs(i, j, (k + 1) % 4, 0, 2 - target, grid, memo) + 1); // 右转
                }
                return memo[i][j][mask] = res; // 记忆化
            }
        }
    }

    /**
     * 解法 3 · 记忆化
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3459_length_of_longest_v_shaped_diagonal_segment/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private final int[][] directions = {{-1, -1}, {-1, 1}, {1, 1}, {1, -1}};

            private void initializeArrays(
                    int[][] bottomLeft,
                    int[][] bottomRight,
                    int[][] topLeft,
                    int[][] topRight,
                    int m,
                    int n) {
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        bottomLeft[i][j] = 1;
                        bottomRight[i][j] = 1;
                        topLeft[i][j] = 1;
                        topRight[i][j] = 1;
                    }
                }
            }

            private int processBottomDirections(
                    int[][] grid, int[][] bottomLeft, int[][] bottomRight, int m, int n) {
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int x = grid[i][j];
                        if (x == 1) {
                            ans = 1;
                            continue;
                        }
                        if (i > 0 && j + 1 < n && grid[i - 1][j + 1] == 2 - x) {
                            bottomLeft[i][j] = bottomLeft[i - 1][j + 1] + 1;
                        }
                        if (i > 0 && j > 0 && grid[i - 1][j - 1] == 2 - x) {
                            bottomRight[i][j] = bottomRight[i - 1][j - 1] + 1;
                        }
                    }
                }
                return ans;
            }

            private void processTopDirections(
                    int[][] grid, int[][] topLeft, int[][] topRight, int m, int n) {
                for (int i = m - 1; i >= 0; --i) {
                    for (int j = n - 1; j >= 0; --j) {
                        int x = grid[i][j];
                        if (x == 1) {
                            continue;
                        }
                        if (i + 1 < m && j + 1 < n && grid[i + 1][j + 1] == 2 - x) {
                            topLeft[i][j] = topLeft[i + 1][j + 1] + 1;
                        }
                        if (i + 1 < m && j > 0 && grid[i + 1][j - 1] == 2 - x) {
                            topRight[i][j] = topRight[i + 1][j - 1] + 1;
                        }
                    }
                }
            }

            private int findMaxDiagonal(int[][] grid, int[][][] memo, int m, int n, int initialAns) {
                int ans = initialAns;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int x = grid[i][j];
                        if (x == 1) {
                            continue;
                        }
                        x >>= 1;
                        for (int k = 0; k < 4; ++k) {
                            int v = memo[k][i][j];
                            if ((v & 1) != x) {
                                continue;
                            }
                            if (v + memo[k + 3 & 3][i][j] > ans) {
                                int[] d = directions[k];
                                // 1. 样例 1 中，观察本行执行后 ni 的变化（节选）  1 → -1 → -1 → 1。
                                int ni = i - d[0] * v;
                                int nj = j - d[1] * v;
                                if (ni >= 0 && nj >= 0 && ni < m && nj < n && grid[ni][nj] == 1) {
                                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                                    ans = Math.max(ans, v + memo[k + 3 & 3][i][j]);
                                }
                            }
                        }
                    }
                }
                return ans;
            }

            public int lenOfVDiagonal(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                int[][] bottomLeft = new int[m][n];
                int[][] bottomRight = new int[m][n];
                int[][] topLeft = new int[m][n];
                int[][] topRight = new int[m][n];
                initializeArrays(bottomLeft, bottomRight, topLeft, topRight, m, n);
                int ans = processBottomDirections(grid, bottomLeft, bottomRight, m, n);
                processTopDirections(grid, topLeft, topRight, m, n);
                int[][][] memo = {topLeft, topRight, bottomRight, bottomLeft};
                return findMaxDiagonal(grid, memo, m, n, ans);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3459, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3459,\"name\":\"lenOfVDiagonal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,2,1,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]],\"expected\":5},{\"inputs\":[[[2,2,2,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]],\"expected\":4},{\"inputs\":[[[1,2,2,2,2],[2,2,2,2,0],[2,0,0,0,0],[0,0,2,2,2],[2,0,0,2,0]]],\"expected\":5},{\"inputs\":[[[1]]],\"expected\":1}]}";
}
