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
 * LeetCode 1478 · 安排邮筒 / Allocate Mailboxes · Hard
 * 配套笔记  ../LT_1478_动态规划_安排邮筒.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,8,10,20],3] → 5
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1264
 * https://leetcode.cn/problems/allocate-mailboxes/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1478.Allocate%20Mailboxes/README.md
 */
public class LT1478AllocateMailboxes {
    public int minDistance(int[] houses, int k) {
        return new Method1.Solution().minDistance(houses, k);
    }

    /**
     * 解法 1 · 动态规划
     * $n≤ 100$ 个房子、 $k$ 个邮筒。一段连续房子放一个邮筒时，最优位置是中位数，代价为两端向内收缩的递推 $g[i][j]=g[i+1][j-1]+houses[j]-houses[i]$（先排序）。 $f[i][j]$ 为前 $i+1$ 栋安排 $j$ 个邮筒的最小代价，枚举上一个邮筒的分界 $p$，加上 $g[p+1][i]$。
     * 时间复杂度 O(n^2k)，空间复杂度 O(n^2)。其中 n 为房子的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1478.Allocate%20Mailboxes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDistance(int[] houses, int k) {
                // 1. 直接重排 houses 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(houses);
                int n = houses.length;
                int[][] g = new int[n][n];
                for (int i = n - 2; i >= 0; --i) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        g[i][j] = g[i + 1][j - 1] + houses[j] - houses[i];
                    }
                }
                int[][] f = new int[n][k + 1];
                final int inf = 1 << 30;
                for (int[] e : f) {
                    Arrays.fill(e, inf);
                }
                for (int i = 0; i < n; ++i) {
                    f[i][1] = g[0][i];
                    for (int j = 2; j <= k && j <= i + 1; ++j) {
                        for (int p = 0; p < i; ++p) {
                            // 3. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i][j], f[p][j - 1] + g[p + 1][i]);
                        }
                    }
                }
                return f[n - 1][k];
            }
        }
    }


    /**
     * 解法 2 · 动态规划、双指针、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1478_allocate_mailboxes/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minDistance(int[] houses, int k) {
                // 1. 先把 houses 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(houses);
                int n = houses.length;
                int[][] dp = new int[n][k + 1];
                for (int[] ar : dp) {
                    Arrays.fill(ar, -1);
                }
                return recur(houses, 0, k, dp);
            }

            private int recur(int[] houses, int idx, int k, int[][] dp) {
                if (dp[idx][k] != -1) {
                    // 2. 需要交出的状态是 dp[idx][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return dp[idx][k];
                }
                if (k == 1) {
                    int dist = calDist(houses, idx, houses.length - 1);
                    dp[idx][k] = dist;
                    return dp[idx][k];
                }
                // 3. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int min = Integer.MAX_VALUE;
                for (int i = idx; i + k - 1 < houses.length; i++) {
                    // 4. 样例 1 中，观察本行执行后 dist 的变化（节选）  0 → 0 → 4 → 6。
                    int dist = calDist(houses, idx, i);
                    dist += recur(houses, i + 1, k - 1, dp);
                    min = Math.min(min, dist);
                }
                dp[idx][k] = min;
                return min;
            }

            private int calDist(int[] ar, int start, int end) {
                int result = 0;
                while (start < end) {
                    result += ar[end--] - ar[start++];
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1478, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1478,\"name\":\"minDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,8,10,20],3],\"expected\":5},{\"inputs\":[[2,3,5,12,18],2],\"expected\":9},{\"inputs\":[[7,4,6,1],1],\"expected\":8},{\"inputs\":[[3,6,14,10],4],\"expected\":0}]}";
}
