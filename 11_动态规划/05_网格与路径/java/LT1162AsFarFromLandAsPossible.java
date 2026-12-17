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
 * LeetCode 1162 · 地图分析 / As Far from Land as Possible · Medium
 * 配套笔记  ../LT_1162_动态规划_地图分析.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[0,0,0],[1,0,1]]] → 2
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1093
 * https://leetcode.cn/problems/as-far-from-land-as-possible/
 * BFS、动态规划 (Overwriting the Input)、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1162.As%20Far%20from%20Land%20as%20Possible/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/as-far-from-land-as-possible.md
 */
public class LT1162AsFarFromLandAsPossible {
    public int maxDistance(int[][] grid) {
        return new Method1.Solution().maxDistance(grid);
    }

    public int maxDistanceV2(int[][] grid) {
        return new Method2.Solution().maxDistance(grid);
    }

    public int maxDistanceV3(int[][] grid) {
        return new Method3.Solution().maxDistance(grid);
    }

    /**
     * 解法 1 · BFS
     * 所求是海洋格到最近陆地的距离的最大值。对每个海洋分别 BFS 会重复访问。把全部陆地同时入队做多源 BFS，每扩散一层距离加一，最后一层海洋被染上的步数即最远距。全是陆地或全是海洋时不存在答案，返回 $-1$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是网格的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1162.As%20Far%20from%20Land%20as%20Possible/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDistance(int[][] grid) {
                int n = grid.length;
                Deque<int[]> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (grid[i][j] == 1) {
                            q.offer(new int[] {i, j});
                        }
                    }
                }
                int ans = -1;
                if (q.isEmpty() || q.size() == n * n) {
                    return ans;
                }
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    for (int i = q.size(); i > 0; --i) {
                        int[] p = q.poll();
                        for (int k = 0; k < 4; ++k) {
                            int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                            if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 0) {
                                grid[x][y] = 1;
                                q.offer(new int[] {x, y});
                            }
                        }
                    }
                    ++ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (Overwriting the Input)
     * Distance to the nearest land can propagate from multiple directions. If we make two passes, one from top-left to bottom-right and another from bottom-right to top-left, we cover all four directions. In the first pass, each cell gets the minimum distance considering paths from above and left. In the second pass, we also consider paths from below and right. The maximum value after both passes is our answer.
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/as-far-from-land-as-possible.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxDistance(int[][] grid) {
                int N = grid.length, INF = 1000000;

                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) {
                        if (grid[r][c] == 1) continue;
                        grid[r][c] = INF;
                        if (r > 0) grid[r][c] = Math.min(grid[r][c], grid[r - 1][c] + 1);
                        if (c > 0) grid[r][c] = Math.min(grid[r][c], grid[r][c - 1] + 1);
                    }
                }

                int res = 0;
                for (int r = N - 1; r >= 0; r--) {
                    for (int c = N - 1; c >= 0; c--) {
                        if (grid[r][c] == 1) continue;
                        if (r < N - 1) grid[r][c] = Math.min(grid[r][c], grid[r + 1][c] + 1);
                        if (c < N - 1) grid[r][c] = Math.min(grid[r][c], grid[r][c + 1] + 1);
                        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        res = Math.max(res, grid[r][c]);
                    }
                }

                return res < INF ? res - 1 : -1;
            }
        }
    }

    /**
     * 解法 3 · 动态规划
     * This approach is identical to the previous one but uses a separate DP array instead of modifying the input. We pad the array with an extra row and column on each side (filled with infinity) to avoid boundary checks. Land cells get distance 0, and water cells accumulate distances from their neighbors across two passes.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/as-far-from-land-as-possible.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxDistance(int[][] grid) {
                int N = grid.length;
                int INF = 1000000;
                int[][] dp = new int[N + 2][N + 2];
                for (int[] row : dp) {
                    Arrays.fill(row, INF);
                }

                for (int r = 1; r <= N; r++) {
                    for (int c = 1; c <= N; c++) {
                        if (grid[r - 1][c - 1] == 1) {
                            dp[r][c] = 0;
                        } else {
                            // 1. 写入 dp[r][c] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            dp[r][c] = Math.min(dp[r - 1][c], dp[r][c - 1]) + 1;
                        }
                    }
                }

                int res = -1;
                for (int r = N; r > 0; r--) {
                    for (int c = N; c > 0; c--) {
                        if (grid[r - 1][c - 1] == 0) {
                            dp[r][c] = Math.min(dp[r][c], Math.min(dp[r + 1][c], dp[r][c + 1]) + 1);
                            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            res = Math.max(res, dp[r][c]);
                        }
                    }
                }
                return res < INF ? res : -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1162, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1162,\"name\":\"maxDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,1],[0,0,0],[1,0,1]]],\"expected\":2},{\"inputs\":[[[1,0,0],[0,0,0],[0,0,0]]],\"expected\":4}]}";
}
