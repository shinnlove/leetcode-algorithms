package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;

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
 * LeetCode 1039 · 多边形三角剖分的最低得分 / Minimum Score Triangulation of Polygon · Medium
 * 配套笔记  ../LT_1039_动态规划_多边形三角剖分的最低得分.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 6
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #923
 * https://leetcode.cn/problems/minimum-score-triangulation-of-polygon/
 * 记忆化搜索、动态规划、动态规划（另一种实现方式）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
 */
public class LT1039MinimumScoreTriangulationOfPolygon {
    public int minScoreTriangulation(int[] values) {
        return new Method1.Solution().minScoreTriangulation(values);
    }

    public int minScoreTriangulationV2(int[] values) {
        return new Method2.Solution().minScoreTriangulation(values);
    }

    public int minScoreTriangulationV3(int[] values) {
        return new Method3.Solution().minScoreTriangulation(values);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 凸多边形的三角剖分方案数是卡特兰数， $n≤ 50$ 时不能枚举整棵剖分树。任意剖分都包含一条以边 $(i,j)$ 为底、第三点为 $k$ 的三角形，两侧是规模更小的子多边形。 子问题只依赖端点对 $(i,j)$，用记忆化 $dfs(i,j)$ 枚举 $k\in(i,j)$，代价为两侧答案加上 $values[i]· values[k]· values[j]$。相邻顶点无法剖分，返回 $0$。 入口为 $dfs(0,n-1)$。 我们设计一个函数 $dfs(i, j)$，表示将多边形的顶点 $i$ 到 $j$ 进行三角剖分后的最低分数。那么答案就是 $dfs(0, n - 1)$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为多边形的顶点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int[] values;
            private Integer[][] f;

            public int minScoreTriangulation(int[] values) {
                // 凸多边形的三角剖分方案数是卡特兰数， n\le 50 时不能枚举整棵剖分树。任意剖分都包含一条以边 (i,j) 为底、第三点为 k 的三角形，两侧是规模更小的子多边形。 子问题只依赖端点对 (i,j)，用记忆化 dfs(i,j) 枚举 k\in(i,j)，代价为两侧答案加上 values[i]\cdot values[k]\cdot values[j]。相邻顶点无法剖分，返回 0。 入口为 dfs(0,n-1)。
                n = values.length;
                this.values = values;
                f = new Integer[n][n];
                return dfs(0, n - 1);
            }

            private int dfs(int i, int j) {
                if (i + 1 == j) {
                    return 0;
                }
                if (f[i][j] != null) {
                    // 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                int ans = 1 << 30;
                for (int k = i + 1; k < j; ++k) {
                    ans = Math.min(ans, dfs(i, k) + dfs(k, j) + values[i] * values[k] * values[j]);
                }
                return f[i][j] = ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 记忆化仍有递归开销，且状态依赖关系是区间包含。同一转移写成自底向上：较短区间先算完，较长区间才能取到子区间的值。 按左端点递减、右端点递增填 $f[i][j]$，枚举 $k$ 的式子与搜索相同，答案为 $f[0][n-1]$。 我们可以将方法一中的记忆化搜索改为动态规划。 定义 $f[i][j]$ 表示将多边形的顶点 $i$ 到 $j$ 进行三角剖分后的最低分数。初始时 $f[i][j]=0$，答案为 $f[0][n-1]$。 对于 $f[i][j]$（这里要求 $i + 1 \lt j$），我们先将 $f[i][j]$ 初始化为 $\infty$。 我们枚举 $i$ 和 $j$ 之间的一个顶点 $k$，即 $i \lt k \lt j$，将多边形的顶点 $i$ 到 $j$ 进行三角剖分，可以分为两个子问题：将多边形的顶点 $i$ 到 $k$ 进行三角剖分，以及将多边形的顶点 $k$ 到 $j$ 进行三角剖分。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为多边形的顶点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minScoreTriangulation(int[] values) {
                // 记忆化仍有递归开销，且状态依赖关系是区间包含。同一转移写成自底向上：较短区间先算完，较长区间才能取到子区间的值。 按左端点递减、右端点递增填 f[i][j]，枚举 k 的式子与搜索相同，答案为 f[0][n-1]。
                int n = values.length;
                int[][] f = new int[n][n];
                for (int i = n - 3; i >= 0; --i) {
                    for (int j = i + 2; j < n; ++j) {
                        f[i][j] = 1 << 30;
                        for (int k = i + 1; k < j; ++k) {
                            f[i][j]
                                = Math.min(f[i][j], f[i][k] + f[k][j] + values[i] * values[k] * values[j]);
                        }
                    }
                }
                // 需要交出的状态是 f[0][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][n - 1];
            }
        }
    }

    /**
     * 解法 3 · 动态规划（另一种实现方式）
     * 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法二按端点嵌套循环，需小心保证子区间已计算。按区间长度 $l$ 从 $3$ 增到 $n$ 枚举，左端 $i$、右端 $j=i+l-1$，则两侧长度更短，自然已经填好。 转移式不变，只是枚举顺序换成「先长度后位置」。 方法二中，我们提到了两种枚举方式。这里我们使用第二种方式，从小到大枚举区间长度 $l$，其中 $3 ≤ l ≤ n$，然后枚举区间左端点 $i$，那么可以得到右端点 $j=i + l - 1$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为多边形的顶点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minScoreTriangulation(int[] values) {
                // 方法二按端点嵌套循环，需小心保证子区间已计算。按区间长度 l 从 3 增到 n 枚举，左端 i、右端 j=i+l-1，则两侧长度更短，自然已经填好。 转移式不变，只是枚举顺序换成「先长度后位置」。
                int n = values.length;
                int[][] f = new int[n][n];
                for (int l = 3; l <= n; ++l) {
                    for (int i = 0; i + l - 1 < n; ++i) {
                        int j = i + l - 1;
                        f[i][j] = 1 << 30;
                        for (int k = i + 1; k < j; ++k) {
                            f[i][j]
                                = Math.min(f[i][j], f[i][k] + f[k][j] + values[i] * values[k] * values[j]);
                        }
                    }
                }
                // 需要交出的状态是 f[0][n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][n - 1];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1039, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1039,\"name\":\"minScoreTriangulation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":6},{\"inputs\":[[3,7,4,5]],\"expected\":144},{\"inputs\":[[1,3,1,4,1,5]],\"expected\":13}]}";
}
