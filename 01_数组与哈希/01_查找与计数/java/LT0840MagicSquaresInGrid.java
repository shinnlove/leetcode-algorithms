package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 840 · 矩阵中的幻方 / Magic Squares In Grid · Medium
 * 配套笔记  ../LT_0840_数组与哈希_矩阵中的幻方.md
 * 手算样例 1（参数列表 → 参考结果）  [[[4,3,8,4],[9,5,1,9],[2,7,6,2]]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1031
 * https://leetcode.cn/problems/magic-squares-in-grid/
 * 枚举、逐项迭代、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0840.Magic%20Squares%20In%20Grid/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/840.%20Magic%20Squares%20In%20Grid
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/86/a/840.md
 */
public class LT0840MagicSquaresInGrid {
    public int numMagicSquaresInside(int[][] grid) {
        return new Method1.Solution().numMagicSquaresInside(grid);
    }

    public int numMagicSquaresInsideV2(int[][] grid) {
        return new Method2.Solution().numMagicSquaresInside(grid);
    }

    public int numMagicSquaresInsideV3(int[][] grid) {
        return new Method3.Solution().numMagicSquaresInside(grid);
    }

    /**
     * 解法 1 · 枚举
     * 幻方是 $1\ldots 9$ 各出现一次且三行三列两对角线和相等。网格至多 $10× 10$，枚举每个 $3× 3$ 左上角即可。 对窗口统计集合、行列和与对角线和，有重复、越界或不等于对角线和则否。累加合法窗口个数。 我们直接枚举每个 $3 × 3$ 子矩阵的左上角坐标 $(i, j)$，然后判断该子矩阵是否满足“幻方矩阵”，若是，答案加一。枚举结束后，返回答案即可。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0840.Magic%20Squares%20In%20Grid/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] grid;

            public int numMagicSquaresInside(int[][] grid) {
                // 幻方是 1\ldots 9 各出现一次且三行三列两对角线和相等。网格至多 10\times 10，枚举每个 3\times 3 左上角即可。 对窗口统计集合、行列和与对角线和，有重复、越界或不等于对角线和则否。累加合法窗口个数。
                m = grid.length;
                n = grid[0].length;
                this.grid = grid;
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        ans += check(i, j);
                    }
                }
                return ans;
            }

            private int check(int i, int j) {
                if (i + 3 > m || j + 3 > n) {
                    return 0;
                }
                int[] cnt = new int[16];
                int[] row = new int[3];
                int[] col = new int[3];
                int a = 0, b = 0;
                for (int x = i; x < i + 3; ++x) {
                    for (int y = j; y < j + 3; ++y) {
                        int v = grid[x][y];
                        if (v < 1 || v > 9 || ++cnt[v] > 1) {
                            return 0;
                        }
                        row[x - i] += v;
                        col[y - j] += v;
                        if (x - i == y - j) {
                            a += v;
                        }
                        if (x - i + y - j == 2) {
                            b += v;
                        }
                    }
                }
                if (a != b) {
                    return 0;
                }
                for (int k = 0; k < 3; ++k) {
                    if (row[k] != a || col[k] != a) {
                        return 0;
                    }
                }
                return 1;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/840.%20Magic%20Squares%20In%20Grid
     */
    public static class Method2 {
        public static class Solution {
          public int numMagicSquaresInside(int[][] grid) {
            int ans = 0;

            for (int i = 0; i + 2 < grid.length; ++i)
              for (int j = 0; j + 2 < grid[0].length; ++j)
                if (grid[i][j] % 2 == 0 && grid[i + 1][j + 1] == 5)
                  if (isMagic(grid, i, j))
                    ++ans;

            return ans;
          }

          private boolean isMagic(int[][] grid, int i, int j) {
            String s = new String("");

            for (final int num : new int[] {0, 1, 2, 5, 8, 7, 6, 3})
              s += Integer.toString(grid[i + num / 3][j + num % 3]);

            return                                            //
                new String("4381672943816729").contains(s) || //
                new String("9276183492761834").contains(s);
          }
        }
    }

    /**
     * 解法 3 · 位运算
     * $3× 3$ 的幻方必须包含 $1$ 到 $9$ 所有数字，这意味着幻方元素和为 $1+2+… + 9 = 45$。 由于每行的和都要相等，所以每行的和为 $\dfrac{45}{3} = 15$。这也是每列的和，对角线的和。 有 $4$ 条经过幻方正中心的线：第二行，第二列，两条对角线。 这 $4$ 条线： - 覆盖了 $3× 3$ 幻方的每个数，正中心的数覆盖了 $4$ 次（多覆盖了 $3$ 次），其余数恰好覆盖一次。 - 总和为 $15· 4 = 60$。 设正中心的数为 $x$ ，则有 $$ 1+2+… + 9 + 3x = 60 $$ 解得 $$ x = 5 $$ 换言之（逆否命题），如果 $3× 3$ 矩阵正中心的数不是 $5$，那么该矩阵必然不是幻方。
     * 时间复杂度：O(mn)，其中 m 和 n 分别是 grid 的行数和列数。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/86/a/840.md
     */
    public static class Method3 {
        public static class Solution {
            public int numMagicSquaresInside(int[][] grid) {
                int m = grid.length;
                int n = grid[0].length;
                int ans = 0;

                for (int i = 0; i < m - 2; i++) {
                    for (int j = 0; j < n - 2; j++) {
                        if (grid[i + 1][j + 1] != 5) {
                            continue;
                        }

                        int mask = 0;
                        int[] rSum = new int[3];
                        int[] cSum = new int[3];
                        for (int r = 0; r < 3; r++) {
                            for (int c = 0; c < 3; c++) {
                                int x = grid[i + r][j + c];
                                // 样例 1 中，观察本行执行后 mask 的变化（节选）  16 → 24 → 280 → 792。
                                mask |= 1 << x;
                                rSum[r] += x;
                                cSum[c] += x;
                            }
                        }

                        if (mask == (1 << 10) - 2 &&
                            rSum[0] == 15 && rSum[1] == 15 &&
                            cSum[0] == 15 && cSum[1] == 15) {
                            ans++;
                        }
                    }
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(840, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":840,\"name\":\"numMagicSquaresInside\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[4,3,8,4],[9,5,1,9],[2,7,6,2]]],\"expected\":1},{\"inputs\":[[[8]]],\"expected\":0}]}";
}
