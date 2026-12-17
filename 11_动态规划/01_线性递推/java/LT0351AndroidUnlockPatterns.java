package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 351 · 安卓系统手势解锁 / Android Unlock Patterns · Medium
 * 配套笔记  ../LT_0351_动态规划_安卓系统手势解锁.md
 * 手算样例 1（参数列表 → 参考结果）  [1,1] → 9
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1515
 * https://leetcode.cn/problems/android-unlock-patterns/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0351.Android%20Unlock%20Patterns/README.md
 */
public class LT0351AndroidUnlockPatterns {
    public int numberOfPatterns(int m, int n) {
        return new Method1.Solution().numberOfPatterns(m, n);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(1, 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 安卓九键解锁，长度在 $[m,n]$ 且骑士跳过的中间键必须已用。 $9$ 个键，状态 $9× 2^9$，可 DFS。 `cross[i][j]` 记下 $i$ 与 $j$ 之间必须经过的键。从当前键尝试未访问的 $j$，中间键为空或已用才合法。长度落入 $[m,n]$ 则计数。利用对称： $1$ 与 $2$ 各乘 $4$，再加中心 $5$。
     * 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 是手势的最大长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0351.Android%20Unlock%20Patterns/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int m;
            private int n;
            private int[][] cross = new int[10][10];
            private boolean[] vis = new boolean[10];

            public int numberOfPatterns(int m, int n) {
                this.m = m;
                this.n = n;
                cross[1][3] = cross[3][1] = 2;
                cross[1][7] = cross[7][1] = 4;
                cross[1][9] = cross[9][1] = 5;
                cross[2][8] = cross[8][2] = 5;
                cross[3][7] = cross[7][3] = 5;
                cross[3][9] = cross[9][3] = 6;
                cross[4][6] = cross[6][4] = 5;
                cross[7][9] = cross[9][7] = 8;
                return dfs(1, 1) * 4 + dfs(2, 1) * 4 + dfs(5, 1);
            }

            private int dfs(int i, int cnt) {
                if (cnt > n) {
                    return 0;
                }
                vis[i] = true;
                int ans = cnt >= m ? 1 : 0;
                for (int j = 1; j < 10; ++j) {
                    int x = cross[i][j];
                    if (!vis[j] && (x == 0 || vis[x])) {
                        ans += dfs(j, cnt + 1);
                    }
                }
                vis[i] = false;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(351, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":351,\"name\":\"numberOfPatterns\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,1],\"expected\":9},{\"inputs\":[1,2],\"expected\":65}]}";
}
