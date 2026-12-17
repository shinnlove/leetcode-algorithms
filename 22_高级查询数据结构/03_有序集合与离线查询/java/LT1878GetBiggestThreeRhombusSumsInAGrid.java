package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;
import java.util.PriorityQueue;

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
 * LeetCode 1878 · 矩阵中最大的三个菱形和 / Get Biggest Three Rhombus Sums in a Grid · Medium
 * 配套笔记  ../LT_1878_高级查询数据结构_矩阵中最大的三个菱形和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[3,4,5,1,3],[3,3,4,2,3],[20,30,200,40,10],[1,5,5,4,1],[4,3,2,2,5]]] → [228,216,211]
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1389
 * https://leetcode.cn/problems/get-biggest-three-rhombus-sums-in-a-grid/
 * 枚举菱形中心点 + 前缀和 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1878.Get%20Biggest%20Three%20Rhombus%20Sums%20in%20a%20Grid/README.md
 */
public class LT1878GetBiggestThreeRhombusSumsInAGrid {
    public int[] getBiggestThree(int[][] grid) {
        return new Method1.Solution().getBiggestThree(grid);
    }

    /**
     * 解法 1 · 枚举菱形中心点 + 前缀和 + 有序集合
     * 求网格中菱形（含边长为 $0$ 的单格）按和去重后最大的三个值。枚举每个菱形再暴力求和，边长循环会使常数过大。 预处理两条对角线前缀和，枚举中心与边长即可 $O(1)$ 求出四条边的和（顶点注意去重）。有序集合只保留最大的三个不同和。
     * 时间复杂度 O(mn min(m, n))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1878.Get%20Biggest%20Three%20Rhombus%20Sums%20in%20a%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] getBiggestThree(int[][] grid) {
                int m = grid.length, n = grid[0].length;
                int[][] s1 = new int[m + 1][n + 2];
                int[][] s2 = new int[m + 1][n + 2];
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        s1[i][j] = s1[i - 1][j - 1] + grid[i - 1][j - 1];
                        s2[i][j] = s2[i - 1][j + 1] + grid[i - 1][j - 1];
                    }
                }
                TreeSet<Integer> ss = new TreeSet<>();
                for (int i = 1; i <= m; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 0 → 0 → 0。
                        int l = Math.min(Math.min(i - 1, m - i), Math.min(j - 1, n - j));
                        ss.add(grid[i - 1][j - 1]);
                        for (int k = 1; k <= l; ++k) {
                            int a = s1[i + k][j] - s1[i][j - k];
                            int b = s1[i][j + k] - s1[i - k][j];
                            int c = s2[i][j - k] - s2[i - k][j];
                            int d = s2[i + k][j] - s2[i][j + k];
                            ss.add(a + b + c + d - grid[i + k - 1][j - 1] + grid[i - k - 1][j - 1]);
                        }
                        while (ss.size() > 3) {
                            ss.pollFirst();
                        }
                    }
                }
                int[] ans = new int[ss.size()];
                for (int i = 0; i < ans.length; ++i) {
                    ans[i] = ss.pollLast();
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、前后缀、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1801_1900/s1878_get_biggest_three_rhombus_sums_in_a_grid/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[] getBiggestThree(int[][] grid) {
                int capicity = 3;
                PriorityQueue<Integer> minHeap = new PriorityQueue<>();
                int m = grid.length;
                int n = grid[0].length;
                int[][][] preSum = new int[m][n][2];
                int maxLen = Math.min(m, n) / 2;
                for (int r = 0; r < m; r++) {
                    for (int c = 0; c < n; c++) {
                        addToMinHeap(minHeap, grid[r][c], capicity);
                        preSum[r][c][0] +=
                                valid(m, n, r - 1, c - 1)
                                        ? grid[r][c] + preSum[r - 1][c - 1][0]
                                        : grid[r][c];
                        preSum[r][c][1] +=
                                valid(m, n, r - 1, c + 1)
                                        ? grid[r][c] + preSum[r - 1][c + 1][1]
                                        : grid[r][c];
                    }
                }
                for (int r = 0; r < m; r++) {
                    for (int c = 0; c < n; c++) {
                        for (int l = 1; l <= maxLen; l++) {
                            if (!valid(m, n, r - l, c - l)
                                    || !valid(m, n, r - l, c + l)
                                    || !valid(m, n, r - 2 * l, c)) {
                                break;
                            }
                            int rhombus = preSum[r][c][0] - preSum[r - l][c - l][0];
                            rhombus += preSum[r][c][1] - preSum[r - l][c + l][1];
                            rhombus += preSum[r - l][c - l][1] - preSum[r - 2 * l][c][1];
                            rhombus += preSum[r - l][c + l][0] - preSum[r - 2 * l][c][0];
                            rhombus += -grid[r][c] + grid[r - 2 * l][c];
                            addToMinHeap(minHeap, rhombus, capicity);
                        }
                    }
                }
                int size = minHeap.size();
                int[] res = new int[size];
                for (int i = size - 1; i >= 0; i--) {
                    res[i] = minHeap.poll();
                }
                return res;
            }

            private void addToMinHeap(PriorityQueue<Integer> minHeap, int num, int capicity) {
                if (minHeap.isEmpty() || (minHeap.size() < capicity && !minHeap.contains(num))) {
                    // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [3] → [3,4] → [3,4,5]。
                    minHeap.offer(num);
                } else {
                    if (num > minHeap.peek() && !minHeap.contains(num)) {
                        minHeap.poll();
                        minHeap.offer(num);
                    }
                }
            }

            private boolean valid(int m, int n, int r, int c) {
                return 0 <= r && r < m && 0 <= c && c < n;
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 时间 O(n^4)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1878.%20Get%20Biggest%20Three%20Rhombus%20Sums%20in%20a%20Grid
     */
    public static class Method3 {
        public static class Solution {
          public int[] getBiggestThree(int[][] grid) {
            final int m = grid.length;
            final int n = grid[0].length;
            TreeSet<Integer> sums = new TreeSet<>();

            for (int i = 0; i < m; ++i)
              for (int j = 0; j < n; ++j)
                for (int sz = 0; i + sz < m && i - sz >= 0 && j + 2 * sz < n; ++sz) {
                  final int sum = sz == 0 ? grid[i][j] : getSum(grid, i, j, sz);
                  // 1. 样例 1 中，观察本行执行后 sums 的变化（节选）  [3] → [3,4] → [3,4,5] → [1,3,4,5]。
                  sums.add(sum);
                  if (sums.size() > 3)
                    sums.pollFirst();
                }

            return sums.descendingSet().stream().mapToInt(Integer::intValue).toArray();
          }

          // Returns the sum of the rhombus, where the top grid is (i, j) and the edge
          // size is `sz`.
          private int getSum(int[][] grid, int i, int j, int sz) {
            int x = i;
            int y = j;
            int sum = 0;

            // Go left down.
            for (int k = 0; k < sz; ++k)
              // 2. 本轮对 sum 的贡献是 grid[--x][++y]。手推时保留累加前后的两个值，检查是否多算了一次。
              sum += grid[--x][++y];

            // Go right down.
            for (int k = 0; k < sz; ++k)
              // 3. 本轮对 sum 的贡献是 grid[++x][++y]。手推时保留累加前后的两个值，检查是否多算了一次。
              sum += grid[++x][++y];

            // Go right up.
            for (int k = 0; k < sz; ++k)
              // 4. 本轮对 sum 的贡献是 grid[++x][--y]。手推时保留累加前后的两个值，检查是否多算了一次。
              sum += grid[++x][--y];

            // Go left up.
            for (int k = 0; k < sz; ++k)
              sum += grid[--x][--y];

            return sum;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1878, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1878,\"name\":\"getBiggestThree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[3,4,5,1,3],[3,3,4,2,3],[20,30,200,40,10],[1,5,5,4,1],[4,3,2,2,5]]],\"expected\":[228,216,211]},{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":[20,9,8]},{\"inputs\":[[[7,7,7]]],\"expected\":[7]}]}";
}
