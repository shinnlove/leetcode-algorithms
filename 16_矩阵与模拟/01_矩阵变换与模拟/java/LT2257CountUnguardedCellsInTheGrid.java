package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 2257 · 统计网格图中没有被保卫的格子数 / Count Unguarded Cells in the Grid · Medium
 * 配套笔记  ../LT_2257_矩阵与模拟_统计网格图中没有被保卫的格子数.md
 * 手算样例 1（参数列表 → 参考结果）  [4,6,[[0,0],[1,1],[2,3]],[[0,1],[2,2],[1,4]]] → 7
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #990
 * https://leetcode.cn/problems/count-unguarded-cells-in-the-grid/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2257.Count%20Unguarded%20Cells%20in%20the%20Grid/README.md
 */
public class LT2257CountUnguardedCellsInTheGrid {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        return new Method1.Solution().countUnguarded(m, n, guards, walls);
    }

    /**
     * 解法 1 · 模拟
     * 守卫沿行列直到撞墙，求未被注视的空格数。 $mn ≤ 10^5$，不能对每个守卫重复扫完整行。同一方向上，后一个守卫看到的格子会被前面走过，因此从每个守卫向四向走到墙或边界即可，格子至多被覆盖常数次。 网格上墙壁与守卫标为 $2$，空格被看到标为 $1$。四向延伸时遇 $2$ 停止。最后统计仍为 $0$ 的格子。 我们创建一个 $m × n$ 的二维数组 $g$，其中 $g[i][j]$ 表示第 $i$ 行第 $j$ 列的格子。初始时 $g[i][j]$ 的值为 $0$，表示该格子没有被保卫。 然后遍历所有的警卫和墙，将 $g[i][j]$ 的值置为 $2$，这些位置不能被访问。 接下来，我们遍历所有警卫的位置，从该位置出发，向四个方向进行模拟，直到遇到墙或警卫，或者越界。在模拟的过程中，将遇到的格子的值置为 $1$，表示该格子被保卫。 最后，我们遍历 $g$，统计值为 $0$ 的格子的个数，即为答案。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2257.Count%20Unguarded%20Cells%20in%20the%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
                // 守卫沿行列直到撞墙，求未被注视的空格数。 mn \le 10^5，不能对每个守卫重复扫完整行。同一方向上，后一个守卫看到的格子会被前面走过，因此从每个守卫向四向走到墙或边界即可，格子至多被覆盖常数次。 网格上墙壁与守卫标为 2，空格被看到标为 1。四向延伸时遇 2 停止。最后统计仍为 0 的格子。
                int[][] g = new int[m][n];
                for (int[] e : guards) {
                    g[e[0]][e[1]] = 2;
                }
                for (int[] e : walls) {
                    g[e[0]][e[1]] = 2;
                }
                // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int[] e : guards) {
                    for (int k = 0; k < 4; ++k) {
                        int x = e[0], y = e[1];
                        int a = dirs[k], b = dirs[k + 1];
                        while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && g[x + a][y + b] < 2) {
                            x += a;
                            y += b;
                            g[x][y] = 1;
                        }
                    }
                }
                int ans = 0;
                for (int[] row : g) {
                    for (int v : row) {
                        if (v == 0) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2257_count_unguarded_cells_in_the_grid/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
                char[][] matrix = new char[m][n];
                int result = 0;
                for (int i = 0; i <= guards.length - 1; i++) {
                    // 1. 样例 1 中，观察本行执行后 guardRow 的变化（节选）  0 → 1 → 2。
                    int guardRow = guards[i][0];
                    int guardCol = guards[i][1];
                    matrix[guardRow][guardCol] = 'G';
                }
                for (int i = 0; i <= walls.length - 1; i++) {
                    int wallRow = walls[i][0];
                    int wallCol = walls[i][1];
                    matrix[wallRow][wallCol] = 'W';
                }
                for (int i = 0; i <= guards.length - 1; i++) {
                    int currentRow = guards[i][0];
                    int currentCol = guards[i][1] - 1;
                    extracted(matrix, currentRow, currentCol);
                    currentRow = guards[i][0];
                    currentCol = guards[i][1] + 1;
                    extracted(n, matrix, currentRow, currentCol);
                    currentRow = guards[i][0] - 1;
                    currentCol = guards[i][1];
                    extracted1(matrix, currentRow, currentCol);
                    currentRow = guards[i][0] + 1;
                    currentCol = guards[i][1];
                    extracted1(m, matrix, currentRow, currentCol);
                }
                for (int i = 0; i <= m - 1; i++) {
                    for (int j = 0; j <= n - 1; j++) {
                        if (matrix[i][j] != 'R' && matrix[i][j] != 'G' && matrix[i][j] != 'W') {
                            result++;
                        }
                    }
                }
                return result;
            }

            private void extracted1(int m, char[][] matrix, int currentRow, int currentCol) {
                while (currentRow <= m - 1) {
                    if (matrix[currentRow][currentCol] != 'W' && matrix[currentRow][currentCol] != 'G') {
                        matrix[currentRow][currentCol] = 'R';
                    } else {
                        break;
                    }
                    currentRow++;
                }
            }

            private void extracted1(char[][] matrix, int currentRow, int currentCol) {
                // 2. 边界自测  令 currentRow 恰好等于 0，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (currentRow >= 0) {
                    if (matrix[currentRow][currentCol] != 'W' && matrix[currentRow][currentCol] != 'G') {
                        matrix[currentRow][currentCol] = 'R';
                    } else {
                        break;
                    }
                    currentRow--;
                }
            }

            private void extracted(int n, char[][] matrix, int currentRow, int currentCol) {
                while (currentCol <= n - 1) {
                    if (matrix[currentRow][currentCol] != 'W' && matrix[currentRow][currentCol] != 'G') {
                        matrix[currentRow][currentCol] = 'R';
                    } else {
                        break;
                    }
                    currentCol++;
                }
            }

            private void extracted(char[][] matrix, int currentRow, int currentCol) {
                while (currentCol >= 0) {
                    if (matrix[currentRow][currentCol] != 'W' && matrix[currentRow][currentCol] != 'G') {
                        matrix[currentRow][currentCol] = 'R';
                    } else {
                        break;
                    }
                    currentCol--;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2257, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2257,\"name\":\"countUnguarded\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,6,[[0,0],[1,1],[2,3]],[[0,1],[2,2],[1,4]]],\"expected\":7},{\"inputs\":[3,3,[[1,1]],[[0,1],[1,0],[2,1],[1,2]]],\"expected\":4}]}";
}
