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
 * LeetCode 1504 · 统计全 1 子矩形 / Count Submatrices With All Ones · Medium
 * 11_动态规划 / 05_网格与路径 · 全局 #758
 * https://leetcode.cn/problems/count-submatrices-with-all-ones/
 * 枚举 + 前缀和、单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1504.Count%20Submatrices%20With%20All%20Ones/README.md
 */
public class LT1504CountSubmatricesWithAllOnes {
    public int numSubmat(int[][] mat) {
        return new Method1.Solution().numSubmat(mat);
    }

    public int numSubmatV2(int[][] mat) {
        return new Method2.Solution().numSubmat(mat);
    }

    /**
     * 解法 1 · 枚举 + 前缀和
     * 统计全 $1$ 子矩阵的个数，若枚举四个边界再检查内部，时间可达 $O(m^3n^3)$。即便改为枚举右下角与左上角后用二维前缀和判断，仍是 $O(m^2 n^2)$。矩阵边长可达 $150$，需要再降一维。 固定右下角 $(i,j)$ 后，子矩阵由向上延伸的高度决定。先对每一行预处理「以该格为右端的连续 $1$ 宽度」 $g[i][j]$，再从 $i$ 向上枚举上边界 $k$，宽度取沿途 $g[k][j]$ 的最小值，每升高一行就累加当前宽度。这样每个右下角用 $O(m)$ 完成统计，总时间 $O(m^2 n)$。 我们可以枚举矩阵的右下角 $(i, j)$，然后向上枚举矩阵的第一行 $k$，那么每一行以 $(i, j)$ 为右下角的矩阵的宽度就是 $min_{k ≤ i} g[k][j]$，其中 $g[k][j]$ 表示第 $k$ 行以 $(k, j)$ 为右下角的矩阵的宽度。
     * 时间复杂度 O(m^2n)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1504.Count%20Submatrices%20With%20All%20Ones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSubmat(int[][] mat) {
                // 统计全 1 子矩阵的个数，若枚举四个边界再检查内部，时间可达 O(m^3n^3)。即便改为枚举右下角与左上角后用二维前缀和判断，仍是 O(m^2 n^2)。矩阵边长可达 150，需要再降一维。 固定右下角 (i,j) 后，子矩阵由向上延伸的高度决定。先对每一行预处理「以该格为右端的连续 1 宽度」 g[i][j]，再从 i 向上枚举上边界 k，宽度取沿途 g[k][j] 的最小值，每升高一行就累加当前宽度。这样每个右下角用 O(m) 完成统计，总时间 O(m^2 n)。
                int m = mat.length, n = mat[0].length;
                int[][] g = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (mat[i][j] == 1) {
                            g[i][j] = j == 0 ? 1 : 1 + g[i][j - 1];
                        }
                    }
                }
                int ans = 0;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        int col = 1 << 30;
                        for (int k = i; k >= 0 && col > 0; --k) {
                            col = Math.min(col, g[k][j]);
                            ans += col;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 单调栈
     * 方法一里，每个右下角仍要从当前行向上扫描 $O(m)$ 行，再把沿途最小宽度累加进去，总时间是 $O(m^2n)$。矩阵边长可达 $150$，这一层循环就是剩余的开销。 同一列上，一旦出现更窄的宽度，它上方每一行的贡献都会被这个宽度卡住，没有必要从当前行再逐行重扫。对每一列维护宽度严格递增的单调栈，栈顶就是上方最近的更窄位置：当前行到栈顶之间的最小宽度就是本行的 $g[i][j]$，栈顶及其上方的答案已经算好，直接沿用。每个格子至多入栈一次、出栈一次，向上的扫描就被摊成 $O(1)$。 我们仍先预处理二维数组 $g$，其中 $g[i][j]$ 表示第 $i$ 行从第 $j$ 列向左连续 $1$ 的个数。 然后按列统计。对于第 $j$ 列，从上到下扫描每一行 $i$，并用单调栈保存三元组 $(w, r, c)$：宽度 $w$、所在行 $r$，以及以 $(r, j)$ 为右下角的全 $1$ 子矩阵个数 $c$。栈中的宽度保持严格递增。
     * 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1504.Count%20Submatrices%20With%20All%20Ones/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numSubmat(int[][] mat) {
                // 方法一里，每个右下角仍要从当前行向上扫描 O(m) 行，再把沿途最小宽度累加进去，总时间是 O(m^2n)。矩阵边长可达 150，这一层循环就是剩余的开销。 同一列上，一旦出现更窄的宽度，它上方每一行的贡献都会被这个宽度卡住，没有必要从当前行再逐行重扫。对每一列维护宽度严格递增的单调栈，栈顶就是上方最近的更窄位置：当前行到栈顶之间的最小宽度就是本行的 g[i][j]，栈顶及其上方的答案已经算好，直接沿用。每个格子至多入栈一次、出栈一次，向上的扫描就被摊成 O(1)。
                int m = mat.length, n = mat[0].length;
                int[][] g = new int[m][n];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (mat[i][j] == 1) {
                            g[i][j] = j == 0 ? 1 : 1 + g[i][j - 1];
                        }
                    }
                }
                int ans = 0;
                for (int j = 0; j < n; ++j) {
                    List<int[]> stk = new ArrayList<>();
                    for (int i = 0; i < m; ++i) {
                        int cur = g[i][j];
                        while (!stk.isEmpty() && stk.get(stk.size() - 1)[0] >= cur) {
                            stk.remove(stk.size() - 1);
                        }
                        int cnt = cur * (i + 1);
                        if (!stk.isEmpty()) {
                            int[] t = stk.get(stk.size() - 1);
                            cnt = t[2] + cur * (i - t[1]);
                        }
                        ans += cnt;
                        stk.add(new int[] {cur, i, cnt});
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1504_count_submatrices_with_all_ones/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int numSubmat(int[][] mat) {
                int[][] dp = new int[mat.length][mat[0].length];
                for (int i = 0; i < mat.length; i++) {
                    int c = 0;
                    for (int j = mat[0].length - 1; j >= 0; j--) {
                        if (mat[i][j] == 1) {
                            c++;
                        } else {
                            c = 0;
                        }
                        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                        dp[i][j] = c;
                    }
                }
                int ans = 0;
                for (int i = 0; i < mat.length; i++) {
                    for (int j = 0; j < mat[0].length; j++) {
                        int x = Integer.MAX_VALUE;
                        for (int k = i; k < mat.length; k++) {
                            x = Math.min(x, dp[k][j]);
                            ans += x;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1504, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1504,\"name\":\"numSubmat\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,1],[1,1,0],[1,1,0]]],\"expected\":13},{\"inputs\":[[[0,1,1,0],[0,1,1,1],[1,1,1,0]]],\"expected\":24}]}";
}
