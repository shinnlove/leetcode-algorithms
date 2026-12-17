package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 764 · 最大加号标志 / Largest Plus Sign · Medium
 * 配套笔记  ../LT_0764_动态规划_最大加号标志.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[[4,2]]] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1973
 * https://leetcode.cn/problems/largest-plus-sign/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0764.Largest%20Plus%20Sign/README.md
 */
public class LT0764LargestPlusSign {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        return new Method1.Solution().orderOfLargestPlusSign(n, mines);
    }

    /**
     * 解法 1 · 动态规划
     * 在 $n≤ 500$ 的网格上找最大阶加号， $O(n^3)$ 对每个中心扩臂偏紧。阶数等于中心向四方向连续 $1$ 的最小值。 四个方向的连续长度可各做一次线性扫描。把地雷先标成 $0$，其余初始化为 $n$，再取与四向计数的最小值。 同一趟里用 $j$ 与 $n-1-j$ 同时更新左右、上下四个计数，最后取全表最大。时间 $O(n^2)$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为网格的边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0764.Largest%20Plus%20Sign/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int orderOfLargestPlusSign(int n, int[][] mines) {
                int[][] dp = new int[n][n];
                for (var e : dp) {
                    Arrays.fill(e, n);
                }
                for (var e : mines) {
                    dp[e[0]][e[1]] = 0;
                }
                for (int i = 0; i < n; ++i) {
                    int left = 0, right = 0, up = 0, down = 0;
                    for (int j = 0, k = n - 1; j < n; ++j, --k) {
                        // 1. 样例 1 中，观察本行执行后 left 的变化（节选）  1 → 2 → 3 → 4。
                        left = dp[i][j] > 0 ? left + 1 : 0;
                        right = dp[i][k] > 0 ? right + 1 : 0;
                        up = dp[j][i] > 0 ? up + 1 : 0;
                        down = dp[k][i] > 0 ? down + 1 : 0;
                        // 2. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[i][j] = Math.min(dp[i][j], left);
                        dp[i][k] = Math.min(dp[i][k], right);
                        // 3. 写入 dp[j][i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[j][i] = Math.min(dp[j][i], up);
                        dp[k][i] = Math.min(dp[k][i], down);
                    }
                }
                return Arrays.stream(dp).flatMapToInt(Arrays::stream).max().getAsInt();
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0764_largest_plus_sign/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int orderOfLargestPlusSign(int n, int[][] mines) {
                boolean[][] mat = new boolean[n][n];
                for (int[] pos : mines) {
                    mat[pos[0]][pos[1]] = true;
                }
                int[][] left = new int[n][n];
                int[][] right = new int[n][n];
                int[][] up = new int[n][n];
                int[][] down = new int[n][n];
                int ans = 0;
                // For Left and Up only
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        // 1. 样例 1 中，观察本行执行后 i1 的变化（节选）  0 → 1 → 2 → 3。
                        int i1 = j == 0 ? 0 : left[i][j - 1];
                        left[i][j] = mat[i][j] ? 0 : 1 + i1;
                        int i2 = i == 0 ? 0 : up[i - 1][j];
                        up[i][j] = mat[i][j] ? 0 : 1 + i2;
                    }
                }
                // For Right and Down and simoultaneously get answer
                for (int i = n - 1; i >= 0; i--) {
                    for (int j = n - 1; j >= 0; j--) {
                        int i1 = j == n - 1 ? 0 : right[i][j + 1];
                        right[i][j] = mat[i][j] ? 0 : 1 + i1;
                        int i2 = i == n - 1 ? 0 : down[i + 1][j];
                        down[i][j] = mat[i][j] ? 0 : 1 + i2;
                        int x = Math.min(Math.min(left[i][j], up[i][j]), Math.min(right[i][j], down[i][j]));
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, x);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 动态规划、哈希集合
     * 时间 O(N^2)，辅助 O(N^2)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_764.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Dp
         * <p>
         * Time: O(N^2)
         * Space: O(N^2)
         * Credit: https://leetcode.com/articles/largest-plus-sign/
         */
        public int orderOfLargestPlusSign(int N, int[][] mines) {
            Set<Integer> banned = new HashSet<>();
            for (int[] mine : mines) {
                banned.add(mine[0] * N + mine[1]);
            }

            int[][] dp = new int[N][N];

            for (int row = 0; row < N; row++) {
                int count = 0;
                for (int col = 0; col < N; col++) {
                    // 1. 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2 → 3 → 4。
                    count = banned.contains(row * N + col) ? 0 : count + 1;
                    dp[row][col] = count;
                }

                count = 0;
                for (int col = N - 1; col >= 0; col--) {
                    count = banned.contains(row * N + col) ? 0 : count + 1;
                    // 2. 写入 dp[row][col] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[row][col] = Math.min(dp[row][col], count);
                }
            }

            int result = 0;
            for (int col = 0; col < N; col++) {
                int count = 0;
                for (int row = 0; row < N; row++) {
                    count = banned.contains(row * N + col) ? 0 : count + 1;
                    dp[row][col] = Math.min(dp[row][col], count);
                }

                count = 0;
                for (int row = N - 1; row >= 0; row--) {
                    count = banned.contains(row * N + col) ? 0 : count + 1;
                    dp[row][col] = Math.min(dp[row][col], count);
                    // 3. result 是滚动维护的历史最大值。新候选 dp[row][col] 不能改进时保留原值。
                    result = Math.max(result, dp[row][col]);
                }
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(764, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":764,\"name\":\"orderOfLargestPlusSign\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[[4,2]]],\"expected\":2},{\"inputs\":[1,[[0,0]]],\"expected\":0}]}";
}
