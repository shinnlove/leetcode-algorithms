package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;
import java.util.Arrays;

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
 * LeetCode 1947 · 最大兼容性评分和 / Maximum Compatibility Score Sum · Medium
 * 配套笔记  ../LT_1947_动态规划_最大兼容性评分和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[1,0,1],[0,0,1]],[[1,0,0],[0,0,1],[1,1,0]]] → 8
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1661
 * https://leetcode.cn/problems/maximum-compatibility-score-sum/
 * 预处理 + 回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1947.Maximum%20Compatibility%20Score%20Sum/README.md
 */
public class LT1947MaximumCompatibilityScoreSum {
    public int maxCompatibilitySum(int[][] students, int[][] mentors) {
        return new Method1.Solution().maxCompatibilitySum(students, mentors);
    }

    /**
     * 解法 1 · 预处理 + 回溯
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 学生与导师一一匹配，最大化答案之和。 $m≤ 8$，全排列 $8!$ 可接受，不必费用流。 先算每对学生与导师的相同题数 $g[i][j]$，再回溯分配未使用的导师，记录最大和。 $vis$ 避免重复占用，搜完 $m$ 个学生即更新答案。
     * 时间复杂度 O(m!)，空间复杂度 O(m^2)。其中 m 为学生和导师的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1947.Maximum%20Compatibility%20Score%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int ans;
            private int[][] g;
            private boolean[] vis;

            public int maxCompatibilitySum(int[][] students, int[][] mentors) {
                m = students.length;
                g = new int[m][m];
                vis = new boolean[m];
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < m; ++j) {
                        for (int k = 0; k < students[i].length; ++k) {
                            if (students[i][k] == mentors[j][k]) {
                                ++g[i][j];
                            }
                        }
                    }
                }
                dfs(0, 0);
                return ans;
            }

            private void dfs(int i, int s) {
                if (i >= m) {
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, s);
                    return;
                }
                for (int j = 0; j < m; ++j) {
                    if (!vis[j]) {
                        vis[j] = true;
                        dfs(i + 1, s + g[i][j]);
                        vis[j] = false;
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 位掩码、动态规划、记忆化
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1901_2000/s1947_maximum_compatibility_score_sum/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int[][] dp;
            private int m;
            private int[][] memo;

            public int maxCompatibilitySum(int[][] students, int[][] mentors) {
                int n = students[0].length;
                m = students.length;
                dp = new int[m][m];
                for (int i = 0; i < m; i++) {
                    for (int j = 0; j < m; j++) {
                        int tmp = 0;
                        for (int k = 0; k < n; k++) {
                            tmp += (students[i][k] == mentors[j][k] ? 1 : 0);
                        }
                        dp[i][j] = tmp;
                    }
                }
                memo = new int[m][(1 << m) + 1];
                for (int[] x : memo) {
                    Arrays.fill(x, -1);
                }
                return dp(0, 0);
            }

            // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            private int dp(int idx, int mask) {
                if (idx == m) {
                    return 0;
                }
                if (memo[idx][mask] != -1) {
                    // 2. 需要交出的状态是 memo[idx][mask]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[idx][mask];
                }
                int ans = 0;
                for (int i = 0; i < m; i++) {
                    // 3. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    if ((mask & (1 << i)) == 0) {
                        ans = Math.max(ans, dp[idx][i] + dp(idx + 1, mask | (1 << i)));
                    }
                }
                memo[idx][mask] = ans;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1947, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1947,\"name\":\"maxCompatibilitySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1,0],[1,0,1],[0,0,1]],[[1,0,0],[0,0,1],[1,1,0]]],\"expected\":8},{\"inputs\":[[[0,0],[0,0],[0,0]],[[1,1],[1,1],[1,1]]],\"expected\":0}]}";
}
