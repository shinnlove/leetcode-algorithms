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
 * LeetCode 3651 · 带传送的最小路径成本 / Minimum Cost Path with Teleportations · Hard
 * 配套笔记  ../LT_3651_动态规划_带传送的最小路径成本.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3,3],[2,5,4],[4,3,5]],2] → 7
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1049
 * https://leetcode.cn/problems/minimum-cost-path-with-teleportations/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3651.Minimum%20Cost%20Path%20with%20Teleportations/README.md
 */
public class LT3651MinimumCostPathWithTeleportations {
    public int minCost(int[][] grid, int k) {
        return new Method1.Solution().minCost(grid, k);
    }

    /**
     * 解法 1 · 动态规划
     * 除向右、向下付格子代价外，还可从值较大的格子传送到值较小的格子，至多 $k$ 次。状态须带剩余传送次数。 $f[t][i][j]$ 为使用 $t$ 次传送到达 $(i,j)$ 的最小代价。 $t=0$ 时只做网格转移。传送要求起点值不小于终点，按值从大到小扫描，把上一层到达同值或更大值格子的最小代价赋给本层。 赋值后再做一次右下转移，使传送后仍可继续走路。答案取各 $t$ 下终点代价的最小者。 我们定义 $f[t][i][j]$ 表示使用了 $t$ 次传送到达单元格 $(i, j)$ 的最小成本，初始时 $f[0][0][0] = 0$，其余状态均为无穷大。 接下来，我们需要初始化 $f[0][i][j]$，在没有使用传送的情况下，我们只能通过向右或向下移动到达单元格 $(i, j)$。
     * 时间复杂度 O(mn(k + log mn))，空间复杂度 O(kmn)。其中 m 和 n 分别是网格的行数和列数，而 k 是允许的最大传送次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3651.Minimum%20Cost%20Path%20with%20Teleportations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCost(int[][] grid, int k) {
                // 除向右、向下付格子代价外，还可从值较大的格子传送到值较小的格子，至多 k 次。状态须带剩余传送次数。 f[t][i][j] 为使用 t 次传送到达 (i,j) 的最小代价。 t=0 时只做网格转移。传送要求起点值不小于终点，按值从大到小扫描，把上一层到达同值或更大值格子的最小代价赋给本层。 赋值后再做一次右下转移，使传送后仍可继续走路。答案取各 t 下终点代价的最小者。
                int m = grid.length, n = grid[0].length;
                int inf = Integer.MAX_VALUE / 2;

                int[][][] f = new int[k + 1][m][n];
                for (int t = 0; t <= k; t++) {
                    for (int i = 0; i < m; i++) {
                        Arrays.fill(f[t][i], inf);
                    }
                }

                f[0][0][0] = 0;
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        if (i > 0) {
                            // 1. 写入 f[0][i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[0][i][j] = Math.min(f[0][i][j], f[0][i - 1][j] + grid[i][j]);
                        }
                        if (j > 0) {
                            f[0][i][j] = Math.min(f[0][i][j], f[0][i][j - 1] + grid[i][j]);
                        }
                    }
                }

                Map<Integer, List<int[]>> g = new HashMap<>();
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < n; j++) {
                        int x = grid[i][j];
                        // 2. 只有第一次遇到键 x 才创建并写入 g，后续操作都复用同一份值。
                        g.computeIfAbsent(x, z -> new ArrayList<>()).add(new int[] {i, j});
                    }
                }

                List<Integer> keys = new ArrayList<>(g.keySet());
                keys.sort(Collections.reverseOrder());

                for (int t = 1; t <= k; t++) {
                    // 3. 给 mn 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                    int mn = inf;
                    for (int key : keys) {
                        List<int[]> pos = g.get(key);
                        for (int[] p : pos) {
                            // 4. 样例 1 中，观察本行执行后 mn 的变化（节选）  7 → 7 → 7 → 6。
                            mn = Math.min(mn, f[t - 1][p[0]][p[1]]);
                        }
                        for (int[] p : pos) {
                            f[t][p[0]][p[1]] = mn;
                        }
                    }
                    for (int i = 0; i < m; i++) {
                        for (int j = 0; j < n; j++) {
                            if (i > 0) {
                                f[t][i][j] = Math.min(f[t][i][j], f[t][i - 1][j] + grid[i][j]);
                            }
                            if (j > 0) {
                                f[t][i][j] = Math.min(f[t][i][j], f[t][i][j - 1] + grid[i][j]);
                            }
                        }
                    }
                }

                int ans = inf;
                for (int t = 0; t <= k; t++) {
                    ans = Math.min(ans, f[t][m - 1][n - 1]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3651, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3651,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3,3],[2,5,4],[4,3,5]],2],\"expected\":7},{\"inputs\":[[[1,2],[2,3],[3,4]],1],\"expected\":9}]}";
}
