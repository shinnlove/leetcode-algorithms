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
 * LeetCode 62 · 不同路径 / Unique Paths · Medium
 * 配套笔记  ../LT_0062_动态规划_不同路径.md
 * 无障碍路径数来自上方和左方。
 * 手算样例 1（参数列表 → 参考结果）  [3,7] → 28
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #59
 * https://leetcode.cn/problems/unique-paths/
 * 动态规划、动态规划（预处理边界）、动态规划（滚动数组）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
 */
public class LT0062UniquePaths {
    public int uniquePaths(int m, int n) {
        return new Method1.Solution().uniquePaths(m, n);
    }

    public int uniquePathsV2(int m, int n) {
        return new Method2.Solution().uniquePaths(m, n);
    }

    public int uniquePathsV3(int m, int n) {
        return new Method3.Solution().uniquePaths(m, n);
    }

    /**
     * 解法 1 · 动态规划
     * 机器人每步只能向右或向下。若从起点直接搜索全部路径，格点规模 $m, n ≤ 100$，路径条数可达组合数级别，同一格子会被反复走到，时间无法接受。 注意到到达 $(i, j)$ 的路径只可能来自上方或左方，且两类来源互不重叠。因此可以用 $f[i][j]$ 记录走到该格的方案数，按行列顺序填表，保证转移所依赖的状态已经计算完毕。 我们定义 $f[i][j]$ 表示从左上角走到 $(i, j)$ 的路径数量，初始时 $f[0][0] = 1$，答案为 $f[m - 1][n - 1]$。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int uniquePaths(int m, int n) {
                // 机器人每步只能向右或向下。若从起点直接搜索全部路径，格点规模 m, n \le 100，路径条数可达组合数级别，同一格子会被反复走到，时间无法接受。 注意到到达 (i, j) 的路径只可能来自上方或左方，且两类来源互不重叠。因此可以用 f[i][j] 记录走到该格的方案数，按行列顺序填表，保证转移所依赖的状态已经计算完毕。
                int[][] f = new int[m][n];
                f[0][0] = 1;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (i > 0) {
                            f[i][j] += f[i - 1][j];
                        }
                        if (j > 0) {
                            f[i][j] += f[i][j - 1];
                        }
                    }
                }
                // 需要交出的状态是 f[m - 1][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m - 1][n - 1];
            }
        }
    }

    /**
     * 解法 2 · 动态规划（预处理边界）
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一对每个格子都要判断上方、左方是否存在，边界处反复走分支。第一行只能从左侧到达、第一列只能从上方到达，这些格子的路径数均为 $1$。预先填好边界后，内部格子即可直接相加，实现更为简洁，渐近复杂度不变。
     * 先把第一行、第一列全部置为 1，再只填内部格子 f[i][j] = f[i-1][j] + f[i][j-1]。时间和空间复杂度仍为 O(mn)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int uniquePaths(int m, int n) {
                // 方法一对每个格子都要判断上方、左方是否存在，边界处反复走分支。第一行只能从左侧到达、第一列只能从上方到达，这些格子的路径数均为 1。预先填好边界后，内部格子即可直接相加，实现更为简洁，渐近复杂度不变。
                int[][] f = new int[m][n];
                for (int[] g : f) {
                    Arrays.fill(g, 1);
                }
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; j++) {
                        f[i][j] = f[i - 1][j] + f[i][j - 1];
                    }
                }
                // 需要交出的状态是 f[m - 1][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[m - 1][n - 1];
            }
        }
    }

    /**
     * 解法 3 · 动态规划（滚动数组）
     * 前两种方法均需维护整张 $m × n$ 表。然而 $f[i][j]$ 只依赖上一行的 $f[i-1][j]$ 以及同行左侧的 $f[i][j-1]$，行这一维可以压缩。将状态压成长度为 $n$ 的一维数组后， $f[j]$ 在更新前仍保存上一行的值，与 $f[j-1]$ 相加即得到当前行。空间降至 $O(n)$，时间不变。
     * f[i][j] 只与上一行和左边有关，去掉第一维后用长度为 n 的一维数组滚动即可。时间复杂度 O(mn)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int uniquePaths(int m, int n) {
                // 前两种方法均需维护整张 m \times n 表。然而 f[i][j] 只依赖上一行的 f[i-1][j] 以及同行左侧的 f[i][j-1]，行这一维可以压缩。将状态压成长度为 n 的一维数组后， f[j] 在更新前仍保存上一行的值，与 f[j-1] 相加即得到当前行。空间降至 O(n)，时间不变。
                int[] f = new int[n];
                Arrays.fill(f, 1);
                for (int i = 1; i < m; ++i) {
                    for (int j = 1; j < n; ++j) {
                        f[j] += f[j - 1];
                    }
                }
                // 需要交出的状态是 f[n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(62, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":62,\"name\":\"uniquePaths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,7],\"expected\":28},{\"inputs\":[3,2],\"expected\":3}]}";
}
