package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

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
 * LeetCode 1981 · 最小化目标值与所选元素的差 / Minimize the Difference Between Target and Chosen Elements · Medium
 * 配套笔记  ../LT_1981_动态规划_最小化目标值与所选元素的差.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],13] → 0
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #1547
 * https://leetcode.cn/problems/minimize-the-difference-between-target-and-chosen-elements/
 * 动态规划（分组背包）、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1981.Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1981.%20Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements
 */
public class LT1981MinimizeTheDifferenceBetweenTargetAndChosenElements {
    public int minimizeTheDifference(int[][] mat, int target) {
        return new Method1.Solution().minimizeTheDifference(mat, target);
    }

    public int minimizeTheDifferenceV2(int[][] mat, int target) {
        return new Method2.Solution().minimizeTheDifference(mat, target);
    }

    /**
     * 解法 1 · 动态规划（分组背包）
     * 每行选一个数，使总和与 $target$ 的绝对差最小。指数枚举不可行；每行元素 $≤ 70$，行数 $≤ 70$，可达和可用集合滚动。 $f$ 为已选行之和的集合，新行对每个旧和加上该行每个值。最后在集合中取与 $target$ 最近者。 去重后状态远小于朴素乘积。
     * 时间复杂度 O(m^2n × C)，空间复杂度 O(m × C)。其中 m 和 n 分别为矩阵的行数和列数；而 C 为矩阵元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1981.Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimizeTheDifference(int[][] mat, int target) {
                boolean[] f = {true};
                for (var row : mat) {
                    int mx = 0;
                    for (int x : row) {
                        // 1. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                        mx = Math.max(mx, x);
                    }
                    boolean[] g = new boolean[f.length + mx];
                    for (int x : row) {
                        for (int j = x; j < f.length + x; ++j) {
                            g[j] |= f[j - x];
                        }
                    }
                    f = g;
                }
                int ans = 1 << 30;
                for (int j = 0; j < f.length; ++j) {
                    if (f[j]) {
                        // 2. ans 是滚动维护的历史最小值。新候选 Math.abs(j - target) 不能改进时保留原值。
                        ans = Math.min(ans, Math.abs(j - target));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划
     * 时间 O(m · 70^2)，空间 O(m · 70^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1981.%20Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements
     */
    public static class Method2 {
        public static class Solution {
          public int minimizeTheDifference(int[][] mat, int target) {
            final int minSum = Arrays.stream(mat).mapToInt(A -> Arrays.stream(A).min().getAsInt()).sum();
            if (minSum >= target) // No need to consider any larger combination.
              return minSum - target;

            final int maxSum = Arrays.stream(mat).mapToInt(A -> Arrays.stream(A).max().getAsInt()).sum();
            Integer[][] mem = new Integer[mat.length][maxSum + 1];
            return minimizeTheDifference(mat, 0, 0, target, mem);
          }

          private int minimizeTheDifference(int[][] mat, int i, int sum, int target, Integer[][] mem) {
            if (i == mat.length)
              return Math.abs(sum - target);
            if (mem[i][sum] != null)
              // 需要交出的状态是 mem[i][sum]。从这一格反推，检查最小输入时是否已经填入了正确初值。
              return mem[i][sum];
            int res = Integer.MAX_VALUE;
            for (final int num : mat[i])
              res = Math.min(res, minimizeTheDifference(mat, i + 1, sum + num, target, mem));
            return mem[i][sum] = res;
          }
        }
    }


    /**
     * 解法 3 · 递归
     * 以 dfs(0, mat, 0, seen) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1901_2000/s1981_minimize_the_difference_between_target_and_chosen_elements/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minimizeTheDifference(int[][] mat, int target) {
                int m = mat.length;
                boolean[][] seen = new boolean[m][m * 70 + 1];
                dfs(0, mat, 0, seen);
                for (int i = 0; true; i++) {
                    for (int j = 0, sign = 1; j < 2; j++, sign *= -1) {
                        int k = target - i * sign;
                        if (k >= 0 && k <= m * 70 && seen[m - 1][k]) {
                            return i;
                        }
                    }
                }
            }

            private void dfs(int i, int[][] mat, int sum, boolean[][] seen) {
                if (i == mat.length) {
                    return;
                }

                for (int j = 0; j < mat[i].length; j++) {
                    if (!seen[i][sum + mat[i][j]]) {
                        seen[i][sum + mat[i][j]] = true;
                        dfs(i + 1, mat, sum + mat[i][j], seen);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1981, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1981,\"name\":\"minimizeTheDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]],13],\"expected\":0},{\"inputs\":[[[1],[2],[3]],100],\"expected\":94},{\"inputs\":[[[1,2,9,8,7]],6],\"expected\":1}]}";
}
